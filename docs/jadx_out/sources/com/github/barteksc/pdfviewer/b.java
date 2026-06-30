package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PriorityQueue f775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue f776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f778d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f779e;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(m1.a aVar, m1.a aVar2) {
            if (aVar.a() == aVar2.a()) {
                return 0;
            }
            return aVar.a() > aVar2.a() ? 1 : -1;
        }
    }

    public b() {
        a aVar = new a();
        this.f779e = aVar;
        int i7 = p1.b.f10034a;
        this.f776b = new PriorityQueue(i7, aVar);
        this.f775a = new PriorityQueue(i7, aVar);
        this.f777c = new ArrayList();
    }

    private static m1.a d(PriorityQueue priorityQueue, m1.a aVar) {
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            m1.a aVar2 = (m1.a) it.next();
            if (aVar2.equals(aVar)) {
                return aVar2;
            }
        }
        return null;
    }

    private void g() {
        synchronized (this.f778d) {
            while (this.f776b.size() + this.f775a.size() >= p1.b.f10034a && !this.f775a.isEmpty()) {
                try {
                    ((m1.a) this.f775a.poll()).e().recycle();
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (this.f776b.size() + this.f775a.size() >= p1.b.f10034a && !this.f776b.isEmpty()) {
                ((m1.a) this.f776b.poll()).e().recycle();
            }
        }
    }

    public void a(m1.a aVar) {
        synchronized (this.f778d) {
            g();
            this.f776b.offer(aVar);
        }
    }

    public void b(m1.a aVar) {
        synchronized (this.f777c) {
            try {
                if (this.f777c.size() >= 6) {
                    ((m1.a) this.f777c.remove(0)).e().recycle();
                }
                this.f777c.add(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(int i7, int i8, float f7, float f8, RectF rectF) {
        m1.a aVar = new m1.a(i7, i8, null, f7, f8, rectF, true, 0);
        synchronized (this.f777c) {
            try {
                Iterator it = this.f777c.iterator();
                while (it.hasNext()) {
                    if (((m1.a) it.next()).equals(aVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List e() {
        ArrayList arrayList;
        synchronized (this.f778d) {
            arrayList = new ArrayList(this.f775a);
            arrayList.addAll(this.f776b);
        }
        return arrayList;
    }

    public List f() {
        List list;
        synchronized (this.f777c) {
            list = this.f777c;
        }
        return list;
    }

    public void h() {
        synchronized (this.f778d) {
            this.f775a.addAll(this.f776b);
            this.f776b.clear();
        }
    }

    public void i() {
        synchronized (this.f778d) {
            try {
                Iterator it = this.f775a.iterator();
                while (it.hasNext()) {
                    ((m1.a) it.next()).e().recycle();
                }
                this.f775a.clear();
                Iterator it2 = this.f776b.iterator();
                while (it2.hasNext()) {
                    ((m1.a) it2.next()).e().recycle();
                }
                this.f776b.clear();
            } finally {
            }
        }
        synchronized (this.f777c) {
            try {
                Iterator it3 = this.f777c.iterator();
                while (it3.hasNext()) {
                    ((m1.a) it3.next()).e().recycle();
                }
                this.f777c.clear();
            } finally {
            }
        }
    }

    public boolean j(int i7, int i8, float f7, float f8, RectF rectF, int i9) {
        m1.a aVar = new m1.a(i7, i8, null, f7, f8, rectF, false, 0);
        synchronized (this.f778d) {
            try {
                m1.a aVarD = d(this.f775a, aVar);
                boolean z7 = true;
                if (aVarD == null) {
                    if (d(this.f776b, aVar) == null) {
                        z7 = false;
                    }
                    return z7;
                }
                this.f775a.remove(aVarD);
                aVarD.i(i9);
                this.f776b.offer(aVarD);
                return true;
            } finally {
            }
        }
    }
}
