package zendesk.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import e5.f;
import e7.a;
import e7.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MessagingConfiguration implements a {

    @Nullable
    private AgentDetails botAgentDetails;

    @DrawableRes
    private final int botAvatarDrawable;

    @Nullable
    private final String botLabelString;

    @StringRes
    private final int botLabelStringRes;
    private final List<a> configurations;
    private final String engineRegistryKey;
    private final boolean multilineResponseOptionsEnabled;

    @Nullable
    private final String toolbarTitle;

    @StringRes
    private final int toolbarTitleRes;

    public static class Builder {
        private String botLabelString;
        private String toolbarTitle;
        private List<a> configurations = new ArrayList();
        private List<Engine> engines = new ArrayList();

        @StringRes
        private int toolbarTitleRes = R$string.zui_toolbar_title;

        @StringRes
        private int botLabelStringRes = R$string.zui_default_bot_name;
        private boolean multilineResponseOptionsEnabled = false;

        @DrawableRes
        private int botAvatarDrawable = R$drawable.zui_avatar_bot_default;

        @NonNull
        public a config(Context context) {
            return new MessagingConfiguration(this, EngineListRegistry.INSTANCE.register(this.engines));
        }

        @SuppressLint({"RestrictedApi"})
        public Intent intent(@NonNull Context context, @NonNull List<a> list) {
            this.configurations = list;
            a aVarConfig = config(context);
            Intent intent = new Intent(context, (Class<?>) MessagingActivity.class);
            b.h().c(intent, aVarConfig);
            return intent;
        }

        public void show(@NonNull Context context, List<a> list) {
            context.startActivity(intent(context, list));
        }

        public Builder withEngines(List<Engine> list) {
            this.engines = list;
            return this;
        }
    }

    private String getBotLabelString(Resources resources) {
        return f.b(this.botLabelString) ? this.botLabelString : resources.getString(this.botLabelStringRes);
    }

    @NonNull
    AgentDetails getBotAgentDetails(Resources resources) {
        if (this.botAgentDetails == null) {
            this.botAgentDetails = new AgentDetails(getBotLabelString(resources), "ANSWER_BOT", true, Integer.valueOf(this.botAvatarDrawable));
        }
        return this.botAgentDetails;
    }

    @Override // e7.a
    public List<a> getConfigurations() {
        return b.h().a(this.configurations, this);
    }

    @Nullable
    List<Engine> getEngines() {
        return EngineListRegistry.INSTANCE.retrieveEngineList(this.engineRegistryKey);
    }

    String getToolbarTitle(Resources resources) {
        return f.b(this.toolbarTitle) ? this.toolbarTitle : resources.getString(this.toolbarTitleRes);
    }

    boolean isMultilineResponseOptionsEnabled() {
        return this.multilineResponseOptionsEnabled;
    }

    private MessagingConfiguration(@NonNull Builder builder, @NonNull String str) {
        this.configurations = builder.configurations;
        this.engineRegistryKey = str;
        this.toolbarTitle = builder.toolbarTitle;
        this.toolbarTitleRes = builder.toolbarTitleRes;
        this.botLabelString = builder.botLabelString;
        this.botLabelStringRes = builder.botLabelStringRes;
        this.botAvatarDrawable = builder.botAvatarDrawable;
        this.multilineResponseOptionsEnabled = builder.multilineResponseOptionsEnabled;
    }
}
