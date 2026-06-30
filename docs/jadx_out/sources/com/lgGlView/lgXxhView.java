package com.lgGlView;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.VelocityTracker;
import com.lgGlView.lgHwDecoder;
import com.lgGlView.lgHwEncoder;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Locale;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
public class lgXxhView extends SurfaceView implements lgHwDecoder.lgHwDecoderInterface, SurfaceHolder.Callback, SurfaceTexture.OnFrameAvailableListener {
    public static final int LGEYE_ENGESTURE_All = 7;
    public static final int LGEYE_ENGESTURE_H = 1;
    public static final int LGEYE_ENGESTURE_NULL = 0;
    public static final int LGEYE_ENGESTURE_V = 2;
    public static final int LGEYE_ENGESTURE_Z = 4;
    private static final int MSG_SingleClick = 21845;
    private static final int MSG_UpdataDraw = 21846;
    private static final String TAG = "lgXxhView";
    private int BgColor;
    private long ClickOldTime;
    private long DurRecTimeNs;
    private lgEglEnv EglEnv;
    public int EnableGesture;
    public boolean EnableTouches;
    public boolean EnableVR;
    lgSize ICpt;
    public lgXxhViewInterface Interface;
    private boolean IsReady;
    public int Mirror;
    public float MoveActX;
    public float MoveActY;
    private lgPoint MovePt;
    private lgPoint MoveVtPt;
    private int OldpointerCount;
    private int RecHeight;
    private int RecWidth;
    public int ScaleFit;
    lgSize SclCpt;
    lgSize Slpt;
    private Bitmap StartImg;
    private long StartRecTimeNs;
    private lgSize WinSize;
    private boolean bEnlarge;
    private lgPoint dPoint;
    private ByteBuffer glUBuffer;
    private ByteBuffer glVBuffer;
    private ByteBuffer glYBuffer;
    private lgSize glYUVSize;
    private int isPointer;
    private boolean isScaleChange;
    private boolean isScaleUp;
    private Bitmap mBitmap;
    private int mClickCount;
    private Context mContext;
    private SurfaceTexture mDecoderSft;
    private int mDepthBuffer;
    private int mFramebuffer;
    private Handler mHandler;
    private lgHwDecoder mHwDecoder;
    private lgHwEncoder mHwEncoder;
    private EGLSurface mHwEncoderSerface;
    private int mMoveCount;
    private lgOesProgram mOesProgram;
    private int mOffscreenTid;
    private lgRectangle mRectPrgm;
    private VelocityTracker mTracker;
    private Decelerate mTthread;
    private EGLSurface mWindowSurface;
    private byte[] mYUVBuf;
    private lgPoint newPoint;
    private lgPoint oldPoint;
    private ScaleGestureDetector scaleGestureDetector;

    public class Decelerate extends Thread {
        private static final int LGEYE_GESTURE_ENLARGE = 4;
        private static final int LGEYE_GESTURE_NARROW = 5;
        private static final int LGEYE_GESTURE_NULL = 0;
        private static final int LGEYE_GESTURE_SCLICK = 3;
        private static final int LGEYE_GESTURE_SLIDE = 1;
        private static final int LGEYE_GESTURE_ZOOM = 2;
        private static final int lgEyeAcceleration = 1500;
        private static final float lgEyeDsSclec = 0.05f;
        public int lgEyeGesture = 0;
        public boolean flag = true;
        private long dOldTimeMs = 0;
        private long MoveTimeMs = 0;

        public Decelerate() {
        }

        private float GetDisplacement(int i7, float f7) {
            float f8;
            double dPow;
            double dPow2;
            if (i7 == 0) {
                f8 = ((double) lgXxhView.this.MovePt.f6748x) > 0.0d ? (float) (((double) 1500.0f) * (-1.0d)) : 1500.0f;
                lgXxhView.this.MoveVtPt.f6748x = lgXxhView.this.MovePt.f6748x + (f7 * f8);
                dPow = Math.pow(lgXxhView.this.MoveVtPt.f6748x, 2.0d);
                dPow2 = Math.pow(lgXxhView.this.MovePt.f6748x, 2.0d);
            } else {
                f8 = ((double) lgXxhView.this.MovePt.f6749y) > 0.0d ? (float) (((double) 1500.0f) * (-1.0d)) : 1500.0f;
                lgXxhView.this.MoveVtPt.f6749y = lgXxhView.this.MovePt.f6749y + (f7 * f8);
                dPow = Math.pow(lgXxhView.this.MoveVtPt.f6749y, 2.0d);
                dPow2 = Math.pow(lgXxhView.this.MovePt.f6749y, 2.0d);
            }
            return (float) ((dPow - dPow2) / ((double) (f8 * 2.0f)));
        }

        private boolean IsSameSign(float f7, float f8) {
            return (f7 > 0.0f && f8 > 0.0f) || (f7 < 0.0f && f8 < 0.0f) || (f7 == 0.0f && f8 == 0.0f);
        }

