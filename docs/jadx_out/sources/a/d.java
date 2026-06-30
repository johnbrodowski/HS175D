package a;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Surface f8a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaCodec f9b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediaCodec.BufferInfo f10c = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13f = -1;

    public d(Surface surface) {
        this.f8a = surface;
    }

    private void c() {
        while (true) {
            try {
                int iDequeueOutputBuffer = this.f9b.dequeueOutputBuffer(this.f10c, 0L);
                if (iDequeueOutputBuffer < 0) {
                    return;
                } else {
                    this.f9b.releaseOutputBuffer(iDequeueOutputBuffer, true);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    private ByteBuffer[] d(byte[] bArr) {
        ByteBuffer byteBufferF = null;
        ByteBuffer byteBufferF2 = null;
        for (int i7 = 0; i7 < bArr.length - 5; i7++) {
            byte b8 = bArr[i7];
            if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 0 && bArr[i7 + 3] == 1) {
                int i8 = bArr[i7 + 4] & 31;
                if (i8 == 7 && byteBufferF == null) {
                    byteBufferF = f(bArr, i7);
                } else if (i8 == 8 && byteBufferF2 == null) {
                    byteBufferF2 = f(bArr, i7);
                }
                if (byteBufferF != null && byteBufferF2 != null) {
                    break;
                }
            } else {
                if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 1) {
                    int i9 = bArr[i7 + 3] & 31;
                    if (i9 == 7 && byteBufferF == null) {
                        byteBufferF = f(bArr, i7);
                    } else if (i9 == 8 && byteBufferF2 == null) {
                        byteBufferF2 = f(bArr, i7);
                    }
                    if (byteBufferF != null && byteBufferF2 != null) {
                        break;
                    }
                }
            }
        }
        if (byteBufferF == null || byteBufferF2 == null) {
            return null;
        }
        return new ByteBuffer[]{byteBufferF, byteBufferF2};
    }

    private ByteBuffer[] e(byte[] bArr) {
        ByteBuffer byteBufferF = null;
        ByteBuffer byteBufferF2 = null;
        ByteBuffer byteBufferF3 = null;
        for (int i7 = 0; i7 < bArr.length - 5; i7++) {
            byte b8 = bArr[i7];
            if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 0 && bArr[i7 + 3] == 1) {
                int i8 = (bArr[i7 + 4] & 126) >> 1;
                if (i8 == 32 && byteBufferF == null) {
                    byteBufferF = f(bArr, i7);
                } else if (i8 == 33 && byteBufferF2 == null) {
                    byteBufferF2 = f(bArr, i7);
                } else if (i8 == 34 && byteBufferF3 == null) {
                    byteBufferF3 = f(bArr, i7);
                }
                if (byteBufferF != null && byteBufferF2 != null && byteBufferF3 != null) {
                    break;
                }
            } else {
                if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 1) {
                    int i9 = (bArr[i7 + 3] & 126) >> 1;
                    if (i9 == 32 && byteBufferF == null) {
                        byteBufferF = f(bArr, i7);
                    } else if (i9 == 33 && byteBufferF2 == null) {
                        byteBufferF2 = f(bArr, i7);
                    } else if (i9 == 34 && byteBufferF3 == null) {
                        byteBufferF3 = f(bArr, i7);
                    }
                    if (byteBufferF != null && byteBufferF2 != null && byteBufferF3 != null) {
                        break;
                    }
                }
            }
        }
        if (byteBufferF == null || byteBufferF2 == null || byteBufferF3 == null) {
            return null;
        }
        return new ByteBuffer[]{byteBufferF, byteBufferF2, byteBufferF3};
    }

    private ByteBuffer f(byte[] bArr, int i7) {
        int length = bArr.length;
        for (int i8 = i7 + 4; i8 < bArr.length - 4; i8++) {
            byte b8 = bArr[i8];
            if ((b8 == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 0 && bArr[i8 + 3] == 1) || (b8 == 0 && bArr[i8 + 1] == 0 && bArr[i8 + 2] == 1)) {
                length = i8;
                break;
            }
        }
        int i9 = length - i7;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i9);
        byteBufferAllocate.put(bArr, i7, i9);
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }

    private int g(byte[] bArr, boolean z7) {
        for (int i7 = 0; i7 < bArr.length - 5; i7++) {
            byte b8 = bArr[i7];
            if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 0 && bArr[i7 + 3] == 1) {
                int i8 = i7 + 4;
                int i9 = z7 ? (bArr[i8] & 126) >> 1 : bArr[i8] & 31;
                if (i9 == 1 || i9 == 5 || i9 == 19 || i9 == 0) {
                    return i7;
                }
            }
            if (b8 == 0 && bArr[i7 + 1] == 0 && bArr[i7 + 2] == 1) {
                int i10 = i7 + 3;
                int i11 = z7 ? (bArr[i10] & 126) >> 1 : bArr[i10] & 31;
                if (i11 == 1 || i11 == 5 || i11 == 19 || i11 == 0) {
                    return i7;
                }
            }
        }
        return 0;
    }

    private boolean h(byte[] bArr, int i7, int i8, boolean z7) {
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        MediaCodec mediaCodec = this.f9b;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f9b.release();
            this.f9b = null;
        }
        if (z7) {
            ByteBuffer[] byteBufferArrE = e(bArr);
            if (byteBufferArrE == null) {
                return false;
            }
            byteBuffer = byteBufferArrE[0];
            byteBuffer2 = byteBufferArrE[1];
            byteBuffer3 = byteBufferArrE[2];
        } else {
            ByteBuffer[] byteBufferArrD = d(bArr);
            if (byteBufferArrD == null) {
                return false;
            }
            byteBuffer = byteBufferArrD[0];
            byteBuffer2 = byteBufferArrD[1];
            byteBuffer3 = null;
        }
        try {
            this.f9b = MediaCodec.createDecoderByType(z7 ? "video/hevc" : "video/avc");
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(z7 ? "video/hevc" : "video/avc", i7, i8);
            mediaFormatCreateVideoFormat.setInteger("max-input-size", i7 * i8);
            mediaFormatCreateVideoFormat.setByteBuffer("csd-0", byteBuffer);
            mediaFormatCreateVideoFormat.setByteBuffer("csd-1", byteBuffer2);
            if (z7) {
                mediaFormatCreateVideoFormat.setByteBuffer("csd-2", byteBuffer3);
            }
            this.f9b.configure(mediaFormatCreateVideoFormat, this.f8a, (MediaCrypto) null, 0);
            this.f9b.start();
            return true;
        } catch (IOException e8) {
            Log.e("LgHwDecoder2", "initDecoder error", e8);
            return false;
        }
    }

    public final synchronized void a() {
        MediaCodec mediaCodec = this.f9b;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f9b.release();
            this.f9b = null;
        }
    }

    public final synchronized void b(byte[] bArr, int i7, int i8, long j7, boolean z7) {
        ByteBuffer inputBuffer;
        if (bArr != null) {
            try {
                if (bArr.length >= 5) {
                    if (this.f11d != i7 || this.f12e != i8 || this.f13f != z7) {
                        if (!h(bArr, i7, i8, z7)) {
                            return;
                        }
                        this.f11d = i7;
                        this.f12e = i8;
                        this.f13f = z7 ? 1 : 0;
                    }
                    if (this.f9b == null) {
                        return;
                    }
                    int iG = g(bArr, z7);
                    try {
                        int iDequeueInputBuffer = this.f9b.dequeueInputBuffer(20000L);
                        if (iDequeueInputBuffer >= 0 && (inputBuffer = this.f9b.getInputBuffer(iDequeueInputBuffer)) != null) {
                            inputBuffer.clear();
                            inputBuffer.put(bArr, iG, bArr.length - iG);
                            this.f9b.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length - iG, j7, 0);
                        }
                    } catch (Exception e8) {
                        Log.e("LgHwDecoder2", "feedFrame error: " + e8.getMessage());
                    }
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
