package w3;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.util.Log;
import com.hy.syma.helper.h;
import com.hy.syma.model.e;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class a extends MediaCodec.Callback implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f12609a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f12615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteBuffer f12616h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h f12620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    j4.a f12622n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    byte[] f12623o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f12610b = "HYMediaCodecCallback";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedBlockingQueue f12611c = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12612d = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f12617i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BlockingQueue f12618j = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LinkedBlockingQueue f12619k = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f12624p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12625q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    Runnable f12626r = new RunnableC0161a();

    /* JADX INFO: renamed from: w3.a$a, reason: collision with other inner class name */
    class RunnableC0161a implements Runnable {
        RunnableC0161a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!Thread.interrupted()) {
                try {
                    byte[] bArr = (byte[]) a.this.f12619k.take();
                    SDLActivity.nativeUpdateDecodeYUV(a.this.f12616h, a.this.f12616h.capacity(), bArr, bArr.length);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                    return;
                }
            }
        }
    }

    public a(MediaCodec mediaCodec, int i7, int i8, Handler handler, j4.a aVar) {
        this.f12613e = i7;
        this.f12615g = handler;
        this.f12609a = mediaCodec;
        this.f12614f = i8;
        this.f12622n = aVar;
    }

    public boolean c() {
        return this.f12624p;
    }

    public void d(byte[] bArr, int i7) {
        if (this.f12611c.size() > 25 && this.f12621m) {
            int i8 = (bArr[4] & 126) >> 1;
            if (this.f12625q && i8 == 19) {
                for (e eVar : this.f12611c) {
                    h hVar = this.f12620l;
                    if (hVar != null) {
                        hVar.d(eVar.a());
                    }
                }
                this.f12611c.clear();
            }
        }
        try {
            this.f12611c.put(new e(bArr, i7));
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }

    public void e() {
        LinkedBlockingQueue linkedBlockingQueue = this.f12611c;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
        }
    }

    public void f(h hVar) {
        this.f12620l = hVar;
    }

    public void g(boolean z7) {
        this.f12621m = z7;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        Log.e(this.f12610b, "onError " + codecException.getDiagnosticInfo() + " \n" + codecException.isRecoverable() + " " + codecException.isTransient());
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i7) {
        if (!this.f12624p) {
            this.f12624p = true;
        }
        this.f12618j.add(Integer.valueOf(i7));
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i7, MediaCodec.BufferInfo bufferInfo) {
        if (this.f12612d) {
            Log.i(this.f12610b, "rtpTimestamp nativeUdpData start");
        }
        try {
            ByteBuffer outputBuffer = this.f12609a.getOutputBuffer(i7);
            byte[] bArr = this.f12623o;
            if (bArr == null || bArr.length != bufferInfo.size) {
                if (this.f12612d) {
                    Log.i(this.f12610b, "rtpTimestamp nativeUdpData start new data");
                }
                this.f12623o = new byte[bufferInfo.size];
            }
            outputBuffer.position(bufferInfo.offset);
            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
            outputBuffer.get(this.f12623o);
            if (this.f12612d) {
                Log.i(this.f12610b, "rtpTimestamp nativeUdpData frameSize:" + this.f12623o.length + " linesize[0]:" + ((int) this.f12623o[0]) + "; byteBuffer.capacity():" + this.f12616h.capacity());
            }
            ByteBuffer byteBuffer = this.f12616h;
            int iCapacity = byteBuffer.capacity();
            byte[] bArr2 = this.f12623o;
            SDLActivity.nativeUpdateDecodeYUV(byteBuffer, iCapacity, bArr2, bArr2.length);
            this.f12609a.releaseOutputBuffer(i7, false);
            if (this.f12612d) {
                Log.i(this.f12610b, "rtpTimestamp nativeUdpData end");
            }
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        if (this.f12612d) {
            Log.w(this.f12610b, "mCodec.getOutputFormat start");
        }
        this.f12625q = true;
        int integer = mediaFormat.getInteger("color-format");
        int integer2 = mediaFormat.getInteger("stride");
        int integer3 = mediaFormat.getInteger("slice-height");
        int integer4 = mediaFormat.getInteger("crop-right") + 1;
        int integer5 = mediaFormat.getInteger("crop-bottom") + 1;
        SDLActivity.setYUVPlane(integer, integer2, integer3);
        SDLActivity.setPlatform(this.f12613e, integer4, integer5);
        if (integer4 < 1280) {
            integer4 = 1280;
        }
        if (integer5 < 720) {
            integer5 = 720;
        }
        ByteBuffer byteBuffer = this.f12616h;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(((integer4 * integer5) * 3) / 2);
        this.f12616h = byteBufferAllocateDirect;
        this.f12617i = false;
        this.f12622n.T(byteBufferAllocateDirect, integer4, integer5);
        if (this.f12612d) {
            Log.w(this.f12610b, "outputBufferIndex format has changed to plane:" + integer + "  format:" + mediaFormat);
        }
        if (this.f12612d) {
            Log.w(this.f12610b, "mCodec.getOutputFormat end");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i7;
        while (!Thread.interrupted()) {
            if (this.f12612d) {
                Log.w(this.f12610b, "onInputBufferAvailable linkedBlockingQueue.size :" + this.f12611c.size() + " " + this.f12621m);
            }
            try {
                e eVar = (e) this.f12611c.take();
                byte[] bArrA = eVar.a();
                if (this.f12621m) {
                    int i8 = (bArrA[4] & 126) >> 1;
                    if (this.f12625q && (i8 == 32 || i8 == 33 || i8 == 34)) {
                        h hVar = this.f12620l;
                        if (hVar != null) {
                            hVar.d(bArrA);
                        }
                    }
                }
                int iB = eVar.b();
                int iIntValue = ((Integer) this.f12618j.take()).intValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ByteBuffer inputBuffer = this.f12609a.getInputBuffer(iIntValue);
                if (inputBuffer != null) {
                    inputBuffer.put(bArrA, 0, iB);
                    if (this.f12621m || (i7 = bArrA[4] & 31) == 1) {
                        this.f12609a.queueInputBuffer(iIntValue, 0, iB, 0L, 0);
                    } else if (i7 != 5) {
                        this.f12609a.queueInputBuffer(iIntValue, 0, iB, 0L, 2);
                    } else {
                        this.f12609a.queueInputBuffer(iIntValue, 0, iB, 0L, 1);
                    }
                    h hVar2 = this.f12620l;
                    if (hVar2 != null) {
                        hVar2.d(bArrA);
                    }
                } else if (this.f12612d) {
                    Log.w(this.f12610b, "queueInputBuffer: frame is not input-- " + ((int) bArrA[0]));
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (this.f12612d) {
                    Log.i(this.f12610b, "run time input end " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                }
            } catch (InterruptedException e8) {
                e8.printStackTrace();
                return;
            }
        }
    }
}
