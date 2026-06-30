package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.q;
import f6.a;
import h5.b;
import h5.c;
import h5.d;
import java.util.List;
import zendesk.messaging.MessagingComponent;

/* JADX INFO: loaded from: classes2.dex */
abstract class DaggerMessagingComponent {

    private static final class Builder implements MessagingComponent.Builder {
        private Context appContext;
        private List<Engine> engines;
        private MessagingConfiguration messagingConfiguration;

        private Builder() {
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public MessagingComponent build() {
            d.a(this.appContext, Context.class);
            d.a(this.engines, List.class);
            d.a(this.messagingConfiguration, MessagingConfiguration.class);
            return new MessagingComponentImpl(this.appContext, this.engines, this.messagingConfiguration);
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public /* bridge */ /* synthetic */ MessagingComponent.Builder engines(List list) {
            return engines((List<Engine>) list);
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder appContext(Context context) {
            this.appContext = (Context) d.b(context);
            return this;
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder engines(List<Engine> list) {
            this.engines = (List) d.b(list);
            return this;
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder messagingConfiguration(MessagingConfiguration messagingConfiguration) {
            this.messagingConfiguration = (MessagingConfiguration) d.b(messagingConfiguration);
            return this;
        }
    }

    private static final class MessagingComponentImpl implements MessagingComponent {
        private a appContextProvider;
        private a belvedereMediaHolderProvider;
        private a belvedereProvider;
        private a enginesProvider;
        private final MessagingComponentImpl messagingComponentImpl;
        private final MessagingConfiguration messagingConfiguration;
        private a messagingConfigurationProvider;
        private a messagingConversationLogProvider;
        private a messagingEventSerializerProvider;
        private a messagingModelProvider;
        private a messagingViewModelProvider;
        private a picassoProvider;
        private a resourcesProvider;
        private a timestampFactoryProvider;

        private void initialize(Context context, List<Engine> list, MessagingConfiguration messagingConfiguration) {
            b bVarA = c.a(context);
            this.appContextProvider = bVarA;
            this.picassoProvider = h5.a.a(MessagingModule_PicassoFactory.create(bVarA));
            this.resourcesProvider = h5.a.a(MessagingModule_ResourcesFactory.create(this.appContextProvider));
            this.enginesProvider = c.a(list);
            this.messagingConfigurationProvider = c.a(messagingConfiguration);
            TimestampFactory_Factory timestampFactory_FactoryCreate = TimestampFactory_Factory.create(this.appContextProvider);
            this.timestampFactoryProvider = timestampFactory_FactoryCreate;
            a aVarA = h5.a.a(MessagingEventSerializer_Factory.create(this.appContextProvider, timestampFactory_FactoryCreate));
            this.messagingEventSerializerProvider = aVarA;
            a aVarA2 = h5.a.a(MessagingConversationLog_Factory.create(aVarA));
            this.messagingConversationLogProvider = aVarA2;
            a aVarA3 = h5.a.a(MessagingModel_Factory.create(this.resourcesProvider, this.enginesProvider, this.messagingConfigurationProvider, aVarA2));
            this.messagingModelProvider = aVarA3;
            this.messagingViewModelProvider = h5.a.a(MessagingViewModel_Factory.create(aVarA3));
            this.belvedereProvider = h5.a.a(MessagingModule_BelvedereFactory.create(this.appContextProvider));
            this.belvedereMediaHolderProvider = h5.a.a(BelvedereMediaHolder_Factory.create());
        }

        @Override // zendesk.messaging.MessagingComponent
        public zendesk.belvedere.a belvedere() {
            return (zendesk.belvedere.a) this.belvedereProvider.get();
        }

        @Override // zendesk.messaging.MessagingComponent
        public BelvedereMediaHolder belvedereMediaHolder() {
            return (BelvedereMediaHolder) this.belvedereMediaHolderProvider.get();
        }

        @Override // zendesk.messaging.MessagingComponent
        public MessagingConfiguration messagingConfiguration() {
            return this.messagingConfiguration;
        }

        @Override // zendesk.messaging.MessagingComponent
        public MessagingViewModel messagingViewModel() {
            return (MessagingViewModel) this.messagingViewModelProvider.get();
        }

        @Override // zendesk.messaging.MessagingComponent
        public q picasso() {
            return (q) this.picassoProvider.get();
        }

        @Override // zendesk.messaging.MessagingComponent
        public Resources resources() {
            return (Resources) this.resourcesProvider.get();
        }

        private MessagingComponentImpl(Context context, List<Engine> list, MessagingConfiguration messagingConfiguration) {
            this.messagingComponentImpl = this;
            this.messagingConfiguration = messagingConfiguration;
            initialize(context, list, messagingConfiguration);
        }
    }

    public static MessagingComponent.Builder builder() {
        return new Builder();
    }
}
