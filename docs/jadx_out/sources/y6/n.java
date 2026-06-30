package y6;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class n extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final x6.d f13227e = new x6.d("UNIX", "yyyy-MM-dd HH:mm", null, null, null, null);

    public n() {
        this(null);
    }

    @Override // x6.i, x6.h
    public List c(List list) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (((String) listIterator.next()).matches("^total \\d+$")) {
                listIterator.remove();
            }
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007e  */
    @Override // x6.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public x6.g d(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y6.n.d(java.lang.String):x6.g");
    }

    @Override // y6.b
    protected x6.d h() {
        return new x6.d("UNIX", "MMM d yyyy", "MMM d HH:mm", null, null, null);
    }

    public n(x6.d dVar) {
        super("([bcdelfmpSs-])(((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-]))((r|-)(w|-)([xsStTL-])))\\+?\\s*(\\d+)\\s+(?:(\\S+(?:\\s\\S+)*?)\\s+)?(?:(\\S+(?:\\s\\S+)*)\\s+)?(\\d+(?:,\\s*\\d+)?)\\s+((?:\\d+[-/]\\d+[-/]\\d+)|(?:\\S{3}\\s+\\d{1,2})|(?:\\d{1,2}\\s+\\S{3}))\\s+(\\d+(?::\\d+)?)\\s+(\\S*)(\\s*.*)");
        a(dVar);
    }
}
