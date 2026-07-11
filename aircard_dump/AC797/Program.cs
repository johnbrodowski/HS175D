using System.Runtime.InteropServices;

namespace AC797
{
    internal static class Program
    {
        [DllImport("kernel32.dll")]
        private static extern bool AttachConsole(int dwProcessId);
        private const int ATTACH_PARENT_PROCESS = -1;

        [STAThread]
        static int Main(string[] args)
        {
            if (args.Length == 0)
            {
                ApplicationConfiguration.Initialize();
                Application.Run(new Form1());
                return 0;
            }

            // CLI mode: attach to the launching console so Console output is visible.
            AttachConsole(ATTACH_PARENT_PROCESS);
            try
            {
                return Cli.Run(args).GetAwaiter().GetResult();
            }
            catch (Exception ex)
            {
                Console.Error.WriteLine("error: " + ex.Message);
                return 2;
            }
        }
    }
}
