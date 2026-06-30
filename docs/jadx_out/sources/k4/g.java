package k4;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import t4.k;

/* JADX INFO: loaded from: classes.dex */
public class g extends b {
    private boolean M;
    private final String N;
    private Handler O;
    private int P;

    public g(Context context, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Handler handler, int i7) {
        super(context, constraintLayout, constraintLayout2, constraintLayout2);
        this.M = true;
        this.N = "RecorderPlayMapModule";
        this.I = context;
        this.f8781f = constraintLayout;
        this.O = handler;
        this.P = i7;
        this.f8785j = false;
        this.J.f8805d = false;
    }

    @Override // k4.b
    public void f() {
        this.J.k(new a());
    }

    @Override // k4.b
    protected boolean g() {
        return false;
    }

    @Override // k4.b, com.hy.syma.helper.f.a
    public void m(double d8, double d9, double d10) {
        if (d9 == 0.0d && d10 == 0.0d) {
            return;
        }
        double d11 = this.A;
        double d12 = this.B;
        if (this.M) {
            Log.e("RecorderPlayMapModule", "locationChange " + this.A + ", " + this.B + ";  new latlon:" + d9 + ", " + d10);
        }
        if (k.c(d9, d10)) {
            double[] dArrB = this.J.b(d9, d10);
            this.A = dArrB[0];
            this.B = dArrB[1];
        } else {
            this.A = d9;
            this.B = d10;
            if (this.f8784i) {
                if (this.M) {
                    Log.e("RecorderPlayMapModule", "changeToGoogleMapView");
                }
                if (c()) {
                    b();
                    return;
                } else {
                    a();
                    return;
                }
            }
        }
        if (this.M) {
            Log.e("RecorderPlayMapModule", "locationChange " + this.A + ", " + this.B);
        }
        if (d11 != 0.0d && d12 != 0.0d) {
            this.J.d(d11, d12, this.A, this.B);
        }
        this.J.t(this.A, this.B);
    }

    @Override // k4.b
    protected void p() {
        Handler handler = this.O;
        if (handler != null) {
            handler.obtainMessage(this.P, e()).sendToTarget();
        }
    }

    class a implements f {
        a() {
        }

        @Override // k4.f
        public void a() {
            g.this.r(!r0.f8785j);
            g.this.o();
        }

        @Override // k4.f
        public void b(double d8, double d9) {
            g.this.p();
        }

        @Override // k4.f
        public void c(double d8, double d9) {
        }
    }
}
