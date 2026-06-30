package b4;

import java.util.concurrent.LinkedBlockingQueue;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c4.a f363b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f362a = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedBlockingQueue f364c = new LinkedBlockingQueue();

    public l(c4.a aVar) {
        this.f363b = aVar;
    }

    public void a(byte[] bArr) {
        try {
            this.f364c.put(bArr);
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (!this.f362a) {
            try {
                byte[] bArr = (byte[]) this.f364c.take();
                this.f363b.c(bArr, bArr.length);
            } catch (InterruptedException e8) {
                e8.printStackTrace();
                return;
            }
        }
        SDLActivity.releaseFlyReceiveData();
    }
}
