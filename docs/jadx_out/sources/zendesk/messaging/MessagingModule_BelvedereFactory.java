package zendesk.messaging;

import android.content.Context;
import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingModule_BelvedereFactory implements b {
    private final a contextProvider;

    public MessagingModule_BelvedereFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static zendesk.belvedere.a belvedere(Context context) {
        return (zendesk.belvedere.a) d.f(MessagingModule.belvedere(context));
    }

    public static MessagingModule_BelvedereFactory create(a aVar) {
        return new MessagingModule_BelvedereFactory(aVar);
    }

    @Override // f6.a
    public zendesk.belvedere.a get() {
        return belvedere((Context) this.contextProvider.get());
    }
}
