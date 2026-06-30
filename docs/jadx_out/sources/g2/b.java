package g2;

import android.os.IInterface;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {
    d G();

    CameraPosition Q();

    void R(m mVar);

    d2.r X(PolylineOptions polylineOptions);

    void Y(b0 b0Var);

    void clear();

    void h(int i7);

    d2.o n0(MarkerOptions markerOptions);

    void p(i iVar);

    g q();

    void r0(z1.b bVar);

    d2.l y(CircleOptions circleOptions);
}
