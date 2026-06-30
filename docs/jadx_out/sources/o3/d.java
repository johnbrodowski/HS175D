package o3;

import android.graphics.Color;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import java.util.ArrayList;
import java.util.List;
import t4.z;

/* JADX INFO: loaded from: classes.dex */
public class d extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f9822h = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i4.g f9824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseBooleanArray f9825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v3.a f9827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9829g;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f9830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ConstraintLayout f9831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f9832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f9833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f9834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f9835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f9836g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        TextView f9837h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        TextView f9838i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        TextView f9839j;

        public a(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9830a = (ImageView) view.findViewById(R.id.item_iv_select);
            this.f9831b = (ConstraintLayout) view.findViewById(R.id.item_main);
            this.f9832c = (TextView) view.findViewById(R.id.item_tv_data);
            this.f9833d = (TextView) view.findViewById(R.id.item_tv_location);
            this.f9834e = (TextView) view.findViewById(R.id.item_tv_time);
            this.f9835f = (TextView) view.findViewById(R.id.item_tv_distance);
            this.f9836g = (TextView) view.findViewById(R.id.item_tv_altitude);
            this.f9837h = (TextView) view.findViewById(R.id.item_tv_speed);
            this.f9838i = (TextView) view.findViewById(R.id.item_tv_photo);
            this.f9839j = (TextView) view.findViewById(R.id.item_tv_video);
        }
    }

    public d(int i7, List list, v3.a aVar, boolean z7) {
        this.f9823a = list;
        this.f9827e = aVar;
        this.f9829g = i7;
        e(list.size());
        this.f9828f = z7;
    }

    public void a() {
        ArrayList arrayList = new ArrayList();
        if (f9822h) {
            Log.i("FlyRecorderAdapter", "deleteSelected: " + this.f9825c.size() + " / " + this.f9823a.size());
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f9823a.size(); i8++) {
            if (f9822h) {
                Log.d("FlyRecorderAdapter", "deleteSelected:" + i8 + " " + this.f9825c.valueAt(i8));
            }
            if (this.f9825c.valueAt(i8)) {
                arrayList.add((v3.b) this.f9823a.get(i8));
                i7++;
            }
        }
        if (f9822h) {
            Log.i("FlyRecorderAdapter", "deleteSelected tempGalleryInfos.size():" + arrayList.size() + " /" + i7);
        }
        if (i7 == this.f9823a.size()) {
            this.f9823a.clear();
            this.f9827e.a();
        } else {
            String[] strArr = new String[i7];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                v3.b bVar = (v3.b) arrayList.get(i9);
                this.f9823a.remove(bVar);
                strArr[i9] = bVar.e() + "";
            }
            this.f9827e.b(strArr);
        }
        f(false);
        notifyDataSetChanged();
    }

    public List b() {
        return this.f9823a;
    }

    public void c(int i7) {
        boolean z7 = !this.f9825c.get(i7);
        int i8 = this.f9826d;
        this.f9826d = z7 ? i8 + 1 : i8 - 1;
        if (f9822h) {
            Log.d("FlyRecorderAdapter", "reversalSparseItem:" + this.f9826d + " / " + z7 + " / " + i7);
        }
        this.f9825c.put(i7, z7);
        for (int i9 = 0; i9 < this.f9825c.size(); i9++) {
            if (f9822h) {
                Log.d("FlyRecorderAdapter", "sparseSelectAllxxx:" + this.f9825c.valueAt(i9));
            }
        }
    }

    public void d(i4.g gVar) {
        this.f9824b = gVar;
    }

    public void e(int i7) {
        if (f9822h) {
            Log.i("FlyRecorderAdapter", "setSparseBooleanArray:" + i7);
        }
        this.f9825c = new SparseBooleanArray(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f9825c.put(i8, false);
        }
        this.f9826d = 0;
    }

    public void f(boolean z7) {
        if (f9822h) {
            Log.d("FlyRecorderAdapter", "sparseSelectAll:" + this.f9825c.size() + " / " + z7);
        }
        this.f9825c.clear();
        for (int i7 = 0; i7 < this.f9823a.size(); i7++) {
            this.f9825c.put(i7, z7);
        }
        if (z7) {
            this.f9826d = this.f9823a.size();
        } else {
            this.f9826d = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9823a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        a aVar = (a) viewHolder;
        v3.b bVar = (v3.b) this.f9823a.get(i7);
        aVar.f9832c.setText(bVar.b());
        aVar.f9833d.setText(bVar.f());
        aVar.f9834e.setText(bVar.j());
        aVar.f9835f.setText(z.c(this.f9829g, bVar.c()));
        aVar.f9836g.setText(z.c(this.f9829g, bVar.a()));
        aVar.f9837h.setText(z.d(this.f9829g, bVar.h()));
        aVar.f9838i.setText(bVar.g() + "");
        aVar.f9839j.setText(bVar.k() + "");
        aVar.itemView.setTag(Integer.valueOf(i7));
        if (i7 % 2 == 0) {
            aVar.f9831b.setBackgroundColor(Color.parseColor("#3D3D3D"));
        } else {
            aVar.f9831b.setBackgroundColor(Color.parseColor("#161616"));
        }
        if (this.f9825c.valueAt(i7)) {
            aVar.f9830a.setSelected(true);
        } else {
            aVar.f9830a.setSelected(false);
        }
        aVar.f9830a.setTag(Integer.valueOf(i7));
        aVar.f9830a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f9824b != null) {
            if (!this.f9828f) {
                if (view.getId() != R.id.item_iv_select) {
                    this.f9824b.a(view, ((Integer) view.getTag()).intValue());
                    return;
                } else {
                    this.f9824b.v(((Integer) view.getTag()).intValue());
                    return;
                }
            }
            int id = view.getId();
            if (id == R.id.item_iv_select || id == R.id.item_tv_time) {
                this.f9824b.a(view, ((Integer) view.getTag()).intValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_flyrecorder, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new a(viewInflate);
    }
}
