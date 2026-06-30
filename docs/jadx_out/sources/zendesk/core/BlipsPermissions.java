package zendesk.core;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
class BlipsPermissions {
    private boolean behavioural;
    private boolean pathfinder;
    private boolean required;

    /* JADX INFO: renamed from: zendesk.core.BlipsPermissions$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$core$BlipsGroup;

        static {
            int[] iArr = new int[BlipsGroup.values().length];
            $SwitchMap$zendesk$core$BlipsGroup = iArr;
            try {
                iArr[BlipsGroup.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$core$BlipsGroup[BlipsGroup.BEHAVIOURAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$core$BlipsGroup[BlipsGroup.PATHFINDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @VisibleForTesting
    BlipsPermissions(boolean z7, boolean z8, boolean z9) {
        this.required = z7;
        this.behavioural = z8;
        this.pathfinder = z9;
    }

    boolean isEnabled(BlipsGroup blipsGroup) {
        int i7 = AnonymousClass1.$SwitchMap$zendesk$core$BlipsGroup[blipsGroup.ordinal()];
        if (i7 == 1) {
            return this.required;
        }
        if (i7 == 2) {
            return this.behavioural;
        }
        if (i7 != 3) {
            return false;
        }
        return this.pathfinder;
    }

    BlipsPermissions() {
        this(false, false, false);
    }
}
