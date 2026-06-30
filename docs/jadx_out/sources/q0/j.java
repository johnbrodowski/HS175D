package q0;

import androidx.core.util.Pools;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import k1.a;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j1.e f10259a = new j1.e(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f10260b = k1.a.e(10, new a());

    class a implements a.d {
        a() {
        }

        @Override // k1.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b b() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    private static final class b implements a.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f10262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k1.b f10263b = k1.b.a();

        b(MessageDigest messageDigest) {
            this.f10262a = messageDigest;
        }

        @Override // k1.a.f
        public k1.b e() {
            return this.f10263b;
        }
    }

    private String a(l0.h hVar) {
        b bVar = (b) this.f10260b.acquire();
        try {
            hVar.b(bVar.f10262a);
            return j1.i.m(bVar.f10262a.digest());
        } finally {
            this.f10260b.release(bVar);
        }
    }

    public String b(l0.h hVar) {
        String strA;
        synchronized (this.f10259a) {
            strA = (String) this.f10259a.g(hVar);
        }
        if (strA == null) {
            strA = a(hVar);
        }
        synchronized (this.f10259a) {
            this.f10259a.k(hVar, strA);
        }
        return strA;
    }
}
