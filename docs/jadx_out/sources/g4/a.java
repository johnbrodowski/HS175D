package g4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f8236a = new ArrayList();

    public void a(b bVar) {
        if (this.f8236a.size() <= 0 || this.f8236a.get(0) == null) {
            return;
        }
        ((c) this.f8236a.get(0)).a(bVar);
    }

    public void b(c cVar) {
        this.f8236a.add(cVar);
    }

    public List c() {
        return this.f8236a;
    }
}
