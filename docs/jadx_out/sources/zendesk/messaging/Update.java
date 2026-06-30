package zendesk.messaging;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class Update {
    private final String type;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static abstract class Action extends Update {

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static class Navigation extends Action {
        }
    }

    public static class ApplyMenuItems extends State {
        private final List<MenuItem> menuItems;

        public ApplyMenuItems(@NonNull MenuItem... menuItemArr) {
            super("apply_menu_items");
            this.menuItems = menuItemArr == null ? Collections.emptyList() : Arrays.asList(menuItemArr);
        }

        @NonNull
        public List<MenuItem> getMenuItems() {
            return this.menuItems;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static abstract class State extends Update {

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static class UpdateInputFieldState extends State {

            @Nullable
            private final AttachmentSettings attachmentSettings;

            @Nullable
            private final Boolean enabled;

            @Nullable
            private final String hint;

            @Nullable
            private final Integer inputType;

            public UpdateInputFieldState(@Nullable String str, @Nullable Boolean bool, @Nullable AttachmentSettings attachmentSettings, @Nullable Integer num) {
                super("update_input_field_state");
                this.hint = str;
                this.enabled = bool;
                this.attachmentSettings = attachmentSettings;
                this.inputType = num;
            }

            public static UpdateInputFieldState updateInputFieldEnabled(boolean z7) {
                return new UpdateInputFieldState(null, Boolean.valueOf(z7), null, null);
            }

            @Nullable
            public AttachmentSettings getAttachmentSettings() {
                return this.attachmentSettings;
            }

            @Nullable
            public String getHint() {
                return this.hint;
            }

            @Nullable
            public Integer getInputType() {
                return this.inputType;
            }

            @Nullable
            public Boolean isEnabled() {
                return this.enabled;
            }
        }

        public State(@NonNull String str) {
            super(str);
        }
    }

    public Update(@NonNull String str) {
        this.type = str;
    }

    @NonNull
    public String getType() {
        return this.type;
    }
}