        private boolean isDecelerationing(int i7, float f7) {
            if (i7 == 0) {
                boolean zIsSameSign = IsSameSign(lgXxhView.this.MoveVtPt.f6748x, lgXxhView.this.MovePt.f6748x);
                if (!zIsSameSign) {
                    return zIsSameSign;
                }
                lgXxhView.this.MovePt.f6748x = lgXxhView.this.MoveVtPt.f6748x;
                return lgXxhView.this.setMoveAxexOfs((GetDisplacement(i7, f7) * lgEyeDsSclec) / 200.0f, 0.0f);
            }
            boolean zIsSameSign2 = IsSameSign(lgXxhView.this.MoveVtPt.f6749y, lgXxhView.this.MovePt.f6749y);
            if (!zIsSameSign2) {
                return zIsSameSign2;
            }
            lgXxhView.this.MovePt.f6749y = lgXxhView.this.MoveVtPt.f6749y;
            return lgXxhView.this.setMoveAxexOfs(0.0f, (GetDisplacement(i7, f7) * lgEyeDsSclec) / 200.0f);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.flag) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                lgXxhView lgxxhview = lgXxhView.this;
                float f7 = lgxxhview.MoveActX;
                if ((f7 != 0.0f || lgxxhview.MoveActY != 0.0f) && jCurrentTimeMillis - this.MoveTimeMs >= 20) {
                    this.MoveTimeMs = jCurrentTimeMillis;
                    if (lgxxhview.setMoveAxexOfs(f7, lgxxhview.MoveActY)) {
                        lgXxhView.this.lgRequestRander();
                    } else {
                        lgXxhView lgxxhview2 = lgXxhView.this;
                        lgxxhview2.MoveActX = 0.0f;
                        lgxxhview2.MoveActY = 0.0f;
                    }
                }
                if (this.dOldTimeMs == 0) {
                    this.dOldTimeMs = jCurrentTimeMillis - 1;
                }
                float f8 = 1.0f / (jCurrentTimeMillis - this.dOldTimeMs);
                this.dOldTimeMs = jCurrentTimeMillis;
                if (this.lgEyeGesture != 1) {
                    this.lgEyeGesture = 0;
                } else {
                    boolean zIsDecelerationing = (lgXxhView.this.EnableGesture & 1) == 1 ? isDecelerationing(0, f8) : false;
                    boolean zIsDecelerationing2 = (lgXxhView.this.EnableGesture & 2) == 2 ? isDecelerationing(1, f8) : false;
                    if (!zIsDecelerationing && !zIsDecelerationing2) {
                        this.lgEyeGesture = 0;
                    }
                }
                if (this.lgEyeGesture != 0) {
                    lgXxhView.this.lgRequestRander();
                }
                try {
                    Thread.sleep(20L);
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    private class MyScaleGestureDetector implements ScaleGestureDetector.OnScaleGestureListener {
        float OldDp;
        lgSize mVSlpt;

        private MyScaleGestureDetector() {
            this.OldDp = 0.0f;
            this.mVSlpt = new lgSize();
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float currentSpan = scaleGestureDetector.getCurrentSpan();
            lgXxhView.this.lgSetScale((currentSpan - this.OldDp) / 300.0f, this.mVSlpt);
            Log.d(lgXxhView.TAG, "onScale: " + ((currentSpan - this.OldDp) / 300.0f));
            this.OldDp = currentSpan;
            lgXxhView.this.lgRequestRander();
            return false;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            Log.d(lgXxhView.TAG, "onScale1111111111111: ");
            lgXxhView.this.resetActMove();
            this.OldDp = scaleGestureDetector.getCurrentSpan();
            lgSize center = lgXxhView.this.WinSize.getCenter();
            this.mVSlpt.set(scaleGestureDetector.getFocusX() - center.f6751w, center.f6750h - scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    public class lgPoint {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f6748x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f6749y;

        public lgPoint() {
            this.f6748x = 0.0f;
            this.f6749y = 0.0f;
        }

        public void set(float f7, float f8) {
            this.f6748x = f7;
            this.f6749y = f8;
        }

        public lgPoint(float f7, float f8) {
            this.f6748x = f7;
            this.f6749y = f8;
        }
    }

    public static class lgSize {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float f6750h;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        float f6751w;

        public lgSize() {
            this.f6751w = 0.0f;
            this.f6750h = 0.0f;
        }

        public lgSize getCenter() {
            return new lgSize(this.f6751w / 2.0f, this.f6750h / 2.0f);
        }

        public void set(float f7, float f8) {
            this.f6751w = f7;
            this.f6750h = f8;
        }

        public void set(lgSize lgsize) {
            this.f6751w = lgsize.f6751w;
            this.f6750h = lgsize.f6750h;
        }

        public lgSize(float f7, float f8) {
            this.f6751w = f7;
            this.f6750h = f8;
        }
    }

    public interface lgXxhViewInterface {
        void lgXxhViewCallbackScaleChange(lgXxhView lgxxhview);

        void lgXxhViewCallbackTouchEven(lgXxhView lgxxhview, int i7);
    }

    public lgXxhView(Context context) {
        super(context);
        this.EnableVR = false;
        this.Mirror = 0;
        this.ScaleFit = 2;
        this.IsReady = false;
        this.mContext = null;
        this.StartImg = null;
        this.BgColor = 0;
        this.isScaleChange = true;
        this.Interface = null;
        this.EglEnv = new lgEglEnv();
        this.mWindowSurface = null;
        this.WinSize = new lgSize();
        this.mOffscreenTid = -1;
        this.mFramebuffer = -1;
        this.mDepthBuffer = -1;
        this.mRectPrgm = null;
        this.mYUVBuf = null;
        this.mBitmap = null;
        this.glYUVSize = new lgSize();
        this.glYBuffer = ByteBuffer.allocateDirect(16000000);
        this.glUBuffer = ByteBuffer.allocateDirect(4000000);
        this.glVBuffer = ByteBuffer.allocateDirect(4000000);
        this.mHwEncoder = null;
        this.mHwEncoderSerface = null;
        this.RecWidth = 0;
        this.RecHeight = 0;
        this.mHwDecoder = null;
        this.mDecoderSft = null;
        this.mOesProgram = null;
        this.EnableTouches = true;
        this.EnableGesture = 4;
        this.MoveVtPt = new lgPoint();
        this.MovePt = new lgPoint();
        this.mTracker = VelocityTracker.obtain();
        this.ClickOldTime = 0L;
        this.isPointer = 0;
        this.OldpointerCount = 0;
        this.mMoveCount = 0;
        this.mClickCount = 0;
        this.isScaleUp = false;
        this.oldPoint = new lgPoint();
        this.newPoint = new lgPoint();
        this.dPoint = new lgPoint();
        this.Slpt = new lgSize();
        this.ICpt = new lgSize();
        this.SclCpt = new lgSize();
        this.bEnlarge = true;
        this.mHandler = new Handler() { // from class: com.lgGlView.lgXxhView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i7 = message.what;
                if (i7 != lgXxhView.MSG_SingleClick) {
                    if (i7 == lgXxhView.MSG_UpdataDraw && lgXxhView.this.mRectPrgm != null) {
                        lgXxhView.this.refresh();
                        return;
                    }
                    return;
                }
                lgXxhView.this.mHandler.removeMessages(lgXxhView.MSG_SingleClick);
                Log.d(lgXxhView.TAG, "handleMessage: 单击");
                lgXxhView lgxxhview = lgXxhView.this;
                lgXxhViewInterface lgxxhviewinterface = lgxxhview.Interface;
                if (lgxxhviewinterface != null) {
                    lgxxhviewinterface.lgXxhViewCallbackTouchEven(lgxxhview, 1);
                }
            }
        };
        this.MoveActX = 0.0f;
        this.MoveActY = 0.0f;
        this.mTthread = null;
        init(context);
    }

    private float B() {
        return (this.BgColor & 255) / 255.0f;
    }

    private void FreeYUVBuffer() {
        ByteBuffer byteBuffer = this.glYBuffer;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.glYBuffer = null;
        }
        ByteBuffer byteBuffer2 = this.glUBuffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
            this.glUBuffer = null;
        }
        ByteBuffer byteBuffer3 = this.glVBuffer;
        if (byteBuffer3 != null) {
            byteBuffer3.clear();
            this.glVBuffer = null;
        }
    }

    private float G() {
        return ((this.BgColor >> 8) & 255) / 255.0f;
    }

    private void InitYUVBuffer() {
        this.glYBuffer.order(ByteOrder.nativeOrder());
        this.glUBuffer.order(ByteOrder.nativeOrder());
        this.glVBuffer.order(ByteOrder.nativeOrder());
    }

    private float R() {
        return ((this.BgColor >> 16) & 255) / 255.0f;
    }

    private void createdFramebuffer(int i7, int i8) {
        destroyFramebuffer();
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i9 = iArr[0];
        this.mOffscreenTid = i9;
        GLES20.glBindTexture(3553, i9);
        GLES20.glTexImage2D(3553, 0, 6408, i7, i8, 0, 6408, 5121, null);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i10 = iArr[0];
        this.mFramebuffer = i10;
        GLES20.glBindFramebuffer(36160, i10);
        GLES20.glGenRenderbuffers(1, iArr, 0);
        int i11 = iArr[0];
        this.mDepthBuffer = i11;
        GLES20.glBindRenderbuffer(36161, i11);
        GLES20.glRenderbufferStorage(36161, 33189, i7, i8);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.mDepthBuffer);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.mOffscreenTid, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            GLES20.glBindFramebuffer(36160, 0);
            return;
        }
        throw new RuntimeException("Framebuffer not complete, status=" + iGlCheckFramebufferStatus);
    }

