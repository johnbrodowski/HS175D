package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.q;
import java.util.List;
import zendesk.belvedere.a;

/* JADX INFO: loaded from: classes2.dex */
interface MessagingComponent {

    public interface Builder {
        Builder appContext(Context context);

        MessagingComponent build();

        Builder engines(List<Engine> list);

        Builder messagingConfiguration(MessagingConfiguration messagingConfiguration);
    }

    a belvedere();

    BelvedereMediaHolder belvedereMediaHolder();

    MessagingConfiguration messagingConfiguration();

    MessagingViewModel messagingViewModel();

    q picasso();

    Resources resources();
}
