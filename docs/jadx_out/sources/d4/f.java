package d4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public class f extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f7379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f7381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f7382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f7383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f7384l;

    public interface a extends a.InterfaceC0156a {
        void a();

        void b();
    }

    private void h(View view) {
        this.f7379g = (TextView) view.findViewById(R.id.content_tv);
        this.f7380h = (TextView) view.findViewById(R.id.cancel_tv);
        this.f7381i = (TextView) view.findViewById(R.id.submit_tv);
        this.f7383k = view.findViewById(R.id.cancel_tv);
        this.f7384l = view.findViewById(R.id.submit_tv);
        this.f7383k.setOnClickListener(new View.OnClickListener() { // from class: d4.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7344a.i(view2);
            }
        });
        this.f7384l.setOnClickListener(new View.OnClickListener() { // from class: d4.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7347a.j(view2);
            }
        });
    }

    public static f k() {
        return new f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void j(View view) {
        int id = view.getId();
        if (id == R.id.cancel_tv) {
            dismiss();
            a aVar = this.f7382j;
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        if (id != R.id.submit_tv) {
            return;
        }
        dismiss();
        a aVar2 = this.f7382j;
        if (aVar2 != null) {
            aVar2.a();
        }
    }

    @Override // u4.a
    protected void c(a.InterfaceC0156a interfaceC0156a) {
        super.c(interfaceC0156a);
        if (interfaceC0156a instanceof a) {
            this.f7382j = (a) interfaceC0156a;
        }
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_custom_contact_us, viewGroup, false);
        h(viewInflate);
        e();
        this.f7379g.setText(this.f12314e);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }
}
