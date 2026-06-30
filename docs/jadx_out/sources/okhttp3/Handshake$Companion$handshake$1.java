package okhttp3;

import java.security.cert.Certificate;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: classes.dex */
final class Handshake$Companion$handshake$1 extends k implements q6.a {
    final /* synthetic */ List $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Handshake$Companion$handshake$1(List list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // q6.a
    public final List<Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