    private void destroyFramebuffer() {
        int[] iArr = new int[1];
        int i7 = this.mOffscreenTid;
        if (i7 > 0) {
            iArr[0] = i7;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.mOffscreenTid = -1;
        }
        int i8 = this.mFramebuffer;
        if (i8 > 0) {
            iArr[0] = i8;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.mFramebuffer = -1;
        }
        int i9 = this.mDepthBuffer;
        if (i9 > 0) {
            iArr[0] = i9;
            GLES20.glDeleteRenderbuffers(1, iArr, 0);
            this.mDepthBuffer = -1;
        }
    }

    private void init(Context context) {
        if (this.EglEnv.eglInit() != 0) {
            this.EglEnv = null;
            return;
        }
        getHolder().addCallback(this);
        this.mContext = context;
        InitYUVBuffer();
        this.scaleGestureDetector = new ScaleGestureDetector(context, new MyScaleGestureDetector());
        Decelerate decelerate = new Decelerate();
        this.mTthread = decelerate;
        decelerate.start();
    }

    private boolean lgCleanColor(int i7, EGLSurface eGLSurface, float f7, float f8, float f9) {
        lgEglEnv lgeglenv = this.EglEnv;
        if (lgeglenv != null && eGLSurface != null && i7 >= 0) {
            if (!lgeglenv.makeCurrent(eGLSurface)) {
                Log.e(TAG, "lgCleanColor: makeCurrent fail");
                return false;
            }
            GLES20.glBindFramebuffer(36160, i7);
            GLES20.glViewport(0, 0, this.EglEnv.getWidth(eGLSurface), this.EglEnv.getHeight(eGLSurface));
            GLES20.glClearColor(f7, f8, f9, 1.0f);
            GLES20.glClear(16640);
            return true;
        }
        Log.e(TAG, "lgCleanColor: EglEnv " + this.EglEnv + " mWinSruface " + eGLSurface + " Framebuffer " + i7);
        return false;
    }

    private void lgOnDoubleClick() {
        Log.d(TAG, "lgOnDoubleClick: 双击");
    }

    private int lgUpDataBitmap(Bitmap bitmap) {
        int iDrawSelf;
        if (bitmap == null || !this.IsReady || this.mRectPrgm == null) {
            return -1;
        }
        if (!lgCleanColor(0, this.mWindowSurface, R(), G(), B())) {
            return -2;
        }
        GLES20.glViewport(0, 0, this.EglEnv.getWidth(this.mWindowSurface), this.EglEnv.getHeight(this.mWindowSurface));
        lgRectangle lgrectangle = this.mRectPrgm;
        boolean z7 = this.EnableVR;
        lgrectangle.ScaleFit = z7 ? 3 : this.ScaleFit;
        if (z7) {
            float width = this.mBitmap.getWidth();
            float height = this.mBitmap.getHeight();
            float width2 = this.EglEnv.getWidth(this.mWindowSurface);
            float height2 = this.EglEnv.getHeight(this.mWindowSurface);
            lgRectangle lgrectangle2 = this.mRectPrgm;
            lgrectangle2.lgScaleX = 0.5f;
            lgrectangle2.lgScaleY = (((width2 * height) / width) / height2) * 0.5f;
            lgrectangle2.MoveX = -0.25f;
            lgrectangle2.drawSelf(bitmap);
            lgRectangle lgrectangle3 = this.mRectPrgm;
            lgrectangle3.MoveX = 0.25f;
            iDrawSelf = lgrectangle3.drawSelf(bitmap);
        } else {
            lgrectangle.MoveX = 0.0f;
            iDrawSelf = lgrectangle.drawSelf(bitmap);
        }
        this.EglEnv.swapBuffers(this.mWindowSurface);
        return iDrawSelf;
    }

