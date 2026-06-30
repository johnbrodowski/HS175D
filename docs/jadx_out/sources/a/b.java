package a;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.lgQxView.LgHwEncoderCallback;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f1a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Surface f2b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LgHwEncoderCallback f3c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4d = true;

    public b(int i7, int i8, LgHwEncoderCallback lgHwEncoderCallback) throws IOException {
        this.f3c = lgHwEncoderCallback;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i7, i8);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", 8000000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.f1a = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f2b = this.f1a.createInputSurface();
        this.f1a.start();
        new Thread(new Runnable() { // from class: a.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f0a.d();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        boolean z7 = false;
        while (this.f4d && !z7) {
            int iDequeueOutputBuffer = this.f1a.dequeueOutputBuffer(bufferInfo, 10000L);
            if (iDequeueOutputBuffer == -2) {
                MediaFormat outputFormat = this.f1a.getOutputFormat();
                ByteBuffer byteBuffer = outputFormat.getByteBuffer("csd-0");
                ByteBuffer byteBuffer2 = outputFormat.getByteBuffer("csd-1");
                byte[] bArr = new byte[byteBuffer.remaining()];
                byte[] bArr2 = new byte[byteBuffer2.remaining()];
                byteBuffer.get(bArr);
                byteBuffer2.get(bArr2);
                this.f3c.lgHwEncoderSpsPps(bArr, bArr2, outputFormat.getInteger("width"), outputFormat.getInteger("height"));
            } else if (iDequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = this.f1a.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer != null && (bufferInfo.flags & 2) == 0) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    byte[] bArr3 = new byte[bufferInfo.size];
                    outputBuffer.get(bArr3);
                    this.f3c.lgHwEncoderH264(bArr3, bufferInfo.presentationTimeUs, (bufferInfo.flags & 1) != 0 ? 1 : 0);
                }
                this.f1a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if ((bufferInfo.flags & 4) != 0) {
                    z7 = true;
                }
            }
        }
        this.f3c.lgHwEncoderStop();
    }

    public final Surface b() {
        return this.f2b;
    }

    public final void c() {
        this.f4d = false;
        try {
            this.f1a.signalEndOfInputStream();
            Thread.sleep(200L);
        } catch (InterruptedException unused) {
        }
        this.f1a.stop();
        this.f1a.release();
        this.f1a = null;
    }
}
