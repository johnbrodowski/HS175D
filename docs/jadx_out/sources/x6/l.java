package x6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f13055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListIterator f13056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f13057c;

    public l(h hVar) {
        LinkedList linkedList = new LinkedList();
        this.f13055a = linkedList;
        this.f13056b = linkedList.listIterator();
        this.f13057c = hVar;
    }

    private void d(InputStream inputStream, String str) throws IOException {
        BufferedReader bufferedReader = str == null ? new BufferedReader(new InputStreamReader(inputStream)) : new BufferedReader(new InputStreamReader(inputStream, str));
        String strB = this.f13057c.b(bufferedReader);
        while (strB != null) {
            this.f13055a.add(strB);
            strB = this.f13057c.b(bufferedReader);
        }
        bufferedReader.close();
    }

    public g[] a() {
        return b(k.f13053b);
    }

    public g[] b(j jVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f13055a.iterator();
        while (it.hasNext()) {
            g gVarD = this.f13057c.d((String) it.next());
            if (jVar.a(gVarD)) {
                arrayList.add(gVarD);
            }
        }
        return (g[]) arrayList.toArray(new g[arrayList.size()]);
    }

    public void c(InputStream inputStream, String str) throws IOException {
        this.f13055a = new LinkedList();
        d(inputStream, str);
        this.f13057c.c(this.f13055a);
        e();
    }

    public void e() {
        this.f13056b = this.f13055a.listIterator();
    }
}
