package o;

import f0.e0;
import f0.t;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class d implements f0.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f9458c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f9459d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected float f9460e = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0.a f9456a = new f0.a(8);

    @Override // f0.f
    public void dispose() {
        if (this.f9457b) {
            int i7 = this.f9456a.f7834b;
            for (int i8 = 0; i8 < i7; i8++) {
                Iterator it = ((e) this.f9456a.get(i8)).b().iterator();
                while (it.hasNext()) {
                    ((h) it.next()).f().dispose();
                }
            }
        }
    }

    public void e(m.a aVar, m.a aVar2) throws Throwable {
        g(aVar);
        f(aVar2);
    }

    public void f(m.a aVar) {
        this.f9457b = true;
        t tVar = new t(this.f9456a.f7834b);
        int i7 = this.f9456a.f7834b;
        for (int i8 = 0; i8 < i7; i8++) {
            e eVar = (e) this.f9456a.get(i8);
            if (eVar.a().f7834b != 0) {
                f0.a aVar2 = new f0.a();
                Iterator it = eVar.a().iterator();
                while (it.hasNext()) {
                    String name = new File(((String) it.next()).replace('\\', '/')).getName();
                    h hVar = (h) tVar.d(name);
                    if (hVar == null) {
                        hVar = new h(h(aVar.a(name)));
                        tVar.l(name, hVar);
                    }
                    aVar2.a(hVar);
                }
                eVar.n(aVar2);
            }
        }
    }

    public void g(m.a aVar) throws Throwable {
        InputStream inputStreamM = aVar.m();
        this.f9456a.clear();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamM), 512);
                do {
                    try {
                        this.f9456a.a(i(bufferedReader2));
                    } catch (IOException e8) {
                        e = e8;
                        bufferedReader = bufferedReader2;
                        throw new f0.j("Error loading effect: " + aVar, e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        e0.a(bufferedReader);
                        throw th;
                    }
                } while (bufferedReader2.readLine() != null);
                e0.a(bufferedReader2);
            } catch (IOException e9) {
                e = e9;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected l h(m.a aVar) {
        return new l(aVar, false);
    }

    protected e i(BufferedReader bufferedReader) {
        return new e(bufferedReader);
    }
}
