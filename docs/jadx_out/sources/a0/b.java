package a0;

import com.badlogic.gdx.math.Matrix4;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final i[] f32d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final float[] f33e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i f34f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e[] f35a = new e[6];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i[] f36b = {new i(), new i(), new i(), new i(), new i(), new i(), new i(), new i()};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final float[] f37c = new float[24];

    static {
        i[] iVarArr = {new i(-1.0f, -1.0f, -1.0f), new i(1.0f, -1.0f, -1.0f), new i(1.0f, 1.0f, -1.0f), new i(-1.0f, 1.0f, -1.0f), new i(-1.0f, -1.0f, 1.0f), new i(1.0f, -1.0f, 1.0f), new i(1.0f, 1.0f, 1.0f), new i(-1.0f, 1.0f, 1.0f)};
        f32d = iVarArr;
        f33e = new float[24];
        int i7 = 0;
        for (i iVar : iVarArr) {
            float[] fArr = f33e;
            fArr[i7] = iVar.f62a;
            int i8 = i7 + 2;
            fArr[i7 + 1] = iVar.f63b;
            i7 += 3;
            fArr[i8] = iVar.f64c;
        }
        f34f = new i();
    }

    public b() {
        for (int i7 = 0; i7 < 6; i7++) {
            this.f35a[i7] = new e(new i(), 0.0f);
        }
    }

    public void a(Matrix4 matrix4) {
        float[] fArr = f33e;
        System.arraycopy(fArr, 0, this.f37c, 0, fArr.length);
        Matrix4.prj(matrix4.f712a, this.f37c, 0, 8, 3);
        int i7 = 0;
        for (int i8 = 0; i8 < 8; i8++) {
            i iVar = this.f36b[i8];
            float[] fArr2 = this.f37c;
            iVar.f62a = fArr2[i7];
            int i9 = i7 + 2;
            iVar.f63b = fArr2[i7 + 1];
            i7 += 3;
            iVar.f64c = fArr2[i9];
        }
        e eVar = this.f35a[0];
        i[] iVarArr = this.f36b;
        eVar.a(iVarArr[1], iVarArr[0], iVarArr[2]);
        e eVar2 = this.f35a[1];
        i[] iVarArr2 = this.f36b;
        eVar2.a(iVarArr2[4], iVarArr2[5], iVarArr2[7]);
        e eVar3 = this.f35a[2];
        i[] iVarArr3 = this.f36b;
        eVar3.a(iVarArr3[0], iVarArr3[4], iVarArr3[3]);
        e eVar4 = this.f35a[3];
        i[] iVarArr4 = this.f36b;
        eVar4.a(iVarArr4[5], iVarArr4[1], iVarArr4[6]);
        e eVar5 = this.f35a[4];
        i[] iVarArr5 = this.f36b;
        eVar5.a(iVarArr5[2], iVarArr5[3], iVarArr5[6]);
        e eVar6 = this.f35a[5];
        i[] iVarArr6 = this.f36b;
        eVar6.a(iVarArr6[4], iVarArr6[0], iVarArr6[1]);
    }
}
