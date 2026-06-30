package org.libsdl.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClickableViewAccessibility"})
public class SDLSurface extends SurfaceView implements SurfaceHolder.Callback, View.OnKeyListener, View.OnTouchListener, SensorEventListener {
    private static final int MIX_DISTANCE = 10;
    private static final int NONE = 0;
    private static final int ZOOM = 1;
    private static final boolean debug = true;
    protected static Display mDisplay;
    protected static float mHeight;
    protected static SensorManager mSensorManager;
    protected static float mWidth;
    private int detectionMode;
    private PointF endPoint;
    private boolean isFlip;
    private int mode;
    private int requestedOrientation;
    private SDLMain sdlThread;
    private int selectLeft;
    private int selectRight;
    private PointF startPoint;
    private TouchUPListener touchUPListener;

    public interface TouchUPListener {
        void onTouchUP();
    }

    @SuppressLint({"NewApi"})
    public SDLSurface(Context context) {
        super(context);
        this.detectionMode = 0;
        this.isFlip = false;
        this.requestedOrientation = 0;
        this.sdlThread = null;
        this.startPoint = new PointF();
        this.endPoint = new PointF();
        this.mode = 0;
        getHolder().addCallback(this);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        setOnKeyListener(this);
        setOnTouchListener(this);
        mDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        mSensorManager = (SensorManager) context.getSystemService("sensor");
        setOnGenericMotionListener(new SDLGenericMotionListener_API12());
        mWidth = 1.0f;
        mHeight = 1.0f;
    }

    private boolean minDistance(float f7, float f8) {
        return Math.abs(f7 - f8) >= 10.0f;
    }

    public void enableSensor(int i7, boolean z7) {
        if (z7) {
            SensorManager sensorManager = mSensorManager;
            sensorManager.registerListener(this, sensorManager.getDefaultSensor(i7), 1, (Handler) null);
        } else {
            SensorManager sensorManager2 = mSensorManager;
            sensorManager2.unregisterListener(this, sensorManager2.getDefaultSensor(i7));
        }
    }

    public void enterDetectionFollowState(int i7) {
        Log.d("opencv_kcf", "opencv_kcf  enterFollowState");
        SDLActivity.nativeOpencvKcf(i7, 0, 0, 0, 0);
    }

    public void enterMasterChooseFollowState(int i7, int i8, int i9) {
        Log.d("opencv_kcf", "opencv_kcf  enterFollowState");
        SDLActivity.nativeOpencvKcf(i7, -1, -1, i8, i9);
    }

    public Surface getNativeSurface() {
        return getHolder().getSurface();
    }

    public TouchUPListener getTouchUPListener() {
        return this.touchUPListener;
    }

    public void handlePause() {
        enableSensor(1, false);
    }

