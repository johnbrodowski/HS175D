package o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class a extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[][] f9790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f3.a f9791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9792c = 0;

    /* JADX INFO: renamed from: o3.a$a, reason: collision with other inner class name */
    class C0098a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f9795c;

        public C0098a(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9793a = (TextView) view.findViewById(R.id.name);
            this.f9794b = (ImageView) view.findViewById(R.id.divider_img);
            this.f9795c = (ImageView) view.findViewById(R.id.select_iv);
        }
    }

    public a(String[][] strArr) {
        this.f9790a = strArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C0098a c0098a, int i7) {
        if (i7 == 0) {
            c0098a.f9793a.setText(this.f9790a[i7][1]);
        } else {
            c0098a.f9793a.setText(this.f9790a[i7][1] + "(5G)");
        }
        if (i7 == this.f9792c) {
            c0098a.f9795c.setVisibility(0);
        } else {
            c0098a.f9795c.setVisibility(8);
        }
        c0098a.itemView.setTag(Integer.valueOf(i7));
        if (i7 == this.f9790a.length - 1) {
            c0098a.f9794b.setVisibility(4);
        } else {
            c0098a.f9794b.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0098a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_area, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new C0098a(viewInflate);
    }

    public void c(f3.a aVar) {
        this.f9791b = aVar;
    }

    public void d(int i7) {
        this.f9792c = i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9790a.length;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f3.a aVar = this.f9791b;
        if (aVar != null) {
            aVar.a(view, ((Integer) view.getTag()).intValue());
        }
    }
}
