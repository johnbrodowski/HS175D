package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingModule_ResourcesFactory implements b {
    private final a contextProvider;

    public MessagingModule_ResourcesFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static MessagingModule_ResourcesFactory create(a aVar) {
        return new MessagingModule_ResourcesFactory(aVar);
    }

    public static Resources resources(Context context) {
        return (Resources) d.f(MessagingModule.resources(context));
    }

    @Override // f6.a
    public Resources get() {
        return resources((Context) this.contextProvider.get());
    }
}
