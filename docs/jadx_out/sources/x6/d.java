package x6;

import java.text.DateFormatSymbols;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f13033h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f13036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f13038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f13039f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f13040g;

    static {
        TreeMap treeMap = new TreeMap();
        f13033h = treeMap;
        treeMap.put("en", Locale.ENGLISH);
        treeMap.put("de", Locale.GERMAN);
        treeMap.put("it", Locale.ITALIAN);
        treeMap.put("es", new Locale("es", "", ""));
        treeMap.put("pt", new Locale("pt", "", ""));
        treeMap.put("da", new Locale("da", "", ""));
        treeMap.put("sv", new Locale("sv", "", ""));
        treeMap.put("no", new Locale("no", "", ""));
        treeMap.put("nl", new Locale("nl", "", ""));
        treeMap.put("ro", new Locale("ro", "", ""));
        treeMap.put("sq", new Locale("sq", "", ""));
        treeMap.put("sh", new Locale("sh", "", ""));
        treeMap.put("sk", new Locale("sk", "", ""));
        treeMap.put("sl", new Locale("sl", "", ""));
        treeMap.put("fr", "jan|fév|mar|avr|mai|jun|jui|aoû|sep|oct|nov|déc");
    }

    public d(String str) {
        this.f13035b = null;
        this.f13036c = null;
        this.f13037d = true;
        this.f13038e = null;
        this.f13039f = null;
        this.f13040g = null;
        this.f13034a = str;
    }

    public static DateFormatSymbols a(String str) {
        String[] strArrM = m(str);
        DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(Locale.US);
        dateFormatSymbols.setShortMonths(strArrM);
        return dateFormatSymbols;
    }

    public static DateFormatSymbols i(String str) {
        Object obj = f13033h.get(str);
        if (obj != null) {
            if (obj instanceof Locale) {
                return new DateFormatSymbols((Locale) obj);
            }
            if (obj instanceof String) {
                return a((String) obj);
            }
        }
        return new DateFormatSymbols(Locale.US);
    }

    private static String[] m(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "|");
        if (12 != stringTokenizer.countTokens()) {
            throw new IllegalArgumentException("expecting a pipe-delimited string containing 12 tokens");
        }
        String[] strArr = new String[13];
        int i7 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            strArr[i7] = stringTokenizer.nextToken();
            i7++;
        }
        strArr[i7] = "";
        return strArr;
    }

    public String b() {
        return this.f13035b;
    }

    public String c() {
        return this.f13036c;
    }

    public String d() {
        return this.f13038e;
    }

    public String e() {
        return this.f13034a;
    }

    public String f() {
        return this.f13040g;
    }

    public String g() {
        return this.f13039f;
    }

    public boolean h() {
        return this.f13037d;
    }

    public void j(String str) {
        this.f13035b = str;
    }

    public void k(String str) {
        this.f13036c = str;
    }

    public void l(String str) {
        this.f13038e = str;
    }

    public d(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str);
        this.f13035b = str2;
        this.f13036c = str3;
        this.f13038e = str4;
        this.f13039f = str5;
        this.f13040g = str6;
    }
}
