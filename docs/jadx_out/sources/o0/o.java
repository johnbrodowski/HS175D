package o0;

import android.util.Log;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o extends Exception {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final StackTraceElement[] f9742e = new StackTraceElement[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l0.h f9744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l0.a f9745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Class f9746d;

    public o(String str) {
        this(str, Collections.emptyList());
    }

    private void a(Exception exc, List list) {
        if (!(exc instanceof o)) {
            list.add(exc);
            return;
        }
        Iterator it = ((o) exc).e().iterator();
        while (it.hasNext()) {
            a((Exception) it.next(), list);
        }
    }

    private static void b(List list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e8) {
            throw new RuntimeException(e8);
        }
    }

    private static void c(List list, Appendable appendable) throws IOException {
        int size = list.size();
        int i7 = 0;
        while (i7 < size) {
            int i8 = i7 + 1;
            appendable.append("Cause (").append(String.valueOf(i8)).append(" of ").append(String.valueOf(size)).append("): ");
            Exception exc = (Exception) list.get(i7);
            if (exc instanceof o) {
                ((o) exc).h(appendable);
            } else {
                d(exc, appendable);
            }
            i7 = i8;
        }
    }

    private static void d(Exception exc, Appendable appendable) {
        try {
            appendable.append(exc.getClass().toString()).append(": ").append(exc.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(exc);
        }
    }

    private void h(Appendable appendable) {
        d(this, appendable);
        b(e(), new a(appendable));
    }

    public List e() {
        return this.f9743a;
    }

    public List f() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    public void g(String str) {
        Log.e(str, o.class + ": " + getMessage());
        List listF = f();
        int size = listF.size();
        int i7 = 0;
        while (i7 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i8 = i7 + 1;
            sb.append(i8);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), (Throwable) listF.get(i7));
            i7 = i8;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        String str3 = "";
        if (this.f9746d != null) {
            str = ", " + this.f9746d;
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f9745c != null) {
            str2 = ", " + this.f9745c;
        } else {
            str2 = "";
        }
        sb.append(str2);
        if (this.f9744b != null) {
            str3 = ", " + this.f9744b;
        }
        sb.append(str3);
        return sb.toString();
    }

    void i(l0.h hVar, l0.a aVar) {
        j(hVar, aVar, null);
    }

    void j(l0.h hVar, l0.a aVar, Class cls) {
        this.f9744b = hVar;
        this.f9745c = aVar;
        this.f9746d = cls;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public o(String str, Exception exc) {
        this(str, Collections.singletonList(exc));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        h(printStream);
    }

    public o(String str, List list) {
        super(str);
        setStackTrace(f9742e);
        this.f9743a = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        h(printWriter);
    }

    private static final class a implements Appendable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Appendable f9747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9748b = true;

        a(Appendable appendable) {
            this.f9747a = appendable;
        }

        private CharSequence a(CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c8) throws IOException {
            if (this.f9748b) {
                this.f9748b = false;
                this.f9747a.append("  ");
            }
            this.f9748b = c8 == '\n';
            this.f9747a.append(c8);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence charSequenceA = a(charSequence);
            return append(charSequenceA, 0, charSequenceA.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i7, int i8) throws IOException {
            CharSequence charSequenceA = a(charSequence);
            boolean z7 = false;
            if (this.f9748b) {
                this.f9748b = false;
                this.f9747a.append("  ");
            }
            if (charSequenceA.length() > 0 && charSequenceA.charAt(i8 - 1) == '\n') {
                z7 = true;
            }
            this.f9748b = z7;
            this.f9747a.append(charSequenceA, i7, i8);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
