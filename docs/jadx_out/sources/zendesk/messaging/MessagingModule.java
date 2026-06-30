package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.q;
import zendesk.belvedere.a;

/* JADX INFO: loaded from: classes2.dex */
abstract class MessagingModule {
    static a belvedere(Context context) {
        return a.c(context);
    }

    static q picasso(Context context) {
        return new q.b(context).a();
    }

    static Resources resources(Context context) {
        return context.getResources();
    }
}