    public void handleResume() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        setOnKeyListener(this);
        setOnTouchListener(this);
        enableSensor(1, true);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i7) {
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i7, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        float f7;
        float f8;
        float f9;
        float f10;
        if (sensorEvent.sensor.getType() == 1) {
            int rotation = mDisplay.getRotation();
            if (rotation != 1) {
                if (rotation == 2) {
                    float[] fArr = sensorEvent.values;
                    f7 = -fArr[1];
                    f10 = fArr[0];
                } else {
                    if (rotation != 3) {
                        float[] fArr2 = sensorEvent.values;
                        f9 = fArr2[0];
                        f8 = fArr2[1];
                        SDLActivity.onNativeAccel((-f9) / 9.80665f, f8 / 9.80665f, sensorEvent.values[2] / 9.80665f);
                    }
                    float[] fArr3 = sensorEvent.values;
                    f7 = fArr3[1];
                    f10 = fArr3[0];
                }
                f8 = -f10;
            } else {
                float[] fArr4 = sensorEvent.values;
                f7 = -fArr4[1];
                f8 = fArr4[0];
            }
            f9 = f7;
            SDLActivity.onNativeAccel((-f9) / 9.80665f, f8 / 9.80665f, sensorEvent.values[2] / 9.80665f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ea  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libsdl.app.SDLSurface.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void release() {
        if (this.sdlThread != null) {
            try {
                SDLActivity.quitSDL();
                this.sdlThread.join();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            this.sdlThread = null;
        }
    }

    public void setDetectionMode(int i7) {
        this.detectionMode = i7;
    }

    public void setFlip(boolean z7) {
        this.isFlip = z7;
    }

    public void setRequestedOrientation(int i7) {
        this.requestedOrientation = i7;
    }

    public void setTouchUPListener(TouchUPListener touchUPListener) {
        this.touchUPListener = touchUPListener;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        Log.i("SDLSurface_xx", "surfaceChanged()");
        int i10 = 353701890;
        switch (i7) {
            case 1:
                Log.i("SDLSurface_xx", "pixel format RGBA_8888");
                i10 = 373694468;
                break;
            case 2:
                Log.i("SDLSurface_xx", "pixel format RGBX_8888");
                i10 = 371595268;
                break;
            case 3:
                Log.i("SDLSurface_xx", "pixel format RGB_888");
                i10 = 370546692;
                break;
            case 4:
                Log.i("SDLSurface_xx", "pixel format RGB_565");
                break;
            case 5:
            default:
                Log.i("SDLSurface_xx", "pixel format unknown " + i7);
                break;
            case 6:
                Log.i("SDLSurface_xx", "pixel format RGBA_5551");
                i10 = 356782082;
                break;
            case 7:
                Log.i("SDLSurface_xx", "pixel format RGBA_4444");
                i10 = 356651010;
                break;
            case 8:
                Log.i("SDLSurface_xx", "pixel format A_8");
                break;
            case 9:
                Log.i("SDLSurface_xx", "pixel format L_8");
                break;
            case 10:
                Log.i("SDLSurface_xx", "pixel format LA_88");
                break;
            case 11:
                Log.i("SDLSurface_xx", "pixel format RGB_332");
                i10 = 336660481;
                break;
        }
        mWidth = i8;
        mHeight = i9;
        this.selectLeft = i8 / 4;
        this.selectRight = (i8 * 3) / 4;
        SDLActivity.onNativeResize(i8, i9, i10, mDisplay.getRefreshRate());
        StringBuilder sb = new StringBuilder();
        sb.append("Window size: ");
        sb.append(i8);
        sb.append("-");
        sb.append(i9);
        sb.append(" detectionMode:");
        sb.append(this.detectionMode);
        sb.append(" ");
        sb.append(SDLActivity.mSingleton == null);
        Log.i("SDLSurface_xx", sb.toString());
        int i11 = this.requestedOrientation;
        boolean z7 = i11 != -1 && (i11 != 1 ? !(i11 != 0 || mWidth >= mHeight) : mWidth > mHeight);
        if (z7) {
            if (((double) Math.max(mWidth, mHeight)) / ((double) Math.min(mWidth, mHeight)) < 1.2d) {
                Log.i("SDLSurface_xx", "Don't skip on such aspect-ratio. Could be a square resolution.");
                z7 = false;
            }
        }
        if (z7) {
            Log.i("SDLSurface_xx", "Skip .. Surface is not ready.");
            return;
        }
        SDLActivity.mIsSurfaceReady = true;
        SDLActivity.onNativeSurfaceChanged();
        SDLActivity.setRect(0, 0, i8, i9);
        enableSensor(1, true);
        Log.w("SDLSurface_xx", "   sdlThread.start()");
        if (SDLActivity.mHasFocus) {
            SDLActivity.handleResume();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        StringBuilder sb = new StringBuilder();
        sb.append("surfaceCreated() ");
        sb.append(SDLActivity.mSingleton == null);
        Log.i("SDLSurface_xx", sb.toString());
        surfaceHolder.setType(2);
        SDLMain sDLMain = new SDLMain(this.detectionMode);
        this.sdlThread = sDLMain;
        sDLMain.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        StringBuilder sb = new StringBuilder();
        sb.append("surfaceDestroyed() ");
        sb.append(SDLActivity.mSingleton == null);
        Log.i("SDLSurface_xx", sb.toString());
        SDLActivity.handlePause();
        SDLActivity.mIsSurfaceReady = false;
        SDLActivity.onNativeSurfaceDestroyed();
        Log.w("SDLSurface_xx", "surfaceDestroyed() end");
    }
}
