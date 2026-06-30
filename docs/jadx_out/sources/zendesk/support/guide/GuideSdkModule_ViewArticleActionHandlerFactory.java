package zendesk.support.guide;

import h5.b;
import h5.d;
import zendesk.core.ActionHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class GuideSdkModule_ViewArticleActionHandlerFactory implements b {

    private static final class InstanceHolder {
        private static final GuideSdkModule_ViewArticleActionHandlerFactory INSTANCE = new GuideSdkModule_ViewArticleActionHandlerFactory();

        private InstanceHolder() {
        }
    }

    public static GuideSdkModule_ViewArticleActionHandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActionHandler viewArticleActionHandler() {
        return (ActionHandler) d.f(GuideSdkModule.viewArticleActionHandler());
    }

    @Override // f6.a
    public ActionHandler get() {
        return viewArticleActionHandler();
    }
}
