package j0;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f8538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f8539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f8540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f8543g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f8545i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8547k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f8544h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap f8546j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f8548l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f8549m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable f8550n = new CallableC0076a();

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    class CallableC0076a implements Callable {
        CallableC0076a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f8545i == null) {
                        return null;
                    }
                    a.this.x();
                    if (a.this.p()) {
                        a.this.u();
                        a.this.f8547k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(CallableC0076a callableC0076a) {
            this();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f8553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8554c;

        /* synthetic */ c(a aVar, d dVar, CallableC0076a callableC0076a) {
            this(dVar);
        }

        public void a() {
            a.this.j(this, false);
        }

        public void b() {
            if (this.f8554c) {
                return;
            }
            try {
                a();
            } catch (IOException unused) {
            }
        }

        public void e() {
            a.this.j(this, true);
            this.f8554c = true;
        }

        public File f(int i7) {
            File fileK;
            synchronized (a.this) {
                try {
                    if (this.f8552a.f8561f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f8552a.f8560e) {
                        this.f8553b[i7] = true;
                    }
                    fileK = this.f8552a.k(i7);
                    if (!a.this.f8537a.exists()) {
                        a.this.f8537a.mkdirs();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileK;
        }

        private c(d dVar) {
            this.f8552a = dVar;
            this.f8553b = dVar.f8560e ? null : new boolean[a.this.f8543g];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f8557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f8558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f8559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f8560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f8561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f8562g;

        /* synthetic */ d(a aVar, String str, CallableC0076a callableC0076a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f8543g) {
                throw m(strArr);
            }
            for (int i7 = 0; i7 < strArr.length; i7++) {
                try {
                    this.f8557b[i7] = Long.parseLong(strArr[i7]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i7) {
            return this.f8558c[i7];
        }

        public File k(int i7) {
            return this.f8559d[i7];
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j7 : this.f8557b) {
                sb.append(' ');
                sb.append(j7);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f8556a = str;
            this.f8557b = new long[a.this.f8543g];
            this.f8558c = new File[a.this.f8543g];
            this.f8559d = new File[a.this.f8543g];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i7 = 0; i7 < a.this.f8543g; i7++) {
                sb.append(i7);
                this.f8558c[i7] = new File(a.this.f8537a, sb.toString());
                sb.append(".tmp");
                this.f8559d[i7] = new File(a.this.f8537a, sb.toString());
                sb.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f8566c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f8567d;

        /* synthetic */ e(a aVar, String str, long j7, File[] fileArr, long[] jArr, CallableC0076a callableC0076a) {
            this(str, j7, fileArr, jArr);
        }

        public File a(int i7) {
            return this.f8567d[i7];
        }

        private e(String str, long j7, File[] fileArr, long[] jArr) {
            this.f8564a = str;
            this.f8565b = j7;
            this.f8567d = fileArr;
            this.f8566c = jArr;
        }
    }

    private a(File file, int i7, int i8, long j7) {
        this.f8537a = file;
        this.f8541e = i7;
        this.f8538b = new File(file, "journal");
        this.f8539c = new File(file, "journal.tmp");
        this.f8540d = new File(file, "journal.bkp");
        this.f8543g = i8;
        this.f8542f = j7;
    }

    private void i() {
        if (this.f8545i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j(c cVar, boolean z7) {
        d dVar = cVar.f8552a;
        if (dVar.f8561f != cVar) {
            throw new IllegalStateException();
        }
        if (z7 && !dVar.f8560e) {
            for (int i7 = 0; i7 < this.f8543g; i7++) {
                if (!cVar.f8553b[i7]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                }
                if (!dVar.k(i7).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i8 = 0; i8 < this.f8543g; i8++) {
            File fileK = dVar.k(i8);
            if (!z7) {
                l(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i8);
                fileK.renameTo(fileJ);
                long j7 = dVar.f8557b[i8];
                long length = fileJ.length();
                dVar.f8557b[i8] = length;
                this.f8544h = (this.f8544h - j7) + length;
            }
        }
        this.f8547k++;
        dVar.f8561f = null;
        if (dVar.f8560e || z7) {
            dVar.f8560e = true;
            this.f8545i.append((CharSequence) "CLEAN");
            this.f8545i.append(' ');
            this.f8545i.append((CharSequence) dVar.f8556a);
            this.f8545i.append((CharSequence) dVar.l());
            this.f8545i.append('\n');
            if (z7) {
                long j8 = this.f8548l;
                this.f8548l = 1 + j8;
                dVar.f8562g = j8;
            }
        } else {
            this.f8546j.remove(dVar.f8556a);
            this.f8545i.append((CharSequence) "REMOVE");
            this.f8545i.append(' ');
            this.f8545i.append((CharSequence) dVar.f8556a);
            this.f8545i.append('\n');
        }
        this.f8545i.flush();
        if (this.f8544h > this.f8542f || p()) {
            this.f8549m.submit(this.f8550n);
        }
    }

    private static void l(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c n(String str, long j7) {
        i();
        d dVar = (d) this.f8546j.get(str);
        CallableC0076a callableC0076a = null;
        if (j7 != -1 && (dVar == null || dVar.f8562g != j7)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0076a);
            this.f8546j.put(str, dVar);
        } else if (dVar.f8561f != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0076a);
        dVar.f8561f = cVar;
        this.f8545i.append((CharSequence) "DIRTY");
        this.f8545i.append(' ');
        this.f8545i.append((CharSequence) str);
        this.f8545i.append('\n');
        this.f8545i.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        int i7 = this.f8547k;
        return i7 >= 2000 && i7 >= this.f8546j.size();
    }

    public static a q(File file, int i7, int i8, long j7) throws IOException {
        if (j7 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i8 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                w(file2, file3, false);
            }
        }
        a aVar = new a(file, i7, i8, j7);
        if (aVar.f8538b.exists()) {
            try {
                aVar.s();
                aVar.r();
                return aVar;
            } catch (IOException e8) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e8.getMessage() + ", removing");
                aVar.k();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i7, i8, j7);
        aVar2.u();
        return aVar2;
    }

    private void r() throws IOException {
        l(this.f8539c);
        Iterator it = this.f8546j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i7 = 0;
            if (dVar.f8561f == null) {
                while (i7 < this.f8543g) {
                    this.f8544h += dVar.f8557b[i7];
                    i7++;
                }
            } else {
                dVar.f8561f = null;
                while (i7 < this.f8543g) {
                    l(dVar.j(i7));
                    l(dVar.k(i7));
                    i7++;
                }
                it.remove();
            }
        }
    }

    private void s() {
        j0.b bVar = new j0.b(new FileInputStream(this.f8538b), j0.c.f8575a);
        try {
            String strD = bVar.d();
            String strD2 = bVar.d();
            String strD3 = bVar.d();
            String strD4 = bVar.d();
            String strD5 = bVar.d();
            if (!"libcore.io.DiskLruCache".equals(strD) || !"1".equals(strD2) || !Integer.toString(this.f8541e).equals(strD3) || !Integer.toString(this.f8543g).equals(strD4) || !"".equals(strD5)) {
                throw new IOException("unexpected journal header: [" + strD + ", " + strD2 + ", " + strD4 + ", " + strD5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    t(bVar.d());
                    i7++;
                } catch (EOFException unused) {
                    this.f8547k = i7 - this.f8546j.size();
                    if (bVar.c()) {
                        u();
                    } else {
                        this.f8545i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8538b, true), j0.c.f8575a));
                    }
                    j0.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            j0.c.a(bVar);
            throw th;
        }
    }

    private void t(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i7 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i7);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i7);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f8546j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        d dVar = (d) this.f8546j.get(strSubstring);
        CallableC0076a callableC0076a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0076a);
            this.f8546j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f8560e = true;
            dVar.f8561f = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f8561f = new c(this, dVar, callableC0076a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u() {
        try {
            Writer writer = this.f8545i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8539c), j0.c.f8575a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f8541e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f8543g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f8546j.values()) {
                    if (dVar.f8561f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f8556a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f8556a + dVar.l() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f8538b.exists()) {
                    w(this.f8538b, this.f8540d, true);
                }
                w(this.f8539c, this.f8538b, false);
                this.f8540d.delete();
                this.f8545i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8538b, true), j0.c.f8575a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void w(File file, File file2, boolean z7) throws IOException {
        if (z7) {
            l(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        while (this.f8544h > this.f8542f) {
            v((String) ((Map.Entry) this.f8546j.entrySet().iterator().next()).getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f8545i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f8546j.values())) {
                if (dVar.f8561f != null) {
                    dVar.f8561f.a();
                }
            }
            x();
            this.f8545i.close();
            this.f8545i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void k() throws IOException {
        close();
        j0.c.b(this.f8537a);
    }

    public c m(String str) {
        return n(str, -1L);
    }

    public synchronized e o(String str) {
        i();
        d dVar = (d) this.f8546j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f8560e) {
            return null;
        }
        for (File file : dVar.f8558c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f8547k++;
        this.f8545i.append((CharSequence) "READ");
        this.f8545i.append(' ');
        this.f8545i.append((CharSequence) str);
        this.f8545i.append('\n');
        if (p()) {
            this.f8549m.submit(this.f8550n);
        }
        return new e(this, str, dVar.f8562g, dVar.f8558c, dVar.f8557b, null);
    }

    public synchronized boolean v(String str) {
        try {
            i();
            d dVar = (d) this.f8546j.get(str);
            if (dVar != null && dVar.f8561f == null) {
                for (int i7 = 0; i7 < this.f8543g; i7++) {
                    File fileJ = dVar.j(i7);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f8544h -= dVar.f8557b[i7];
                    dVar.f8557b[i7] = 0;
                }
                this.f8547k++;
                this.f8545i.append((CharSequence) "REMOVE");
                this.f8545i.append(' ');
                this.f8545i.append((CharSequence) str);
                this.f8545i.append('\n');
                this.f8546j.remove(str);
                if (p()) {
                    this.f8549m.submit(this.f8550n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
