using System.Net.Sockets;

namespace AC797
{
    /// <summary>
    /// Headless command-line driver for the same backend the GUI uses.
    /// Lets every feature be scripted / tested. Run AC797.exe with no args for the GUI.
    /// </summary>
    internal static class Cli
    {
        private const string Usage = """
        AC797S Control Panel — CLI

        Usage: AC797 [--ip <ip>] [--pass <pw>] <command> [args]
          defaults: --ip 192.168.1.1  --pass 7bLAKi2P

        Read / diagnostics (safe):
          selftest                 OPENLOCK keygen self-test (no device)
          ports                    check TCP 80/23/5510 reachability
          probe                    full end-to-end self-check (PASS/FAIL table)
          status                   HTTP login + parsed model.json summary
          model                    dump raw model.json
          get <group.item>         dx read (root telnet)  e.g. get Wlan.Offload
          at <cmd...>              send an AT command to :5510  e.g. at ATI

        Write / control:
          webset <key> <value>     POST to /Forms/config  e.g. webset custom.hiddenMenuEnabled 1
          set <group.item> <val>   dx write (root telnet)
          unlock                   OEM OPENLOCK unlock (keygen challenge/response)
          offload-status           dx Wlan.Offload
          offload-add <ssid> <pass> [enc]      add an offload network (enc def WPA2_Personal_AES)
          offload-enable <0|1>     enable/disable station/offload mode
          offload-connect <ssid> <pass> [enc]  enable + add + scan + status
        """;

        private static string _ip = "192.168.1.1";
        private static string _pass = "7bLAKi2P";

        public static async Task<int> Run(string[] argv)
        {
            var args = new List<string>();
            for (int i = 0; i < argv.Length; i++)
            {
                if (argv[i] == "--ip" && i + 1 < argv.Length) _ip = argv[++i];
                else if (argv[i] == "--pass" && i + 1 < argv.Length) _pass = argv[++i];
                else args.Add(argv[i]);
            }
            if (args.Count == 0) { Console.WriteLine(Usage); return 1; }

            string cmd = args[0].ToLowerInvariant();
            var rest = args.Skip(1).ToList();

            switch (cmd)
            {
                case "help" or "-h" or "--help": Console.WriteLine(Usage); return 0;
                case "selftest": return Ok($"keygen self-test: {(OpenLockKeygen.SelfTest() ? "PASS" : "FAIL")}", OpenLockKeygen.SelfTest());
                case "ports": return Ports();
                case "probe": return await Probe();
                case "status": return await Status();
                case "model": Console.WriteLine(await Web(async w => await w.GetModelJsonAsync())); return 0;
                case "get": return NeedArgs(rest, 1) ?? Print(new RootShell(_ip).DxGet(rest[0]));
                case "set": return NeedArgs(rest, 2) ?? Print(new RootShell(_ip).DxSet(rest[0], rest[1]));
                case "at": return NeedArgs(rest, 1) ?? Print(new AtPort(_ip).Send(string.Join(' ', rest)));
                case "unlock": return Print(new AtPort(_ip).Unlock());
                case "webset": return NeedArgs(rest, 2) ?? Print(await Web(async w => await w.SetAsync(rest[0], rest[1])));
                case "offload-status": return Print(new RootShell(_ip).DxGet("Wlan.Offload"));
                case "offload-add": return NeedArgs(rest, 2) ?? await OffloadAdd(rest);
                case "offload-enable": return NeedArgs(rest, 1) ?? OffloadEnable(rest[0]);
                case "offload-connect": return NeedArgs(rest, 2) ?? await OffloadConnect(rest);
                default: Console.WriteLine($"unknown command '{cmd}'\n\n{Usage}"); return 1;
            }
        }

        // ── helpers ──────────────────────────────────────────────────
        private static int Ok(string msg, bool ok) { Console.WriteLine(msg); return ok ? 0 : 1; }
        private static int Print(string s) { Console.WriteLine(s); return 0; }
        private static int? NeedArgs(List<string> r, int n)
        {
            if (r.Count >= n) return null;
            Console.Error.WriteLine($"error: expected {n} argument(s)"); return 3;
        }

        private static async Task<T> Web<T>(Func<WebApi, Task<T>> f)
        {
            var w = new WebApi(_ip);
            await w.LoginAsync(_pass);
            return await f(w);
        }

