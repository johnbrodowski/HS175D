package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import u1.f;
import u1.g;
import x1.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class FastJsonResponse {

    @VisibleForTesting
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.a CREATOR = new com.google.android.gms.common.server.response.a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f1157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final boolean f1158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final int f1159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final boolean f1160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected final String f1161f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected final int f1162g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final Class f1163h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f1164i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private zak f1165j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private a f1166k;

        Field(int i7, int i8, boolean z7, int i9, boolean z8, String str, int i10, String str2, zaa zaaVar) {
            this.f1156a = i7;
            this.f1157b = i8;
            this.f1158c = z7;
            this.f1159d = i9;
            this.f1160e = z8;
            this.f1161f = str;
            this.f1162g = i10;
            if (str2 == null) {
                this.f1163h = null;
                this.f1164i = null;
            } else {
                this.f1163h = SafeParcelResponse.class;
                this.f1164i = str2;
            }
            if (zaaVar == null) {
                this.f1166k = null;
            } else {
                this.f1166k = zaaVar.B();
            }
        }

        private final String D() {
            String str = this.f1164i;
            if (str == null) {
                return null;
            }
            return str;
        }

        private final zaa F() {
            a aVar = this.f1166k;
            if (aVar == null) {
                return null;
            }
            return zaa.A(aVar);
        }

        public int A() {
            return this.f1162g;
        }

        public final void C(zak zakVar) {
            this.f1165j = zakVar;
        }

        public final boolean E() {
            return this.f1166k != null;
        }

        public final Map G() {
            g.j(this.f1164i);
            g.j(this.f1165j);
            return this.f1165j.C(this.f1164i);
        }

        public final Object d(Object obj) {
            return this.f1166k.d(obj);
        }

        public String toString() {
            f.a aVarA = f.c(this).a("versionCode", Integer.valueOf(this.f1156a)).a("typeIn", Integer.valueOf(this.f1157b)).a("typeInArray", Boolean.valueOf(this.f1158c)).a("typeOut", Integer.valueOf(this.f1159d)).a("typeOutArray", Boolean.valueOf(this.f1160e)).a("outputFieldName", this.f1161f).a("safeParcelFieldId", Integer.valueOf(this.f1162g)).a("concreteTypeName", D());
            Class cls = this.f1163h;
            if (cls != null) {
                aVarA.a("concreteType.class", cls.getCanonicalName());
            }
            a aVar = this.f1166k;
            if (aVar != null) {
                aVarA.a("converterName", aVar.getClass().getCanonicalName());
            }
            return aVarA.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            int iA = v1.b.a(parcel);
            v1.b.k(parcel, 1, this.f1156a);
            v1.b.k(parcel, 2, this.f1157b);
            v1.b.c(parcel, 3, this.f1158c);
            v1.b.k(parcel, 4, this.f1159d);
            v1.b.c(parcel, 5, this.f1160e);
            v1.b.r(parcel, 6, this.f1161f, false);
            v1.b.k(parcel, 7, A());
            v1.b.r(parcel, 8, D(), false);
            v1.b.q(parcel, 9, F(), i7, false);
            v1.b.b(parcel, iA);
        }
    }

    public interface a {
        Object d(Object obj);
    }

    private static void E(StringBuilder sb, Field field, Object obj) {
        int i7 = field.f1157b;
        if (i7 == 11) {
            sb.append(((FastJsonResponse) field.f1163h.cast(obj)).toString());
        } else {
            if (i7 != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(x1.g.a((String) obj));
            sb.append("\"");
        }
    }

    protected static Object F(Field field, Object obj) {
        return field.f1166k != null ? field.d(obj) : obj;
    }

    protected Object A(Field field) {
        String str = field.f1161f;
        if (field.f1163h == null) {
            return B(str);
        }
        g.n(B(str) == null, "Concrete field shouldn't be value object: %s", field.f1161f);
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(strSubstring).length() + 4);
            sb.append("get");
            sb.append(upperCase);
            sb.append(strSubstring);
            return getClass().getMethod(sb.toString(), null).invoke(this, null);
        } catch (Exception e8) {
            throw new RuntimeException(e8);
        }
    }

    protected abstract Object B(String str);

    protected boolean C(Field field) {
        if (field.f1159d != 11) {
            return D(field.f1161f);
        }
        if (field.f1160e) {
            throw new UnsupportedOperationException("Concrete type arrays not supported");
        }
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected abstract boolean D(String str);

    public abstract Map d();

    public String toString() {
        Map mapD = d();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapD.keySet()) {
            Field field = (Field) mapD.get(str);
            if (C(field)) {
                Object objF = F(field, A(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objF != null) {
                    switch (field.f1159d) {
                        case 8:
                            sb.append("\"");
                            sb.append(x1.b.a((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(x1.b.b((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 10:
                            h.a(sb, (HashMap) objF);
                            break;
                        default:
                            if (field.f1158c) {
                                ArrayList arrayList = (ArrayList) objF;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    if (i7 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i7);
                                    if (obj != null) {
                                        E(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                E(sb, field, objF);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
