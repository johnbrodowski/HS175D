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
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f9803h = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f3.a f9805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseBooleanArray f9806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v3.a f9808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    DecimalFormat f9810g = new DecimalFormat("0.00");

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f9811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ConstraintLayout f9812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f9813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f9814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f9815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f9816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f9817g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        TextView f9818h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        TextView f9819i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        TextView f9820j;

        public a(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9811a = (ImageView) view.findViewById(R.id.item_iv_select);
            this.f9812b = (ConstraintLayout) view.findViewById(R.id.item_main);
            this.f9813c = (TextView) view.findViewById(R.id.item_tv_data);
            this.f9814d = (TextView) view.findViewById(R.id.item_tv_location);
            this.f9815e = (TextView) view.findViewById(R.id.item_tv_time);
            this.f9816f = (TextView) view.findViewById(R.id.item_tv_distance);
            this.f9817g = (TextView) view.findViewById(R.id.item_tv_altitude);
            this.f9818h = (TextView) view.findViewById(R.id.item_tv_speed);
            this.f9819i = (TextView) view.findViewById(R.id.item_tv_photo);
            this.f9820j = (TextView) view.findViewById(R.id.item_tv_video);
        }
    }

    public c(List list, v3.a aVar, boolean z7) {
        this.f9804a = list;
        this.f9808e = aVar;
        this.f9809f = z7;
        g(list.size());
    }

    public void a() {
        ArrayList arrayList = new ArrayList();
        if (f9803h) {
            Log.i("FlyRecorderAdapter", "deleteSelected: " + this.f9806c.size() + " / " + this.f9804a.size());
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f9804a.size(); i8++) {
            if (f9803h) {
                Log.d("FlyRecorderAdapter", "deleteSelected:" + i8 + " " + this.f9806c.valueAt(i8));
            }
            if (this.f9806c.valueAt(i8)) {
                arrayList.add((v3.b) this.f9804a.get(i8));
                i7++;
            }
        }
        if (f9803h) {
            Log.i("FlyRecorderAdapter", "deleteSelected tempGalleryInfos.size():" + arrayList.size() + " /" + i7);
        }
        if (i7 == this.f9804a.size()) {
            this.f9804a.clear();
            this.f9808e.a();
        } else {
            String[] strArr = new String[i7];
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                v3.b bVar = (v3.b) arrayList.get(i9);
                this.f9804a.remove(bVar);
                strArr[i9] = bVar.e() + "";
            }
            this.f9808e.b(strArr);
        }
        h(false);
        notifyDataSetChanged();
    }

    public List b() {
        return this.f9804a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i7) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        v3.b bVar = (v3.b) this.f9804a.get(i7);
        if (f9803h) {
            Log.i("FlyRecorderAdapter", "onBindViewHolder:" + i7 + ", " + bVar.f());
        }
        aVar.f9813c.setText(bVar.b());
        aVar.f9814d.setText(bVar.f());
        aVar.f9815e.setText(bVar.j());
        TextView textView = aVar.f9816f;
        if (this.f9809f) {
            sb = new StringBuilder();
            sb.append(this.f9810g.format(((double) bVar.c()) * 3.2808399200439453d));
        } else {
            sb = new StringBuilder();
            sb.append(bVar.c());
        }
        sb.append("");
        textView.setText(sb.toString());
        TextView textView2 = aVar.f9817g;
        if (this.f9809f) {
            sb2 = new StringBuilder();
            sb2.append(this.f9810g.format(((double) bVar.a()) * 3.2808399200439453d));
        } else {
            sb2 = new StringBuilder();
            sb2.append(bVar.a());
        }
        sb2.append("");
        textView2.setText(sb2.toString());
        TextView textView3 = aVar.f9818h;
        if (this.f9809f) {
            sb3 = new StringBuilder();
            sb3.append(this.f9810g.format(((double) bVar.h()) * 3.2808399200439453d));
        } else {
            sb3 = new StringBuilder();
            sb3.append(bVar.h());
        }
        sb3.append("");
        textView3.setText(sb3.toString());
        aVar.f9819i.setText(bVar.g() + "");
        aVar.f9820j.setText(bVar.k() + "");
        aVar.itemView.setTag(Integer.valueOf(i7));
        if (f9803h) {
            Log.i("FlyRecorderAdapter", "onBindViewHolder:" + ((Object) aVar.f9813c.getText()));
        }
        if (i7 % 2 == 0) {
            aVar.f9812b.setBackgroundColor(Color.parseColor("#3D3D3D"));
        } else {
            aVar.f9812b.setBackgroundColor(Color.parseColor("#161616"));
        }
        if (this.f9806c.valueAt(i7)) {
            aVar.f9811a.setSelected(true);
        } else {
            aVar.f9811a.setSelected(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_flyrecorder, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new a(viewInflate);
    }

    public void e(int i7) {
        boolean z7 = !this.f9806c.get(i7);
        int i8 = this.f9807d;
        this.f9807d = z7 ? i8 + 1 : i8 - 1;
        if (f9803h) {
            Log.d("FlyRecorderAdapter", "reversalSparseItem:" + this.f9807d + " / " + z7 + " / " + i7);
        }
        this.f9806c.put(i7, z7);
        for (int i9 = 0; i9 < this.f9806c.size(); i9++) {
            if (f9803h) {
                Log.d("FlyRecorderAdapter", "sparseSelectAllxxx:" + this.f9806c.valueAt(i9));
            }
        }
    }

    public void f(f3.a aVar) {
        this.f9805b = aVar;
    }

    public void g(int i7) {
        if (f9803h) {
            Log.i("FlyRecorderAdapter", "setSparseBooleanArray:" + i7);
        }
        this.f9806c = new SparseBooleanArray(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f9806c.put(i8, false);
        }
        this.f9807d = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9804a.size();
    }

    public void h(boolean z7) {
        if (f9803h) {
            Log.d("FlyRecorderAdapter", "sparseSelectAll:" + this.f9806c.size() + " / " + z7);
        }
        this.f9806c.clear();
        for (int i7 = 0; i7 < this.f9804a.size(); i7++) {
            this.f9806c.put(i7, z7);
        }
        if (z7) {
            this.f9807d = this.f9804a.size();
        } else {
            this.f9807d = 0;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f3.a aVar = this.f9805b;
        if (aVar != null) {
            aVar.a(view, ((Integer) view.getTag()).intValue());
        }
    }
}
