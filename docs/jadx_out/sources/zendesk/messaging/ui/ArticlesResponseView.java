package zendesk.messaging.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import zendesk.messaging.R$drawable;
import zendesk.messaging.R$id;
import zendesk.messaging.R$layout;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ArticlesResponseView extends LinearLayout implements Updatable<State> {
    private AvatarView avatarView;
    private View botLabel;
    private View firstArticleSuggestion;
    private TextView header;
    private View labelContainer;
    private TextView labelField;
    private View secondArticleSuggestion;
    private View thirdArticleSuggestion;

    /* JADX INFO: renamed from: zendesk.messaging.ui.ArticlesResponseView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ ArticleSuggestionViewState val$articleSuggestionViewState;

        AnonymousClass1(ArticleSuggestionViewState articleSuggestionViewState) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$articleSuggestionViewState.getOnArticleSuggestionSelectionListener().onArticleSuggestionSelected(ArticlesResponseView.this.getContext());
        }
    }

    static class ArticleSuggestionViewState {
        abstract OnArticleSuggestionSelectionListener getOnArticleSuggestionSelectionListener();

        abstract String getSnippet();

        abstract String getTitle();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class State {
        abstract List<ArticleSuggestionViewState> getArticleSuggestionViewStates();

        abstract AvatarState getAvatarState();

        public abstract AvatarStateRenderer getAvatarStateRenderer();

        @Nullable
        abstract ArticleSuggestionViewState getFirstArticleSuggestionViewState();

        @StringRes
        abstract int getHeaderText();

        abstract String getLabel();

        abstract MessagingCellProps getProps();

        @Nullable
        abstract ArticleSuggestionViewState getSecondArticleSuggestionViewState();

        @Nullable
        abstract ArticleSuggestionViewState getThirdArticleSuggestionViewState();

        abstract boolean isBot();
    }

    public ArticlesResponseView(Context context) {
        super(context);
    }

    private void bindArticleSuggestion(ArticleSuggestionViewState articleSuggestionViewState, View view) {
        view.setVisibility(8);
    }

    private void init() {
        setOrientation(0);
        View.inflate(getContext(), R$layout.zui_view_articles_response_content, this);
    }

    private void setSuggestionBackgrounds(List<ArticleSuggestionViewState> list) {
        ArrayList<View> arrayList = new ArrayList(Arrays.asList(this.firstArticleSuggestion, this.secondArticleSuggestion, this.thirdArticleSuggestion));
        for (View view : arrayList) {
            if (arrayList.indexOf(view) == list.size() - 1) {
                view.setBackgroundResource(R$drawable.zui_background_cell_options_footer);
            } else {
                view.setBackgroundResource(R$drawable.zui_background_cell_options_content);
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.avatarView = (AvatarView) findViewById(R$id.zui_agent_message_avatar);
        this.header = (TextView) findViewById(R$id.zui_header_article_suggestions);
        this.firstArticleSuggestion = findViewById(R$id.zui_first_article_suggestion);
        this.secondArticleSuggestion = findViewById(R$id.zui_second_article_suggestion);
        this.thirdArticleSuggestion = findViewById(R$id.zui_third_article_suggestion);
        this.labelField = (TextView) findViewById(R$id.zui_cell_label_text_field);
        this.botLabel = findViewById(R$id.zui_cell_label_supplementary_label);
        this.labelContainer = findViewById(R$id.zui_cell_status_view);
    }

    public ArticlesResponseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    @Override // zendesk.messaging.ui.Updatable
    public void update(State state) {
        this.labelField.setText(state.getLabel());
        this.botLabel.setVisibility(state.isBot() ? 0 : 8);
        state.getAvatarStateRenderer().render(state.getAvatarState(), this.avatarView);
        state.getProps().apply(this, this.labelContainer, this.avatarView);
        this.header.setText(state.getHeaderText());
        bindArticleSuggestion(state.getFirstArticleSuggestionViewState(), this.firstArticleSuggestion);
        bindArticleSuggestion(state.getSecondArticleSuggestionViewState(), this.secondArticleSuggestion);
        bindArticleSuggestion(state.getThirdArticleSuggestionViewState(), this.thirdArticleSuggestion);
        setSuggestionBackgrounds(state.getArticleSuggestionViewStates());
    }

    public ArticlesResponseView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        init();
    }
}
