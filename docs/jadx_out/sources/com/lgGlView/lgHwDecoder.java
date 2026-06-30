package com.lgGlView;

import android.media.MediaCodec;
import android.util.Log;
import android.view.Surface;
import androidx.recyclerview.widget.ItemTouchHelper;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class lgHwDecoder {
    private static final int H265_I = 19;
    private static final int H265_P = 0;
    private static final int H265_PPS = 34;
    private static final int H265_SPS = 33;
    private static final int H265_VPS = 32;
    private static final String MIME_TYPE = "video/avc";
    private static final String TAG = "lgHardwareDecod";
    private static final int TYPE_I = 5;
    private static final int TYPE_P = 1;
    private static final int TYPE_PPS = 8;
    private static final int TYPE_SPS = 7;
    private Surface mSurface;
    private MediaCodec mDecoder = null;
    MediaCodec.BufferInfo BufInfo = new MediaCodec.BufferInfo();
    private int mWidth = 0;
    private int mHeight = 0;
    public lgHwDecoderInterface Interface = null;
    private long presentationTimeUs = 0;
    private int Vw = 0;
    private int Vh = 0;
    private int H265 = 0;

    public interface lgHwDecoderInterface {
        void lgHwDecoderOutput();
    }

    public lgHwDecoder(Surface surface) {
        this.mSurface = null;
        this.mSurface = surface;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean VPrepare(byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lgGlView.lgHwDecoder.VPrepare(byte[], int, int):boolean");
    }

    public int getH() {
        return this.Vh;
    }

    public Surface getSerface() {
        return this.mSurface;
    }

    public int getW() {
        return this.Vw;
    }

    public synchronized void onFrameDecod(byte[] bArr, int i7, int i8, long j7, int i9) {
        int i10;
        try {
            Log.w(TAG, "onFrameDecod: " + bArr.length + " w:" + i7 + " h:" + i8 + " h265:" + i9);
            this.H265 = i9;
            if (bArr.length <= 5) {
                return;
            }
            if (this.Vw != i7 || this.Vh != i8) {
                if (!VPrepare(bArr, i7, i8)) {
                    return;
                }
                this.Vw = i7;
                this.Vh = i8;
                this.H265 = i9;
            }
            if (this.mDecoder == null) {
                Log.w(TAG, "onFrameDecod: ");
                return;
            }
            int iMin = Math.min(bArr.length - 5, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
            int i11 = 0;
            int i12 = 0;
            while (i12 < iMin) {
                if (bArr[i12] == 0 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 0 && bArr[i12 + 3] == 1) {
                    int i13 = i12 + 4;
                    int i14 = i9 == 1 ? (bArr[i13] & 126) >> 1 : bArr[i13] & 31;
                    Log.w(TAG, "onFrameDecod:  NalH: " + i14);
                    if (i14 == 1 || i14 == 5 || i14 == 0 || i14 == 19) {
                        i10 = i12;
                        break;
                    }
                }
                i12++;
            }
            i10 = 0;
            if (i12 == iMin) {
                i10 = 0;
            }
            int iDequeueInputBuffer = this.mDecoder.dequeueInputBuffer(System.currentTimeMillis());
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.mDecoder.getInputBuffer(iDequeueInputBuffer);
                if (inputBuffer == null) {
                    return;
                }
                inputBuffer.clear();
                Log.d(TAG, String.format(Locale.ENGLISH, "onFrameDecod: %02x %02x %02x %02x %02x", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]), Byte.valueOf(bArr[5])));
                inputBuffer.put(bArr, i10, bArr.length - i10);
                this.mDecoder.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length - i10, j7, 0);
            }
            int iDequeueOutputBuffer = this.mDecoder.dequeueOutputBuffer(this.BufInfo, 5000L);
            while (iDequeueOutputBuffer >= 0) {
                this.mDecoder.releaseOutputBuffer(iDequeueOutputBuffer, true);
                Log.i(TAG, "onFrameDecod: kkk:" + i11);
                iDequeueOutputBuffer = this.mDecoder.dequeueOutputBuffer(this.BufInfo, 5000L);
                i11++;
            }
            lgHwDecoderInterface lghwdecoderinterface = this.Interface;
            if (lghwdecoderinterface != null) {
                lghwdecoderinterface.lgHwDecoderOutput();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void release() {
        try {
            MediaCodec mediaCodec = this.mDecoder;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.mDecoder.release();
            }
            this.mSurface = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
