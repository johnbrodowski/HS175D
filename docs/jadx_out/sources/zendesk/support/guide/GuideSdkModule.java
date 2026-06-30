package zendesk.support.guide;

import e7.b;
import zendesk.core.ActionHandler;

/* JADX INFO: loaded from: classes2.dex */
class GuideSdkModule {
    GuideSdkModule() {
    }

    static ActionHandler viewArticleActionHandler() {
        return new ViewArticleActionHandler();
    }

    b configurationHelper() {
        return new b();
    }
}
