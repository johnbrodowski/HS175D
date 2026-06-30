package v6;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12521b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Pattern f12522a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    private static final class b implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f12523c = new a(null);
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12525b;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
                this();
            }
        }

        public b(String pattern, int i7) {
            kotlin.jvm.internal.j.e(pattern, "pattern");
            this.f12524a = pattern;
            this.f12525b = i7;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.f12524a, this.f12525b);
            kotlin.jvm.internal.j.d(patternCompile, "compile(pattern, flags)");
            return new f(patternCompile);
        }
    }

    public f(Pattern nativePattern) {
        kotlin.jvm.internal.j.e(nativePattern, "nativePattern");
        this.f12522a = nativePattern;
    }

    private final Object writeReplace() {
        String strPattern = this.f12522a.pattern();
        kotlin.jvm.internal.j.d(strPattern, "nativePattern.pattern()");
        return new b(strPattern, this.f12522a.flags());
    }

    public final boolean a(CharSequence input) {
        kotlin.jvm.internal.j.e(input, "input");
        return this.f12522a.matcher(input).matches();
    }

    public final String b(CharSequence input, String replacement) {
        kotlin.jvm.internal.j.e(input, "input");
        kotlin.jvm.internal.j.e(replacement, "replacement");
        String strReplaceAll = this.f12522a.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.j.d(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public String toString() {
        String string = this.f12522a.toString();
        kotlin.jvm.internal.j.d(string, "nativePattern.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f(String pattern) {
        kotlin.jvm.internal.j.e(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.j.d(patternCompile, "compile(pattern)");
        this(patternCompile);
    }
}
