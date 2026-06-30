package zendesk.belvedere;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BelvedereUi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Long f13317a = 5000L;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f13325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f13326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f13327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f13328d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List f13329e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f13330f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f13331g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f13332h;

        class a implements r.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f13333a;

            /* JADX INFO: renamed from: zendesk.belvedere.BelvedereUi$b$a$a, reason: collision with other inner class name */
            class RunnableC0172a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ List f13335a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ Activity f13336b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ ViewGroup f13337c;

                RunnableC0172a(List list, Activity activity, ViewGroup viewGroup) {
                    this.f13335a = list;
                    this.f13336b = activity;
                    this.f13337c = viewGroup;
                }

                @Override // java.lang.Runnable
                public void run() {
                    UiConfig uiConfig = new UiConfig(this.f13335a, b.this.f13328d, b.this.f13329e, true, b.this.f13330f, b.this.f13331g, b.this.f13332h);
                    a.this.f13333a.o(n.v(this.f13336b, this.f13337c, a.this.f13333a, uiConfig), uiConfig);
                }
            }

            /* JADX INFO: renamed from: zendesk.belvedere.BelvedereUi$b$a$b, reason: collision with other inner class name */
            class ViewOnClickListenerC0173b implements View.OnClickListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Activity f13339a;

                ViewOnClickListenerC0173b(Activity activity) {
                    this.f13339a = activity;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    v.d(new WeakReference(this.f13339a));
                }
            }

            a(d dVar) {
                this.f13333a = dVar;
            }

            @Override // zendesk.belvedere.r.d
            public void a() {
                FragmentActivity activity = this.f13333a.getActivity();
                if (activity != null) {
                    v.f((ViewGroup) activity.findViewById(R.id.content), activity.getString(zendesk.belvedere.ui.R$string.belvedere_permissions_rationale), BelvedereUi.f13317a.longValue(), activity.getString(zendesk.belvedere.ui.R$string.belvedere_navigate_to_settings), new ViewOnClickListenerC0173b(activity));
                }
            }

            @Override // zendesk.belvedere.r.d
            public void b(List list) {
                FragmentActivity activity = this.f13333a.getActivity();
                if (activity == null || activity.isChangingConfigurations()) {
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
                viewGroup.post(new RunnableC0172a(list, activity, viewGroup));
            }
        }

        public void f(AppCompatActivity appCompatActivity) {
            d dVarB = BelvedereUi.b(appCompatActivity);
            dVarB.f(this.f13327c, new a(dVarB));
        }

        public b g() {
            this.f13327c.add(zendesk.belvedere.a.c(this.f13325a).a().a());
            return this;
        }

        public b h(String str, boolean z7) {
            this.f13327c.add(zendesk.belvedere.a.c(this.f13325a).b().a(z7).c(str).b());
            return this;
        }

        public b i(List list) {
            this.f13329e = new ArrayList(list);
            return this;
        }

        public b j(boolean z7) {
            this.f13332h = z7;
            return this;
        }

        public b k(long j7) {
            this.f13331g = j7;
            return this;
        }

        public b l(List list) {
            this.f13328d = new ArrayList(list);
            return this;
        }

        public b m(int... iArr) {
            ArrayList arrayList = new ArrayList(iArr.length);
            for (int i7 : iArr) {
                arrayList.add(Integer.valueOf(i7));
            }
            this.f13330f = arrayList;
            return this;
        }

        private b(Context context) {
            this.f13326b = true;
            this.f13327c = new ArrayList();
            this.f13328d = new ArrayList();
            this.f13329e = new ArrayList();
            this.f13330f = new ArrayList();
            this.f13331g = -1L;
            this.f13332h = false;
            this.f13325a = context;
        }
    }

    public static b a(Context context) {
        return new b(context);
    }

    public static d b(AppCompatActivity appCompatActivity) {
        d dVar;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("belvedere_image_stream");
        if (fragmentFindFragmentByTag instanceof d) {
            dVar = (d) fragmentFindFragmentByTag;
        } else {
            dVar = new d();
            supportFragmentManager.beginTransaction().add(dVar, "belvedere_image_stream").commitNow();
        }
        dVar.p(KeyboardHelper.l(appCompatActivity));
        return dVar;
    }

    public static class UiConfig implements Parcelable {
        public static final Parcelable.Creator<UiConfig> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f13318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f13319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f13320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f13321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f13322e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f13323f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f13324g;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public UiConfig createFromParcel(Parcel parcel) {
                return new UiConfig(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public UiConfig[] newArray(int i7) {
                return new UiConfig[i7];
            }
        }

        UiConfig(List list, List list2, List list3, boolean z7, List list4, long j7, boolean z8) {
            this.f13318a = list;
            this.f13319b = list2;
            this.f13320c = list3;
            this.f13322e = z7;
            this.f13321d = list4;
            this.f13323f = j7;
            this.f13324g = z8;
        }

        List A() {
            return this.f13318a;
        }

        long B() {
            return this.f13323f;
        }

        List C() {
            return this.f13319b;
        }

        List D() {
            return this.f13321d;
        }

        boolean E() {
            return this.f13324g;
        }

        List d() {
            return this.f13320c;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeTypedList(this.f13318a);
            parcel.writeTypedList(this.f13319b);
            parcel.writeTypedList(this.f13320c);
            parcel.writeList(this.f13321d);
            parcel.writeInt(this.f13322e ? 1 : 0);
            parcel.writeLong(this.f13323f);
            parcel.writeInt(this.f13324g ? 1 : 0);
        }

        UiConfig(Parcel parcel) {
            this.f13318a = parcel.createTypedArrayList(MediaIntent.CREATOR);
            Parcelable.Creator<MediaResult> creator = MediaResult.CREATOR;
            this.f13319b = parcel.createTypedArrayList(creator);
            this.f13320c = parcel.createTypedArrayList(creator);
            ArrayList arrayList = new ArrayList();
            this.f13321d = arrayList;
            parcel.readList(arrayList, Integer.class.getClassLoader());
            this.f13322e = parcel.readInt() == 1;
            this.f13323f = parcel.readLong();
            this.f13324g = parcel.readInt() == 1;
        }
    }
}
