package o3;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.model.p;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t4.c0;
import t4.m;

/* JADX INFO: loaded from: classes.dex */
public class f extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SparseBooleanArray f9869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f9870p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.hy.syma.view.a f9873s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.hy.syma.model.b f9876v;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9867m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9868n = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9871q = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private lgPro f9875u = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f9877w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f9878x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Handler f9879y = new d();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private f1.d f9874t = new f1.d().U(R$drawable.y_03).i().k(R$drawable.y_05).c().g(o0.h.f9677d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f9859e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f9860f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f9861g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f9862h = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f9865k = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f9864j = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f9863i = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f9866l = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f9856b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f9857c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f9858d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f9855a = new ArrayList();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f.this.f9873s.C(view, ((Integer) view.getTag()).intValue());
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f9881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f9882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f9883c;

        b(t3.c cVar, int i7, ArrayList arrayList) {
            this.f9881a = cVar;
            this.f9882b = i7;
            this.f9883c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            r4.c.a(f.this.f9870p).g(m.h(this.f9881a, this.f9882b, this.f9883c));
        }
    }

    class c extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GridLayoutManager.SpanSizeLookup f9885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f9886b;

        c(GridLayoutManager.SpanSizeLookup spanSizeLookup, GridLayoutManager gridLayoutManager) {
            this.f9885a = spanSizeLookup;
            this.f9886b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i7) {
            int iB = ((p) f.this.f9855a.get(i7)).b();
            if (iB == 0) {
                GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f9885a;
                if (spanSizeLookup != null) {
                    return spanSizeLookup.getSpanSize(i7);
                }
            } else {
                if (iB == 1) {
                    return this.f9886b.getSpanCount();
                }
                if (iB == 2) {
                    return this.f9886b.getSpanCount();
                }
            }
            return 1;
        }
    }

    class d extends Handler {
        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1 && message.arg1 == 100) {
                f.this.notifyItemChanged(message.arg2);
            }
        }
    }

    class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9889a;

        public e(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9889a = (TextView) view.findViewById(R.id.foot_tv);
        }
    }

    /* JADX INFO: renamed from: o3.f$f, reason: collision with other inner class name */
    class C0100f extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f9891a;

        public C0100f(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9891a = (TextView) view.findViewById(R.id.head_tv);
        }
    }

    class g extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f9893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f9894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f9895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f9896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f9897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f9898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ImageView f9899g;

        public g(View view) {
            super(view);
            a(view);
        }

        private void a(View view) {
            this.f9893a = (ImageView) view.findViewById(R.id.gallery_img);
            this.f9894b = (ImageView) view.findViewById(R.id.gray_img);
            this.f9895c = (ImageView) view.findViewById(R.id.play_img);
            this.f9896d = (ImageView) view.findViewById(R.id.select_img);
            this.f9897e = (TextView) view.findViewById(R.id.duration_tv);
            this.f9898f = (TextView) view.findViewById(R.id.gallery_text);
            this.f9899g = (ImageView) view.findViewById(R.id.download_img);
        }
    }

    class h extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f9901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Context f9902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f9905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Handler f9906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f9907g;

        public h(Context context, int i7, String str, String str2, String str3, Handler handler, int i8) {
            this.f9902b = context;
            this.f9901a = i7;
            this.f9903c = str;
            this.f9904d = str3;
            this.f9905e = str2;
            this.f9906f = handler;
            this.f9907g = i8;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            if (f.this.f9875u.CntState() != 5) {
                try {
                    l4.a.h(this.f9902b).c(this.f9901a, this.f9903c, this.f9905e, this.f9904d, this.f9906f, this.f9907g);
                    return;
                } catch (IOException e8) {
                    e8.printStackTrace();
                    return;
                }
            }
            com.hy.syma.helper.e.f().e(0, this.f9905e, this.f9904d + "/" + this.f9905e.replace(".mp4", ".jpg"), this.f9906f, 1);
        }
    }

    public f(Context context, com.hy.syma.view.a aVar) {
        this.f9870p = context;
        this.f9876v = SettingHelper.O(context).h();
        this.f9873s = aVar;
    }

    private void D() {
        this.f9866l.clear();
        this.f9863i.clear();
        this.f9855a.clear();
        this.f9858d.clear();
        this.f9862h.clear();
        Iterator it = this.f9859e.iterator();
        int i7 = 0;
        int i8 = 0;
        while (it.hasNext()) {
            String strB = c0.b(((GalleryInfo) it.next()).C());
            if (!this.f9866l.contains(strB)) {
                this.f9866l.add(strB);
                e(i7, 2);
                i7++;
            }
            e(i8, 0);
            i8++;
        }
        e(0, 1);
        this.f9858d.addAll(this.f9855a);
        this.f9863i.addAll(this.f9866l);
        this.f9862h.addAll(this.f9859e);
    }

    private void E(Context context, int i7, String str, String str2, String str3, Handler handler, int i8) {
        com.hy.syma.helper.k.a().b(new h(context, i7, str, str2, str3, handler, i8));
    }

    private void L(t3.c cVar, int i7, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((GalleryInfo) it.next());
        }
        com.hy.syma.helper.k.a().b(new Thread(new b(cVar, i7, arrayList2)));
    }

    public RecyclerView.ViewHolder A(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f9870p).inflate(R.layout.item_gallery_foot, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new e(viewInflate);
    }

    public RecyclerView.ViewHolder B(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f9870p).inflate(R.layout.item_gallery, viewGroup, false);
        viewInflate.setOnClickListener(this);
        viewInflate.setOnLongClickListener(this);
        return new g(viewInflate);
    }

    public RecyclerView.ViewHolder C(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(this.f9870p).inflate(R.layout.item_gallery_head, viewGroup, false);
        viewInflate.setOnClickListener(this);
        return new C0100f(viewInflate);
    }

    public void F(int i7) {
        boolean z7 = !this.f9869o.get(i7);
        int i8 = this.f9871q;
        int i9 = z7 ? i8 + 1 : i8 - 1;
        if (!this.f9868n || i9 <= this.f9872r) {
            this.f9871q = i9;
            if (z7) {
                this.f9878x.add((GalleryInfo) this.f9859e.get(i7));
                Log.i("FolderTimeAdapter", "add galleryInfo.getPath():" + ((GalleryInfo) this.f9859e.get(i7)).D() + "; position:" + i7);
            } else {
                this.f9878x.remove(this.f9859e.get(i7));
            }
            this.f9869o.put(i7, z7);
        }
    }

    public void G(boolean z7) {
        this.f9867m = z7;
    }

    public void H(boolean z7) {
        this.f9868n = z7;
    }

    public void I(int i7) {
        this.f9869o = new SparseBooleanArray(i7);
        for (int i8 = 0; i8 < i7; i8++) {
            this.f9869o.put(i8, false);
        }
        this.f9871q = 0;
    }

    public void J(int i7) {
        this.f9877w = i7;
        this.f9872r = i7 == 0 ? 10 : 3;
    }

    public void K(boolean z7) {
        SparseBooleanArray sparseBooleanArray = this.f9869o;
        if (sparseBooleanArray == null) {
            return;
        }
        sparseBooleanArray.clear();
        for (int i7 = 0; i7 < this.f9859e.size(); i7++) {
            this.f9869o.put(i7, z7);
        }
        if (z7) {
            this.f9871q = this.f9859e.size();
            return;
        }
        this.f9871q = 0;
        if (this.f9878x.size() > 0) {
            this.f9878x.clear();
        }
    }

    public void e(int i7, int i8) {
        this.f9855a.add(new p(i7, i8));
    }

    public void f() {
        this.f9859e.clear();
        this.f9860f.clear();
        this.f9861g.clear();
        this.f9862h.clear();
        this.f9865k.clear();
        this.f9864j.clear();
        this.f9863i.clear();
        this.f9866l.clear();
        this.f9856b.clear();
        this.f9857c.clear();
        this.f9858d.clear();
        this.f9855a.clear();
    }

    public void g() {
        Log.i("FolderTimeAdapter", "deleteSelected start");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i7 = 0;
        for (int i8 = 0; i8 < this.f9859e.size(); i8++) {
            if (this.f9869o.valueAt(i8)) {
                arrayList.add((GalleryInfo) this.f9859e.get(i8));
                i7++;
            }
        }
        for (int i9 = 0; i9 < this.f9855a.size(); i9++) {
            if (((p) this.f9855a.get(i9)).b() == 0 && this.f9869o.valueAt(((p) this.f9855a.get(i9)).a())) {
                arrayList2.add((p) this.f9855a.get(i9));
            }
        }
        if (i7 > 0) {
            ArrayList arrayList3 = new ArrayList();
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                GalleryInfo galleryInfo = (GalleryInfo) arrayList.get(i10);
                int i11 = galleryInfo.G() ? 1 : 2;
                Log.i("FolderTimeAdapter", "deleteSelected galleryInfo:" + galleryInfo.toString());
                arrayList3.add(galleryInfo);
                Log.i("FolderTimeAdapter", "deleteSelected deleteGalleryInfos size:" + arrayList3.size() + ", tempGalleryInfos.size():" + arrayList.size() + ", i=" + i10);
                if (arrayList3.size() >= 10 || i10 == arrayList.size() - 1) {
                    if (this.f9875u.CntState() == 5) {
                        this.f9875u.SdFileDel(i11, galleryInfo.C());
                    } else {
                        L(t3.c.DEL_FILE, i11, arrayList3);
                    }
                    arrayList3.clear();
                }
            }
        }
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            GalleryInfo galleryInfo2 = (GalleryInfo) arrayList.get(i12);
            t4.i.c(galleryInfo2.D());
            t4.f.p(null);
            t4.i.c(t4.f.w(galleryInfo2.G() ? 1 : 0) + "/" + galleryInfo2.C());
            this.f9859e.remove(galleryInfo2);
            p pVar = (p) arrayList2.get(i12);
            int iIndexOf = this.f9855a.indexOf(pVar);
            Log.i("FolderTimeAdapter", "deleteSelected viewTypeList index:" + iIndexOf);
            this.f9855a.remove(pVar);
            int i13 = iIndexOf + (-1);
            if (((p) this.f9855a.get(i13)).b() == 2 && ((p) this.f9855a.get(iIndexOf)).b() != 0) {
                this.f9855a.remove(i13);
            }
        }
        D();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f9855a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        return ((p) this.f9855a.get(i7)).b();
    }

    public ArrayList h() {
        return this.f9861g;
    }

    public ArrayList i() {
        return this.f9860f;
    }

    public ArrayList j() {
        return this.f9862h;
    }

    public ArrayList k() {
        return this.f9859e;
    }

    public List l() {
        return this.f9863i;
    }

    public List m() {
        return this.f9866l;
    }

    public int n() {
        return this.f9871q;
    }

    public ArrayList o() {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.f9869o.size(); i7++) {
            if (this.f9869o.valueAt(i7)) {
                arrayList.add((GalleryInfo) this.f9859e.get(i7));
            }
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new c(gridLayoutManager.getSpanSizeLookup(), gridLayoutManager));
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        Log.i("FolderTimeAdapter", "onCreateViewHolder:" + i7 + " " + this.f9855a.get(i7) + " " + ((p) this.f9855a.get(i7)).b());
        int iB = ((p) this.f9855a.get(i7)).b();
        if (iB == 0) {
            y(viewHolder, i7);
        } else if (iB == 1) {
            x(viewHolder, i7);
        } else {
            if (iB != 2) {
                return;
            }
            z(viewHolder, i7);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null || view.getTag() == null) {
            return;
        }
        this.f9873s.a(view, ((Integer) view.getTag()).intValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return i7 != 1 ? i7 != 2 ? B(viewGroup) : C(viewGroup) : A(viewGroup);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view == null || view.getTag() == null) {
            return true;
        }
        this.f9873s.F(view, ((Integer) view.getTag()).intValue());
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams;
        super.onViewAttachedToWindow(viewHolder);
        if (((p) this.f9855a.get(viewHolder.getLayoutPosition())).b() == 0 || (layoutParams = viewHolder.itemView.getLayoutParams()) == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    public int p() {
        return this.f9877w;
    }

    public int q(int i7) {
        int i8 = -1;
        for (int i9 = 0; i9 < this.f9855a.size(); i9++) {
            p pVar = (p) this.f9855a.get(i9);
            if (pVar.b() == 0 && pVar.a() == i7) {
                i8 = i9;
            }
        }
        return i8;
    }

    public ArrayList r() {
        return this.f9858d;
    }

    public ArrayList s() {
        return this.f9855a;
    }

    public boolean t() {
        return this.f9867m;
    }

    public boolean u() {
        return this.f9871q == this.f9859e.size();
    }

    public boolean v() {
        return this.f9868n;
    }

    public void w() {
        this.f9855a.clear();
        this.f9859e.clear();
        this.f9866l.clear();
        int i7 = this.f9877w;
        if (i7 == 1) {
            this.f9855a.addAll(this.f9856b);
            this.f9866l.addAll(this.f9864j);
            this.f9859e.addAll(this.f9860f);
        } else if (i7 == 2) {
            this.f9855a.addAll(this.f9857c);
            this.f9866l.addAll(this.f9865k);
            this.f9859e.addAll(this.f9861g);
        } else {
            if (i7 != 3) {
                return;
            }
            this.f9855a.addAll(this.f9858d);
            this.f9866l.addAll(this.f9863i);
            this.f9859e.addAll(this.f9862h);
        }
    }

    public void x(RecyclerView.ViewHolder viewHolder, int i7) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    public void y(RecyclerView.ViewHolder viewHolder, int i7) {
        String str;
        String strY;
        String str2;
        ?? r15;
        g gVar = (g) viewHolder;
        int iA = ((p) this.f9855a.get(i7)).a();
        GalleryInfo galleryInfo = (GalleryInfo) this.f9859e.get(iA);
        viewHolder.itemView.setTag(Integer.valueOf(iA));
        if (galleryInfo.F()) {
            String strC = galleryInfo.C();
            com.hy.syma.model.b bVar = this.f9876v;
            String str3 = "/mnt/";
            if (bVar != null && bVar.h() == 10) {
                str3 = "/mnt/sdcard/";
            }
            if (galleryInfo.G()) {
                str = str3 + "photo/";
                t4.f.p(this.f9870p);
                strY = t4.f.y(1);
            } else {
                str = str3 + "video/";
                t4.f.p(this.f9870p);
                strY = t4.f.y(0);
                strC = strC.replace(".mp4", ".jpg");
            }
            String str4 = strY;
            String str5 = str;
            String str6 = str4 + "/" + strC;
            File file = new File(str6);
            Log.i("FolderTimeAdapter", "LGtest filePath :" + str6);
            if (file.exists()) {
                str2 = "/";
                r15 = 0;
                galleryInfo.K(str6);
                i0.c.q(this.f9870p).o(galleryInfo.D()).a(this.f9874t).g(gVar.f9893a);
            } else if (this.f9875u.CntState() == 5 && galleryInfo.G()) {
                str2 = "/";
                r15 = 0;
            } else {
                r15 = 0;
                str2 = "/";
                E(this.f9870p, i7, str5, galleryInfo.C(), str4, this.f9879y, 1);
            }
        } else {
            i0.c.q(this.f9870p).o(galleryInfo.D()).a(this.f9874t).g(gVar.f9893a);
            r15 = 0;
            str2 = "/";
        }
        if (this.f9867m) {
            if (gVar.f9896d.getVisibility() != 0) {
                gVar.f9896d.setVisibility(r15);
            }
            if (this.f9869o.valueAt(iA)) {
                gVar.f9894b.setVisibility(r15);
                gVar.f9896d.setImageResource(R$drawable.t_09);
            } else {
                gVar.f9894b.setVisibility(4);
                gVar.f9896d.setImageResource(R$drawable.t_06);
            }
        } else if (gVar.f9896d.getVisibility() != 4) {
            gVar.f9896d.setVisibility(4);
            gVar.f9894b.setVisibility(4);
        }
        if (!galleryInfo.G()) {
            String str7 = str2;
            if (galleryInfo.F()) {
                String strReplace = galleryInfo.C().replace(".jpg", ".mp4");
                StringBuilder sb = new StringBuilder();
                t4.f.p(this.f9870p);
                sb.append(t4.f.w(r15));
                sb.append(str7);
                sb.append(strReplace);
                String string = sb.toString();
                if (new File(string).exists()) {
                    galleryInfo.L(r15);
                    galleryInfo.K(string);
                    gVar.f9895c.setImageResource(R.drawable.src_play_gallery);
                    gVar.f9898f.setText(R.string.main_file_original);
                    gVar.f9898f.setVisibility(r15);
                } else {
                    gVar.f9895c.setImageResource(R.drawable.xiazai_video);
                }
            } else {
                gVar.f9895c.setImageResource(R.drawable.src_play_gallery);
                if (galleryInfo.D().contains("/SD/")) {
                    gVar.f9898f.setText(R.string.main_file_original);
                    gVar.f9898f.setVisibility(r15);
                } else if (galleryInfo.D().contains("/thumb/")) {
                    gVar.f9898f.setText(R.string.main_sharpness_thumb);
                    gVar.f9898f.setVisibility(r15);
                } else {
                    gVar.f9898f.setText(R.string.main_sharpness_sd);
                    gVar.f9898f.setVisibility(4);
                }
            }
            gVar.f9895c.setVisibility(r15);
            return;
        }
        Log.i("FolderTimeAdapter", "galleryInfo:" + galleryInfo.toString());
        gVar.f9897e.setVisibility(4);
        gVar.f9895c.setVisibility(4);
        if (!galleryInfo.F()) {
            if (galleryInfo.D().contains("/SD/")) {
                gVar.f9899g.setImageResource(R.drawable.xiazai_photo_pre);
                gVar.f9899g.setVisibility(r15);
                gVar.f9898f.setText(R.string.main_file_original);
                gVar.f9898f.setVisibility(r15);
                return;
            }
            if (galleryInfo.D().contains("/thumb/")) {
                gVar.f9898f.setText(R.string.main_sharpness_thumb);
                gVar.f9898f.setVisibility(r15);
                gVar.f9899g.setVisibility(8);
                return;
            } else {
                gVar.f9898f.setText(R.string.main_sharpness_sd);
                gVar.f9898f.setVisibility(4);
                gVar.f9899g.setVisibility(8);
                return;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        t4.f.p(this.f9870p);
        sb2.append(t4.f.w(1));
        sb2.append(str2);
        sb2.append(galleryInfo.C());
        String string2 = sb2.toString();
        if (new File(string2).exists()) {
            galleryInfo.L(r15);
            galleryInfo.K(string2);
            gVar.f9899g.setImageResource(R.drawable.xiazai_photo_pre);
            gVar.f9899g.setOnClickListener(null);
            gVar.f9898f.setText(R.string.main_file_original);
            gVar.f9898f.setVisibility(r15);
        } else {
            gVar.f9899g.setImageResource(R.drawable.xiazai_photo);
            gVar.f9899g.setTag(Integer.valueOf(iA));
            gVar.f9899g.setOnClickListener(new a());
            gVar.f9898f.setVisibility(8);
        }
        gVar.f9899g.setVisibility(r15);
    }

    public void z(RecyclerView.ViewHolder viewHolder, int i7) {
        ((C0100f) viewHolder).f9891a.setText((CharSequence) this.f9866l.get(((p) this.f9855a.get(i7)).a()));
    }
}
