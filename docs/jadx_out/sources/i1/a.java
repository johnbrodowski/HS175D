package i1;

import java.security.MessageDigest;
import l0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f8456b = new a();

    private a() {
    }

    public static a c() {
        return f8456b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
    }
}
