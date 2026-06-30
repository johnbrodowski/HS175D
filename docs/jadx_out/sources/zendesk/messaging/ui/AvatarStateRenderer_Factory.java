package zendesk.messaging.ui;

import com.squareup.picasso.q;
import f6.a;
import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class AvatarStateRenderer_Factory implements b {
    private final a picassoProvider;

    public AvatarStateRenderer_Factory(a aVar) {
        this.picassoProvider = aVar;
    }

    public static AvatarStateRenderer_Factory create(a aVar) {
        return new AvatarStateRenderer_Factory(aVar);
    }

    public static AvatarStateRenderer newInstance(q qVar) {
        return new AvatarStateRenderer(qVar);
    }

    @Override // f6.a
    public AvatarStateRenderer get() {
        return newInstance((q) this.picassoProvider.get());
    }
}
