package zendesk.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.List;
import zendesk.messaging.R$drawable;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ActionOptionsView extends LinearLayout implements Updatable<State> {
    private ViewGroup actionOptionsContainer;
    private TextView actionOptionsHeader;
    private AvatarView avatarView;
    private View botLabel;
    private View labelContainer;
    private TextView labelField;

    static class ActionOptionState {
        abstract String getActionOptionName();

        abstract View.OnClickListener getOnClickListener();
    }

    static class State {
        private final List<ActionOptionState> actionOptions;
        private final AvatarState avatarState;
        private final AvatarStateRenderer avatarStateRenderer;
        private final boolean enabled;
        private final String header;
        private boolean isBot;
        private final String label;
        private final MessagingCellProps props;

        public State(String str, String str2, boolean z7, MessagingCellProps messagingCellProps, List<ActionOptionState> list, boolean z8, AvatarState avatarState, AvatarStateRenderer avatarStateRenderer) {
            this.header = str;
            this.label = str2;
            this.isBot = z7;
            this.props = messagingCellProps;
            this.actionOptions = list;
            this.enabled = z8;
            this.avatarState = avatarState;
            this.avatarStateRenderer = avatarStateRenderer;
        }

        List<ActionOptionState> getActionOptions() {
            return this.actionOptions;
        }

        AvatarState getAvatarState() {
            return this.avatarState;
        }

        public AvatarStateRenderer getAvatarStateRenderer() {
            return this.avatarStateRenderer;
        }

        String getHeader() {
            return this.header;
        }

        String getLabel() {
            return this.label;
        }

        MessagingCellProps getProps() {
            return this.props;
        }

        boolean isBot() {
            return this.isBot;
        }

        boolean isEnabled() {
            return this.enabled;
        }
    }

    public ActionOptionsView(Context context) {
        super(context);
        init();
    }

    private void init() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_action_options_content, this);
        this.avatarView = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.actionOptionsHeader = (TextView) findViewById(R$id.zui_answer_bot_action_options_header);
        this.labelContainer = findViewById(R$id.zui_cell_status_view);
        this.labelField = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.botLabel = findViewById(R$id.zui_cell_label_supplementary_label);
        this.actionOptionsContainer = (ViewGroup) findViewById(R$id.zui_cell_action_options_container);
    }

    private void updateActionOptions(List<ActionOptionState> list, boolean z7) {
        this.actionOptionsContainer.removeAllViews();
        this.actionOptionsContainer.addView(this.actionOptionsHeader);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        for (ActionOptionState actionOptionState : list) {
            View viewInflate = layoutInflaterFrom.inflate(R$layout.zui_view_action_option, this.actionOptionsContainer, false);
            ((TextView) viewInflate.findViewById(R$id.zui_action_option_name)).setText(actionOptionState.getActionOptionName());
            viewInflate.setOnClickListener(actionOptionState.getOnClickListener());
            if (list.indexOf(actionOptionState) == list.size() - 1) {
                viewInflate.setBackgroundResource(R$drawable.zui_background_cell_options_footer);
            }
            viewInflate.setEnabled(z7);
            this.actionOptionsContainer.addView(viewInflate);
        }
    }

    @Override // zendesk.messaging.ui.Updatable
    public void update(State state) {
        this.actionOptionsHeader.setText(state.getHeader());
        this.labelField.setText(state.getLabel());
        this.botLabel.setVisibility(state.isBot() ? 0 : 8);
        updateActionOptions(state.getActionOptions(), state.isEnabled());
        state.getAvatarStateRenderer().render(state.getAvatarState(), this.avatarView);
        state.getProps().apply(this, this.labelContainer, this.avatarView);
    }

    public ActionOptionsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ActionOptionsView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
