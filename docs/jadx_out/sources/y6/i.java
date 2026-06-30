package y6;

import androidx.exifinterface.media.ExifInterface;
import java.text.ParseException;

/* JADX INFO: loaded from: classes.dex */
public class i extends b {
    public i(x6.d dVar) {
        super("(d|-){1}\\s+\\[(.*)\\]\\s+(\\S+)\\s+(\\d+)\\s+(\\S+\\s+\\S+\\s+((\\d+:\\d+)|(\\d{4})))\\s+(.*)");
        a(dVar);
    }

    @Override // x6.h
    public x6.g d(String str) {
        x6.g gVar = new x6.g();
        if (!f(str)) {
            return null;
        }
        String strE = e(1);
        String strE2 = e(2);
        String strE3 = e(3);
        String strE4 = e(4);
        String strE5 = e(5);
        String strE6 = e(9);
        try {
            gVar.m(super.i(strE5));
        } catch (ParseException unused) {
        }
        if (strE.trim().equals("d")) {
            gVar.n(1);
        } else {
            gVar.n(0);
        }
        gVar.o(strE3);
        gVar.i(strE6.trim());
        gVar.l(Long.parseLong(strE4.trim()));
        if (strE2.indexOf("R") != -1) {
            gVar.j(0, 0, true);
        }
        if (strE2.indexOf(ExifInterface.LONGITUDE_WEST) != -1) {
            gVar.j(0, 1, true);
        }
        return gVar;
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("NETWARE", "MMM dd yyyy", "MMM dd HH:mm", null, null, null);
    }
}
