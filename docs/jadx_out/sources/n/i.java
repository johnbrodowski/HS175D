package n;

import com.badlogic.gdx.math.Matrix4;

/* JADX INFO: loaded from: classes.dex */
public class i extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9125o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final a0.i f9126p = new a0.i();

    public i(float f7, float f8, float f9) {
        this.f9125o = 67.0f;
        this.f9125o = f7;
        this.f9075j = f8;
        this.f9076k = f9;
        e();
    }

    public void e() {
        f(true);
    }

    public void f(boolean z7) {
        this.f9069d.o(Math.abs(this.f9073h), Math.abs(this.f9074i), this.f9125o, this.f9075j / this.f9076k);
        Matrix4 matrix4 = this.f9070e;
        a0.i iVar = this.f9066a;
        matrix4.n(iVar, this.f9126p.o(iVar).b(this.f9067b), this.f9068c);
        this.f9071f.k(this.f9069d);
        Matrix4.mul(this.f9071f.f712a, this.f9070e.f712a);
        if (z7) {
            this.f9072g.k(this.f9071f);
            Matrix4.inv(this.f9072g.f712a);
            this.f9077l.a(this.f9072g);
        }
    }
}
