package u6;

import h6.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends h {

    public static final class a implements Iterable, r6.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f12332a;

        public a(c cVar) {
            this.f12332a = cVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f12332a.iterator();
        }
    }

    public static Iterable a(c cVar) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        return new a(cVar);
    }

    public static c b(c cVar, int i7) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        if (i7 >= 0) {
            return i7 == 0 ? cVar : cVar instanceof b ? ((b) cVar).a(i7) : new u6.a(cVar, i7);
        }
        throw new IllegalArgumentException(("Requested element count " + i7 + " is less than zero.").toString());
    }

    public static final Appendable c(c cVar, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) throws IOException {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        kotlin.jvm.internal.j.e(buffer, "buffer");
        kotlin.jvm.internal.j.e(separator, "separator");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        kotlin.jvm.internal.j.e(postfix, "postfix");
        kotlin.jvm.internal.j.e(truncated, "truncated");
        buffer.append(prefix);
        int i8 = 0;
        for (Object obj : cVar) {
            i8++;
            if (i8 > 1) {
                buffer.append(separator);
            }
            if (i7 >= 0 && i8 > i7) {
                break;
            }
            v6.h.a(buffer, obj, function1);
        }
        if (i7 >= 0 && i8 > i7) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String d(c cVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i7, CharSequence truncated, Function1 function1) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        kotlin.jvm.internal.j.e(separator, "separator");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        kotlin.jvm.internal.j.e(postfix, "postfix");
        kotlin.jvm.internal.j.e(truncated, "truncated");
        String string = ((StringBuilder) c(cVar, new StringBuilder(), separator, prefix, postfix, i7, truncated, function1)).toString();
        kotlin.jvm.internal.j.d(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public static /* synthetic */ String e(c cVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i7, CharSequence charSequence4, Function1 function1, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i8 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i8 & 4) == 0 ? charSequence3 : "";
        if ((i8 & 8) != 0) {
            i7 = -1;
        }
        int i9 = i7;
        if ((i8 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i8 & 32) != 0) {
            function1 = null;
        }
        return d(cVar, charSequence, charSequence5, charSequence6, i9, charSequence7, function1);
    }

    public static c f(c cVar, Function1 transform) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        kotlin.jvm.internal.j.e(transform, "transform");
        return new j(cVar, transform);
    }

    public static final Collection g(c cVar, Collection destination) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        kotlin.jvm.internal.j.e(destination, "destination");
        Iterator it = cVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static List h(c cVar) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        return l.k(i(cVar));
    }

    public static final List i(c cVar) {
        kotlin.jvm.internal.j.e(cVar, "<this>");
        return (List) g(cVar, new ArrayList());
    }
}
