package t4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Toast f10918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static TextView f10919b;

    public static void a() {
        f10918a = null;
    }

    public static void b(Context context) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.toast_layout, (ViewGroup) null);
        f10919b = (TextView) linearLayout.findViewById(R.id.toast_tv);
        Toast toast = new Toast(context);
        f10918a = toast;
        toast.setGravity(87, 0, com.jaygoo.widget.d.b(context, 100.0f));
        f10918a.setView(linearLayout);
    }

    private static void c(int i7) {
        f10919b.setText(i7);
    }

    private static void d(CharSequence charSequence) {
        f10919b.setText(charSequence);
    }

    public static void e(Context context, int i7) {
        if (context == null) {
            return;
        }
        if (f10918a == null) {
            b(context);
        }
        f10918a.setDuration(0);
        c(i7);
        f10918a.show();
    }

    public static void f(Context context, int i7, int i8) {
        if (context == null) {
            return;
        }
        if (f10918a == null) {
            b(context);
        }
        f10918a.setDuration(i8);
        c(i7);
        f10918a.show();
    }

    public static void g(Context context, CharSequence charSequence) {
        if (context == null) {
            return;
        }
        if (f10918a == null) {
            b(context);
        }
        f10918a.setDuration(0);
        d(charSequence);
        f10918a.show();
    }

    public static void h(Context context, String str, int i7) {
        if (context == null) {
            return;
        }
        if (f10918a == null) {
            b(context);
        }
        f10918a.setDuration(i7);
        d(str);
        f10918a.show();
    }
}
