package zendesk.messaging;

import android.content.Context;
import f6.a;
import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class TimestampFactory_Factory implements b {
    private final a contextProvider;

    public TimestampFactory_Factory(a aVar) {
        this.contextProvider = aVar;
    }

    public static TimestampFactory_Factory create(a aVar) {
        return new TimestampFactory_Factory(aVar);
    }

    public static TimestampFactory newInstance(Context context) {
        return new TimestampFactory(context);
    }

    @Override // f6.a
    public TimestampFactory get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
