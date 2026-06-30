package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import u1.g;
import v1.a;
import x1.h;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Parcel f1168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1169c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zak f1170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1173g;

    SafeParcelResponse(int i7, Parcel parcel, zak zakVar) {
        this.f1167a = i7;
        this.f1168b = (Parcel) g.j(parcel);
        this.f1170d = zakVar;
        if (zakVar == null) {
            this.f1171e = null;
        } else {
            this.f1171e = zakVar.B();
        }
        this.f1172f = 2;
    }

    private static void G(StringBuilder sb, int i7, Object obj) {
        switch (i7) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                return;
            case 7:
                sb.append("\"");
                sb.append(x1.g.a(obj.toString()));
                sb.append("\"");
                return;
            case 8:
                sb.append("\"");
                sb.append(x1.b.a((byte[]) obj));
                sb.append("\"");
                return;
            case 9:
                sb.append("\"");
                sb.append(x1.b.b((byte[]) obj));
                sb.append("\"");
                return;
            case 10:
                h.a(sb, (HashMap) obj);
                return;
            case 11:
                throw new IllegalArgumentException("Method does not accept concrete type.");
            default:
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unknown type = ");
                sb2.append(i7);
                throw new IllegalArgumentException(sb2.toString());
        }
    }

    private final void H(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).A(), entry);
        }
        sb.append('{');
        int I = v1.a.I(parcel);
        boolean z7 = false;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(v1.a.u(iA));
            if (entry2 != null) {
                if (z7) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.E()) {
                    switch (field.f1159d) {
                        case 0:
                            I(sb, field, FastJsonResponse.F(field, Integer.valueOf(v1.a.C(parcel, iA))));
                            break;
                        case 1:
                            I(sb, field, FastJsonResponse.F(field, v1.a.c(parcel, iA)));
                            break;
                        case 2:
                            I(sb, field, FastJsonResponse.F(field, Long.valueOf(v1.a.F(parcel, iA))));
                            break;
                        case 3:
                            I(sb, field, FastJsonResponse.F(field, Float.valueOf(v1.a.y(parcel, iA))));
                            break;
                        case 4:
                            I(sb, field, FastJsonResponse.F(field, Double.valueOf(v1.a.x(parcel, iA))));
                            break;
                        case 5:
                            I(sb, field, FastJsonResponse.F(field, v1.a.a(parcel, iA)));
                            break;
                        case 6:
                            I(sb, field, FastJsonResponse.F(field, Boolean.valueOf(v1.a.v(parcel, iA))));
                            break;
                        case 7:
                            I(sb, field, FastJsonResponse.F(field, v1.a.o(parcel, iA)));
                            break;
                        case 8:
                        case 9:
                            I(sb, field, FastJsonResponse.F(field, v1.a.g(parcel, iA)));
                            break;
                        case 10:
                            Bundle bundleF = v1.a.f(parcel, iA);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleF.keySet()) {
                                map2.put(str2, bundleF.getString(str2));
                            }
                            I(sb, field, FastJsonResponse.F(field, map2));
                            break;
                        case 11:
                            throw new IllegalArgumentException("Method does not accept concrete type.");
                        default:
                            int i7 = field.f1159d;
                            StringBuilder sb2 = new StringBuilder(36);
                            sb2.append("Unknown field out type = ");
                            sb2.append(i7);
                            throw new IllegalArgumentException(sb2.toString());
                    }
                } else if (field.f1160e) {
                    sb.append("[");
                    switch (field.f1159d) {
                        case 0:
                            x1.a.d(sb, v1.a.j(parcel, iA));
                            break;
                        case 1:
                            x1.a.f(sb, v1.a.d(parcel, iA));
                            break;
                        case 2:
                            x1.a.e(sb, v1.a.k(parcel, iA));
                            break;
                        case 3:
                            x1.a.c(sb, v1.a.i(parcel, iA));
                            break;
                        case 4:
                            x1.a.b(sb, v1.a.h(parcel, iA));
                            break;
                        case 5:
                            x1.a.f(sb, v1.a.b(parcel, iA));
                            break;
                        case 6:
                            x1.a.g(sb, v1.a.e(parcel, iA));
                            break;
                        case 7:
                            x1.a.h(sb, v1.a.p(parcel, iA));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            Parcel[] parcelArrM = v1.a.m(parcel, iA);
                            int length = parcelArrM.length;
                            for (int i8 = 0; i8 < length; i8++) {
                                if (i8 > 0) {
                                    sb.append(",");
                                }
                                parcelArrM[i8].setDataPosition(0);
                                H(sb, field.G(), parcelArrM[i8]);
                            }
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out.");
                    }
                    sb.append("]");
                } else {
                    switch (field.f1159d) {
                        case 0:
                            sb.append(v1.a.C(parcel, iA));
                            break;
                        case 1:
                            sb.append(v1.a.c(parcel, iA));
                            break;
                        case 2:
                            sb.append(v1.a.F(parcel, iA));
                            break;
                        case 3:
                            sb.append(v1.a.y(parcel, iA));
                            break;
                        case 4:
                            sb.append(v1.a.x(parcel, iA));
                            break;
                        case 5:
                            sb.append(v1.a.a(parcel, iA));
                            break;
                        case 6:
                            sb.append(v1.a.v(parcel, iA));
                            break;
                        case 7:
                            String strO = v1.a.o(parcel, iA);
                            sb.append("\"");
                            sb.append(x1.g.a(strO));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrG = v1.a.g(parcel, iA);
                            sb.append("\"");
                            sb.append(x1.b.a(bArrG));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrG2 = v1.a.g(parcel, iA);
                            sb.append("\"");
                            sb.append(x1.b.b(bArrG2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleF2 = v1.a.f(parcel, iA);
                            Set<String> setKeySet = bundleF2.keySet();
                            setKeySet.size();
                            sb.append("{");
                            boolean z8 = true;
                            for (String str3 : setKeySet) {
                                if (!z8) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\"");
                                sb.append(":");
                                sb.append("\"");
                                sb.append(x1.g.a(bundleF2.getString(str3)));
                                sb.append("\"");
                                z8 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel parcelL = v1.a.l(parcel, iA);
                            parcelL.setDataPosition(0);
                            H(sb, field.G(), parcelL);
                            break;
                        default:
                            throw new IllegalStateException("Unknown field type out");
                    }
                }
                z7 = true;
            }
        }
        if (parcel.dataPosition() == I) {
            sb.append('}');
            return;
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("Overread allowed size end=");
        sb3.append(I);
        throw new a.C0159a(sb3.toString(), parcel);
    }

    private final void I(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.f1158c) {
            G(sb, field.f1157b, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (i7 != 0) {
                sb.append(",");
            }
            G(sb, field.f1157b, arrayList.get(i7));
        }
        sb.append("]");
    }

    private final Parcel J() {
        int i7 = this.f1172f;
        if (i7 != 0) {
            if (i7 == 1) {
            }
            return this.f1168b;
        }
        this.f1173g = v1.b.a(this.f1168b);
        v1.b.b(this.f1168b, this.f1173g);
        this.f1172f = 2;
        return this.f1168b;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public Object B(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public boolean D(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Map d() {
        zak zakVar = this.f1170d;
        if (zakVar == null) {
            return null;
        }
        return zakVar.C(this.f1171e);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public String toString() {
        g.k(this.f1170d, "Cannot convert to JSON on client side.");
        Parcel parcelJ = J();
        parcelJ.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        H(sb, this.f1170d.C(this.f1171e), parcelJ);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        zak zakVar;
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1167a);
        v1.b.p(parcel, 2, J(), false);
        int i8 = this.f1169c;
        if (i8 == 0) {
            zakVar = null;
        } else {
            if (i8 != 1 && i8 != 2) {
                int i9 = this.f1169c;
                StringBuilder sb = new StringBuilder(34);
                sb.append("Invalid creation type: ");
                sb.append(i9);
                throw new IllegalStateException(sb.toString());
            }
            zakVar = this.f1170d;
        }
        v1.b.q(parcel, 3, zakVar, i7, false);
        v1.b.b(parcel, iA);
    }
}
