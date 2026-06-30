package com.lgProLib;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public class lgAVPlayer {
    private static final String TAG = "lgAVPlayer";
    private long mlgpl;
    public AVPlayerInterface Interface = null;
    public byte Volume = 100;
    private final MyHandler mHandler = new MyHandler();
    private int mFcount = 0;

    public interface AVPlayerInterface {
        void lgAVPlayerSateCallback(lgAVPlayer lgavplayer, Ste ste);

        void lgAVPlayerStreamCallback(lgAVPlayer lgavplayer, long j7, byte[] bArr, int i7, int i8, int i9);
    }

    private static class MyHandler extends Handler {
        public static final int eAVPlayerSate = 3;
        public static final int eAVPlayerStreamJpeg = 1;
        public static final int eAVPlayerStreamYuv = 2;
        private static final String elxBufKey = "elxBufKey";
        private static final String elxLongKey = "elxLongKey";
        private WeakReference<lgAVPlayer> PlayObj;
        private int mfc;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AVPlayerInterface aVPlayerInterface;
            super.handleMessage(message);
            lgAVPlayer lgavplayer = this.PlayObj.get();
            if (lgavplayer == null || message == null) {
                return;
            }
            Bundle data = message.getData();
            long j7 = data != null ? data.getLong(lgAVPlayer.TAG) : 0L;
            int i7 = data != null ? data.getInt("lgPlayerInt") : 0;
            if (data != null) {
                data.getByteArray(elxBufKey);
            }
            int i8 = message.what;
            if (1 == i8 || i8 == 2) {
                if (this.mfc == i7) {
                    Log.e(lgAVPlayer.TAG, "handleMessage: " + i7);
                    return;
                }
                this.mfc = i7;
            }
            if (i8 == 1) {
                AVPlayerInterface aVPlayerInterface2 = lgavplayer.Interface;
                if (aVPlayerInterface2 != null) {
                    aVPlayerInterface2.lgAVPlayerStreamCallback(lgavplayer, j7, (byte[]) message.obj, 0, message.arg1, message.arg2);
                    return;
                }
                return;
            }
            if (i8 != 2) {
                if (i8 == 3 && (aVPlayerInterface = lgavplayer.Interface) != null) {
                    aVPlayerInterface.lgAVPlayerSateCallback(lgavplayer, lgAVPlayer.getSte(message.arg1));
                    return;
                }
                return;
            }
            AVPlayerInterface aVPlayerInterface3 = lgavplayer.Interface;
            if (aVPlayerInterface3 != null) {
                aVPlayerInterface3.lgAVPlayerStreamCallback(lgavplayer, j7, (byte[]) message.obj, 1, message.arg1, message.arg2);
            }
        }

        public void lxSendMessage(int i7, int i8, int i9, Object obj, byte[] bArr) {
            Message message = new Message();
            message.what = i7;
            message.arg1 = i8;
            message.arg2 = i9;
            message.obj = obj;
            Bundle bundle = new Bundle();
            if (bArr != null && bArr.length > 0) {
                bundle.putByteArray(elxBufKey, bArr);
            }
            message.setData(bundle);
            sendMessage(message);
        }

        private MyHandler(lgAVPlayer lgavplayer) {
            this.PlayObj = null;
            this.mfc = -1;
            this.PlayObj = new WeakReference<>(lgavplayer);
        }
    }

    public enum Ste {
        Nil,
        Error,
        Open,
        Start,
        Pause,
        Stop
    }

    static {
        try {
            System.loadLibrary("lxffmpeg");
            System.loadLibrary(TAG);
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public lgAVPlayer(Context context) {
        this.mlgpl = 0L;
        this.mlgpl = ntvPlayInit(getInfo(context, "LXLIB_SIGKEY"));
    }

    public static void SaveBitmap(Bitmap bitmap, String str) {
        if (bitmap == null || str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public static String getInfo(Context context, String str) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString(str);
        } catch (PackageManager.NameNotFoundException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Ste getSte(int i7) {
        Ste[] steArr = {Ste.Nil, Ste.Error, Ste.Open, Ste.Start, Ste.Pause, Ste.Stop};
        if (i7 < 0) {
            i7 = 0;
        } else if (i7 >= 6) {
            i7 = 5;
        }
        return steArr[i7];
    }

    private void lgAVplayerHandlerSendMessage(int i7, int i8, int i9, long j7, Object obj, byte[] bArr, int i10) {
        Message message = new Message();
        message.what = i7;
        message.arg1 = i8;
        message.arg2 = i9;
        message.obj = obj;
        if (bArr != null && bArr.length > 0) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("byte[]", bArr);
            message.setData(bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(TAG, j7);
        bundle2.putInt("lgPlayerInt", i10);
        message.setData(bundle2);
        this.mHandler.sendMessage(message);
    }

    private void lgCallbacAVPlayerSate(long j7, int i7) {
        lgAVplayerHandlerSendMessage(3, i7, 0, j7, null, null, 0);
    }

    private void lgCallbacAVPlayerStream(long j7, byte[] bArr, int i7, int i8, int i9) {
        if (bArr == null) {
            return;
        }
        int i10 = this.mFcount + 1;
        this.mFcount = i10;
        if (i7 != 0) {
            lgAVplayerHandlerSendMessage(2, i8, i9, j7, bArr, null, i10);
        } else {
            this.mHandler.removeMessages(1);
            lgAVplayerHandlerSendMessage(1, i8, i9, j7, bArr, null, this.mFcount);
        }
    }

    private native void ntvContinuePlay(long j7);

    private native long ntvGetCurTimeMs(long j7);

    private native long ntvGetDurTimeMs(long j7);

    private native int ntvGetHeight(long j7);

    private native int ntvGetWidth(long j7);

    private native void ntvPausePlay(long j7);

    private native long ntvPlayInit(String str);

    private native void ntvPlayRelease(long j7);

    private native int ntvPlayState(long j7);

    private native void ntvSeekTimeMs(long j7, double d8);

    private native int ntvStartPlay(long j7, int i7, String str);

    private native void ntvStopPlay(long j7);

    public void ContinuePlay() {
        ntvContinuePlay(this.mlgpl);
    }

    public void CreateThumBitmap(byte[] bArr, int i7, int i8, String str) {
        if (bArr == null || i7 < 1 || i8 < 1) {
            return;
        }
        int[] iArrNtvYuv420ToArbg32 = ntvYuv420ToArbg32(bArr, i7, i8);
        if (iArrNtvYuv420ToArbg32 == null) {
            Log.e(TAG, "CreateThumBitmap: 生成设备图像失败");
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(IntBuffer.wrap(iArrNtvYuv420ToArbg32));
        int iMax = Math.max(bitmapCreateBitmap.getHeight() / 480, 1);
        SaveBitmap(Bitmap.createScaledBitmap(bitmapCreateBitmap, bitmapCreateBitmap.getWidth() / iMax, bitmapCreateBitmap.getHeight() / iMax, true), str);
    }

    public long GetCurTimeMs() {
        return ntvGetCurTimeMs(this.mlgpl);
    }

    public long GetDurTimeMs() {
        return ntvGetDurTimeMs(this.mlgpl);
    }

    public int GetHeight() {
        return ntvGetHeight(this.mlgpl);
    }

    public int GetWidth() {
        return ntvGetWidth(this.mlgpl);
    }

    public void PausePlay() {
        ntvPausePlay(this.mlgpl);
    }

    public Ste PlayState() {
        return getSte(ntvPlayState(this.mlgpl));
    }

    public void SeekTimeMs(double d8) {
        ntvSeekTimeMs(this.mlgpl, d8);
    }

    public int StartPlay(int i7, String str) {
        return ntvStartPlay(this.mlgpl, i7, str);
    }

    public void StopPlay() {
        ntvStopPlay(this.mlgpl);
    }

    public long getLgPl() {
        return this.mlgpl;
    }

    public void lgAvRelease() {
        this.Interface = null;
        ntvPlayRelease(this.mlgpl);
        this.mlgpl = 0L;
    }

    public native int[] ntvYuv420ToArbg32(byte[] bArr, int i7, int i8);
}
