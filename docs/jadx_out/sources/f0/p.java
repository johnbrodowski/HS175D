package f0;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public enum p {
    json,
    javascript,
    minimal;


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Pattern f7974d = Pattern.compile("^[a-zA-Z_$][a-zA-Z_$0-9]*$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Pattern f7975e = Pattern.compile("^[^\":,}/ ][^:]*$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Pattern f7976f = Pattern.compile("^[^\":,{\\[\\]/ ][^}\\],]*$");

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(java.lang.String r5) {
        /*
            r4 = this;
            f0.f0 r0 = new f0.f0
            r0.<init>(r5)
            r1 = 92
            java.lang.String r2 = "\\\\"
            f0.f0 r1 = r0.B(r1, r2)
            r2 = 13
            java.lang.String r3 = "\\r"
            f0.f0 r1 = r1.B(r2, r3)
            r2 = 10
            java.lang.String r3 = "\\n"
            f0.f0 r1 = r1.B(r2, r3)
            r2 = 9
            java.lang.String r3 = "\\t"
            r1.B(r2, r3)
            int r1 = r4.ordinal()
            r2 = 1
            if (r1 == r2) goto L50
            r2 = 2
            if (r1 == r2) goto L2f
            goto L61
        L2f:
            java.lang.String r1 = "//"
            boolean r1 = r5.contains(r1)
            if (r1 != 0) goto L50
            java.lang.String r1 = "/*"
            boolean r5 = r5.contains(r1)
            if (r5 != 0) goto L50
            java.util.regex.Pattern r5 = f0.p.f7975e
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r5 = r5.matches()
            if (r5 == 0) goto L50
            java.lang.String r5 = r0.toString()
            return r5
        L50:
            java.util.regex.Pattern r5 = f0.p.f7974d
            java.util.regex.Matcher r5 = r5.matcher(r0)
            boolean r5 = r5.matches()
            if (r5 == 0) goto L61
            java.lang.String r5 = r0.toString()
            return r5
        L61:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r1 = 34
            r5.append(r1)
            java.lang.String r2 = "\\\""
            f0.f0 r0 = r0.B(r1, r2)
            java.lang.String r0 = r0.toString()
            r5.append(r0)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.p.b(java.lang.String):java.lang.String");
    }

    public String c(Object obj) {
        int length;
        if (obj == null) {
            return "null";
        }
        String string = obj.toString();
        if ((obj instanceof Number) || (obj instanceof Boolean)) {
            return string;
        }
        f0 f0Var = new f0(string);
        f0Var.B('\\', "\\\\").B('\r', "\\r").B('\n', "\\n").B('\t', "\\t");
        if (this == minimal && !string.equals("true") && !string.equals("false") && !string.equals("null") && !string.contains("//") && !string.contains("/*") && (length = f0Var.length()) > 0 && f0Var.charAt(length - 1) != ' ' && f7976f.matcher(f0Var).matches()) {
            return f0Var.toString();
        }
        return '\"' + f0Var.B('\"', "\\\"").toString() + '\"';
    }
}
