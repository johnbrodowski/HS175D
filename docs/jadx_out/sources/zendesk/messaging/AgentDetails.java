package zendesk.messaging;

import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class AgentDetails implements Serializable {
    private final String agentId;
    private final String agentName;

    @Nullable
    @DrawableRes
    private final Integer avatarDrawableRes;

    @Nullable
    private final String avatarPath;
    private final boolean isBot;

    public AgentDetails(String str, String str2, boolean z7) {
        this(str, str2, z7, null, null);
    }

    public String getAgentId() {
        return this.agentId;
    }

    public String getAgentName() {
        return this.agentName;
    }

    @Nullable
    public Integer getAvatarDrawableRes() {
        return this.avatarDrawableRes;
    }

    @Nullable
    public String getAvatarPath() {
        return this.avatarPath;
    }

    public boolean isBot() {
        return this.isBot;
    }

    public AgentDetails(String str, String str2, boolean z7, @DrawableRes Integer num) {
        this(str, str2, z7, num, null);
    }

    private AgentDetails(String str, String str2, boolean z7, @Nullable @DrawableRes Integer num, @Nullable String str3) {
        this.agentName = str;
        this.agentId = str2;
        this.isBot = z7;
        this.avatarDrawableRes = num;
        this.avatarPath = str3;
    }
}
