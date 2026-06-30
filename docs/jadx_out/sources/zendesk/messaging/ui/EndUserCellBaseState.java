package zendesk.messaging.ui;

import zendesk.messaging.MessagingItem$Query$Status;

/* JADX INFO: loaded from: classes2.dex */
abstract class EndUserCellBaseState {
    abstract String getId();

    abstract MessageActionListener getMessageActionListener();

    abstract MessagingCellProps getProps();

    abstract MessagingItem$Query$Status getStatus();
}
