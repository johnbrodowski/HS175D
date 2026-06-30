package org.libsdl.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import com.hy.syma.activity.BaseActivity;
import j4.c;
import j4.d;
import j4.e;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Arrays;
import y3.b;

/* JADX INFO: loaded from: classes.dex */
public class SDLActivity extends BaseActivity {
    static final int COMMAND_CHANGE_TITLE = 1;
    static final int COMMAND_SET_KEEP_SCREEN_ON = 5;
    static final int COMMAND_TEXTEDIT_HIDE = 3;
    static final int COMMAND_UNUSED = 2;
    protected static final int COMMAND_USER = 32768;
    private static final String TAG = "SDLActivity";
    private static boolean debug = false;
    private static c fromJNIInterface;
    private static d liveListener;
    protected static AudioRecord mAudioRecord;
    protected static AudioTrack mAudioTrack;
    public static boolean mBrokenLibraries;
    public static boolean mExitCalledFromJava;
    public static boolean mHasFocus;
    public static boolean mIsPaused;
    public static boolean mIsSurfaceReady;
    protected static SDLJoystickHandler mJoystickHandler;
    protected static Thread mSDLThread;
    public static boolean mSeparateMouseAndTouch;
    protected static SDLActivity mSingleton;
    protected static SDLSurface mSurface;
    protected static View mTextEdit;
    private static e mgaResultInterface;
    private static b recordInterface;
    private Object expansionFile;
    private Method expansionFileMethod;
    protected final int[] messageboxSelection = new int[1];
    protected int dialogs = 0;
    Handler commandHandler = new SDLCommandHandler();

