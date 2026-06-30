package zendesk.support.request;

import android.view.MenuItem;
import android.view.View;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.zendesk.sdk.R$id;
import java.util.Collection;
import java.util.List;
import zendesk.belvedere.MediaResult;
import zendesk.belvedere.d;
import zendesk.support.request.RequestViewConversationsDisabled;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentAttachmentCarousel implements d.b, Listener<AttachmentCarouselModel>, RequestViewConversationsDisabled.MenuItemsDelegate {
    private final ActionFactory actionFactory;
    private final AppCompatActivity activity;
    private MenuItem attachmentButton;
    private final AttachmentHelper attachmentHelper;
    private final Dispatcher dispatcher;
    private final d imageStream;
    private final RecyclerView recyclerView;
    private final ScrollView scrollView;
    private boolean attachmentSupportEnabled = false;
    private final StateSelector<AttachmentCarouselModel> selector = new AttachmentCarouselSelector();

    static class AttachmentCarouselModel {
        private final Collection<StateRequestAttachment> additionalAttachments;
        private final boolean isAttachmentSupportEnabled;
        private final boolean isLoading;
        private final long maxAttachmentSize;
        private final Collection<StateRequestAttachment> selectedAttachments;

        AttachmentCarouselModel(Collection<StateRequestAttachment> collection, Collection<StateRequestAttachment> collection2, boolean z7, boolean z8, long j7) {
            this.selectedAttachments = collection;
            this.additionalAttachments = collection2;
            this.isLoading = z7;
            this.isAttachmentSupportEnabled = z8;
            this.maxAttachmentSize = j7;
        }

        Collection<StateRequestAttachment> getAdditionalAttachments() {
            return this.additionalAttachments;
        }

        long getMaxAttachmentSize() {
            return this.maxAttachmentSize;
        }

        Collection<StateRequestAttachment> getSelectedAttachments() {
            return this.selectedAttachments;
        }

        boolean isAttachmentSupportEnabled() {
            return this.isAttachmentSupportEnabled;
        }

        boolean isLoading() {
            return this.isLoading;
        }
    }

    static class AttachmentCarouselSelector implements StateSelector<AttachmentCarouselModel> {
        AttachmentCarouselSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        @Nullable
        public AttachmentCarouselModel selectData(@NonNull State state) {
            StateAttachments stateAttachmentsFromState = StateAttachments.fromState(state);
            StateConfig stateConfigFromState = StateConfig.fromState(state);
            return new AttachmentCarouselModel(stateAttachmentsFromState.getSelectedAttachments(), stateAttachmentsFromState.getAllSelectedAttachments(), StateProgress.fomState(state).getRunningRequests() > 0, stateConfigFromState.getSettings().isAttachmentsEnabled(), stateConfigFromState.getSettings().getMaxAttachmentSize());
        }
    }

    ComponentAttachmentCarousel(Dispatcher dispatcher, ActionFactory actionFactory, d dVar, AppCompatActivity appCompatActivity, AttachmentHelper attachmentHelper, RecyclerView recyclerView) {
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.imageStream = dVar;
        this.activity = appCompatActivity;
        this.attachmentHelper = attachmentHelper;
        this.recyclerView = recyclerView;
        this.scrollView = (ScrollView) appCompatActivity.findViewById(R$id.request_conversations_disabled_scrollview);
        initImagePicker();
    }

    private void attachmentButtonVisibility(boolean z7, boolean z8) {
        MenuItem menuItem = this.attachmentButton;
        if (menuItem != null) {
            menuItem.setVisible(z7);
            this.attachmentButton.getActionView().setEnabled(z8);
        }
    }

    private void attachmentCount(int i7) {
        MenuItem menuItem = this.attachmentButton;
        if (menuItem != null) {
            ((ViewCellAttachmentMenuItem) menuItem.getActionView()).setBadgeCount(i7);
        }
    }

    private void initImagePicker() {
        this.imageStream.c(this);
        if (this.imageStream.e().getInputTrap().hasFocus()) {
            this.scrollView.requestFocus();
        }
        if (this.imageStream.q()) {
            this.scrollView.post(new Runnable() { // from class: zendesk.support.request.ComponentAttachmentCarousel.1
                @Override // java.lang.Runnable
                public void run() {
                    ComponentAttachmentCarousel.this.onAddAttachmentsRequested(true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAddAttachmentsRequested(boolean z7) {
        if (!this.imageStream.g()) {
            this.attachmentHelper.showImagePicker(this.activity);
        } else if (z7) {
            this.imageStream.dismiss();
        }
    }

    private void scroll(final int i7) {
        this.scrollView.post(new Runnable() { // from class: zendesk.support.request.ComponentAttachmentCarousel.2
            @Override // java.lang.Runnable
            public void run() {
                ComponentAttachmentCarousel.this.scrollView.fullScroll(i7);
            }
        });
    }

    StateSelector<AttachmentCarouselModel> getSelector() {
        return this.selector;
    }

    @Override // zendesk.belvedere.d.b
    public void onDismissed() {
        this.scrollView.requestFocus();
        scroll(33);
    }

    @Override // zendesk.belvedere.d.b
    public void onMediaDeselected(List<MediaResult> list) {
        this.dispatcher.dispatch(this.actionFactory.deselectAttachment(list));
        onAddAttachmentsRequested(false);
    }

    @Override // zendesk.belvedere.d.b
    public void onMediaSelected(List<MediaResult> list) {
        this.dispatcher.dispatch(this.actionFactory.selectAttachment(list));
        onAddAttachmentsRequested(false);
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsClicked(MenuItem menuItem) {
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsInflated(MenuItem menuItem, MenuItem menuItem2) {
        this.attachmentButton = menuItem2;
        menuItem2.getActionView().setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.request.ComponentAttachmentCarousel.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ComponentAttachmentCarousel.this.onAddAttachmentsRequested(true);
            }
        });
        attachmentButtonVisibility(this.attachmentSupportEnabled, true);
    }

    @Override // zendesk.belvedere.d.b
    public void onVisible() {
        scroll(130);
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull AttachmentCarouselModel attachmentCarouselModel) {
        boolean zIsAttachmentSupportEnabled = attachmentCarouselModel.isAttachmentSupportEnabled();
        this.attachmentSupportEnabled = zIsAttachmentSupportEnabled;
        attachmentButtonVisibility(zIsAttachmentSupportEnabled, !attachmentCarouselModel.isLoading());
        if (attachmentCarouselModel.isLoading()) {
            return;
        }
        this.attachmentHelper.updateAttachments(attachmentCarouselModel.getSelectedAttachments(), attachmentCarouselModel.getAdditionalAttachments());
        this.attachmentHelper.updateMaxFileSize(attachmentCarouselModel.getMaxAttachmentSize());
        attachmentCount(this.attachmentHelper.getSelectedAttachments().size());
        if (this.attachmentHelper.getSelectedAttachments().size() > 0) {
            scroll(130);
        } else {
            scroll(33);
        }
        this.recyclerView.getAdapter().notifyDataSetChanged();
    }
}
