package o3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f9916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.hy.syma.helper.g f9917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9918d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9919e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.hy.syma.mv.k f9920f;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9921a;

        a(int i7) {
            this.f9921a = i7;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((com.hy.syma.model.l) i.this.f9915a.get(this.f9921a)).l();
            i.this.f9920f.a((com.hy.syma.model.l) i.this.f9915a.get(this.f9921a));
            i.this.notifyItemChanged(this.f9921a);
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.hy.syma.model.l f9923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9924b;

        b(com.hy.syma.model.l lVar, int i7) {
            this.f9923a = lVar;
            this.f9924b = i7;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f9923a.i()) {
                i.this.f9920f.c(this.f9923a);
            } else {
                if (this.f9923a.j()) {
                    return;
                }
                i.this.f9920f.b(this.f9924b, this.f9923a);
            }
        }
    }

    class c implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.hy.syma.model.l f9927b;

        c(int i7, com.hy.syma.model.l lVar) {
            this.f9926a = i7;
            this.f9927b = lVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (i.this.f9918d != this.f9926a) {
                int i7 = i.this.f9918d;
                i.this.f9918d = this.f9926a;
                if (i7 != -1) {
                    i.this.notifyItemChanged(i7);
                }
                String strB = this.f9927b.b();
                if (strB == null || !new File(strB).exists()) {
                    i.this.f9917c.c(this.f9927b.d().getFilePath());
                } else {
                    i.this.f9917c.c(strB);
                }
            } else {
                i.this.f9918d = -1;
                i.this.f9917c.b();
            }
            i.this.notifyItemChanged(this.f9926a);
        }
    }

    class d extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f9931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f9932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f9933e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f9934f;

        public d(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9929a = (TextView) view.findViewById(R.id.music_name_tv);
            this.f9930b = (ImageView) view.findViewById(R.id.music_img);
            this.f9931c = (ImageView) view.findViewById(R.id.music_collect_img);
            this.f9932d = (ImageView) view.findViewById(R.id.music_play_img);
            this.f9933e = (TextView) view.findViewById(R.id.music_time_tv);
            this.f9934f = (TextView) view.findViewById(R.id.music_add_tv);
        }
    }

    public i(Context context, List list, com.hy.syma.mv.k kVar) {
        this.f9916b = context;
        this.f9915a = list;
        this.f9917c = com.hy.syma.helper.g.a(context);
        this.f9920f = kVar;
    }

    public List f() {
        return this.f9915a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(d dVar, int i7) {
        com.hy.syma.model.l lVar = (com.hy.syma.model.l) this.f9915a.get(i7);
        dVar.f9933e.setText(lVar.g() + " s");
        dVar.f9929a.setText(lVar.e());
        dVar.itemView.setTag(Integer.valueOf(i7));
        dVar.f9931c.setImageResource(lVar.h() ? R$drawable.music_collect_pre : R$drawable.music_collect);
        int i8 = i7 % 4;
        if (i8 == 0) {
            dVar.f9930b.setImageResource(R$drawable.music_10);
        } else if (i8 == 1) {
            dVar.f9930b.setImageResource(R$drawable.music_11);
        } else if (i8 == 2 || i8 == 3) {
            dVar.f9930b.setImageResource(R$drawable.music_12);
        }
        dVar.f9931c.setOnClickListener(new a(i7));
        if (lVar.j() || lVar.i()) {
            dVar.f9934f.setText(R.string.use);
        } else {
            dVar.f9934f.setText(R.string.download);
        }
        dVar.f9934f.setOnClickListener(new b(lVar, i7));
        if (this.f9918d == i7) {
            dVar.f9932d.setImageResource(R$drawable.music_center_pre);
            dVar.f9932d.startAnimation(t4.a.d(this.f9916b).j());
        } else {
            dVar.f9932d.clearAnimation();
            dVar.f9932d.setImageResource(R$drawable.music_center);
        }
        dVar.f9932d.setOnClickListener(new c(i7, lVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9915a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public d onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return new d(LayoutInflater.from(this.f9916b).inflate(R.layout.item_mv_music, viewGroup, false));
    }

    public void i(List list) {
        this.f9915a = list;
    }
}
