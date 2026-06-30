package k0;

import android.util.Log;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f8701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f8702c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f8700a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8703d = 0;

    private boolean b() {
        return this.f8702c.f8688b != 0;
    }

    private int d() {
        try {
            return this.f8701b.get() & 255;
        } catch (Exception unused) {
            this.f8702c.f8688b = 1;
            return 0;
        }
    }

    private void e() {
        this.f8702c.f8690d.f8676a = n();
        this.f8702c.f8690d.f8677b = n();
        this.f8702c.f8690d.f8678c = n();
        this.f8702c.f8690d.f8679d = n();
        int iD = d();
        boolean z7 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f8702c.f8690d;
        bVar.f8680e = (iD & 64) != 0;
        if (z7) {
            bVar.f8686k = g(iPow);
        } else {
            bVar.f8686k = null;
        }
        this.f8702c.f8690d.f8685j = this.f8701b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f8702c;
        cVar.f8689c++;
        cVar.f8691e.add(cVar.f8690d);
    }

    private int f() {
        int iD = d();
        this.f8703d = iD;
        int i7 = 0;
        if (iD > 0) {
            int i8 = 0;
            while (true) {
                try {
                    i8 = this.f8703d;
                    if (i7 >= i8) {
                        break;
                    }
                    i8 -= i7;
                    this.f8701b.get(this.f8700a, i7, i8);
                    i7 += i8;
                } catch (Exception e8) {
                    if (Log.isLoggable("GifHeaderParser", 3)) {
                        Log.d("GifHeaderParser", "Error Reading Block n: " + i7 + " count: " + i8 + " blockSize: " + this.f8703d, e8);
                    }
                    this.f8702c.f8688b = 1;
                }
            }
        }
        return i7;
    }

    private int[] g(int i7) {
        byte[] bArr = new byte[i7 * 3];
        int[] iArr = null;
        try {
            this.f8701b.get(bArr);
            iArr = new int[256];
            int i8 = 0;
            int i9 = 0;
            while (i8 < i7) {
                int i10 = bArr[i9] & 255;
                int i11 = i9 + 2;
                int i12 = bArr[i9 + 1] & 255;
                i9 += 3;
                int i13 = i8 + 1;
                iArr[i8] = (i12 << 8) | (i10 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i11] & 255);
                i8 = i13;
            }
        } catch (BufferUnderflowException e8) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e8);
            }
            this.f8702c.f8688b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i7) {
        boolean z7 = false;
        while (!z7 && !b() && this.f8702c.f8689c <= i7) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f8702c.f8690d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    String str = "";
                    for (int i8 = 0; i8 < 11; i8++) {
                        str = str + ((char) this.f8700a[i8]);
                    }
                    if (str.equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f8702c;
                if (cVar.f8690d == null) {
                    cVar.f8690d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f8702c.f8688b = 1;
            } else {
                z7 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f8702c.f8690d;
        int i7 = (iD & 28) >> 2;
        bVar.f8682g = i7;
        if (i7 == 0) {
            bVar.f8682g = 1;
        }
        bVar.f8681f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f8702c.f8690d;
        bVar2.f8684i = iN * 10;
        bVar2.f8683h = d();
        d();
    }

    private void k() {
        String str = "";
        for (int i7 = 0; i7 < 6; i7++) {
            str = str + ((char) d());
        }
        if (!str.startsWith("GIF")) {
            this.f8702c.f8688b = 1;
            return;
        }
        l();
        if (!this.f8702c.f8694h || b()) {
            return;
        }
        c cVar = this.f8702c;
        cVar.f8687a = g(cVar.f8695i);
        c cVar2 = this.f8702c;
        cVar2.f8698l = cVar2.f8687a[cVar2.f8696j];
    }

    private void l() {
        this.f8702c.f8692f = n();
        this.f8702c.f8693g = n();
        int iD = d();
        c cVar = this.f8702c;
        cVar.f8694h = (iD & 128) != 0;
        cVar.f8695i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f8702c.f8696j = d();
        this.f8702c.f8697k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f8700a;
            if (bArr[0] == 1) {
                this.f8702c.f8699m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f8703d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f8701b.getShort();
    }

    private void o() {
        this.f8701b = null;
        Arrays.fill(this.f8700a, (byte) 0);
        this.f8702c = new c();
        this.f8703d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f8701b.position(Math.min(this.f8701b.position() + iD, this.f8701b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f8701b = null;
        this.f8702c = null;
    }

    public c c() {
        if (this.f8701b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f8702c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f8702c;
            if (cVar.f8689c < 0) {
                cVar.f8688b = 1;
            }
        }
        return this.f8702c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f8701b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f8701b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
