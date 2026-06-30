package zendesk.messaging.ui;

import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class AvatarStateFactory_Factory implements b {

    private static final class InstanceHolder {
        private static final AvatarStateFactory_Factory INSTANCE = new AvatarStateFactory_Factory();
    }

    public static AvatarStateFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AvatarStateFactory newInstance() {
        return new AvatarStateFactory();
    }

    @Override // f6.a
    public AvatarStateFactory get() {
        return newInstance();
    }
}
