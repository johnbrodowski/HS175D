package y6;

import java.io.BufferedReader;
import java.io.IOException;
import java.text.ParseException;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes.dex */
public abstract class o extends b {
    public o() {
        this(null);
    }

    @Override // x6.i, x6.h
    public String b(BufferedReader bufferedReader) throws IOException {
        String line = bufferedReader.readLine();
        StringBuilder sb = new StringBuilder();
        while (line != null) {
            if (line.startsWith("Directory") || line.startsWith("Total")) {
                line = bufferedReader.readLine();
            } else {
                sb.append(line);
                if (line.trim().endsWith(")")) {
                    break;
                }
                line = bufferedReader.readLine();
            }
        }
        if (sb.length() == 0) {
            return null;
        }
        return sb.toString();
    }

    @Override // x6.h
    public x6.g d(String str) {
        String strNextToken;
        String strNextToken2 = null;
        if (!f(str)) {
            return null;
        }
        x6.g gVar = new x6.g();
        gVar.k(str);
        String strE = e(1);
        String strE2 = e(2);
        String str2 = e(3) + " " + e(4);
        String strE3 = e(5);
        String[] strArr = {e(9), e(10), e(11)};
        try {
            gVar.m(super.i(str2));
        } catch (ParseException unused) {
        }
        StringTokenizer stringTokenizer = new StringTokenizer(strE3, ",");
        int iCountTokens = stringTokenizer.countTokens();
        if (iCountTokens == 1) {
            strNextToken = stringTokenizer.nextToken();
        } else if (iCountTokens != 2) {
            strNextToken = null;
        } else {
            strNextToken2 = stringTokenizer.nextToken();
            strNextToken = stringTokenizer.nextToken();
        }
        if (strE.lastIndexOf(".DIR") != -1) {
            gVar.n(1);
        } else {
            gVar.n(0);
        }
        if (j()) {
            gVar.i(strE);
        } else {
            gVar.i(strE.substring(0, strE.lastIndexOf(";")));
        }
        gVar.l(Long.parseLong(strE2) * 512);
        gVar.f(strNextToken2);
        gVar.o(strNextToken);
        for (int i7 = 0; i7 < 3; i7++) {
            String str3 = strArr[i7];
            gVar.j(i7, 0, str3.indexOf(82) >= 0);
            gVar.j(i7, 1, str3.indexOf(87) >= 0);
            gVar.j(i7, 2, str3.indexOf(69) >= 0);
        }
        return gVar;
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("VMS", "d-MMM-yyyy HH:mm:ss", null, null, null, null);
    }

    protected abstract boolean j();

    public o(x6.d dVar) {
        super("(.*;[0-9]+)\\s*(\\d+)/\\d+\\s*(\\S+)\\s+(\\S+)\\s+\\[(([0-9$A-Za-z_]+)|([0-9$A-Za-z_]+),([0-9$a-zA-Z_]+))\\]?\\s*\\([a-zA-Z]*,([a-zA-Z]*),([a-zA-Z]*),([a-zA-Z]*)\\)");
        a(dVar);
    }
}
