package o0;

import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class u implements l0.h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final j1.e f9768i = new j1.e(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.h f9769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l0.h f9770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class f9773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l0.j f9774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l0.m f9775h;

    public u(l0.h hVar, l0.h hVar2, int i7, int i8, l0.m mVar, Class cls, l0.j jVar) {
        this.f9769b = hVar;
        this.f9770c = hVar2;
        this.f9771d = i7;
        this.f9772e = i8;
        this.f9775h = mVar;
        this.f9773f = cls;
        this.f9774g = jVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private byte[] c() {
        j1.e eVar = f9768i;
        byte[] bArr = (byte[]) eVar.g(this.f9773f);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f9773f.getName().getBytes(l0.h.f8881a);
        eVar.k(this.f9773f, bytes);
        return bytes;
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        byte[] bArrArray = ByteBuffer.allocate(8).putInt(this.f9771d).putInt(this.f9772e).array();
        this.f9770c.b(messageDigest);
        this.f9769b.b(messageDigest);
        messageDigest.update(bArrArray);
        l0.m mVar = this.f9775h;
        if (mVar != null) {
            mVar.b(messageDigest);
        }
        this.f9774g.b(messageDigest);
        messageDigest.update(c());
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f9772e == uVar.f9772e && this.f9771d == uVar.f9771d && j1.i.b(this.f9775h, uVar.f9775h) && this.f9773f.equals(uVar.f9773f) && this.f9769b.equals(uVar.f9769b) && this.f9770c.equals(uVar.f9770c) && this.f9774g.equals(uVar.f9774g);
    }

    @Override // l0.h
    public int hashCode() {
        int iHashCode = (((((this.f9769b.hashCode() * 31) + this.f9770c.hashCode()) * 31) + this.f9771d) * 31) + this.f9772e;
        l0.m mVar = this.f9775h;
        if (mVar != null) {
            iHashCode = (iHashCode * 31) + mVar.hashCode();
        }
        return (((iHashCode * 31) + this.f9773f.hashCode()) * 31) + this.f9774g.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f9769b + ", signature=" + this.f9770c + ", width=" + this.f9771d + ", height=" + this.f9772e + ", decodedResourceClass=" + this.f9773f + ", transformation='" + this.f9775h + "', options=" + this.f9774g + '}';
    }
}
