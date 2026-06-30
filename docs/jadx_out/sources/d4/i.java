package d4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class i extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f7405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f7406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f7407i;

    public interface a {
        void a();
    }

    private void h(View view) {
        this.f7406h = view.findViewById(R.id.cancel_tv);
        this.f7407i = view.findViewById(R.id.submit_tv);
        this.f7406h.setOnClickListener(new View.OnClickListener() { // from class: d4.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7401a.i(view2);
            }
        });
        this.f7407i.setOnClickListener(new View.OnClickListener() { // from class: d4.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7403a.j(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void j(View view) {
        if (this.f7405g != null) {
            if (view.getId() == R.id.submit_tv) {
                this.f7405g.a();
            }
            dismiss();
        }
    }

    public void l(a aVar) {
        this.f7405g = aVar;
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_deregister, viewGroup, false);
        h(viewInflate);
        e();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
