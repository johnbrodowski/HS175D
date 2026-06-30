package zendesk.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class SystemMessageView extends LinearLayout implements Updatable<State> {
    private TextView systemMessage;

    static class State {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessagingCellProps f13542a;

        public abstract String getText();
    }

    public SystemMessageView(Context context) {
        super(context);
        init();
    }

    private void init() {
        setOrientation(1);
        View.inflate(getContext(), R$layout.zui_view_system_message, this);
        this.systemMessage = (TextView) findViewById(R$id.zui_system_message_text);
    }

    @Override // zendesk.messaging.ui.Updatable
    public void update(State state) {
        state.f13542a.apply(this);
        this.systemMessage.setText(state.getText());
    }

    public SystemMessageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public SystemMessageView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
