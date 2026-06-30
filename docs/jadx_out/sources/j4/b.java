package j4;

import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlyRemoteIdInfo;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void A(FlyReceiveGPSInfo flyReceiveGPSInfo);

    void E(FlyReceiveInfo2 flyReceiveInfo2);

    void J(int i7);

    void l(FlyReceiveBaseInfo flyReceiveBaseInfo);

    void n(FlyReceiveInfo flyReceiveInfo);

    void w(int i7);

    default void H(byte[] bArr) {
    }

    default void M(FlyRemoteIdInfo flyRemoteIdInfo) {
    }

    default void b(boolean z7) {
    }

    default void q(n4.d dVar) {
    }

    default void z(com.hy.syma.model.d dVar) {
    }
}
