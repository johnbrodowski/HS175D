package zendesk.messaging.ui;

import android.content.res.Resources;
import f6.a;
import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingCellPropsFactory_Factory implements b {
    private final a resourcesProvider;

    public MessagingCellPropsFactory_Factory(a aVar) {
        this.resourcesProvider = aVar;
    }

    public static MessagingCellPropsFactory_Factory create(a aVar) {
        return new MessagingCellPropsFactory_Factory(aVar);
    }

    public static MessagingCellPropsFactory newInstance(Resources resources) {
        return new MessagingCellPropsFactory(resources);
    }

    @Override // f6.a
    public MessagingCellPropsFactory get() {
        return newInstance((Resources) this.resourcesProvider.get());
    }
}