    protected static class SDLCommandHandler extends Handler {
        protected SDLCommandHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Context context = SDLActivity.getContext();
            if (SDLActivity.debug) {
                Log.e(SDLActivity.TAG, "SDLCommandHandler:" + message.toString());
            }
            if (context == null) {
                if (SDLActivity.debug) {
                    Log.e(SDLActivity.TAG, "error handling message, getContext() returned null:" + message.toString());
                    return;
                }
                return;
            }
            int i7 = message.arg1;
            if (i7 == 1) {
                if (context instanceof Activity) {
                    ((Activity) context).setTitle((String) message.obj);
                    return;
                } else {
                    if (SDLActivity.debug) {
                        Log.e(SDLActivity.TAG, "error handling message, getContext() returned no Activity");
                        return;
                    }
                    return;
                }
            }
            if (i7 == 3) {
                View view = SDLActivity.mTextEdit;
                if (view != null) {
                    view.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
                    ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(SDLActivity.mTextEdit.getWindowToken(), 0);
                    return;
                }
                return;
            }
            if (i7 != 5) {
                if ((context instanceof SDLActivity) && !((SDLActivity) context).onUnhandledMessage(i7, message.obj) && SDLActivity.debug) {
                    Log.e(SDLActivity.TAG, "error handling message, command is " + message.arg1);
                    return;
                }
                return;
            }
            Window window = ((Activity) context).getWindow();
            if (window != null) {
                Object obj = message.obj;
                if (!(obj instanceof Integer) || ((Integer) obj).intValue() == 0) {
                    window.clearFlags(128);
                } else {
                    window.addFlags(128);
                }
            }
        }
    }

    static class ShowTextInputTask implements Runnable {
        static final int HEIGHT_PADDING = 15;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f9970h;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f9971w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f9972x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f9973y;

        public ShowTextInputTask(int i7, int i8, int i9, int i10) {
            this.f9972x = i7;
            this.f9973y = i8;
            this.f9971w = i9;
            this.f9970h = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f9971w, this.f9970h + 15);
            layoutParams.leftMargin = this.f9972x;
            layoutParams.topMargin = this.f9973y;
            View view = SDLActivity.mTextEdit;
            if (view == null) {
                SDLActivity.mTextEdit = new DummyEdit(SDLActivity.getContext());
            } else {
                view.setLayoutParams(layoutParams);
            }
            SDLActivity.mTextEdit.setVisibility(0);
            SDLActivity.mTextEdit.requestFocus();
            ((InputMethodManager) SDLActivity.getContext().getSystemService("input_method")).showSoftInput(SDLActivity.mTextEdit, 0);
        }
    }

    public static void audioClose() {
        AudioTrack audioTrack = mAudioTrack;
        if (audioTrack != null) {
            audioTrack.stop();
            mAudioTrack.release();
            mAudioTrack = null;
        }
    }

    public static int audioOpen(int i7, boolean z7, boolean z8, int i8) {
        String str;
        int i9 = z8 ? 3 : 2;
        int i10 = z7 ? 2 : 3;
        int i11 = (z8 ? 2 : 1) * (z7 ? 2 : 1);
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("SDL audio: wanted ");
            sb.append(z8 ? "stereo" : "mono");
            sb.append(" ");
            sb.append(z7 ? "16-bit" : "8-bit");
            sb.append(" ");
            sb.append(i7 / 1000.0f);
            sb.append("kHz, ");
            sb.append(i8);
            sb.append(" frames buffer");
            Log.v(TAG, sb.toString());
        }
        int iMax = Math.max(i8, ((AudioTrack.getMinBufferSize(i7, i9, i10) + i11) - 1) / i11);
        if (mAudioTrack == null) {
            str = TAG;
            AudioTrack audioTrack = new AudioTrack(3, i7, i9, i10, iMax * i11, 1);
            mAudioTrack = audioTrack;
            if (audioTrack.getState() != 1) {
                if (debug) {
                    Log.e(str, "Failed during initialization of Audio Track");
                }
                mAudioTrack = null;
                return -1;
            }
            mAudioTrack.play();
        } else {
            str = TAG;
        }
        if (!debug) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SDL audio: got ");
        sb2.append(mAudioTrack.getChannelCount() >= 2 ? "stereo" : "mono");
        sb2.append(" ");
        sb2.append(mAudioTrack.getAudioFormat() == 2 ? "16-bit" : "8-bit");
        sb2.append(" ");
        sb2.append(mAudioTrack.getSampleRate() / 1000.0f);
        sb2.append("kHz, ");
        sb2.append(iMax);
        sb2.append(" frames buffer");
        Log.v(str, sb2.toString());
        return 0;
    }

    public static void audioWriteByteBuffer(byte[] bArr) {
        int i7 = 0;
        while (i7 < bArr.length) {
            int iWrite = mAudioTrack.write(bArr, i7, bArr.length - i7);
            if (iWrite > 0) {
                i7 += iWrite;
            } else {
                if (iWrite != 0) {
                    if (debug) {
                        Log.w(TAG, "SDL audio: error return from write(byte)");
                        return;
                    }
                    return;
                }
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static void audioWriteShortBuffer(short[] sArr) {
        int i7 = 0;
        while (i7 < sArr.length) {
            int iWrite = mAudioTrack.write(sArr, i7, sArr.length - i7);
            if (iWrite > 0) {
                i7 += iWrite;
            } else {
                if (iWrite != 0) {
                    if (debug) {
                        Log.w(TAG, "SDL audio: error return from write(short)");
                        return;
                    }
                    return;
                }
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static void captureClose() {
        AudioRecord audioRecord = mAudioRecord;
        if (audioRecord != null) {
            audioRecord.stop();
            mAudioRecord.release();
            mAudioRecord = null;
        }
    }

    public static int captureOpen(int i7, boolean z7, boolean z8, int i8) {
        int i9 = z8 ? 3 : 2;
        int i10 = z7 ? 2 : 3;
        int i11 = (z8 ? 2 : 1) * (z7 ? 2 : 1);
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("SDL capture: wanted ");
            sb.append(z8 ? "stereo" : "mono");
            sb.append(" ");
            sb.append(z7 ? "16-bit" : "8-bit");
            sb.append(" ");
            sb.append(i7 / 1000.0f);
            sb.append("kHz, ");
            sb.append(i8);
            sb.append(" frames buffer");
            Log.v(TAG, sb.toString());
        }
        int iMax = Math.max(i8, ((AudioRecord.getMinBufferSize(i7, i9, i10) + i11) - 1) / i11);
        if (mAudioRecord == null) {
            AudioRecord audioRecord = new AudioRecord(0, i7, i9, i10, iMax * i11);
            mAudioRecord = audioRecord;
            if (audioRecord.getState() != 1) {
                if (debug) {
                    Log.e(TAG, "Failed during initialization of AudioRecord");
                }
                mAudioRecord.release();
                mAudioRecord = null;
                return -1;
            }
            mAudioRecord.startRecording();
        }
        if (!debug) {
            return 0;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SDL capture: got ");
        sb2.append(mAudioRecord.getChannelCount() >= 2 ? "stereo" : "mono");
        sb2.append(" ");
        sb2.append(mAudioRecord.getAudioFormat() == 2 ? "16-bit" : "8-bit");
        sb2.append(" ");
        sb2.append(mAudioRecord.getSampleRate() / 1000.0f);
        sb2.append("kHz, ");
        sb2.append(iMax);
        sb2.append(" frames buffer");
        Log.v(TAG, sb2.toString());
        return 0;
    }

    public static int captureReadByteBuffer(byte[] bArr, boolean z7) {
        return mAudioRecord.read(bArr, 0, bArr.length);
    }

    public static int captureReadShortBuffer(short[] sArr, boolean z7) {
        return mAudioRecord.read(sArr, 0, sArr.length);
    }

    public static int checkEncData(byte[] bArr, int i7) {
        return nativeCheckEncData(bArr, i7);
    }

    public static Context getContext() {
        return mSingleton;
    }

    public static void getDetectSquareFromJNI(boolean z7, boolean z8, int[] iArr) {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("getPlayResultFromJNI:");
            sb.append(liveListener == null);
            Log.v(TAG, sb.toString());
        }
        d dVar = liveListener;
        if (dVar != null) {
            dVar.u(z7, z8, iArr);
        }
    }

    public static byte[] getEncData(byte[] bArr, int i7) {
        if (nativeGetEncData(bArr, i7) == -1) {
            return null;
        }
        return bArr;
    }

    public static void getFlyHYReceiveData(FlyHYReceiveInfo flyHYReceiveInfo, byte[] bArr, int i7) {
        nativeGetFlyHYReceiveData(flyHYReceiveInfo, bArr, i7);
    }

    public static void getFlyReceiveBaseData(FlyReceiveBaseInfo flyReceiveBaseInfo, byte[] bArr, int i7) {
        nativeGetFlyReceiveBaseData(flyReceiveBaseInfo, bArr, i7);
    }

    public static void getFlyReceiveData(FlyReceiveInfo flyReceiveInfo, byte[] bArr, int i7) {
        nativeGetFlyReceiveData(flyReceiveInfo, bArr, i7);
    }

    public static void getFlyReceiveData3C(FlyReceiveInfo2 flyReceiveInfo2, byte[] bArr, int i7) {
        nativeGetFlyReceiveData3C(flyReceiveInfo2, bArr, i7);
    }

    public static void getFlyReceiveDataHY(FlyReceiveHYInfo flyReceiveHYInfo, byte[] bArr, int i7) {
        nativeGetFlyReceiveDataHY(flyReceiveHYInfo, bArr, i7);
    }

    public static void getFlyReceiveGPSData(FlyReceiveGPSInfo flyReceiveGPSInfo, byte[] bArr, int i7) {
        nativeGetFlyReceiveGPSData(flyReceiveGPSInfo, bArr, i7);
    }

    public static void getFlyReceivePackedData(FlyReceiveInfo flyReceiveInfo, byte[] bArr, int i7) {
        nativeGetFlyReceivePackedData(flyReceiveInfo, bArr, i7);
    }

    public static void getFlyReceiveXLBaseData(FlyReceiveBaseInfo flyReceiveBaseInfo, byte[] bArr, int i7) {
        nativeGetFlyReceiveXLBaseData(flyReceiveBaseInfo, bArr, i7);
    }

    public static void getFlySendBaseData(FlySendBaseInfo flySendBaseInfo) {
        nativeGetFlySendBaseData(flySendBaseInfo, 12);
    }

    public static void getFlySendBaseData2(FlySendBaseInfo flySendBaseInfo) {
        nativeGetFlySendBaseData2(flySendBaseInfo, 14);
    }

    public static void getFlySendBaseData3(FlySendBaseInfo flySendBaseInfo) {
        nativeGetFlySendBaseData3(flySendBaseInfo, 15);
    }

    public static void getFlySendCircleData(FlySendCircleInfo flySendCircleInfo) {
        nativeGetFlySendCircleData(flySendCircleInfo, 12);
    }

    public static void getFlySendData(FlySendInfo flySendInfo) {
        nativeGetFlySendData(flySendInfo, flySendInfo.getLength());
    }

    public static void getFlySendData2(FlySendInfo flySendInfo) {
        nativeGetFlySendData2(flySendInfo, flySendInfo.getLength());
    }

    public static void getFlySendDataA9(FlySendInfo flySendInfo) {
        nativeGetFlySendDataA9(flySendInfo, flySendInfo.getLength());
    }

    public static void getFlySendDataA9HY(FlySendInfo flySendInfo, boolean z7) {
        nativeGetFlySendDataA9HY(flySendInfo, flySendInfo.getLength(), z7);
    }

    public static void getFlySendGPSData(FlySendGPSInfo flySendGPSInfo) {
        nativeGetFlySendGPSData(flySendGPSInfo, 8);
    }

    public static void getFlySendWayPointData(FlySendWayPointInfo flySendWayPointInfo) {
        nativeGetFlySendWayPointData(flySendWayPointInfo, 12);
    }

    public static void getFlySendXLBaseData(FlySendBaseInfo flySendBaseInfo) {
        nativeGetFlySendXLBaseData(flySendBaseInfo, 12);
    }

    public static int getFrameCount() {
        return nativeGetFrameCount();
    }

    public static void getFrameFromJNI(byte[] bArr) {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("getFrameFromJNI:");
            sb.append(bArr.length);
            sb.append(" ");
            sb.append(liveListener == null);
            Log.d(TAG, sb.toString());
        }
        d dVar = liveListener;
        if (dVar != null) {
            dVar.j(bArr);
        }
    }

    public static void getFrameSetNetType(int i7) {
        d dVar = liveListener;
        if (dVar != null) {
            dVar.K(i7);
        }
    }

    public static void getMgaResult(byte[] bArr) {
        e eVar = mgaResultInterface;
        if (eVar != null) {
            eVar.s(bArr);
        }
        if (debug) {
            Log.d(TAG, "getMgaResult :" + bArr.length);
        }
    }

    public static Surface getNativeSurface() {
        if (debug) {
            Log.i(TAG, "getNativeSurface");
        }
        return mSurface.getNativeSurface();
    }

    public static void getPlayResultFromJNI(int i7) {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("getPlayResultFromJNI:");
            sb.append(liveListener == null);
            Log.v(TAG, sb.toString());
        }
        d dVar = liveListener;
        if (dVar != null) {
            dVar.N(i7);
        }
    }

    public static void getRemoteIdAppSystemData(RemoteIdAppSystemInfo remoteIdAppSystemInfo) {
        nativeRemoteIdAppSystemData(remoteIdAppSystemInfo, 20);
    }

    public static int getTrackFPS() {
        return nativeGetTrackFPS();
    }

    public static SDLSurface getmSurface() {
        return mSurface;
    }

    public static boolean handleJoystickMotionEvent(MotionEvent motionEvent) {
        return mJoystickHandler.handleMotionEvent(motionEvent);
    }

    public static void handleNativeExit() {
        mSDLThread = null;
        mSingleton.finish();
    }

    public static void handlePause() {
        if (mIsPaused || !mIsSurfaceReady) {
            return;
        }
        mIsPaused = true;
        nativePause();
        SDLSurface sDLSurface = mSurface;
        if (sDLSurface != null) {
            sDLSurface.handlePause();
        }
    }

    public static void handleResume() {
        if (mIsPaused && mIsSurfaceReady && mHasFocus) {
            mIsPaused = false;
            nativeResume();
            SDLSurface sDLSurface = mSurface;
            if (sDLSurface != null) {
                sDLSurface.handleResume();
            }
        }
    }

    public static void initialize() {
        mSingleton = null;
        mSurface = null;
        mTextEdit = null;
        mJoystickHandler = null;
        mSDLThread = null;
        mAudioTrack = null;
        mAudioRecord = null;
        mExitCalledFromJava = false;
        mBrokenLibraries = false;
        mIsPaused = false;
        mIsSurfaceReady = false;
        mHasFocus = true;
        if (debug) {
            Log.w(TAG, "initialize():SDLSurface_xx  " + mSingleton);
        }
    }

    public static int[] inputGetInputDeviceIds(int i7) {
        int[] deviceIds = InputDevice.getDeviceIds();
        int[] iArr = new int[deviceIds.length];
        int i8 = 0;
        for (int i9 : deviceIds) {
            InputDevice device = InputDevice.getDevice(i9);
            if (device != null && (device.getSources() & i7) != 0) {
                iArr[i8] = device.getId();
                i8++;
            }
        }
        return Arrays.copyOf(iArr, i8);
    }

    public static boolean isDeviceSDLJoystick(int i7) {
        InputDevice device = InputDevice.getDevice(i7);
        if (device == null || i7 < 0) {
            return false;
        }
        int sources = device.getSources();
        return (sources & 16) == 16 || (sources & InputDeviceCompat.SOURCE_DPAD) == 513 || (sources & InputDeviceCompat.SOURCE_GAMEPAD) == 1025;
    }

    public static boolean isPassEnc() {
        return nativeIsPassEnc();
    }

    public static int liveInit(int i7, boolean z7) {
        return nativeLiveInit(i7, z7);
    }

    public static void liveShutDown() {
        nativeLiveShutDown();
    }

    public static native int nativeAddJoystick(int i7, String str, int i8, int i9, int i10, int i11, int i12);

    public static native int nativeCheckEncData(byte[] bArr, int i7);

    public static native void nativeFileScale(String str, int i7, int i8, int i9, int i10);

    public static native int nativeGetEncData(byte[] bArr, int i7);

    public static native void nativeGetFlyHYReceiveData(FlyHYReceiveInfo flyHYReceiveInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveABBaseData(FlyReceiveBaseInfo flyReceiveBaseInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveBaseData(FlyReceiveBaseInfo flyReceiveBaseInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveData(FlyReceiveInfo flyReceiveInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveData3C(FlyReceiveInfo2 flyReceiveInfo2, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveDataHY(FlyReceiveHYInfo flyReceiveHYInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveGPSData(FlyReceiveGPSInfo flyReceiveGPSInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveGPSLuoGData(FlyReceiveGPSInfo flyReceiveGPSInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceivePackedData(FlyReceiveInfo flyReceiveInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyReceiveXLBaseData(FlyReceiveBaseInfo flyReceiveBaseInfo, byte[] bArr, int i7);

    public static native void nativeGetFlyRemoteIdInfo(FlyRemoteIdInfo flyRemoteIdInfo, byte[] bArr, int i7);

    public static native void nativeGetFlySendBaseData(FlySendBaseInfo flySendBaseInfo, int i7);

    public static native void nativeGetFlySendBaseData2(FlySendBaseInfo flySendBaseInfo, int i7);

    public static native void nativeGetFlySendBaseData3(FlySendBaseInfo flySendBaseInfo, int i7);

    public static native void nativeGetFlySendCircleData(FlySendCircleInfo flySendCircleInfo, int i7);

    public static native void nativeGetFlySendControlExpand(FlySendControl flySendControl, int i7);

    public static native void nativeGetFlySendData(FlySendInfo flySendInfo, int i7);

    public static native void nativeGetFlySendData2(FlySendInfo flySendInfo, int i7);

    public static native void nativeGetFlySendDataA9(FlySendInfo flySendInfo, int i7);

    public static native void nativeGetFlySendDataA9HY(FlySendInfo flySendInfo, int i7, boolean z7);

    public static native void nativeGetFlySendGPSData(FlySendGPSInfo flySendGPSInfo, int i7);

    public static native void nativeGetFlySendWayPointData(FlySendWayPointInfo flySendWayPointInfo, int i7);

    public static native void nativeGetFlySendXLBaseData(FlySendBaseInfo flySendBaseInfo, int i7);

    public static native int nativeGetFrameCount();

    public static native String nativeGetHint(String str);

    public static native String nativeGetJavaAESKey(String str);

    public static native String nativeGetJavaInitVector(String str);

    public static native byte[] nativeGetMgaOnline(double d8, double d9, double d10);

    public static native int nativeGetTrackFPS();

    public static native int nativeInit(Object obj);

    public static native boolean nativeIsPassEnc();

    public static native int nativeLiveInit(int i7, boolean z7);

    public static native void nativeLiveShutDown();

    public static native void nativeLowMemory();

    public static native void nativeOnTouchEvent(int i7, int i8, int i9);

    public static native void nativeOpencvKcf(int i7, int i8, int i9, int i10, int i11);

    public static native void nativePause();

    public static native void nativeQuit();

    public static native int nativeRecordMp4Close();

    public static native int nativeRecordMp4Init(String str, int i7, int i8, int i9);

    public static native int nativeRecordMp4WriteAac(String str, int i7, int i8, int i9);

    public static native int nativeRecordMp4WriteAudio(byte[] bArr, int i7);

    public static native int nativeRecordMp4WriteVideo(byte[] bArr, int i7, int i8);

    public static native void nativeRecordSetSPSPPS(byte[] bArr, int i7, byte[] bArr2, int i8);

    public static native int nativeRecordStart();

    public static native void nativeRecordStop();

    public static native void nativeRelease();

    public static native void nativeReleaseFlyReceiveData();

    public static native void nativeReleaseFlySendData();

    public static native void nativeRemoteIdAppSystemData(RemoteIdAppSystemInfo remoteIdAppSystemInfo, int i7);

    public static native int nativeRemoveJoystick(int i7);

    public static native void nativeResume();

    public static native void nativeSetFaceDetectPath(String str);

    public static native void nativeSetFlipImage();

    public static native void nativeSetGLbindPixelBuffer(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15);

    public static native void nativeSetGestureXmlPath(String str, String str2, String str3);

    public static native int nativeSetH264AACToMp4(String[] strArr, String str, String str2, int i7, int i8, int i9);

    public static native void nativeSetKcfClick(int i7, int i8);

    public static native void nativeSetNetType(boolean z7, int i7);

    public static native void nativeSetOpencvXmlPath(String str);

    public static native void nativeSetPersonDetectPath(String[] strArr, String[] strArr2);

    public static native int nativeSetPlatform(int i7, int i8, int i9);

    public static native void nativeSetRect(int i7, int i8, int i9, int i10);

    public static native void nativeSetRotate(boolean z7);

    public static native void nativeSetStabilitation(int i7);

    public static native void nativeSetTranslation(int i7, int i8);

    public static native boolean nativeSetVidProcess(int i7, int i8, byte[] bArr, int i9, int i10, byte[] bArr2, int i11, int i12, int i13);

    public static native void nativeSetYUVPlane(int i7, int i8, int i9);

    public static native void nativeSplitScreen(boolean z7);

    public static native int nativeTakePicture(String str);

    public static native void nativeUdpData(byte[] bArr, int i7);

    public static native void nativeUpdateDecodeYUV(Object obj, int i7, byte[] bArr, int i8);

    public static native void nativeVidProcessParamReset();

    public static void ncnnDetectTimeFromJNI(int i7) {
        d dVar = liveListener;
        if (dVar != null) {
            dVar.D(i7);
        }
        if (debug) {
            Log.d(TAG, "ncnnDetectTimeFromJNI " + i7);
        }
    }

    public static native void onNativeAccel(float f7, float f8, float f9);

    public static native void onNativeDropFile(String str);

    public static native void onNativeHat(int i7, int i8, int i9, int i10);

    public static native void onNativeJoy(int i7, int i8, float f7);

    public static native void onNativeKeyDown(int i7);

    public static native void onNativeKeyUp(int i7);

    public static native void onNativeKeyboardFocusLost();

    public static native void onNativeMouse(int i7, int i8, float f7, float f8);

    public static native int onNativePadDown(int i7, int i8);

    public static native int onNativePadUp(int i7, int i8);

    public static native void onNativeResize(int i7, int i8, int i9, float f7);

    public static native void onNativeSurfaceChanged();

    public static native void onNativeSurfaceDestroyed();

    public static native void onNativeTouch(int i7, int i8, int i9, float f7, float f8, float f9);

    public static int onRecordMp4Close() {
        return nativeRecordMp4Close();
    }

    public static int onRecordMp4Init(String str, int i7, int i8, int i9) {
        return nativeRecordMp4Init(str, i7, i8, i9);
    }

    public static int onRecordMp4WriteAac(String str, int i7, int i8, int i9) {
        return nativeRecordMp4WriteAac(str, i7, i8, i9);
    }

    public static int onRecordMp4WriteAudio(byte[] bArr, int i7) {
        return nativeRecordMp4WriteAudio(bArr, i7);
    }

    public static int onRecordMp4WriteVideo(byte[] bArr, int i7, int i8) {
        return nativeRecordMp4WriteVideo(bArr, i7, i8);
    }

    public static void onRecordSetSPSPPS(byte[] bArr, int i7, byte[] bArr2, int i8) {
        nativeRecordSetSPSPPS(bArr, i7, bArr2, i8);
    }

    public static int onRecordStart() {
        return nativeRecordStart();
    }

    public static void onRecordStop() {
        nativeRecordStop();
    }

    public static void onStartFollowFromJNI() {
        d dVar = liveListener;
        if (dVar != null) {
            dVar.I();
        }
        if (debug) {
            Log.d(TAG, "onStartFollow ");
        }
    }

    public static void palmResultFromJNI(int i7, int i8) {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("palmResultFromJNI ");
            sb.append(i7);
            sb.append(" ");
            sb.append(i8);
            sb.append(" ");
            sb.append(fromJNIInterface == null);
            Log.d(TAG, sb.toString());
        }
        c cVar = fromJNIInterface;
        if (cVar != null) {
            cVar.B(i7, i8);
        }
    }

    public static void pollInputDevices() {
        if (mSDLThread != null) {
            mJoystickHandler.pollInputDevices();
        }
    }

    public static void quitMasterFromJNI() {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("Android_JNI_quitMaster quitMaster");
            sb.append(fromJNIInterface == null);
            Log.e(TAG, sb.toString());
        }
        c cVar = fromJNIInterface;
        if (cVar != null) {
            cVar.x();
        }
    }

    public static void quitSDL() {
        Log.w(TAG, "SDL_WaitEvent quitSDL ");
        nativeQuit();
        nativeRelease();
    }

    public static void recordFrameFromJNI(int i7, int i8, byte[] bArr) {
        if (debug) {
            Log.d(TAG, "onRecordFrame " + bArr.length);
        }
    }

    public static void recordFromJNI(int i7) {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("Android_JNI_OnRecord recordSAE");
            sb.append(fromJNIInterface == null);
            Log.e(TAG, sb.toString());
        }
        c cVar = fromJNIInterface;
        if (cVar != null) {
            cVar.t(i7);
        }
    }

    public static void releaseFlyReceiveData() {
        nativeReleaseFlyReceiveData();
    }

    public static void releaseFlySendData() {
        nativeReleaseFlySendData();
    }

    public static boolean sendMessage(int i7, int i8) {
        SDLActivity sDLActivity = mSingleton;
        if (sDLActivity == null) {
            return false;
        }
        return sDLActivity.sendCommand(i7, Integer.valueOf(i8));
    }

    public static boolean setActivityTitle(String str) {
        return mSingleton.sendCommand(1, str);
    }

    public static void setFlipImage() {
        nativeSetFlipImage();
    }

    public static void setFromJNIInterface(c cVar) {
        fromJNIInterface = cVar;
    }

    public static void setGestureXmlPath(String str, String str2, String str3) {
        nativeSetGestureXmlPath(str, str2, str3);
    }

    public static boolean setH264AACToMp4(String[] strArr, String str, String str2, int i7, int i8, int i9) {
        return nativeSetH264AACToMp4(strArr, str, str2, i7, i8, i9) == 1;
    }

    public static void setLiveListener(d dVar) {
        liveListener = dVar;
    }

    public static void setMgaResultInterface(e eVar) {
        mgaResultInterface = eVar;
    }

    public static void setNetType(boolean z7, int i7) {
        nativeSetNetType(z7, i7);
    }

    public static void setOpencvXmlPath(String str) {
        nativeSetOpencvXmlPath(str);
    }

    public static void setPersonDetectPath(String[] strArr, String[] strArr2) {
        nativeSetPersonDetectPath(strArr, strArr2);
    }

    public static void setPlatform(int i7, int i8, int i9) {
        nativeSetPlatform(i7, i8, i9);
    }

    public static void setRect(int i7, int i8, int i9, int i10) {
        nativeSetRect(i7, i8, i9, i10);
    }

    public static void setRotate(boolean z7) {
        nativeSetRotate(z7);
    }

    public static void setSetFaceDetectPath(String str) {
        nativeSetFaceDetectPath(str);
    }

    public static void setSplitScreen(boolean z7) {
        nativeSplitScreen(z7);
    }

    public static void setTranslation(int i7, int i8) {
        nativeSetTranslation(i7, i8);
    }

    public static void setYUVPlane(int i7, int i8, int i9) {
        nativeSetYUVPlane(i7, i8, i9);
    }

    public static void setmSurface(SDLSurface sDLSurface) {
        mSurface = sDLSurface;
    }

    public static boolean showTextInput(int i7, int i8, int i9, int i10) {
        return mSingleton.commandHandler.post(new ShowTextInputTask(i7, i8, i9, i10));
    }

    public static void takeOffFromJNI() {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("Android_JNI_OnTakeOff takeOffFrom");
            sb.append(fromJNIInterface == null);
            Log.e(TAG, sb.toString());
        }
        c cVar = fromJNIInterface;
        if (cVar != null) {
            cVar.h();
        }
    }

    public static void takePhotoFromJNI() {
        if (debug) {
            StringBuilder sb = new StringBuilder();
            sb.append("Android_JNI_OnTakePhoto onTakePhoto");
            sb.append(fromJNIInterface == null);
            Log.e(TAG, sb.toString());
        }
        c cVar = fromJNIInterface;
        if (cVar != null) {
            cVar.G();
        }
    }

    public static int takePicture(String str) {
        return nativeTakePicture(str);
    }

    public static void yuvBufferFrameFromJNI(int i7, int i8, byte[] bArr) {
        d dVar = liveListener;
        if (dVar != null) {
            dVar.L(i7, i8, bArr);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode;
        if (mBrokenLibraries || (keyCode = keyEvent.getKeyCode()) == 25 || keyCode == 24 || keyCode == 27 || keyCode == 168 || keyCode == 169) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    protected String[] getArguments(int i7) {
        return new String[]{"" + i7};
    }

    protected String[] getLibraries() {
        return new String[]{"gnustl_shared", "SDL2", "opencv_java3", "live555", "main"};
    }

    public Object getSystemServiceFromUiThread(final String str) {
        final Object obj = new Object();
        final Object[] objArr = new Object[2];
        synchronized (obj) {
            runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (obj) {
                        objArr[0] = SDLActivity.this.getSystemService(str);
                        objArr[1] = Boolean.TRUE;
                        obj.notify();
                    }
                }
            });
            if (objArr[1] == null) {
                try {
                    obj.wait();
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
        return objArr[0];
    }

    public boolean isLandscape() {
        return getResources().getConfiguration().orientation == 2;
    }

    public void loadLibraries() {
        for (String str : getLibraries()) {
            System.loadLibrary(str);
        }
    }

    public int messageboxShowMessageBox(int i7, String str, String str2, int[] iArr, int[] iArr2, String[] strArr, int[] iArr3) {
        this.messageboxSelection[0] = -1;
        if (iArr.length != iArr2.length && iArr2.length != strArr.length) {
            return -1;
        }
        final Bundle bundle = new Bundle();
        bundle.putInt("flags", i7);
        bundle.putString("title", str);
        bundle.putString("message", str2);
        bundle.putIntArray("buttonFlags", iArr);
        bundle.putIntArray("buttonIds", iArr2);
        bundle.putStringArray("buttonTexts", strArr);
        bundle.putIntArray("colors", iArr3);
        runOnUiThread(new Runnable() { // from class: org.libsdl.app.SDLActivity.2
            @Override // java.lang.Runnable
            public void run() {
                SDLActivity sDLActivity = SDLActivity.this;
                int i8 = sDLActivity.dialogs;
                sDLActivity.dialogs = i8 + 1;
                sDLActivity.showDialog(i8, bundle);
            }
        });
        synchronized (this.messageboxSelection) {
            try {
                this.messageboxSelection.wait();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
                return -1;
            }
        }
        return this.messageboxSelection[0];
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (debug) {
            Log.v(TAG, "onConfigurationChanged(): " + isLandscape());
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        String path;
        if (debug) {
            Log.v(TAG, "Device: " + Build.DEVICE);
        }
        if (debug) {
            Log.v(TAG, "Model: " + Build.MODEL);
        }
        if (debug) {
            Log.v(TAG, "onCreate(): " + mSingleton);
        }
        super.onCreate(bundle);
        if (debug) {
            Log.w(TAG, "onCreate:SDLSurface_xx  " + mSingleton);
        }
        initialize();
        mSingleton = this;
        mSurface = new SDLSurface(getApplication());
        mJoystickHandler = new SDLJoystickHandler_API12();
        Intent intent = getIntent();
        if (intent != null && intent.getData() != null && (path = intent.getData().getPath()) != null) {
            if (debug) {
                Log.v(TAG, "Got filename: " + path);
            }
            onNativeDropFile(path);
        }
        if (debug) {
            Log.w(TAG, "SDLSurface_xx(): " + mSingleton);
        }
    }

    @Override // android.app.Activity
    protected Dialog onCreateDialog(int i7, Bundle bundle) {
        int i8;
        int i9;
        int i10;
        int[] intArray = bundle.getIntArray("colors");
        if (intArray != null) {
            i8 = intArray[0];
            i9 = intArray[1];
            int i11 = intArray[2];
            i10 = intArray[3];
            int i12 = intArray[4];
        } else {
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        final Dialog dialog = new Dialog(this);
        dialog.setTitle(bundle.getString("title"));
        dialog.setCancelable(false);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: org.libsdl.app.SDLActivity.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                synchronized (SDLActivity.this.messageboxSelection) {
                    SDLActivity.this.messageboxSelection.notify();
                }
            }
        });
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setText(bundle.getString("message"));
        if (i9 != 0) {
            textView.setTextColor(i9);
        }
        int[] intArray2 = bundle.getIntArray("buttonFlags");
        int[] intArray3 = bundle.getIntArray("buttonIds");
        String[] stringArray = bundle.getStringArray("buttonTexts");
        final SparseArray sparseArray = new SparseArray();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        for (int i13 = 0; i13 < stringArray.length; i13++) {
            Button button = new Button(this);
            final int i14 = intArray3[i13];
            button.setOnClickListener(new View.OnClickListener() { // from class: org.libsdl.app.SDLActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    SDLActivity.this.messageboxSelection[0] = i14;
                    dialog.dismiss();
                }
            });
            int i15 = intArray2[i13];
            if (i15 != 0) {
                if ((i15 & 1) != 0) {
                    sparseArray.put(66, button);
                }
                if ((intArray2[i13] & 2) != 0) {
                    sparseArray.put(111, button);
                }
            }
            button.setText(stringArray[i13]);
            if (i9 != 0) {
                button.setTextColor(i9);
            }
            if (i10 != 0) {
                Drawable background = button.getBackground();
                if (background == null) {
                    button.setBackgroundColor(i10);
                } else {
                    background.setColorFilter(i10, PorterDuff.Mode.MULTIPLY);
                }
            }
            linearLayout.addView(button);
        }
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(textView);
        linearLayout2.addView(linearLayout);
        if (i8 != 0) {
            linearLayout2.setBackgroundColor(i8);
        }
        dialog.setContentView(linearLayout2);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: org.libsdl.app.SDLActivity.5
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
                Button button2 = (Button) sparseArray.get(i16);
                if (button2 == null) {
                    return false;
                }
                if (keyEvent.getAction() == 1) {
                    button2.performClick();
                }
                return true;
            }
        });
        return dialog;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (debug) {
            Log.v(TAG, "onDestroy()");
        }
        if (mBrokenLibraries) {
            Log.w(TAG, "Reset everything in case the user re opens the app: " + mBrokenLibraries);
            super.onDestroy();
            return;
        }
        mExitCalledFromJava = true;
        Log.w(TAG, "SDL_WaitEvent Reset everything in case the user re opens the app ");
        Thread thread = mSDLThread;
        if (thread != null) {
            try {
                thread.join();
            } catch (Exception e8) {
                if (debug) {
                    Log.v(TAG, "Problem stopping thread: " + e8);
                }
            }
            mSDLThread = null;
        }
        Log.w(TAG, "Reset everything in case the user re opens the app ");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        if (debug) {
            Log.v(TAG, "onLowMemory()");
        }
        super.onLowMemory();
        if (mBrokenLibraries) {
            return;
        }
        nativeLowMemory();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        if (debug) {
            Log.v(TAG, "onPause()");
        }
        super.onPause();
        if (mBrokenLibraries) {
            return;
        }
        handlePause();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        if (debug) {
            Log.v(TAG, "onResume()");
        }
        super.onResume();
        if (mBrokenLibraries) {
            return;
        }
        handleResume();
    }

    protected boolean onUnhandledMessage(int i7, Object obj) {
        return false;
    }

    @Override // com.hy.syma.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
        if (debug) {
            Log.v(TAG, "onWindowFocusChanged(): " + z7 + " " + isLandscape());
        }
        if (mBrokenLibraries) {
            return;
        }
        mHasFocus = z7;
        if (z7) {
            handleResume();
        }
    }

    public InputStream openAPKExpansionInputStream(String str) throws IOException {
        String strNativeGetHint;
        if (this.expansionFile == null) {
            String strNativeGetHint2 = nativeGetHint("SDL_ANDROID_APK_EXPANSION_MAIN_FILE_VERSION");
            if (strNativeGetHint2 == null || (strNativeGetHint = nativeGetHint("SDL_ANDROID_APK_EXPANSION_PATCH_FILE_VERSION")) == null) {
                return null;
            }
            try {
                Integer numValueOf = Integer.valueOf(strNativeGetHint2);
                Integer numValueOf2 = Integer.valueOf(strNativeGetHint);
                try {
                    Class<?> cls = Class.forName("com.android.vending.expansion.zipfile.APKExpansionSupport");
                    Class cls2 = Integer.TYPE;
                    Object objInvoke = cls.getMethod("getAPKExpansionZipFile", Context.class, cls2, cls2).invoke(null, this, numValueOf, numValueOf2);
                    this.expansionFile = objInvoke;
                    this.expansionFileMethod = objInvoke.getClass().getMethod("getInputStream", String.class);
                } catch (Exception e8) {
                    e8.printStackTrace();
                    this.expansionFile = null;
                    this.expansionFileMethod = null;
                    throw new IOException("Could not access APK expansion support library", e8);
                }
            } catch (NumberFormatException e9) {
                e9.printStackTrace();
                throw new IOException("No valid file versions set for APK expansion files", e9);
            }
        }
        try {
            InputStream inputStream = (InputStream) this.expansionFileMethod.invoke(this.expansionFile, str);
            if (inputStream != null) {
                return inputStream;
            }
            throw new IOException("Could not find path in APK expansion file");
        } catch (Exception e10) {
            e10.printStackTrace();
            throw new IOException("Could not open stream from APK expansion file", e10);
        }
    }

    boolean sendCommand(int i7, Object obj) {
        Message messageObtainMessage = this.commandHandler.obtainMessage();
        messageObtainMessage.arg1 = i7;
        messageObtainMessage.obj = obj;
        return this.commandHandler.sendMessage(messageObtainMessage);
    }

    public static void setRecordInterface(b bVar) {
    }
}
