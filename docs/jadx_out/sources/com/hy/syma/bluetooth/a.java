package com.hy.syma.bluetooth;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Fragment;
import android.content.DialogInterface;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f5712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f5713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f5714c;

    /* JADX INFO: renamed from: com.hy.syma.bluetooth.a$a, reason: collision with other inner class name */
    class DialogInterfaceOnClickListenerC0042a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f5715a;

        DialogInterfaceOnClickListenerC0042a(String[] strArr) {
            this.f5715a = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            a aVar = a.this;
            aVar.d(aVar.f5712a, this.f5715a, 1000);
        }
    }

    public interface b {
        void a(String... strArr);

        void b(String... strArr);
    }

    public a(Object obj) {
        c(obj);
        this.f5712a = obj;
    }

    private void c(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Activity or Fragment should not be null");
        }
        boolean z7 = obj instanceof Activity;
        boolean z8 = obj instanceof Fragment;
        if (z8 || z7) {
            return;
        }
        if (z8 && h()) {
            return;
        }
        if (!z8) {
            throw new IllegalArgumentException("Caller must be an Activity or a Fragment.");
        }
        throw new IllegalArgumentException("Target SDK needs to be greater than 23 if caller is android.app.Fragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Object obj, String[] strArr, int i7) {
        if (obj instanceof Activity) {
            ActivityCompat.requestPermissions((Activity) obj, strArr, i7);
            return;
        }
        boolean z7 = obj instanceof Fragment;
        if (z7) {
            ((Fragment) obj).requestPermissions(strArr, i7);
        } else if (z7) {
            ((Fragment) obj).requestPermissions(strArr, i7);
        }
    }

    private static Activity e(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        boolean z7 = obj instanceof Fragment;
        if (z7) {
            return ((Fragment) obj).getActivity();
        }
        if (z7) {
            return ((Fragment) obj).getActivity();
        }
        return null;
    }

    public static boolean g(Object obj, String... strArr) {
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(e(obj), str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean h() {
        return true;
    }

    private static boolean j(Object obj, String str) {
        if (obj instanceof Activity) {
            return ActivityCompat.shouldShowRequestPermissionRationale((Activity) obj, str);
        }
        boolean z7 = obj instanceof Fragment;
        if (z7) {
            return ((Fragment) obj).shouldShowRequestPermissionRationale(str);
        }
        if (z7) {
            return ((Fragment) obj).shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    public void f(int i7, String[] strArr, int[] iArr) {
        b bVar;
        b bVar2;
        if (i7 != 1000) {
            return;
        }
        int length = iArr.length;
        boolean z7 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                z7 = true;
                break;
            } else if (iArr[i8] != 0) {
                break;
            } else {
                i8++;
            }
        }
        if (z7 && (bVar2 = this.f5713b) != null) {
            bVar2.a((String[]) this.f5714c.toArray());
        } else {
            if (z7 || (bVar = this.f5713b) == null) {
                return;
            }
            bVar.b((String[]) this.f5714c.toArray());
        }
    }

    public void i(CharSequence charSequence, b bVar, String... strArr) {
        if (bVar != null) {
            this.f5713b = bVar;
        }
        this.f5714c = Arrays.asList(strArr);
        if (g(this.f5712a, strArr)) {
            b bVar2 = this.f5713b;
            if (bVar2 != null) {
                bVar2.a(strArr);
                return;
            }
            return;
        }
        boolean z7 = false;
        for (String str : strArr) {
            z7 = z7 || j(this.f5712a, str);
        }
        if (z7) {
            k(charSequence, new DialogInterfaceOnClickListenerC0042a(strArr));
        } else {
            d(this.f5712a, strArr, 1000);
        }
    }

    public void k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        new AlertDialog.Builder(e(this.f5712a)).setMessage(charSequence).setPositiveButton(e(this.f5712a).getString(R.string.ok), onClickListener).setNegativeButton(e(this.f5712a).getString(R.string.cancel), (DialogInterface.OnClickListener) null).setCancelable(false).create().show();
    }
}
