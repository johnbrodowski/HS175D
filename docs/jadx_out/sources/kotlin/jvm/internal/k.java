package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements h, Serializable {
    private final int arity;

    public k(int i7) {
        this.arity = i7;
    }

    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strD = t.d(this);
        j.d(strD, "renderLambdaToString(this)");
        return strD;
    }
}
