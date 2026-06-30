package zendesk.messaging;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.squareup.picasso.q;
import f6.a;
import h5.b;
import h5.c;
import h5.d;
import zendesk.messaging.MessagingActivityComponent;
import zendesk.messaging.ui.AvatarStateFactory_Factory;
import zendesk.messaging.ui.AvatarStateRenderer_Factory;
import zendesk.messaging.ui.InputBoxAttachmentClickListener_Factory;
import zendesk.messaging.ui.InputBoxConsumer_Factory;
import zendesk.messaging.ui.MessagingCellFactory;
import zendesk.messaging.ui.MessagingCellFactory_Factory;
import zendesk.messaging.ui.MessagingCellPropsFactory_Factory;
import zendesk.messaging.ui.MessagingComposer;
import zendesk.messaging.ui.MessagingComposer_Factory;

/* JADX INFO: loaded from: classes2.dex */
abstract class DaggerMessagingActivityComponent {

    private static final class Builder implements MessagingActivityComponent.Builder {
        private AppCompatActivity activity;
        private MessagingComponent messagingComponent;

        private Builder() {
        }

        @Override // zendesk.messaging.MessagingActivityComponent.Builder
        public MessagingActivityComponent build() {
            d.a(this.activity, AppCompatActivity.class);
            d.a(this.messagingComponent, MessagingComponent.class);
            return new MessagingActivityComponentImpl(this.messagingComponent, this.activity);
        }

        @Override // zendesk.messaging.MessagingActivityComponent.Builder
        public Builder activity(AppCompatActivity appCompatActivity) {
            this.activity = (AppCompatActivity) d.b(appCompatActivity);
            return this;
        }

        @Override // zendesk.messaging.MessagingActivityComponent.Builder
        public Builder messagingComponent(MessagingComponent messagingComponent) {
            this.messagingComponent = (MessagingComponent) d.b(messagingComponent);
            return this;
        }
    }

    private static final class MessagingActivityComponentImpl implements MessagingActivityComponent {
        private a activityProvider;
        private a avatarStateRendererProvider;
        private a belvedereMediaHolderProvider;
        private a belvedereMediaResolverCallbackProvider;
        private a belvedereProvider;
        private a belvedereUiProvider;
        private a dateProvider;
        private a eventFactoryProvider;
        private a handlerProvider;
        private a inputBoxAttachmentClickListenerProvider;
        private a inputBoxConsumerProvider;
        private final MessagingActivityComponentImpl messagingActivityComponentImpl;
        private a messagingCellFactoryProvider;
        private a messagingCellPropsFactoryProvider;
        private final MessagingComponent messagingComponent;
        private a messagingComponentProvider;
        private a messagingComposerProvider;
        private a messagingDialogProvider;
        private a messagingViewModelProvider;
        private a multilineResponseOptionsEnabledProvider;
        private a picassoProvider;
        private a resourcesProvider;
        private a typingEventDispatcherProvider;

        private static final class BelvedereMediaHolderProvider implements a {
            private final MessagingComponent messagingComponent;

            BelvedereMediaHolderProvider(MessagingComponent messagingComponent) {
                this.messagingComponent = messagingComponent;
            }

            @Override // f6.a
            public BelvedereMediaHolder get() {
                return (BelvedereMediaHolder) d.e(this.messagingComponent.belvedereMediaHolder());
            }
        }

        private static final class BelvedereProvider implements a {
            private final MessagingComponent messagingComponent;

            BelvedereProvider(MessagingComponent messagingComponent) {
                this.messagingComponent = messagingComponent;
            }

            @Override // f6.a
            public zendesk.belvedere.a get() {
                return (zendesk.belvedere.a) d.e(this.messagingComponent.belvedere());
            }
        }

        private static final class MessagingViewModelProvider implements a {
            private final MessagingComponent messagingComponent;

            MessagingViewModelProvider(MessagingComponent messagingComponent) {
                this.messagingComponent = messagingComponent;
            }

            @Override // f6.a
            public MessagingViewModel get() {
                return (MessagingViewModel) d.e(this.messagingComponent.messagingViewModel());
            }
        }

        private static final class PicassoProvider implements a {
            private final MessagingComponent messagingComponent;

            PicassoProvider(MessagingComponent messagingComponent) {
                this.messagingComponent = messagingComponent;
            }

            @Override // f6.a
            public q get() {
                return (q) d.e(this.messagingComponent.picasso());
            }
        }

        private static final class ResourcesProvider implements a {
            private final MessagingComponent messagingComponent;

            ResourcesProvider(MessagingComponent messagingComponent) {
                this.messagingComponent = messagingComponent;
            }

            @Override // f6.a
            public Resources get() {
                return (Resources) d.e(this.messagingComponent.resources());
            }
        }

