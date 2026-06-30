package c7;

import android.content.Context;
import android.util.Log;
import c7.c;
import d7.i;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Set f522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final c.b f523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c.a f524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f526e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f529c;

        a(Context context, String str, String str2, c.InterfaceC0012c interfaceC0012c) {
            this.f527a = context;
            this.f528b = str;
            this.f529c = str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:?, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            throw null;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                r5 = this;
                r0 = 0
                c7.d r1 = c7.d.this     // Catch: c7.b -> Ld java.lang.UnsatisfiedLinkError -> Le
                android.content.Context r2 = r5.f527a     // Catch: c7.b -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r3 = r5.f528b     // Catch: c7.b -> Ld java.lang.UnsatisfiedLinkError -> Le
                java.lang.String r4 = r5.f529c     // Catch: c7.b -> Ld java.lang.UnsatisfiedLinkError -> Le
                c7.d.a(r1, r2, r3, r4)     // Catch: c7.b -> Ld java.lang.UnsatisfiedLinkError -> Le
                throw r0
            Ld:
                throw r0
            Le:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: c7.d.a.run():void");
        }
    }

    class b implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f531a;

        b(String str) {
            this.f531a = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return str.startsWith(this.f531a);
        }
    }

    protected d() {
        this(new e(), new c7.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Context context, String str, String str2) throws Throwable {
        i iVar;
        if (this.f522a.contains(str) && !this.f525d) {
            i("%s already loaded previously!", str);
            return;
        }
        try {
            this.f523b.c(str);
            this.f522a.add(str);
            i("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e8) {
            i("Loading the library normally failed: %s", Log.getStackTraceString(e8));
            i("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileD = d(context, str, str2);
            if (!fileD.exists() || this.f525d) {
                if (this.f525d) {
                    i("Forcing a re-link of %s (%s)...", str, str2);
                }
                b(context, str, str2);
                this.f524c.a(context, this.f523b.d(), this.f523b.a(str), fileD, this);
            }
            try {
                if (this.f526e) {
                    i iVar2 = null;
                    try {
                        iVar = new i(fileD);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        List listC = iVar.c();
                        iVar.close();
                        Iterator it = listC.iterator();
                        while (it.hasNext()) {
                            e(context, this.f523b.b((String) it.next()));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iVar2 = iVar;
                        iVar2.close();
                        throw th;
                    }
                }
            } catch (IOException unused) {
            }
            this.f523b.e(fileD.getAbsolutePath());
            this.f522a.add(str);
            i("%s (%s) was re-linked!", str, str2);
        }
    }

    protected void b(Context context, String str, String str2) {
        File fileC = c(context);
        File fileD = d(context, str, str2);
        File[] fileArrListFiles = fileC.listFiles(new b(this.f523b.a(str)));
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.f525d || !file.getAbsolutePath().equals(fileD.getAbsolutePath())) {
                file.delete();
            }
        }
    }

    protected File c(Context context) {
        return context.getDir("lib", 0);
    }

    protected File d(Context context, String str, String str2) {
        String strA = this.f523b.a(str);
        if (f.a(str2)) {
            return new File(c(context), strA);
        }
        return new File(c(context), strA + "." + str2);
    }

    public void e(Context context, String str) {
        f(context, str, null, null);
    }

    public void f(Context context, String str, String str2, c.InterfaceC0012c interfaceC0012c) {
        if (context == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        if (f.a(str)) {
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        i("Beginning load of %s...", str);
        if (interfaceC0012c == null) {
            g(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, interfaceC0012c)).start();
        }
    }

    public void i(String str, Object... objArr) {
        h(String.format(Locale.US, str, objArr));
    }

    protected d(c.b bVar, c.a aVar) {
        this.f522a = new HashSet();
        if (bVar == null) {
            throw new IllegalArgumentException("Cannot pass null library loader");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Cannot pass null library installer");
        }
        this.f523b = bVar;
        this.f524c = aVar;
    }

    public void h(String str) {
    }
}
