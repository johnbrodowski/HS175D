package zendesk.messaging;

import android.content.Context;
import com.squareup.picasso.q;
import f6.a;
import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingModule_PicassoFactory implements b {
    private final a contextProvider;

    public MessagingModule_PicassoFactory(a aVar) {
        this.contextProvider = aVar;
    }

    public static MessagingModule_PicassoFactory create(a aVar) {
        return new MessagingModule_PicassoFactory(aVar);
    }

    public static q picasso(Context context) {
        return (q) d.f(MessagingModule.picasso(context));
    }

    @Override // f6.a
    public q get() {
        return picasso((Context) this.contextProvider.get());
    }
}
