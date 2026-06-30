package com.hy.syma.activity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.net.MailTo;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class GetGiftActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f3579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f3580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f3581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f3582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3583e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f3584f;

    class a implements f3.a {
        a() {
        }

        @Override // f3.a
        public void a(View view, int i7) {
            GetGiftActivity getGiftActivity = GetGiftActivity.this;
            getGiftActivity.a0(R.string.free_gift_t, ((c) getGiftActivity.f3582d.get(i7)).f3593b);
        }
    }

    public class b extends RecyclerView.Adapter implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f3.a f3587b;

        class a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f3589a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            ImageView f3590b;

            public a(View view) {
                super(view);
                a(view);
            }

            private void a(View view) {
                this.f3589a = (TextView) view.findViewById(R.id.name_tv);
                this.f3590b = (ImageView) view.findViewById(R.id.img_view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(a aVar, int i7) {
            aVar.f3589a.setText(((c) this.f3586a.get(i7)).f3593b);
            aVar.f3590b.setImageResource(((c) this.f3586a.get(i7)).f3592a);
            aVar.itemView.setTag(Integer.valueOf(i7));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(ViewGroup viewGroup, int i7) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_gift, viewGroup, false);
            viewInflate.setOnClickListener(this);
            return new a(viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f3586a.size();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f3.a aVar = this.f3587b;
            if (aVar != null) {
                aVar.a(view, ((Integer) view.getTag()).intValue());
            }
        }

        private b(List list, f3.a aVar) {
            this.f3586a = list;
            this.f3587b = aVar;
        }
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3593b;

        private c(int i7, int i8) {
            this.f3592a = i7;
            this.f3593b = i8;
        }
    }

    private void X(View view) {
        this.f3579a = (TextView) view.findViewById(R.id.title_tv);
        this.f3580b = (ImageView) view.findViewById(R.id.back_img);
        this.f3581c = (RecyclerView) view.findViewById(R.id.recycler_view);
        View viewFindViewById = view.findViewById(R.id.back_img);
        this.f3584f = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5008a.Y(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(View view) {
        Z();
    }

    private void Z() {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i7, int i8) {
        String[] strArr;
        if (this.f3583e) {
            Uri.parse("battery-jp@holystone.com");
            strArr = new String[]{"battery-jp@holystone.com"};
        } else {
            Uri.parse("battery@holystone.com");
            strArr = new String[]{"battery@holystone.com"};
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(MailTo.MAILTO_SCHEME));
        intent.putExtra("android.intent.extra.SUBJECT", getResources().getString(i8));
        intent.putExtra("android.intent.extra.TEXT", getResources().getString(i8) + "\n" + getResources().getString(i7));
        intent.putExtra("android.intent.extra.EMAIL", strArr);
        startActivity(Intent.createChooser(intent, "Choose an Email Client"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_get_gift);
        X(getWindow().getDecorView());
        Object[] objArr = 0;
        c cVar = new c(R.drawable.gift_battry, R.string.free_gift0);
        c cVar2 = new c(R.drawable.gift_sd, R.string.free_gift1);
        c cVar3 = new c(R.drawable.gift_bar, R.string.free_gift2);
        c cVar4 = new c(R.drawable.gift_h, R.string.free_gift3);
        c cVar5 = new c(R.drawable.gift_t, R.string.free_gift4);
        String strQ = SettingHelper.O(this).Q();
        this.f3582d = new ArrayList();
        if (strQ.equals(Locale.JAPAN.getLanguage())) {
            this.f3583e = true;
            this.f3582d.add(cVar);
            this.f3582d.add(cVar3);
            this.f3582d.add(cVar4);
            this.f3582d.add(cVar5);
        } else if (strQ.equals(Locale.GERMAN.getLanguage())) {
            this.f3582d.add(cVar);
            this.f3582d.add(cVar2);
            this.f3582d.add(cVar4);
        } else {
            this.f3582d.add(cVar);
            this.f3582d.add(cVar2);
            this.f3582d.add(cVar3);
            this.f3582d.add(cVar4);
        }
        this.f3581c.setLayoutManager(new LinearLayoutManager(this));
        this.f3581c.setHasFixedSize(true);
        this.f3581c.setNestedScrollingEnabled(false);
        this.f3581c.setAdapter(new b(this.f3582d, new a()));
    }
}
