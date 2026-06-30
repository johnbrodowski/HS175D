package zendesk.support;

import h5.b;
import h5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportApplicationModule_ProvidesZendeskTrackerFactory implements b {
    private final SupportApplicationModule module;

    public SupportApplicationModule_ProvidesZendeskTrackerFactory(SupportApplicationModule supportApplicationModule) {
        this.module = supportApplicationModule;
    }

    public static SupportApplicationModule_ProvidesZendeskTrackerFactory create(SupportApplicationModule supportApplicationModule) {
        return new SupportApplicationModule_ProvidesZendeskTrackerFactory(supportApplicationModule);
    }

    public static ZendeskTracker providesZendeskTracker(SupportApplicationModule supportApplicationModule) {
        return (ZendeskTracker) d.f(supportApplicationModule.providesZendeskTracker());
    }

    @Override // f6.a
    public ZendeskTracker get() {
        return providesZendeskTracker(this.module);
    }
}
