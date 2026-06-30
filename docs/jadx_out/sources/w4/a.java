package w4;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Pattern f12628o = Pattern.compile("[a-z0-9_-]{1,64}");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final OutputStream f12629p = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f12630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f12631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f12632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f12633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f12634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f12635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f12636g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Writer f12638i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12640k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12637h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final LinkedHashMap f12639j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12641l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final ThreadPoolExecutor f12642m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Callable f12643n = new CallableC0162a();

    /* JADX INFO: renamed from: w4.a$a, reason: collision with other inner class name */
    class CallableC0162a implements Callable {
        CallableC0162a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (a.this) {
                try {
                    if (a.this.f12638i == null) {
                        return null;
                    }
                    a.this.z();
                    if (a.this.r()) {
                        a.this.w();
                        a.this.f12640k = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f12645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f12646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12648d;

        /* JADX INFO: renamed from: w4.a$c$a, reason: collision with other inner class name */
        private class C0163a extends FilterOutputStream {
            /* synthetic */ C0163a(c cVar, OutputStream outputStream, CallableC0162a callableC0162a) {
                this(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    c.this.f12647c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    c.this.f12647c = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i7) {
                try {
                    ((FilterOutputStream) this).out.write(i7);
                } catch (IOException unused) {
                    c.this.f12647c = true;
                }
            }

            private C0163a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i7, int i8) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i7, i8);
                } catch (IOException unused) {
                    c.this.f12647c = true;
                }
            }
        }

        /* synthetic */ c(a aVar, d dVar, CallableC0162a callableC0162a) {
            this(dVar);
        }

        public void a() {
            a.this.k(this, false);
        }

        public void e() {
            if (this.f12647c) {
                a.this.k(this, false);
                a.this.x(this.f12645a.f12651a);
            } else {
                a.this.k(this, true);
            }
            this.f12648d = true;
        }

        public OutputStream f(int i7) {
            FileOutputStream fileOutputStream;
            C0163a c0163a;
            synchronized (a.this) {
                try {
                    if (this.f12645a.f12654d != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f12645a.f12653c) {
                        this.f12646b[i7] = true;
                    }
                    File fileK = this.f12645a.k(i7);
                    try {
                        fileOutputStream = new FileOutputStream(fileK);
                    } catch (FileNotFoundException unused) {
                        a.this.f12630a.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileK);
                        } catch (FileNotFoundException unused2) {
                            return a.f12629p;
                        }
                    }
                    c0163a = new C0163a(this, fileOutputStream, null);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0163a;
        }

        private c(d dVar) {
            this.f12645a = dVar;
            this.f12646b = dVar.f12653c ? null : new boolean[a.this.f12636g];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f12652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f12654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f12655e;

        /* synthetic */ d(a aVar, String str, CallableC0162a callableC0162a) {
            this(str);
        }

        private IOException m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(String[] strArr) throws IOException {
            if (strArr.length != a.this.f12636g) {
                throw m(strArr);
            }
            for (int i7 = 0; i7 < strArr.length; i7++) {
                try {
                    this.f12652b[i7] = Long.parseLong(strArr[i7]);
                } catch (NumberFormatException unused) {
                    throw m(strArr);
                }
            }
        }

        public File j(int i7) {
            return new File(a.this.f12630a, this.f12651a + "." + i7);
        }

        public File k(int i7) {
            return new File(a.this.f12630a, this.f12651a + "." + i7 + ".tmp");
        }

        public String l() {
            StringBuilder sb = new StringBuilder();
            for (long j7 : this.f12652b) {
                sb.append(' ');
                sb.append(j7);
            }
            return sb.toString();
        }

        private d(String str) {
            this.f12651a = str;
            this.f12652b = new long[a.this.f12636g];
        }
    }

    public final class e implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f12658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final InputStream[] f12659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long[] f12660d;

        /* synthetic */ e(a aVar, String str, long j7, InputStream[] inputStreamArr, long[] jArr, CallableC0162a callableC0162a) {
            this(str, j7, inputStreamArr, jArr);
        }

        public InputStream a(int i7) {
            return this.f12659c[i7];
        }

        public long b(int i7) {
            return this.f12660d[i7];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f12659c) {
                w4.c.a(inputStream);
            }
        }

        private e(String str, long j7, InputStream[] inputStreamArr, long[] jArr) {
            this.f12657a = str;
            this.f12658b = j7;
            this.f12659c = inputStreamArr;
            this.f12660d = jArr;
        }
    }

    private a(File file, int i7, int i8, long j7) {
        this.f12630a = file;
        this.f12634e = i7;
        this.f12631b = new File(file, "journal");
        this.f12632c = new File(file, "journal.tmp");
        this.f12633d = new File(file, "journal.bkp");
        this.f12636g = i8;
        this.f12635f = j7;
    }

    private void A(String str) {
        if (f12628o.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    private void j() {
        if (this.f12638i == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void k(c cVar, boolean z7) {
        d dVar = cVar.f12645a;
        if (dVar.f12654d != cVar) {
            throw new IllegalStateException();
        }
        if (z7 && !dVar.f12653c) {
            for (int i7 = 0; i7 < this.f12636g; i7++) {
                if (!cVar.f12646b[i7]) {
                    cVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                }
                if (!dVar.k(i7).exists()) {
                    cVar.a();
                    return;
                }
            }
        }
        for (int i8 = 0; i8 < this.f12636g; i8++) {
            File fileK = dVar.k(i8);
            if (!z7) {
                m(fileK);
            } else if (fileK.exists()) {
                File fileJ = dVar.j(i8);
                fileK.renameTo(fileJ);
                long j7 = dVar.f12652b[i8];
                long length = fileJ.length();
                dVar.f12652b[i8] = length;
                this.f12637h = (this.f12637h - j7) + length;
            }
        }
        this.f12640k++;
        dVar.f12654d = null;
        if (dVar.f12653c || z7) {
            dVar.f12653c = true;
            this.f12638i.write("CLEAN " + dVar.f12651a + dVar.l() + '\n');
            if (z7) {
                long j8 = this.f12641l;
                this.f12641l = 1 + j8;
                dVar.f12655e = j8;
            }
        } else {
            this.f12639j.remove(dVar.f12651a);
            this.f12638i.write("REMOVE " + dVar.f12651a + '\n');
        }
        this.f12638i.flush();
        if (this.f12637h > this.f12635f || r()) {
            this.f12642m.submit(this.f12643n);
        }
    }

    private static void m(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    private synchronized c o(String str, long j7) {
        j();
        A(str);
        d dVar = (d) this.f12639j.get(str);
        CallableC0162a callableC0162a = null;
        if (j7 != -1 && (dVar == null || dVar.f12655e != j7)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, callableC0162a);
            this.f12639j.put(str, dVar);
        } else if (dVar.f12654d != null) {
            return null;
        }
        c cVar = new c(this, dVar, callableC0162a);
        dVar.f12654d = cVar;
        this.f12638i.write("DIRTY " + str + '\n');
        this.f12638i.flush();
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        int i7 = this.f12640k;
        return i7 >= 2000 && i7 >= this.f12639j.size();
    }

    public static a s(File file, int i7, int i8, long j7) throws IOException {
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
                y(file2, file3, false);
            }
        }
        a aVar = new a(file, i7, i8, j7);
        if (aVar.f12631b.exists()) {
            try {
                aVar.u();
                aVar.t();
                aVar.f12638i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(aVar.f12631b, true), w4.c.f12668a));
                return aVar;
            } catch (IOException e8) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e8.getMessage() + ", removing");
                aVar.l();
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i7, i8, j7);
        aVar2.w();
        return aVar2;
    }

    private void t() throws IOException {
        m(this.f12632c);
        Iterator it = this.f12639j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i7 = 0;
            if (dVar.f12654d == null) {
                while (i7 < this.f12636g) {
                    this.f12637h += dVar.f12652b[i7];
                    i7++;
                }
            } else {
                dVar.f12654d = null;
                while (i7 < this.f12636g) {
                    m(dVar.j(i7));
                    m(dVar.k(i7));
                    i7++;
                }
                it.remove();
            }
        }
    }

    private void u() {
        w4.b bVar = new w4.b(new FileInputStream(this.f12631b), w4.c.f12668a);
        try {
            String strC = bVar.c();
            String strC2 = bVar.c();
            String strC3 = bVar.c();
            String strC4 = bVar.c();
            String strC5 = bVar.c();
            if (!"libcore.io.DiskLruCache".equals(strC) || !"1".equals(strC2) || !Integer.toString(this.f12634e).equals(strC3) || !Integer.toString(this.f12636g).equals(strC4) || !"".equals(strC5)) {
                throw new IOException("unexpected journal header: [" + strC + ", " + strC2 + ", " + strC4 + ", " + strC5 + "]");
            }
            int i7 = 0;
            while (true) {
                try {
                    v(bVar.c());
                    i7++;
                } catch (EOFException unused) {
                    this.f12640k = i7 - this.f12639j.size();
                    w4.c.a(bVar);
                    return;
                }
            }
        } catch (Throwable th) {
            w4.c.a(bVar);
            throw th;
        }
    }

    private void v(String str) throws IOException {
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
                this.f12639j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i7, iIndexOf2);
        }
        d dVar = (d) this.f12639j.get(strSubstring);
        CallableC0162a callableC0162a = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, callableC0162a);
            this.f12639j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f12653c = true;
            dVar.f12654d = null;
            dVar.n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f12654d = new c(this, dVar, callableC0162a);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void w() {
        try {
            Writer writer = this.f12638i;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12632c), w4.c.f12668a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f12634e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f12636g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f12639j.values()) {
                    if (dVar.f12654d != null) {
                        bufferedWriter.write("DIRTY " + dVar.f12651a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f12651a + dVar.l() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f12631b.exists()) {
                    y(this.f12631b, this.f12633d, true);
                }
                y(this.f12632c, this.f12631b, false);
                this.f12633d.delete();
                this.f12638i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f12631b, true), w4.c.f12668a));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void y(File file, File file2, boolean z7) throws IOException {
        if (z7) {
            m(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        while (this.f12637h > this.f12635f) {
            x((String) ((Map.Entry) this.f12639j.entrySet().iterator().next()).getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f12638i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f12639j.values())) {
                if (dVar.f12654d != null) {
                    dVar.f12654d.a();
                }
            }
            z();
            this.f12638i.close();
            this.f12638i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void l() throws IOException {
        close();
        w4.c.b(this.f12630a);
    }

    public c n(String str) {
        return o(str, -1L);
    }

    public synchronized e p(String str) {
        InputStream inputStream;
        j();
        A(str);
        d dVar = (d) this.f12639j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f12653c) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f12636g];
        for (int i7 = 0; i7 < this.f12636g; i7++) {
            try {
                inputStreamArr[i7] = new FileInputStream(dVar.j(i7));
            } catch (FileNotFoundException unused) {
                for (int i8 = 0; i8 < this.f12636g && (inputStream = inputStreamArr[i8]) != null; i8++) {
                    w4.c.a(inputStream);
                }
                return null;
            }
        }
        this.f12640k++;
        this.f12638i.append((CharSequence) ("READ " + str + '\n'));
        if (r()) {
            this.f12642m.submit(this.f12643n);
        }
        return new e(this, str, dVar.f12655e, inputStreamArr, dVar.f12652b, null);
    }

    public File q() {
        return this.f12630a;
    }

    public synchronized boolean x(String str) {
        try {
            j();
            A(str);
            d dVar = (d) this.f12639j.get(str);
            if (dVar != null && dVar.f12654d == null) {
                for (int i7 = 0; i7 < this.f12636g; i7++) {
                    File fileJ = dVar.j(i7);
                    if (fileJ.exists() && !fileJ.delete()) {
                        throw new IOException("failed to delete " + fileJ);
                    }
                    this.f12637h -= dVar.f12652b[i7];
                    dVar.f12652b[i7] = 0;
                }
                this.f12640k++;
                this.f12638i.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f12639j.remove(str);
                if (r()) {
                    this.f12642m.submit(this.f12643n);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    static class b extends OutputStream {
        b() {
        }

        @Override // java.io.OutputStream
        public void write(int i7) {
        }
    }
}