        private static bool PortOpen(int port)
        {
            try { using var c = new TcpClient(); var t = c.ConnectAsync(_ip, port); return t.Wait(1500) && c.Connected; }
            catch { return false; }
        }

        private static int Ports()
        {
            foreach (var (p, name) in new[] { (80, "web"), (23, "telnet-root"), (5510, "AT") })
                Console.WriteLine($"  {p,-5} {name,-12} {(PortOpen(p) ? "OPEN" : "closed")}");
            return 0;
        }

        private static async Task<int> Status()
        {
            var w = new WebApi(_ip);
            Console.WriteLine(await w.LoginAsync(_pass));
            Console.WriteLine(WebApi.Summarize(await w.GetModelJsonAsync()));
            return 0;
        }

        // ── probe: exercise every channel, print PASS/FAIL ───────────
        private static async Task<int> Probe()
        {
            int fails = 0;
            void Check(string name, bool ok, string detail = "")
            {
                Console.WriteLine($"  [{(ok ? "PASS" : "FAIL")}] {name,-22} {detail}");
                if (!ok) fails++;
            }

            Check("keygen self-test", OpenLockKeygen.SelfTest());
            bool p80 = PortOpen(80), p23 = PortOpen(23), p5510 = PortOpen(5510);
            Check("port 80 (web)", p80);
            Check("port 23 (telnet)", p23);
            Check("port 5510 (AT)", p5510);

            try
            {
                var w = new WebApi(_ip);
                await w.LoginAsync(_pass);
                Check("HTTP login (Admin)", w.Role.Equals("Admin", StringComparison.OrdinalIgnoreCase), $"role={w.Role}");
                string model = await w.GetModelJsonAsync();
                Check("model.json read", model.Contains("secToken"), $"{model.Length} bytes");
            }
            catch (Exception ex) { Check("HTTP login (Admin)", false, ex.Message); }

            try { string r = new AtPort(_ip).Send("ATI"); Check("AT port responds", r.Contains("OK"), r.Contains("AirCard") ? "AirCard 797S" : ""); }
            catch (Exception ex) { Check("AT port responds", false, ex.Message); }

            try { string r = new RootShell(_ip).DxGet("General.Versions"); Check("dx engine (root)", r.Length > 0, r.Split('\n')[0]); }
            catch (Exception ex) { Check("dx engine (root)", false, ex.Message); }

            Console.WriteLine(fails == 0 ? "\nALL CHECKS PASSED" : $"\n{fails} CHECK(S) FAILED");
            return fails == 0 ? 0 : 1;
        }

        // ── offload ──────────────────────────────────────────────────
        private static async Task<int> OffloadAdd(List<string> r)
        {
            string enc = r.Count >= 3 ? r[2] : "WPA2_Personal_AES";
            var w = new WebApi(_ip);
            await w.LoginAsync(_pass);
            string res = await w.SetManyAsync(new Dictionary<string, string>
            {
                ["offloadNetwork.ssid"] = r[0],
                ["offloadNetwork.passphrase"] = r[1],
                ["offloadNetwork.encryption"] = enc,
                ["offloadNetwork.displayName"] = r[0],
                ["offloadNetwork.priority"] = "1",
            });
            Console.WriteLine(res);
            Console.WriteLine("readback:\n" + new RootShell(_ip).DxGet("Wlan.Offload.SimplifiedNetworkList"));
            return 0;
        }

        private static int OffloadEnable(string onoff)
        {
            string v = onoff is "1" or "on" or "true" ? "1" : "0";
            Console.WriteLine(new RootShell(_ip).DxSet("Wlan.Offload.Enabled", v));
            Console.WriteLine("state:\n" + new RootShell(_ip).DxGet("Wlan.Offload.Enabled"));
            return 0;
        }

        private static async Task<int> OffloadConnect(List<string> r)
        {
            OffloadEnable("1");
            await OffloadAdd(r);
            var sh = new RootShell(_ip);
            sh.DxSet("Wlan.Offload.ScanStart", "1");
            Console.WriteLine("── offload status ──");
            Console.WriteLine(sh.DxGet("Wlan.Offload"));
            return 0;
        }
    }
}
