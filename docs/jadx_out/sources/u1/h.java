package u1;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.internal.SignInButtonConfig;
import z1.f;

/* JADX INFO: loaded from: classes.dex */
public final class h extends z1.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f12258c = new h();

    private h() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View c(Context context, int i7, int i8) {
        return f12258c.e(context, i7, i8);
    }

    private final View e(Context context, int i7, int i8) throws f.a {
        try {
            SignInButtonConfig signInButtonConfig = new SignInButtonConfig(i7, i8, null);
            return (View) z1.d.v0(((e) b(context)).n(z1.d.w0(context), signInButtonConfig));
        } catch (Exception e8) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("Could not get button with size ");
            sb.append(i7);
            sb.append(" and color ");
            sb.append(i8);
            throw new f.a(sb.toString(), e8);
        }
    }

    @Override // z1.f
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final e a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new k(iBinder);
    }
}
