package zendesk.belvedere;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import zendesk.belvedere.h;

/* JADX INFO: loaded from: classes2.dex */
class e extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f13424a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f13425b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f13426c = new ArrayList();

    class a extends RecyclerView.ViewHolder {
        a(View view) {
            super(view);
        }
    }

    interface b {
        void a();

        boolean b(h.b bVar);
    }

    e() {
    }

    private void d(List list, List list2) {
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        this.f13424a = list;
        this.f13425b = list2;
        this.f13426c = arrayList;
    }

    void a(h.b bVar) {
        d(Collections.singletonList(bVar), this.f13425b);
    }

    void b(List list) {
        d(this.f13424a, list);
    }

    void c(List list) {
        ArrayList<h.b> arrayList = new ArrayList(this.f13425b);
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((MediaResult) it.next()).F());
        }
        for (h.b bVar : arrayList) {
            bVar.f(hashSet.contains(bVar.d().F()));
        }
        d(this.f13424a, arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f13426c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i7) {
        return ((h.b) this.f13426c.get(i7)).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        return ((h.b) this.f13426c.get(i7)).c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        ((h.b) this.f13426c.get(i7)).a(viewHolder.itemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(i7, viewGroup, false));
    }
}
