package zendesk.messaging.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import com.squareup.picasso.q;
import zendesk.messaging.Attachment;
import zendesk.messaging.R$dimen;
import zendesk.messaging.R$drawable;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class AgentImageCellView extends LinearLayout implements Updatable<State> {
    private AvatarView avatarView;
    private View botLabel;
    private int cornerRadius;
    private ImageView imageView;
    private View labelContainer;
    private TextView labelField;
    private final Drawable placeholder;

    static class State {
        public abstract Attachment getAttachment();

        abstract AvatarState getAvatarState();

        abstract AvatarStateRenderer getAvatarStateRenderer();

        abstract String getLabel();

        abstract q getPicasso();

        abstract MessagingCellProps getProps();

        abstract boolean isBot();
    }

    public AgentImageCellView(Context context) {
        super(context);
        this.placeholder = ContextCompat.getDrawable(getContext(), R$drawable.zui_background_agent_cell);
        init();
    }

    private void init() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_agent_image_cell_content, this);
        this.cornerRadius = getResources().getDimensionPixelSize(R$dimen.zui_cell_bubble_corner_radius);
    }

    private void loadImageIntoImageView(State state) {
        state.getPicasso();
        state.getAttachment();
        throw null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.avatarView = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.imageView = (ImageView) findViewById(R$id.zui_image_cell_image);
        this.labelContainer = findViewById(R$id.zui_cell_status_view);
        this.labelField = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.botLabel = findViewById(R$id.zui_cell_label_supplementary_label);
    }

    @Override // zendesk.messaging.ui.Updatable
    public void update(State state) {
        loadImageIntoImageView(state);
        this.labelField.setText(state.getLabel());
        this.botLabel.setVisibility(state.isBot() ? 0 : 8);
        this.imageView.setOnClickListener(new View.OnClickListener(state) { // from class: zendesk.messaging.ui.AgentImageCellView.1
            final /* synthetic */ State val$state;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.val$state.getAttachment();
                throw null;
            }
        });
        state.getAvatarStateRenderer().render(state.getAvatarState(), this.avatarView);
        state.getProps().apply(this, this.labelContainer, this.avatarView);
    }

    public AgentImageCellView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.placeholder = ContextCompat.getDrawable(getContext(), R$drawable.zui_background_agent_cell);
        init();
    }

    public AgentImageCellView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.placeholder = ContextCompat.getDrawable(getContext(), R$drawable.zui_background_agent_cell);
        init();
    }
}
