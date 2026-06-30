package zendesk.messaging.ui;

import androidx.appcompat.app.AppCompatActivity;
import f6.a;
import h5.b;
import zendesk.belvedere.d;
import zendesk.messaging.BelvedereMediaHolder;

/* JADX INFO: loaded from: classes2.dex */
public final class InputBoxAttachmentClickListener_Factory implements b {
    private final a activityProvider;
    private final a belvedereMediaHolderProvider;
    private final a imageStreamProvider;

    public InputBoxAttachmentClickListener_Factory(a aVar, a aVar2, a aVar3) {
        this.activityProvider = aVar;
        this.imageStreamProvider = aVar2;
        this.belvedereMediaHolderProvider = aVar3;
    }

    public static InputBoxAttachmentClickListener_Factory create(a aVar, a aVar2, a aVar3) {
        return new InputBoxAttachmentClickListener_Factory(aVar, aVar2, aVar3);
    }

    public static InputBoxAttachmentClickListener newInstance(AppCompatActivity appCompatActivity, d dVar, BelvedereMediaHolder belvedereMediaHolder) {
        return new InputBoxAttachmentClickListener(appCompatActivity, dVar, belvedereMediaHolder);
    }

    @Override // f6.a
    public InputBoxAttachmentClickListener get() {
        return newInstance((AppCompatActivity) this.activityProvider.get(), (d) this.imageStreamProvider.get(), (BelvedereMediaHolder) this.belvedereMediaHolderProvider.get());
    }
}
