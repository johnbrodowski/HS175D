package zendesk.messaging.ui;

import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import e5.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import zendesk.messaging.MessagingItem;
import zendesk.messaging.R$dimen;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class MessagingCellPropsFactory {
    private final int defaultSpacing;
    private final int groupSpacing;

    private enum InteractionType {
        QUERY,
        RESPONSE,
        NONE
    }

    public MessagingCellPropsFactory(@NonNull Resources resources) {
        this.defaultSpacing = resources.getDimensionPixelSize(R$dimen.zui_cell_vertical_spacing_default);
        this.groupSpacing = resources.getDimensionPixelSize(R$dimen.zui_cell_vertical_spacing_group);
    }

    private static InteractionType classifyInteraction(@NonNull MessagingItem messagingItem) {
        return messagingItem instanceof MessagingItem.Response ? InteractionType.RESPONSE : InteractionType.NONE;
    }

    private MessagingCellProps generateCellProps(@Nullable MessagingItem messagingItem, @NonNull MessagingItem messagingItem2, @Nullable MessagingItem messagingItem3) {
        return new MessagingCellProps(labelVisibility(messagingItem2, messagingItem), cellSpacing(messagingItem2, messagingItem3), avatarVisibility(messagingItem2, messagingItem3));
    }

    @VisibleForTesting
    int avatarVisibility(@NonNull MessagingItem messagingItem, @Nullable MessagingItem messagingItem2) {
        InteractionType interactionTypeClassifyInteraction = classifyInteraction(messagingItem);
        if (interactionTypeClassifyInteraction == InteractionType.QUERY) {
            return 4;
        }
        if (messagingItem2 != null && interactionTypeClassifyInteraction == classifyInteraction(messagingItem2)) {
            return ((messagingItem instanceof MessagingItem.Response) && (messagingItem2 instanceof MessagingItem.Response) && !((MessagingItem.Response) messagingItem).getAgentDetails().getAgentId().equals(((MessagingItem.Response) messagingItem2).getAgentDetails().getAgentId())) ? 0 : 4;
        }
        return 0;
    }

    @VisibleForTesting
    int cellSpacing(@NonNull MessagingItem messagingItem, @Nullable MessagingItem messagingItem2) {
        return messagingItem2 == null ? this.defaultSpacing : classifyInteraction(messagingItem) == classifyInteraction(messagingItem2) ? this.groupSpacing : this.defaultSpacing;
    }

    public List<MessagingCellProps> create(@NonNull List<MessagingItem> list) {
        if (a.g(list)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        int i7 = 0;
        while (i7 < list.size()) {
            MessagingItem messagingItem = null;
            MessagingItem messagingItem2 = i7 > 0 ? list.get(i7 - 1) : null;
            MessagingItem messagingItem3 = list.get(i7);
            i7++;
            if (i7 < list.size()) {
                messagingItem = list.get(i7);
            }
            arrayList.add(generateCellProps(messagingItem2, messagingItem3, messagingItem));
        }
        return arrayList;
    }

    @VisibleForTesting
    int labelVisibility(@NonNull MessagingItem messagingItem, @Nullable MessagingItem messagingItem2) {
        InteractionType interactionTypeClassifyInteraction = classifyInteraction(messagingItem);
        if (interactionTypeClassifyInteraction == InteractionType.QUERY || messagingItem2 == null || interactionTypeClassifyInteraction != classifyInteraction(messagingItem2)) {
            return 0;
        }
        return ((messagingItem instanceof MessagingItem.Response) && (messagingItem2 instanceof MessagingItem.Response) && !((MessagingItem.Response) messagingItem).getAgentDetails().getAgentId().equals(((MessagingItem.Response) messagingItem2).getAgentDetails().getAgentId())) ? 0 : 8;
    }
}
