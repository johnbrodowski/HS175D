package a7;

import java.io.Serializable;
import java.util.EventListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable, Iterable {
    private static final long serialVersionUID = -1934227607974228213L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList f194a = new CopyOnWriteArrayList();

    public void a(EventListener eventListener) {
        this.f194a.add(eventListener);
    }

    public int b() {
        return this.f194a.size();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f194a.iterator();
    }
}
