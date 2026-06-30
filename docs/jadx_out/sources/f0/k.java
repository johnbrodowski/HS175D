package f0;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Locale f7903e = new Locale("", "", "");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f7904f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f7905g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f7906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Locale f7907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f7908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g0 f7909d;

    private static boolean a(m.a aVar) {
        try {
            aVar.m().close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static k b(m.a aVar, Locale locale) {
        return c(aVar, locale, "UTF-8");
    }

    private static k c(m.a aVar, Locale locale, String str) {
        k kVarI;
        k kVar = null;
        if (aVar == null || locale == null || str == null) {
            throw null;
        }
        Locale localeE = locale;
        do {
            List listD = d(localeE);
            kVarI = i(aVar, str, listD, 0, kVar);
            if (kVarI == null) {
                localeE = e(localeE);
            } else {
                Locale localeF = kVarI.f();
                boolean zEquals = localeF.equals(f7903e);
                if (!zEquals || localeF.equals(locale) || (listD.size() == 1 && localeF.equals(listD.get(0)))) {
                    break;
                }
                if (zEquals && kVar == null) {
                    kVar = kVarI;
                }
                localeE = e(localeE);
            }
        } while (localeE != null);
        if (kVarI != null) {
            return kVarI;
        }
        if (kVar != null) {
            return kVar;
        }
        throw new MissingResourceException("Can't find bundle for base file handle " + aVar.j() + ", locale " + locale, aVar + "_" + locale, "");
    }

    private static List d(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        String variant = locale.getVariant();
        ArrayList arrayList = new ArrayList(4);
        if (variant.length() > 0) {
            arrayList.add(locale);
        }
        if (country.length() > 0) {
            arrayList.add(arrayList.isEmpty() ? locale : new Locale(language, country));
        }
        if (language.length() > 0) {
            if (!arrayList.isEmpty()) {
                locale = new Locale(language);
            }
            arrayList.add(locale);
        }
        arrayList.add(f7903e);
        return arrayList;
    }

    private static Locale e(Locale locale) {
        Locale locale2 = Locale.getDefault();
        if (locale.equals(locale2)) {
            return null;
        }
        return locale2;
    }

    private static k h(m.a aVar, String str, Locale locale) {
        k kVar;
        Reader readerR = null;
        try {
            try {
                m.a aVarK = k(aVar, locale);
                if (a(aVarK)) {
                    kVar = new k();
                    readerR = aVarK.r(str);
                    kVar.g(readerR);
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    kVar.j(locale);
                }
                return kVar;
            } catch (IOException e8) {
                throw new j(e8);
            }
        } finally {
            e0.a(readerR);
        }
    }

    private static k i(m.a aVar, String str, List list, int i7, k kVar) {
        k kVarI;
        Locale locale = (Locale) list.get(i7);
        if (i7 != list.size() - 1) {
            kVarI = i(aVar, str, list, i7 + 1, kVar);
        } else {
            if (kVar != null && locale.equals(f7903e)) {
                return kVar;
            }
            kVarI = null;
        }
        k kVarH = h(aVar, str, locale);
        if (kVarH == null) {
            return kVarI;
        }
        kVarH.f7906a = kVarI;
        return kVarH;
    }

    private void j(Locale locale) {
        this.f7907b = locale;
        this.f7909d = new g0(locale, !f7904f);
    }

    private static m.a k(m.a aVar, Locale locale) {
        f0 f0Var = new f0(aVar.g());
        if (!locale.equals(f7903e)) {
            String language = locale.getLanguage();
            String country = locale.getCountry();
            String variant = locale.getVariant();
            boolean zEquals = "".equals(language);
            boolean zEquals2 = "".equals(country);
            boolean zEquals3 = "".equals(variant);
            if (!zEquals || !zEquals2 || !zEquals3) {
                f0Var.append('_');
                if (!zEquals3) {
                    f0Var.n(language).append('_').n(country).append('_').n(variant);
                } else if (zEquals2) {
                    f0Var.n(language);
                } else {
                    f0Var.n(language).append('_').n(country);
                }
            }
        }
        return aVar.s(f0Var.n(".properties").toString());
    }

    public Locale f() {
        return this.f7907b;
    }

    protected void g(Reader reader) throws IOException {
        t tVar = new t();
        this.f7908c = tVar;
        x.a(tVar, reader);
    }
}
