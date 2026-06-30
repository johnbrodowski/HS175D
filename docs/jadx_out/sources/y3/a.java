package y3;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.libsdl.app.SDLActivity;
import t4.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaCodec f13188a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer[] f13190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ByteBuffer[] f13191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MediaCodec.BufferInfo f13192e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    File f13195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    FileOutputStream f13196i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13189b = "OMX.google.aac.encoder";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f13193f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ByteArrayOutputStream f13194g = new ByteArrayOutputStream();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13197j = false;

    public a(boolean z7) {
        this.f13190c = null;
        this.f13191d = null;
        try {
            this.f13188a = MediaCodec.createEncoderByType("audio/mp4a-latm");
        } catch (IOException e8) {
            e8.printStackTrace();
        }
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", new int[]{8000, 11025, 22050, 44100, 48000}[3], 2);
        mediaFormatCreateAudioFormat.setString("mime", "audio/mp4a-latm");
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("bitrate", new int[]{64000, 96000, 128000}[1]);
        mediaFormatCreateAudioFormat.setInteger("max-input-size", 1048576);
        this.f13188a.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f13188a.start();
        this.f13190c = this.f13188a.getInputBuffers();
        this.f13191d = this.f13188a.getOutputBuffers();
        this.f13192e = new MediaCodec.BufferInfo();
        if (z7) {
            File file = new File(f.j(), "test.aac");
            this.f13195h = file;
            try {
                if (file.exists()) {
                    this.f13195h.delete();
                }
                this.f13195h.createNewFile();
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            if (this.f13195h != null) {
                try {
                    this.f13196i = new FileOutputStream(this.f13195h);
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    private void a(byte[] bArr, int i7) {
        bArr[0] = -1;
        bArr[1] = -7;
        bArr[2] = (byte) 80;
        bArr[3] = (byte) (128 + (i7 >> 11));
        bArr[4] = (byte) ((i7 & 2047) >> 3);
        bArr[5] = (byte) (((i7 & 7) << 5) + 31);
        bArr[6] = -4;
    }

    private long c(long j7) {
        return (j7 * 92160000) / 44100;
    }

    public void b() {
        try {
            this.f13188a.stop();
            this.f13188a.release();
            this.f13194g.flush();
            this.f13194g.close();
            if (this.f13197j) {
                this.f13196i.close();
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public byte[] d(byte[] bArr) throws IOException {
        Log.e("offerEncoder", bArr.length + " is coming");
        int iDequeueInputBuffer = this.f13188a.dequeueInputBuffer(10000L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer = this.f13190c[iDequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            byteBuffer.limit(bArr.length);
            this.f13188a.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, c(this.f13193f), 0);
            this.f13193f++;
        }
        int iDequeueOutputBuffer = this.f13188a.dequeueOutputBuffer(this.f13192e, 0L);
        while (iDequeueOutputBuffer >= 0) {
            MediaCodec.BufferInfo bufferInfo = this.f13192e;
            int i7 = bufferInfo.size;
            int i8 = i7 + 7;
            ByteBuffer byteBuffer2 = this.f13191d[iDequeueOutputBuffer];
            byteBuffer2.position(bufferInfo.offset);
            byteBuffer2.limit(this.f13192e.offset + i7);
            byte[] bArr2 = new byte[i8];
            a(bArr2, i8);
            byteBuffer2.get(bArr2, 7, i7);
            byteBuffer2.position(this.f13192e.offset);
            if (this.f13197j) {
                try {
                    this.f13196i.write(bArr2);
                    this.f13196i.flush();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            } else {
                this.f13194g.write(bArr2);
                byte[] byteArray = this.f13194g.toByteArray();
                if (byteArray.length > 0) {
                    SDLActivity.onRecordMp4WriteAudio(byteArray, byteArray.length);
                }
                this.f13194g.flush();
                this.f13194g.reset();
            }
            Log.e("AudioEncoder", i8 + " bytes written");
            this.f13188a.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.f13188a.dequeueOutputBuffer(this.f13192e, 0L);
        }
        return null;
    }
}
