package d4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.view.BandChartView;
import d4.e0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConstraintLayout f7330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BandChartView f7331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.hy.syma.helper.i f7332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SettingHelper f7333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r4.c f7334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.hy.syma.model.b f7335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.hy.syma.usb.a f7336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f7337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    e0.e f7339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f7340k;

    class a implements BandChartView.a {
        a() {
        }

        @Override // com.hy.syma.view.BandChartView.a
        public void a(int i7, int i8) {
            if (c.this.f7339j.a(i7, i8)) {
                c.this.f7338i = i7;
            } else {
                c.this.f7331b.setSelect(c.this.f7338i);
            }
        }
    }

    private void f(View view) {
        this.f7330a = (ConstraintLayout) view.findViewById(R.id.main_band_layout);
        this.f7331b = (BandChartView) view.findViewById(R.id.band_chart_view);
        View viewFindViewById = view.findViewById(R.id.image_band_tv);
        this.f7340k = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: d4.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7317a.h(view2);
            }
        });
    }

    private void g() {
        this.f7331b.c(this.f7337h, this.f7338i);
        this.f7331b.setOnSelectListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void h(View view) {
        view.getId();
    }

    public void j(e0.e eVar) {
        this.f7339j = eVar;
    }

    public void k(int i7) {
        this.f7338i = i7;
        BandChartView bandChartView = this.f7331b;
        if (bandChartView != null) {
            bandChartView.setSelect(i7);
        }
    }

    public void l(List list) {
        this.f7337h = list;
        BandChartView bandChartView = this.f7331b;
        if (bandChartView != null) {
            bandChartView.c(list, this.f7338i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.include_main_band, viewGroup, false);
        f(viewInflate);
        SettingHelper settingHelperO = SettingHelper.O(getContext());
        this.f7333d = settingHelperO;
        this.f7335f = settingHelperO.h();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getContext());
        this.f7332c = iVarE;
        iVarE.h();
        this.f7334e = r4.c.a(getContext());
        this.f7336g = com.hy.syma.usb.a.e0();
        g();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
