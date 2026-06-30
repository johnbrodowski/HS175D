package o3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f9911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9912d = 0;

    static class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9914b;

        public a(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9913a = (TextView) view.findViewById(R.id.title_tv);
            this.f9914b = (ImageView) view.findViewById(R.id.select_img);
        }
    }

    public interface b {
        void a(View view, int i7);
    }

    public g(List list, Context context, b bVar) {
        this.f9909a = list;
        this.f9910b = context;
        this.f9911c = bVar;
    }

    public List a() {
        return this.f9909a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i7) {
        if (this.f9912d == i7) {
            aVar.f9914b.setVisibility(0);
        } else {
            aVar.f9914b.setVisibility(8);
        }
        aVar.itemView.setTag(Integer.valueOf(i7));
        aVar.itemView.setOnClickListener(this);
        aVar.f9913a.setText(((k3.l) this.f9909a.get(i7)).c());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(this.f9910b).inflate(R.layout.item_setting_language, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new a(viewInflate);
    }

    public void d(int i7) {
        this.f9912d = i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9909a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f9912d = ((Integer) view.getTag()).intValue();
        this.f9911c.a(view, ((Integer) view.getTag()).intValue());
        notifyDataSetChanged();
    }
}