    private int lgUpDataSft(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null || !this.IsReady || this.mOesProgram == null || this.mHwDecoder == null) {
            return -1;
        }
        if (!lgCleanColor(0, this.mWindowSurface, R(), G(), B())) {
            return -2;
        }
        GLES20.glViewport(0, 0, this.EglEnv.getWidth(this.mWindowSurface), this.EglEnv.getHeight(this.mWindowSurface));
        if (this.EnableVR) {
            float w7 = this.mHwDecoder.getW();
            float h7 = this.mHwDecoder.getH();
            float width = this.EglEnv.getWidth(this.mWindowSurface);
            float height = this.EglEnv.getHeight(this.mWindowSurface);
            lgOesProgram lgoesprogram = this.mOesProgram;
            lgoesprogram.lgScaleX = 0.5f;
            lgoesprogram.lgScaleY = (((width * h7) / w7) / height) * 0.5f;
            lgoesprogram.MoveX = -0.25f;
            lgoesprogram.drawFrame(surfaceTexture);
            lgOesProgram lgoesprogram2 = this.mOesProgram;
            lgoesprogram2.MoveX = 0.25f;
            lgoesprogram2.drawFrame(surfaceTexture);
        } else {
            lgOesProgram lgoesprogram3 = this.mOesProgram;
            lgoesprogram3.lgScaleX = 1.0f;
            lgoesprogram3.lgScaleY = 1.0f;
            lgoesprogram3.MoveX = 0.0f;
            lgoesprogram3.drawFrame(surfaceTexture);
        }
        this.EglEnv.swapBuffers(this.mWindowSurface);
        return 0;
    }

    private int lgUpDataYuv(Buffer buffer, Buffer buffer2, Buffer buffer3, int i7, int i8) {
        if (buffer == null || buffer2 == null || buffer3 == null || !this.IsReady || this.mRectPrgm == null || i7 < 1 || i8 < 1) {
            return -1;
        }
        Log.d(TAG, "lgUpDataYuvlgUpDataYuv W:" + i7 + " H:" + i8);
        if (!lgCleanColor(0, this.mWindowSurface, R(), G(), B())) {
            return -2;
        }
        GLES20.glViewport(0, 0, this.EglEnv.getWidth(this.mWindowSurface), this.EglEnv.getHeight(this.mWindowSurface));
        lgRectangle lgrectangle = this.mRectPrgm;
        boolean z7 = this.EnableVR;
        lgrectangle.ScaleFit = z7 ? 3 : this.ScaleFit;
        if (z7) {
            float width = this.EglEnv.getWidth(this.mWindowSurface);
            float height = this.EglEnv.getHeight(this.mWindowSurface);
            lgRectangle lgrectangle2 = this.mRectPrgm;
            lgrectangle2.lgScaleX = 0.5f;
            lgrectangle2.lgScaleY = (((width * i8) / i7) / height) * 0.5f;
            lgrectangle2.MoveX = -0.25f;
            lgrectangle2.drawSelf(this.glYBuffer, this.glUBuffer, this.glVBuffer, i7, i8);
            lgRectangle lgrectangle3 = this.mRectPrgm;
            lgrectangle3.MoveX = 0.25f;
            lgrectangle3.drawSelf(this.glYBuffer, this.glUBuffer, this.glVBuffer, i7, i8);
        } else {
            lgrectangle.MoveX = 0.0f;
            lgrectangle.drawSelf(this.glYBuffer, this.glUBuffer, this.glVBuffer, i7, i8);
        }
        Log.i(TAG, "swapBuffers start " + i7 + " " + i8 + " " + this.mRectPrgm.ScaleFit);
        this.EglEnv.swapBuffers(this.mWindowSurface);
        Log.d(TAG, "lgUpDataYuv: " + i7 + " " + i8 + " " + this.mRectPrgm.ScaleFit);
        return 0;
    }

    public boolean InitHwDecoder() {
        lgOesProgram lgoesprogram = new lgOesProgram();
        this.mOesProgram = lgoesprogram;
        lgoesprogram.surfaceCreated();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.mOesProgram.getTextureId());
        this.mDecoderSft = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.mHwDecoder = new lgHwDecoder(new Surface(this.mDecoderSft));
        return true;
    }

    public int createEncoder(int i7, int i8, String str, lgHwEncoder.lgHwEncoderInterface lghwencoderinterface) {
        if (this.mHwEncoder != null || !this.IsReady) {
            return -1;
        }
        this.StartRecTimeNs = 0L;
        this.DurRecTimeNs = 0L;
        try {
            lgHwEncoder lghwencoder = new lgHwEncoder(i7, i8, str);
            this.mHwEncoder = lghwencoder;
            this.RecWidth = i7;
            this.RecHeight = i8;
            lghwencoder.Interface = lghwencoderinterface;
            this.mHwEncoderSerface = this.EglEnv.createWindowSurface(lghwencoder.getInputSurface());
            Log.i("FboSurfaceCreated", "开始录像 Path: " + str);
            return 0;
        } catch (IOException e8) {
            e8.printStackTrace();
            this.mHwEncoder = null;
            return -2;
        }
    }

    public void destroy() {
        synchronized (this) {
            try {
                this.mContext = null;
                this.WinSize = null;
                Decelerate decelerate = this.mTthread;
                if (decelerate != null) {
                    decelerate.flag = false;
                    decelerate.interrupt();
                    this.mTthread = null;
                }
                lgRectangle lgrectangle = this.mRectPrgm;
                if (lgrectangle != null) {
                    lgrectangle.destroy();
                    this.mRectPrgm = null;
                }
                lgOesProgram lgoesprogram = this.mOesProgram;
                if (lgoesprogram != null) {
                    lgoesprogram.destroy();
                    this.mOesProgram = null;
                }
                lgEglEnv lgeglenv = this.EglEnv;
                if (lgeglenv != null) {
                    lgeglenv.destroySurface(this.mWindowSurface);
                    this.EglEnv.destroy();
                    this.EglEnv = null;
                }
                FreeYUVBuffer();
                Log.i(TAG, "destroy: 释放 lgXxhView !");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getRecState() {
        lgHwEncoder lghwencoder = this.mHwEncoder;
        if (lghwencoder != null) {
            return lghwencoder.getRecordState();
        }
        return 0;
    }

    public long getRecTimeMs() {
        return this.DurRecTimeNs / 1000000;
    }

    public void lgAutoScale(float f7) {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle == null) {
            return;
        }
        float f8 = lgrectangle.SclMin;
        if (!this.bEnlarge) {
            f7 = -f7;
        }
        lgSetScale(f7, new lgSize(0.0f, 0.0f));
        lgRectangle lgrectangle2 = this.mRectPrgm;
        float f9 = lgrectangle2.lgScale;
        if (f9 >= lgrectangle2.SclMax || f9 <= f8) {
            this.bEnlarge = !this.bEnlarge;
        }
        lgRequestRander();
        lgXxhViewInterface lgxxhviewinterface = this.Interface;
        if (lgxxhviewinterface != null) {
            lgxxhviewinterface.lgXxhViewCallbackScaleChange(this);
        }
    }

    public int lgGetRoll() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            return (int) (lgrectangle.Roll % 360.0d);
        }
        return 0;
    }

    public float lgGetScale() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            return lgrectangle.lgScale;
        }
        return 1.0f;
    }

    public float lgGetScalePercent() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle == null) {
            return 0.0f;
        }
        float f7 = lgrectangle.lgScale;
        float f8 = lgrectangle.SclMin;
        return (f7 - f8) / (lgrectangle.SclMax - f8);
    }

    public float lgGetXScale() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            return lgrectangle.getSclX();
        }
        return 1.0f;
    }

    public float lgGetYScale() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            return lgrectangle.getSclY();
        }
        return 1.0f;
    }

    public void lgHwDecoderH264(byte[] bArr, int i7, int i8, long j7) {
        lgHwDecoder lghwdecoder = this.mHwDecoder;
        if (lghwdecoder != null) {
            lghwdecoder.onFrameDecod(bArr, i7, i8, j7, 0);
        }
    }

    public void lgHwDecoderH265(byte[] bArr, int i7, int i8, long j7) {
        lgHwDecoder lghwdecoder = this.mHwDecoder;
        if (lghwdecoder != null) {
            lghwdecoder.onFrameDecod(bArr, i7, i8, j7, 1);
        }
    }

    @Override // com.lgGlView.lgHwDecoder.lgHwDecoderInterface
    public void lgHwDecoderOutput() {
        Log.d(TAG, "onFrameDecod: 解码输出");
    }

    public void lgRequestRander() {
    }

    public synchronized void lgSetRoll(float f7) {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle == null) {
            return;
        }
        lgrectangle.Roll += (double) f7;
        lgRequestRander();
    }

    public boolean lgSetScale(float f7, lgSize lgsize) {
        if (this.mRectPrgm == null) {
            return false;
        }
        this.SclCpt.set(lgsize);
        float f8 = this.mRectPrgm.SclMin;
        Log.d(TAG, "lgSetScale: " + f8 + "  scale:" + this.mRectPrgm.lgScale + "  " + f7);
        lgRectangle lgrectangle = this.mRectPrgm;
        float f9 = lgrectangle.lgScale;
        if (f9 + f7 <= f8) {
            f7 = f8 - f9;
        } else {
            float f10 = f9 + f7;
            float f11 = lgrectangle.SclMax;
            if (f10 >= f11) {
                f7 = f11 - f9;
            }
        }
        int i7 = (int) (lgrectangle.Roll % 360.0d);
        if (i7 == 0) {
            this.ICpt.set(lgrectangle.getMoveX() * this.WinSize.f6751w, this.mRectPrgm.getMoveY() * this.WinSize.f6750h);
            lgSize lgsize2 = this.Slpt;
            lgSize lgsize3 = this.ICpt;
            lgsize2.set(lgsize3.f6751w - lgsize.f6751w, lgsize3.f6750h - lgsize.f6750h);
            lgSize lgsize4 = this.Slpt;
            float f12 = lgsize4.f6751w * f7;
            float f13 = this.mRectPrgm.lgScale;
            lgSize lgsize5 = this.WinSize;
            setMoveAxexOfs((f12 / f13) / lgsize5.f6751w, ((lgsize4.f6750h * f7) / f13) / lgsize5.f6750h);
        } else if (i7 == 90) {
            this.ICpt.set(lgrectangle.getMoveY() * this.WinSize.f6751w, this.mRectPrgm.getMoveX() * this.WinSize.f6750h);
            lgSize lgsize6 = this.Slpt;
            float f14 = -lgsize.f6751w;
            lgSize lgsize7 = this.ICpt;
            lgsize6.set(f14 - lgsize7.f6751w, lgsize7.f6750h - lgsize.f6750h);
            lgSize lgsize8 = this.Slpt;
            float f15 = lgsize8.f6751w * f7;
            float f16 = this.mRectPrgm.lgScale;
            lgSize lgsize9 = this.WinSize;
            setMoveAxexOfs((f15 / f16) / lgsize9.f6751w, ((lgsize8.f6750h * f7) / f16) / lgsize9.f6750h);
        } else if (i7 == 180) {
            this.ICpt.set(lgrectangle.getMoveX() * this.WinSize.f6751w, this.mRectPrgm.getMoveY() * this.WinSize.f6750h);
            lgSize lgsize10 = this.Slpt;
            lgSize lgsize11 = this.ICpt;
            lgsize10.set((-lgsize11.f6751w) - lgsize.f6751w, (-lgsize11.f6750h) - lgsize.f6750h);
            lgSize lgsize12 = this.Slpt;
            float f17 = lgsize12.f6751w * f7;
            float f18 = this.mRectPrgm.lgScale;
            lgSize lgsize13 = this.WinSize;
            setMoveAxexOfs((f17 / f18) / lgsize13.f6751w, ((lgsize12.f6750h * f7) / f18) / lgsize13.f6750h);
        } else if (i7 == 270) {
            this.ICpt.set(lgrectangle.getMoveY() * this.WinSize.f6751w, this.mRectPrgm.getMoveX() * this.WinSize.f6750h);
            lgSize lgsize14 = this.Slpt;
            float f19 = -lgsize.f6751w;
            lgSize lgsize15 = this.ICpt;
            lgsize14.set(f19 - lgsize15.f6751w, (-lgsize15.f6750h) - lgsize.f6750h);
            lgSize lgsize16 = this.Slpt;
            float f20 = lgsize16.f6751w * f7;
            float f21 = this.mRectPrgm.lgScale;
            lgSize lgsize17 = this.WinSize;
            setMoveAxexOfs((f20 / f21) / lgsize17.f6751w, ((lgsize16.f6750h * f7) / f21) / lgsize17.f6750h);
        }
        lgRectangle lgrectangle2 = this.mRectPrgm;
        float f22 = lgrectangle2.lgScale + f7;
        lgrectangle2.lgScale = f22;
        if (f22 <= f8) {
            lgrectangle2.lgScale = f8;
        } else {
            float f23 = lgrectangle2.SclMax;
            if (f22 >= f23) {
                lgrectangle2.lgScale = f23;
            }
        }
        Log.d(TAG, "放大比例: " + this.mRectPrgm.lgScale + "  mRectPrgm.SclMin:" + this.mRectPrgm.SclMin);
        lgXxhViewInterface lgxxhviewinterface = this.Interface;
        if (lgxxhviewinterface != null) {
            lgxxhviewinterface.lgXxhViewCallbackScaleChange(this);
        }
        if (Math.abs(this.mRectPrgm.lgScale - f8) < 1.0E-5f) {
            return false;
        }
        lgRectangle lgrectangle3 = this.mRectPrgm;
        return Math.abs(lgrectangle3.lgScale - lgrectangle3.SclMax) >= 1.0E-5f;
    }

    public long lxSnapshot(int i7, int i8, String str) {
        if (i7 <= 0 || i8 <= 0 || str == null) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!lgCleanColor(0, this.EglEnv.createPbufferSurface(i7, i8), R(), G(), B())) {
            return -2L;
        }
        lgOesProgram lgoesprogram = this.mOesProgram;
        lgoesprogram.lgScaleX = 1.0f;
        lgoesprogram.lgScaleY = 1.0f;
        lgoesprogram.MoveX = 0.0f;
        lgoesprogram.drawFrame(this.mDecoderSft);
        this.EglEnv.swapBuffers(this.mWindowSurface);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        int i9 = i7 * i8;
        IntBuffer intBufferAllocate = IntBuffer.allocate(i9);
        intBufferAllocate.clear();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        this.EglEnv.mGL.glReadPixels(0, 0, i7, i8, 6408, 5121, intBufferAllocate);
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        int[] iArr = new int[i9];
        intBufferAllocate.position(0);
        intBufferAllocate.get(iArr);
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.copyPixelsFromBuffer(IntBuffer.wrap(iArr));
        long jCurrentTimeMillis6 = System.currentTimeMillis();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            long jCurrentTimeMillis7 = System.currentTimeMillis();
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            long jCurrentTimeMillis8 = System.currentTimeMillis();
            fileOutputStream.flush();
            long jCurrentTimeMillis9 = System.currentTimeMillis();
            long j7 = jCurrentTimeMillis9 - jCurrentTimeMillis;
            Log.d(TAG, String.format(Locale.ENGLISH, "截图成功: %3d = %3d+%3d+%3d+%3d+%3d+%3d  %3d", Long.valueOf(j7), Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis4), Long.valueOf(jCurrentTimeMillis6 - jCurrentTimeMillis5), Long.valueOf(jCurrentTimeMillis9 - jCurrentTimeMillis6), Long.valueOf(jCurrentTimeMillis8 - jCurrentTimeMillis7)));
            return j7;
        } catch (Exception e8) {
            e8.printStackTrace();
            return -3L;
        }
    }

    public synchronized boolean onDrawColor(int i7) {
        boolean z7;
        this.BgColor = i7;
        if (this.EglEnv == null || !lgCleanColor(0, this.mWindowSurface, R(), G(), B())) {
            z7 = false;
        } else {
            this.EglEnv.swapBuffers(this.mWindowSurface);
            z7 = true;
        }
        return z7;
    }

    public synchronized int onDrawFrame(byte[] bArr, int i7, int i8) {
        try {
            Log.i(TAG, "yuvData: " + bArr + " glVBuffer:" + this.glVBuffer + " IsReady:" + this.IsReady + "; mRectPrgm:" + this.mRectPrgm + " w:" + i7 + " " + i8);
            if (bArr != null && this.glVBuffer != null && this.IsReady && this.mRectPrgm != null && i7 >= 0 && i8 >= 0) {
                this.mYUVBuf = bArr;
                this.glYUVSize.set(i7, i8);
                this.glYBuffer.clear();
                this.glUBuffer.clear();
                this.glVBuffer.clear();
                int i9 = i7 * i8;
                this.glYBuffer.put(bArr, 0, i9);
                this.glUBuffer.put(bArr, i9, i9 / 4);
                this.glVBuffer.put(bArr, (i9 * 5) / 4, i9 / 4);
                this.mRectPrgm.Mirror = this.Mirror;
                if (this.mHwEncoder != null) {
                    Log.i(TAG, "mHwEncoder:" + this.mHwEncoder + " mHwEncoder.getRecordState():" + this.mHwEncoder.getRecordState() + " mHwEncoder.EncoderCount:" + this.mHwEncoder.EncoderCount);
                }
                lgHwEncoder lghwencoder = this.mHwEncoder;
                if (lghwencoder != null && lghwencoder.getRecordState() > 0 && this.mHwEncoder.EncoderCount < 4) {
                    long jNanoTime = System.nanoTime();
                    if (this.StartRecTimeNs == 0) {
                        this.StartRecTimeNs = jNanoTime;
                    }
                    this.DurRecTimeNs = jNanoTime - this.StartRecTimeNs;
                    Log.i(TAG, "onDrawFrame1111111: " + i7 + " h:" + i8 + "glYBuffer.:" + this.glYBuffer + " glUBuffer：" + this.glUBuffer + " " + this.glVBuffer);
                    if (!lgCleanColor(0, this.mHwEncoderSerface, R(), G(), B())) {
                        return -1;
                    }
                    GLES20.glViewport(0, 0, this.RecWidth, this.RecHeight);
                    lgRectangle lgrectangle = this.mRectPrgm;
                    lgrectangle.ScaleFit = 0;
                    lgrectangle.drawSelf(this.glYBuffer, this.glUBuffer, this.glVBuffer, i7, i8);
                    this.EglEnv.swapBuffers(this.mHwEncoderSerface);
                    this.mHwEncoder.EncoderCount++;
                }
                lgUpDataYuv(this.glYBuffer, this.glUBuffer, this.glVBuffer, i7, i8);
                return 0;
            }
            return -1;
        } finally {
        }
    }

    public synchronized int onDrawSftFrame(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            try {
                if (this.IsReady && this.mOesProgram != null) {
                    lgHwEncoder lghwencoder = this.mHwEncoder;
                    if (lghwencoder != null && lghwencoder.getRecordState() > 0 && this.mHwEncoder.EncoderCount < 4) {
                        long jNanoTime = System.nanoTime();
                        if (this.StartRecTimeNs == 0) {
                            this.StartRecTimeNs = jNanoTime;
                        }
                        this.DurRecTimeNs = jNanoTime - this.StartRecTimeNs;
                        if (!lgCleanColor(0, this.mHwEncoderSerface, R(), G(), B())) {
                            return -2;
                        }
                        GLES20.glViewport(0, 0, this.RecWidth, this.RecHeight);
                        lgOesProgram lgoesprogram = this.mOesProgram;
                        lgoesprogram.lgScaleX = 1.0f;
                        lgoesprogram.lgScaleY = 1.0f;
                        lgoesprogram.MoveX = 0.0f;
                        lgoesprogram.drawFrame(surfaceTexture);
                        this.EglEnv.swapBuffers(this.mHwEncoderSerface);
                        this.mHwEncoder.EncoderCount++;
                    }
                    lgUpDataSft(surfaceTexture);
                    return 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return -1;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return;
        }
        surfaceTexture.updateTexImage();
        if (surfaceTexture == this.mDecoderSft) {
            onDrawSftFrame(surfaceTexture);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0178 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c A[ADDED_TO_REGION] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lgGlView.lgXxhView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void refresh() {
        if (this.mOesProgram != null) {
            lgUpDataSft(this.mDecoderSft);
            return;
        }
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            if (lgrectangle.getDrawSelfMode() == 1) {
                lgUpDataBitmap(this.mBitmap);
                return;
            }
            if (this.mRectPrgm.getDrawSelfMode() == 2) {
                ByteBuffer byteBuffer = this.glYBuffer;
                ByteBuffer byteBuffer2 = this.glUBuffer;
                ByteBuffer byteBuffer3 = this.glVBuffer;
                lgSize lgsize = this.glYUVSize;
                lgUpDataYuv(byteBuffer, byteBuffer2, byteBuffer3, (int) lgsize.f6751w, (int) lgsize.f6750h);
            }
        }
    }

    public void resetActMove() {
        this.MoveActX = 0.0f;
        this.MoveActY = 0.0f;
    }

    public void setDefScale() {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            lgrectangle.DefShow = true;
            this.isScaleChange = true;
        }
    }

    public synchronized void setEnableVR(boolean z7) {
        this.EnableVR = z7;
        refresh();
    }

    public void setInterface(lgXxhViewInterface lgxxhviewinterface) {
        this.Interface = lgxxhviewinterface;
    }

    public void setMaxScale(float f7) {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null && f7 >= lgrectangle.SclMin) {
            lgrectangle.SclMax = f7;
        }
    }

    public synchronized void setMirror(int i7) {
        this.Mirror = i7;
        refresh();
    }

    public boolean setMoveAxexOfs(float f7, float f8) {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle == null) {
            return false;
        }
        float oftDX = lgrectangle.getOftDX();
        float oftDY = this.mRectPrgm.getOftDY();
        lgRectangle lgrectangle2 = this.mRectPrgm;
        float f9 = lgrectangle2.Mx;
        float f10 = -oftDX;
        if (f9 + f7 <= f10) {
            f7 = f10 - f9;
        } else if (f9 + f7 >= oftDX) {
            f7 = oftDX - f9;
        }
        float f11 = lgrectangle2.My;
        float f12 = -oftDY;
        if (f11 + f8 <= f12) {
            f8 = f12 - f11;
        } else if (f11 + f8 >= oftDY) {
            f8 = oftDY - f11;
        }
        lgrectangle2.Mx = f9 + f7;
        lgrectangle2.My = f11 + f8;
        return ((double) Math.abs(f7 - 0.0f)) > 1.0E-4d || ((double) Math.abs(f8 - 0.0f)) > 1.0E-4d;
    }

    public void setScale(float f7) {
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle == null) {
            return;
        }
        float f8 = lgrectangle.SclMax;
        float f9 = lgrectangle.SclMin;
        float f10 = ((f8 - f9) * f7) + f9;
        Log.d(TAG, "缩放比例=" + f7 + "  " + (f10 - this.mRectPrgm.lgScale) + "  " + this.mRectPrgm.lgScale + "  " + f10);
        lgSetScale(f10 - this.mRectPrgm.lgScale, this.SclCpt);
        lgRequestRander();
        lgXxhViewInterface lgxxhviewinterface = this.Interface;
        if (lgxxhviewinterface != null) {
            lgxxhviewinterface.lgXxhViewCallbackScaleChange(this);
        }
    }

    public void setStartImg(Bitmap bitmap) {
        this.StartImg = bitmap;
    }

    public int startARecord(int i7, int i8, String str) {
        return createEncoder(i7, i8, str, null);
    }

    public int startLRecord(int i7, int i8, lgHwEncoder.lgHwEncoderInterface lghwencoderinterface) {
        return createEncoder(i7, i8, null, lghwencoderinterface);
    }

    public void stopRecord() {
        synchronized (this) {
            lgHwEncoder lghwencoder = this.mHwEncoder;
            if (lghwencoder == null) {
                return;
            }
            try {
                lghwencoder.destroy();
            } catch (Exception e8) {
                e8.printStackTrace();
            }
            this.mHwEncoder = null;
            this.mHwEncoderSerface = null;
            this.StartRecTimeNs = 0L;
            this.DurRecTimeNs = 0L;
            this.RecWidth = 0;
            this.RecHeight = 0;
            Log.d(TAG, "停止录像!");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        if (this.EglEnv == null) {
            return;
        }
        Log.i(TAG, "surfaceCreated: 设置窗口:w=" + i8 + "  h=" + i9);
        GLES20.glViewport(0, 0, i8, i9);
        lgCleanColor(0, this.mWindowSurface, R(), G(), B());
        this.WinSize.set((float) i8, (float) i9);
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            lgrectangle.ViewSizeChanged(i8, i9);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        lgEglEnv lgeglenv = this.EglEnv;
        if (lgeglenv == null) {
            return;
        }
        EGLSurface eGLSurfaceCreateWindowSurface = lgeglenv.createWindowSurface(surfaceHolder);
        this.mWindowSurface = eGLSurfaceCreateWindowSurface;
        if (this.EglEnv.makeCurrent(eGLSurfaceCreateWindowSurface)) {
            Log.i(TAG, "surfaceCreated 创建------");
            this.mRectPrgm = new lgRectangle(null);
            InitHwDecoder();
            this.IsReady = true;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        destroyFramebuffer();
        lgOesProgram lgoesprogram = this.mOesProgram;
        if (lgoesprogram != null) {
            lgoesprogram.destroy();
            this.mOesProgram = null;
        }
        lgRectangle lgrectangle = this.mRectPrgm;
        if (lgrectangle != null) {
            lgrectangle.destroy();
            this.mRectPrgm = null;
        }
        lgHwDecoder lghwdecoder = this.mHwDecoder;
        if (lghwdecoder != null) {
            lghwdecoder.release();
            this.mHwDecoder = null;
        }
    }

    public synchronized int onDrawFrame(Bitmap bitmap) {
        lgRectangle lgrectangle;
        synchronized (this) {
            if (bitmap != null) {
                try {
                    if (this.IsReady && (lgrectangle = this.mRectPrgm) != null) {
                        this.mBitmap = bitmap;
                        lgrectangle.Mirror = this.Mirror;
                        lgHwEncoder lghwencoder = this.mHwEncoder;
                        if (lghwencoder != null && lghwencoder.getRecordState() > 0 && this.mHwEncoder.EncoderCount < 4) {
                            long jNanoTime = System.nanoTime();
                            if (this.StartRecTimeNs == 0) {
                                this.StartRecTimeNs = jNanoTime;
                            }
                            this.DurRecTimeNs = jNanoTime - this.StartRecTimeNs;
                            if (!lgCleanColor(0, this.mHwEncoderSerface, 0.0f, 0.0f, 0.0f)) {
                                return -2;
                            }
                            GLES20.glViewport(0, 0, this.RecWidth, this.RecHeight);
                            lgRectangle lgrectangle2 = this.mRectPrgm;
                            int i7 = lgrectangle2.ScaleFit;
                            float f7 = lgrectangle2.MoveY;
                            float f8 = lgrectangle2.MoveX;
                            float f9 = lgrectangle2.lgScaleY;
                            float f10 = lgrectangle2.lgScaleX;
                            lgrectangle2.ScaleFit = 0;
                            lgrectangle2.MoveY = 0.0f;
                            lgrectangle2.MoveX = 0.0f;
                            lgrectangle2.lgScaleY = 1.0f;
                            lgrectangle2.lgScaleX = 1.0f;
                            lgrectangle2.drawSelf(bitmap);
                            this.EglEnv.swapBuffers(this.mHwEncoderSerface);
                            this.mHwEncoder.EncoderCount++;
                            lgRectangle lgrectangle3 = this.mRectPrgm;
                            lgrectangle3.ScaleFit = i7;
                            lgrectangle3.MoveY = f7;
                            lgrectangle3.MoveX = f8;
                            lgrectangle3.lgScaleY = f9;
                            lgrectangle3.lgScaleX = f10;
                        }
                        if (!lgCleanColor(0, this.mWindowSurface, 0.0f, 0.0f, 0.0f)) {
                            return -2;
                        }
                        GLES20.glViewport(0, 0, this.EglEnv.getWidth(this.mWindowSurface), this.EglEnv.getHeight(this.mWindowSurface));
                        if (this.EnableVR) {
                            lgRectangle lgrectangle4 = this.mRectPrgm;
                            lgrectangle4.MoveY = 0.0f;
                            lgrectangle4.ScaleFit = 3;
                            float width = this.mBitmap.getWidth();
                            float height = this.mBitmap.getHeight();
                            float width2 = this.EglEnv.getWidth(this.mWindowSurface);
                            float height2 = this.EglEnv.getHeight(this.mWindowSurface);
                            lgRectangle lgrectangle5 = this.mRectPrgm;
                            lgrectangle5.lgScaleX = 0.5f;
                            lgrectangle5.lgScaleY = (((width2 * height) / width) / height2) * 0.5f;
                            lgrectangle5.MoveX = -0.25f;
                            lgrectangle5.drawSelf(bitmap);
                            lgRectangle lgrectangle6 = this.mRectPrgm;
                            lgrectangle6.MoveX = 0.25f;
                            lgrectangle6.drawSelf(bitmap);
                        } else {
                            lgRectangle lgrectangle7 = this.mRectPrgm;
                            lgrectangle7.MoveY = 0.0f;
                            lgrectangle7.MoveX = 0.0f;
                            lgrectangle7.ScaleFit = 2;
                            lgrectangle7.lgScaleY = 1.0f;
                            lgrectangle7.lgScaleX = 1.0f;
                            lgrectangle7.drawSelf(bitmap);
                        }
                        Log.d(TAG, "onDrawFrameonDrawFrameonDrawFrame,,rer:" + this.EglEnv.swapBuffers(this.mWindowSurface));
                        if (this.isScaleChange) {
                            this.isScaleChange = false;
                            lgXxhViewInterface lgxxhviewinterface = this.Interface;
                            if (lgxxhviewinterface != null) {
                                lgxxhviewinterface.lgXxhViewCallbackScaleChange(this);
                            }
                        }
                        return 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return -1;
        }
    }

    public lgXxhView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.EnableVR = false;
        this.Mirror = 0;
        this.ScaleFit = 2;
        this.IsReady = false;
        this.mContext = null;
        this.StartImg = null;
        this.BgColor = 0;
        this.isScaleChange = true;
        this.Interface = null;
        this.EglEnv = new lgEglEnv();
        this.mWindowSurface = null;
        this.WinSize = new lgSize();
        this.mOffscreenTid = -1;
        this.mFramebuffer = -1;
        this.mDepthBuffer = -1;
        this.mRectPrgm = null;
        this.mYUVBuf = null;
        this.mBitmap = null;
        this.glYUVSize = new lgSize();
        this.glYBuffer = ByteBuffer.allocateDirect(16000000);
        this.glUBuffer = ByteBuffer.allocateDirect(4000000);
        this.glVBuffer = ByteBuffer.allocateDirect(4000000);
        this.mHwEncoder = null;
        this.mHwEncoderSerface = null;
        this.RecWidth = 0;
        this.RecHeight = 0;
        this.mHwDecoder = null;
        this.mDecoderSft = null;
        this.mOesProgram = null;
        this.EnableTouches = true;
        this.EnableGesture = 4;
        this.MoveVtPt = new lgPoint();
        this.MovePt = new lgPoint();
        this.mTracker = VelocityTracker.obtain();
        this.ClickOldTime = 0L;
        this.isPointer = 0;
        this.OldpointerCount = 0;
        this.mMoveCount = 0;
        this.mClickCount = 0;
        this.isScaleUp = false;
        this.oldPoint = new lgPoint();
        this.newPoint = new lgPoint();
        this.dPoint = new lgPoint();
        this.Slpt = new lgSize();
        this.ICpt = new lgSize();
        this.SclCpt = new lgSize();
        this.bEnlarge = true;
        this.mHandler = new Handler() { // from class: com.lgGlView.lgXxhView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                int i7 = message.what;
                if (i7 != lgXxhView.MSG_SingleClick) {
                    if (i7 == lgXxhView.MSG_UpdataDraw && lgXxhView.this.mRectPrgm != null) {
                        lgXxhView.this.refresh();
                        return;
                    }
                    return;
                }
                lgXxhView.this.mHandler.removeMessages(lgXxhView.MSG_SingleClick);
                Log.d(lgXxhView.TAG, "handleMessage: 单击");
                lgXxhView lgxxhview = lgXxhView.this;
                lgXxhViewInterface lgxxhviewinterface = lgxxhview.Interface;
                if (lgxxhviewinterface != null) {
                    lgxxhviewinterface.lgXxhViewCallbackTouchEven(lgxxhview, 1);
                }
            }
        };
        this.MoveActX = 0.0f;
        this.MoveActY = 0.0f;
        this.mTthread = null;
        init(context);
    }
}
