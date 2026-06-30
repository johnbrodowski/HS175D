package zendesk.messaging;

import h5.b;

/* JADX INFO: loaded from: classes2.dex */
public final class BelvedereMediaHolder_Factory implements b {

    private static final class InstanceHolder {
        private static final BelvedereMediaHolder_Factory INSTANCE = new BelvedereMediaHolder_Factory();
    }

    public static BelvedereMediaHolder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BelvedereMediaHolder newInstance() {
        return new BelvedereMediaHolder();
    }

    @Override // f6.a
    public BelvedereMediaHolder get() {
        return newInstance();
    }
}
