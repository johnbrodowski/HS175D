package k3;

import com.hy.hs_fly2.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public enum l {
    AUTO(R.string.auto, null),
    CHINESE_SIMPLE(R.string.l_chinese_simple, Locale.SIMPLIFIED_CHINESE),
    ENGLISH(R.string.l_english, Locale.ENGLISH),
    DEUTSCH(R.string.l_deutsch, Locale.GERMAN),
    JANPANESE(R.string.l_janpanese, Locale.JAPANESE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Locale f8750b;

    l(int i7, Locale locale) {
        this.f8749a = i7;
        this.f8750b = locale;
    }

    public Locale b() {
        return this.f8750b;
    }

    public int c() {
        return this.f8749a;
    }
}
