package zendesk.belvedere;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import zendesk.belvedere.FixedWidthImageView;
import zendesk.belvedere.SelectableView;
import zendesk.belvedere.e;

/* JADX INFO: loaded from: classes2.dex */
abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f13431a = zendesk.belvedere.ui.R$drawable.belvedere_ic_camera_black;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f13432b = zendesk.belvedere.ui.R$layout.belvedere_stream_list_item_square_static;

    static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e.b f13433a;

        a(e.b bVar) {
            this.f13433a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13433a.a();
        }
    }

    static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13434a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MediaResult f13436c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f13435b = UUID.randomUUID().hashCode();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f13437d = false;

        b(int i7, MediaResult mediaResult) {
            this.f13434a = i7;
            this.f13436c = mediaResult;
        }

        abstract void a(View view);

        long b() {
            return this.f13435b;
        }

        int c() {
            return this.f13434a;
        }

        MediaResult d() {
            return this.f13436c;
        }

        boolean e() {
            return this.f13437d;
        }

        void f(boolean z7) {
            this.f13437d = z7;
        }
    }

    static class c extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f13438e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final View.OnClickListener f13439f;

        /* synthetic */ c(int i7, int i8, View.OnClickListener onClickListener, a aVar) {
            this(i7, i8, onClickListener);
        }

        @Override // zendesk.belvedere.h.b
        public void a(View view) {
            ((ImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_static_image)).setImageResource(this.f13438e);
            view.findViewById(zendesk.belvedere.ui.R$id.list_item_static_click_area).setOnClickListener(this.f13439f);
        }

        private c(int i7, int i8, View.OnClickListener onClickListener) {
            super(i7, null);
            this.f13438e = i8;
            this.f13439f = onClickListener;
        }
    }

    static class d extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MediaResult f13440e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ResolveInfo f13441f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final e.b f13442g;

        class a implements SelectableView.c {
            a() {
            }

            @Override // zendesk.belvedere.SelectableView.c
            public boolean a(boolean z7) {
                return d.this.f13442g.b(d.this);
            }
        }

        d(e.b bVar, MediaResult mediaResult, Context context) {
            super(zendesk.belvedere.ui.R$layout.belvedere_stream_list_item_genric_file, mediaResult);
            this.f13440e = mediaResult;
            this.f13441f = h(mediaResult.E(), context);
            this.f13442g = bVar;
        }

        private ResolveInfo h(String str, Context context) {
            PackageManager packageManager = context.getPackageManager();
            MediaResult mediaResultD = zendesk.belvedere.a.c(context).d("tmp", str);
            if (mediaResultD == null) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(mediaResultD.H());
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 0) {
                return null;
            }
            return listQueryIntentActivities.get(0);
        }

        @Override // zendesk.belvedere.h.b
        void a(View view) {
            Context context = view.getContext();
            ImageView imageView = (ImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_icon);
            TextView textView = (TextView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_title);
            TextView textView2 = (TextView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_label);
            SelectableView selectableView = (SelectableView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_file_holder);
            selectableView.h(context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_unselect_file_desc, this.f13440e.E()), context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_select_file_desc, this.f13440e.E()));
            textView.setText(this.f13440e.E());
            if (this.f13441f != null) {
                PackageManager packageManager = context.getPackageManager();
                textView2.setText(this.f13441f.loadLabel(packageManager));
                imageView.setImageDrawable(this.f13441f.loadIcon(packageManager));
            } else {
                textView2.setText(zendesk.belvedere.ui.R$string.belvedere_image_stream_unknown_app);
                imageView.setImageResource(R.drawable.sym_def_app_icon);
            }
            selectableView.setSelected(e());
            selectableView.setSelectionListener(new a());
        }
    }

    static class e extends b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final MediaResult f13444e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e.b f13445f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private FixedWidthImageView.b f13446g;

        class a implements FixedWidthImageView.c {
            a() {
            }

            @Override // zendesk.belvedere.FixedWidthImageView.c
            public void a(FixedWidthImageView.b bVar) {
                e.this.f13446g = bVar;
            }
        }

        class b implements SelectableView.c {
            b() {
            }

            @Override // zendesk.belvedere.SelectableView.c
            public boolean a(boolean z7) {
                return e.this.f13445f.b(e.this);
            }
        }

        e(e.b bVar, MediaResult mediaResult) {
            super(zendesk.belvedere.ui.R$layout.belvedere_stream_list_item, mediaResult);
            this.f13445f = bVar;
            this.f13444e = mediaResult;
        }

        @Override // zendesk.belvedere.h.b
        public void a(View view) {
            Context context = view.getContext();
            FixedWidthImageView fixedWidthImageView = (FixedWidthImageView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_image);
            SelectableView selectableView = (SelectableView) view.findViewById(zendesk.belvedere.ui.R$id.list_item_selectable);
            selectableView.h(context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_unselect_image_desc, this.f13444e.E()), context.getString(zendesk.belvedere.ui.R$string.belvedere_stream_item_select_image_desc, this.f13444e.E()));
            if (this.f13446g != null) {
                fixedWidthImageView.d(com.squareup.picasso.q.h(), this.f13444e.F(), this.f13446g);
            } else {
                fixedWidthImageView.c(com.squareup.picasso.q.h(), this.f13444e.F(), this.f13444e.I(), this.f13444e.C(), new a());
            }
            selectableView.setSelected(e());
            selectableView.setSelectionListener(new b());
        }
    }

    static c a(e.b bVar) {
        return new c(f13432b, f13431a, new a(bVar), null);
    }

    static List b(List list, e.b bVar, Context context) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaResult mediaResult = (MediaResult) it.next();
            if (mediaResult.D() == null || !mediaResult.D().startsWith("image")) {
                arrayList.add(new d(bVar, mediaResult, context));
            } else {
                arrayList.add(new e(bVar, mediaResult));
            }
        }
        return arrayList;
    }
}
