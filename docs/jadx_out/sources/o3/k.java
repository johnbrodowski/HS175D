package o3;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import java.io.File;
import java.util.List;
import t4.c0;

/* JADX INFO: loaded from: classes.dex */
public class k extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i4.f f9941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9942c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f9943d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (k.this.f9941b != null) {
                k.this.f9941b.a(view, ((Integer) view.getTag()).intValue());
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f9947c;

        public b(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9945a = (TextView) view.findViewById(R.id.title_tv);
            this.f9946b = (ImageView) view.findViewById(R.id.share_img);
            this.f9947c = (TextView) view.findViewById(R.id.info_tv);
        }
    }

    public k(List list, Context context) {
        this.f9940a = list;
        this.f9943d = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i7) {
        if (TextUtils.isEmpty(((File) this.f9940a.get(i7)).getName())) {
            bVar.f9947c.setVisibility(4);
            bVar.f9946b.setVisibility(4);
            return;
        }
        bVar.f9945a.setText(((File) this.f9940a.get(i7)).getName());
        float length = ((File) this.f9940a.get(i7)).length();
        if (length >= 1048576.0f) {
            bVar.f9947c.setText(String.format(this.f9943d.getResources().getString(R.string.system_item_mb), c0.c(((File) this.f9940a.get(i7)).lastModified()), Float.valueOf(length / 1048576.0f)));
        } else {
            bVar.f9947c.setText(String.format(this.f9943d.getResources().getString(R.string.system_item_kb), c0.c(((File) this.f9940a.get(i7)).lastModified()), Float.valueOf(length / 1024.0f)));
        }
        bVar.f9946b.setTag(Integer.valueOf(i7));
        bVar.f9946b.setOnClickListener(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_system_log, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new b(viewInflate);
    }

    public void d(i4.f fVar) {
        this.f9941b = fVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9940a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
