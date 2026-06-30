package a;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f16a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaMuxer f17b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f20e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f19d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MediaCodec.BufferInfo f22g = new MediaCodec.BufferInfo();

    public g(int i7, int i8, String str, boolean z7) throws IOException {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i7, i8);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", z7 ? 12000000 : 8000000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.f16a = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f20e = this.f16a.createInputSurface();
        this.f16a.start();
        this.f17b = new MediaMuxer(str, 0);
        new Thread(new Runnable() { // from class: a.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f15a.d();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        while (true) {
            int iDequeueOutputBuffer = this.f16a.dequeueOutputBuffer(this.f22g, 10000L);
            if (iDequeueOutputBuffer == -2) {
                if (!this.f19d) {
                    this.f18c = this.f17b.addTrack(this.f16a.getOutputFormat());
                    this.f17b.start();
                    this.f19d = true;
                }
            } else if (iDequeueOutputBuffer < 0) {
                continue;
            } else {
                ByteBuffer outputBuffer = this.f16a.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer != null) {
                    MediaCodec.BufferInfo bufferInfo = this.f22g;
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size > 0 && this.f19d) {
                        outputBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.f22g;
                        outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        this.f17b.writeSampleData(this.f18c, outputBuffer, this.f22g);
                    }
                    this.f16a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                }
                if ((this.f22g.flags & 4) != 0) {
                    return;
                }
            }
        }
    }

    public final Surface b() {
        return this.f20e;
    }

    public final void c() {
        MediaCodec mediaCodec = this.f16a;
        if (mediaCodec != null) {
            mediaCodec.signalEndOfInputStream();
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
            this.f16a.stop();
            this.f16a.release();
            this.f16a = null;
        }
        MediaMuxer mediaMuxer = this.f17b;
        if (mediaMuxer != null) {
            if (this.f19d) {
                mediaMuxer.stop();
            }
            this.f17b.release();
            this.f17b = null;
        }
    }
}
