package o3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class b extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f9797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i4.f f9798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9799c;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f9800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9801b;

        public a(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9800a = (ImageView) view.findViewById(R.id.avatar_img);
            this.f9801b = (ImageView) view.findViewById(R.id.avatar_img_select);
        }
    }

    public b(int[] iArr) {
        this.f9797a = iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i7) {
        aVar.f9800a.setImageResource(this.f9797a[i7]);
        if (this.f9799c == i7) {
            aVar.f9801b.setVisibility(0);
        } else {
            aVar.f9801b.setVisibility(8);
        }
        aVar.itemView.setTag(Integer.valueOf(i7));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_avatar, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new a(viewInflate);
    }

    public void c(i4.f fVar) {
        this.f9798b = fVar;
    }

    public void d(int i7) {
        this.f9799c = i7;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9797a.length;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f9799c != ((Integer) view.getTag()).intValue()) {
            this.f9799c = ((Integer) view.getTag()).intValue();
            notifyDataSetChanged();
            i4.f fVar = this.f9798b;
            if (fVar != null) {
                fVar.a(view, this.f9799c);
            }
        }
    }
}
