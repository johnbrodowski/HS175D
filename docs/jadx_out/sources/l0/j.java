package l0;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f8887b = new ArrayMap();

    private static void f(i iVar, Object obj, MessageDigest messageDigest) {
        iVar.g(obj, messageDigest);
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        for (Map.Entry entry : this.f8887b.entrySet()) {
            f((i) entry.getKey(), entry.getValue(), messageDigest);
        }
    }

    public Object c(i iVar) {
        return this.f8887b.containsKey(iVar) ? this.f8887b.get(iVar) : iVar.c();
    }

    public void d(j jVar) {
        this.f8887b.putAll((SimpleArrayMap) jVar.f8887b);
    }

    public j e(i iVar, Object obj) {
        this.f8887b.put(iVar, obj);
        return this;
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f8887b.equals(((j) obj).f8887b);
        }
        return false;
    }

    @Override // l0.h
    public int hashCode() {
        return this.f8887b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f8887b + '}';
    }
}
