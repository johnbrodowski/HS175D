package y6;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f13217a = Pattern.compile("(\\p{javaJavaIdentifierStart}(\\p{javaJavaIdentifierPart})*\\.)+\\p{javaJavaIdentifierStart}(\\p{javaJavaIdentifierPart})*");

    private x6.h c(String str, x6.d dVar) {
        x6.h hVarE;
        if (f13217a.matcher(str).matches()) {
            try {
                Class<?> cls = Class.forName(str);
                try {
                    hVarE = (x6.h) cls.newInstance();
                } catch (ClassCastException e8) {
                    throw new l(cls.getName() + " does not implement the interface org.apache.commons.net.ftp.FTPFileEntryParser.", e8);
                } catch (Exception e9) {
                    throw new l("Error initializing parser", e9);
                } catch (ExceptionInInitializerError e10) {
                    throw new l("Error initializing parser", e10);
                }
            } catch (ClassNotFoundException unused) {
                hVarE = null;
            }
        } else {
            hVarE = null;
        }
        if (hVarE == null) {
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            if (upperCase.indexOf("UNIX") >= 0) {
                hVarE = new n(dVar);
            } else if (upperCase.indexOf("VMS") >= 0) {
                hVarE = new p(dVar);
            } else if (upperCase.indexOf("WINDOWS") >= 0) {
                hVarE = d(dVar);
            } else if (upperCase.indexOf("OS/2") >= 0) {
                hVarE = new j(dVar);
            } else if (upperCase.indexOf("OS/400") >= 0 || upperCase.indexOf("AS/400") >= 0) {
                hVarE = e(dVar);
            } else if (upperCase.indexOf("MVS") >= 0) {
                hVarE = new g();
            } else if (upperCase.indexOf("NETWARE") >= 0) {
                hVarE = new i(dVar);
            } else {
                if (upperCase.indexOf("TYPE: L8") < 0) {
                    throw new l("Unknown parser type: " + str);
                }
                hVarE = new n(dVar);
            }
        }
        if (hVarE instanceof x6.a) {
            ((x6.a) hVarE).a(dVar);
        }
        return hVarE;
    }

    private x6.h d(x6.d dVar) {
        return (dVar == null || !"WINDOWS".equals(dVar.e())) ? new a(new x6.h[]{new h(dVar), new n(dVar)}) : new h(dVar);
    }

    private x6.h e(x6.d dVar) {
        return (dVar == null || !"OS/400".equals(dVar.e())) ? new a(new x6.h[]{new k(dVar), new n(dVar)}) : new k(dVar);
    }

    @Override // y6.d
    public x6.h a(x6.d dVar) {
        return c(dVar.e(), dVar);
    }

    @Override // y6.d
    public x6.h b(String str) {
        if (str != null) {
            return c(str, null);
        }
        throw new l("Parser key cannot be null");
    }
}
