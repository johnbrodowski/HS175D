package y6;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends x6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Pattern f13224a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MatchResult f13225b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Matcher f13226c = null;

    public m(String str) {
        g(str);
    }

    public String e(int i7) {
        MatchResult matchResult = this.f13225b;
        if (matchResult == null) {
            return null;
        }
        return matchResult.group(i7);
    }

    public boolean f(String str) {
        this.f13225b = null;
        Matcher matcher = this.f13224a.matcher(str);
        this.f13226c = matcher;
        if (matcher.matches()) {
            this.f13225b = this.f13226c.toMatchResult();
        }
        return this.f13225b != null;
    }

    public boolean g(String str) {
        try {
            Pattern patternCompile = Pattern.compile(str);
            this.f13224a = patternCompile;
            return patternCompile != null;
        } catch (PatternSyntaxException unused) {
            throw new IllegalArgumentException("Unparseable regex supplied: " + str);
        }
    }
}