        private void initialize(MessagingComponent messagingComponent, AppCompatActivity appCompatActivity) {
            ResourcesProvider resourcesProvider = new ResourcesProvider(messagingComponent);
            this.resourcesProvider = resourcesProvider;
            this.messagingCellPropsFactoryProvider = h5.a.a(MessagingCellPropsFactory_Factory.create(resourcesProvider));
            this.dateProvider = h5.a.a(MessagingActivityModule_DateProviderFactory.create());
            this.messagingViewModelProvider = new MessagingViewModelProvider(messagingComponent);
            this.eventFactoryProvider = h5.a.a(EventFactory_Factory.create(this.dateProvider));
            PicassoProvider picassoProvider = new PicassoProvider(messagingComponent);
            this.picassoProvider = picassoProvider;
            this.avatarStateRendererProvider = h5.a.a(AvatarStateRenderer_Factory.create(picassoProvider));
            b bVarA = c.a(messagingComponent);
            this.messagingComponentProvider = bVarA;
            this.multilineResponseOptionsEnabledProvider = h5.a.a(MessagingActivityModule_MultilineResponseOptionsEnabledFactory.create(bVarA));
            this.messagingCellFactoryProvider = h5.a.a(MessagingCellFactory_Factory.create(this.messagingCellPropsFactoryProvider, this.dateProvider, this.messagingViewModelProvider, this.eventFactoryProvider, this.avatarStateRendererProvider, AvatarStateFactory_Factory.create(), this.multilineResponseOptionsEnabledProvider));
            b bVarA2 = c.a(appCompatActivity);
            this.activityProvider = bVarA2;
            this.belvedereUiProvider = h5.a.a(MessagingActivityModule_BelvedereUiFactory.create(bVarA2));
            this.belvedereMediaHolderProvider = new BelvedereMediaHolderProvider(messagingComponent);
            this.belvedereProvider = new BelvedereProvider(messagingComponent);
            a aVarA = h5.a.a(BelvedereMediaResolverCallback_Factory.create(this.messagingViewModelProvider, this.eventFactoryProvider));
            this.belvedereMediaResolverCallbackProvider = aVarA;
            this.inputBoxConsumerProvider = h5.a.a(InputBoxConsumer_Factory.create(this.messagingViewModelProvider, this.eventFactoryProvider, this.belvedereUiProvider, this.belvedereProvider, this.belvedereMediaHolderProvider, aVarA));
            this.inputBoxAttachmentClickListenerProvider = InputBoxAttachmentClickListener_Factory.create(this.activityProvider, this.belvedereUiProvider, this.belvedereMediaHolderProvider);
            a aVarA2 = h5.a.a(MessagingActivityModule_HandlerFactory.create());
            this.handlerProvider = aVarA2;
            a aVarA3 = h5.a.a(TypingEventDispatcher_Factory.create(this.messagingViewModelProvider, aVarA2, this.eventFactoryProvider));
            this.typingEventDispatcherProvider = aVarA3;
            this.messagingComposerProvider = h5.a.a(MessagingComposer_Factory.create(this.activityProvider, this.messagingViewModelProvider, this.belvedereUiProvider, this.belvedereMediaHolderProvider, this.inputBoxConsumerProvider, this.inputBoxAttachmentClickListenerProvider, aVarA3));
            this.messagingDialogProvider = h5.a.a(MessagingDialog_Factory.create(this.activityProvider, this.messagingViewModelProvider, this.dateProvider));
        }

        private MessagingActivity injectMessagingActivity(MessagingActivity messagingActivity) {
            MessagingActivity_MembersInjector.injectViewModel(messagingActivity, (MessagingViewModel) d.e(this.messagingComponent.messagingViewModel()));
            MessagingActivity_MembersInjector.injectMessagingCellFactory(messagingActivity, (MessagingCellFactory) this.messagingCellFactoryProvider.get());
            MessagingActivity_MembersInjector.injectPicasso(messagingActivity, (q) d.e(this.messagingComponent.picasso()));
            MessagingActivity_MembersInjector.injectEventFactory(messagingActivity, (EventFactory) this.eventFactoryProvider.get());
            MessagingActivity_MembersInjector.injectMessagingComposer(messagingActivity, (MessagingComposer) this.messagingComposerProvider.get());
            MessagingActivity_MembersInjector.injectMessagingDialog(messagingActivity, this.messagingDialogProvider.get());
            return messagingActivity;
        }

        @Override // zendesk.messaging.MessagingActivityComponent
        public void inject(MessagingActivity messagingActivity) {
            injectMessagingActivity(messagingActivity);
        }

        private MessagingActivityComponentImpl(MessagingComponent messagingComponent, AppCompatActivity appCompatActivity) {
            this.messagingActivityComponentImpl = this;
            this.messagingComponent = messagingComponent;
            initialize(messagingComponent, appCompatActivity);
        }
    }

    public static MessagingActivityComponent.Builder builder() {
        return new Builder();
    }
}
