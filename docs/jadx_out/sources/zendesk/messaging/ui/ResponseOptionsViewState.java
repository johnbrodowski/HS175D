package zendesk.messaging.ui;

import java.util.List;
import zendesk.messaging.MessagingItem;

/* JADX INFO: loaded from: classes2.dex */
abstract class ResponseOptionsViewState {
    abstract List<MessagingItem.Option> getOptions();

    abstract MessagingCellProps getProps();
}
