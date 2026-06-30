package b4;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatagramSocket f353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramPacket f354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f356d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Timer f357e = new Timer();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    TimerTask f358f;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            j.this.e();
        }
    }

    private class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f360a;

        public void a(byte[] bArr) {
            this.f360a = bArr;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (j.this.f356d) {
                j.this.b(this.f360a);
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }

        private b() {
        }
    }

    public j(DatagramSocket datagramSocket) {
        this.f353a = datagramSocket;
        f();
    }

    public synchronized boolean b(byte[] bArr) {
        this.f354b.setData(bArr);
        this.f354b.setLength(bArr.length);
        try {
            c4.b.a().b(this.f353a, this.f354b);
        } catch (IOException e8) {
            e8.printStackTrace();
            return false;
        }
        return true;
    }

    public void c(DatagramSocket datagramSocket) {
        this.f353a = datagramSocket;
    }

    public void d(byte[] bArr) {
        b bVar;
        synchronized (this) {
            try {
                if (!this.f356d || (bVar = this.f355c) == null) {
                    this.f356d = true;
                    b bVar2 = new b();
                    this.f355c = bVar2;
                    bVar2.a(bArr);
                    this.f355c.start();
                } else {
                    bVar.a(bArr);
                    TimerTask timerTask = this.f358f;
                    if (timerTask != null) {
                        timerTask.cancel();
                    }
                    a aVar = new a();
                    this.f358f = aVar;
                    this.f357e.schedule(aVar, 1000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        this.f356d = false;
        this.f355c = null;
    }

    public void f() {
        try {
            this.f354b = new DatagramPacket(new byte[1024], 1024, InetAddress.getByName("192.168.100.1"), 19799);
        } catch (UnknownHostException e8) {
            e8.printStackTrace();
        }
    }
}
