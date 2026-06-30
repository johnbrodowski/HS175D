package zendesk.support.guide;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import c5.a;
import com.zendesk.guide.sdk.R$attr;
import com.zendesk.guide.sdk.R$color;
import com.zendesk.guide.sdk.R$dimen;
import com.zendesk.guide.sdk.R$drawable;
import com.zendesk.guide.sdk.R$id;
import com.zendesk.guide.sdk.R$layout;
import com.zendesk.guide.sdk.R$string;
import d5.f;
import zendesk.support.ArticleVote;
import zendesk.support.ArticleVoteStorage;
import zendesk.support.HelpCenterProvider;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class ArticleVotingView extends RelativeLayout {
    private Long articleId;
    private ArticleVote articleVote;
    private ArticleVoteStorage articleVoteStorage;
    private ImageButton downvoteButton;
    private ViewGroup downvoteButtonFrame;
    private HelpCenterProvider helpCenterProvider;
    private ImageButton upvoteButton;
    private ViewGroup upvoteButtonFrame;

    /* JADX INFO: renamed from: zendesk.support.guide.ArticleVotingView$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$guide$ArticleVotingView$VoteState;

        static {
            int[] iArr = new int[VoteState.values().length];
            $SwitchMap$zendesk$support$guide$ArticleVotingView$VoteState = iArr;
            try {
                iArr[VoteState.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ArticleVotingView$VoteState[VoteState.UPVOTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ArticleVotingView$VoteState[VoteState.DOWNVOTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private enum VoteState {
        UPVOTED,
        DOWNVOTED,
        NONE;

        static VoteState fromArticleVote(ArticleVote articleVote) {
            if (articleVote == null || articleVote.getValue() == null) {
                return NONE;
            }
            int iIntValue = articleVote.getValue().intValue();
            return iIntValue > 0 ? UPVOTED : iIntValue < 0 ? DOWNVOTED : NONE;
        }
    }

    public ArticleVotingView(Context context) {
        super(context);
        setupViews(context);
    }

    private GradientDrawable buildButtonBackground(Context context, int i7) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.zs_help_voting_button_border_corner_radius);
        int color = ContextCompat.getColor(context, R$color.zs_help_voting_button_border);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.zs_help_voting_button_border_width);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimensionPixelSize);
        gradientDrawable.setColor(i7);
        gradientDrawable.setStroke(dimensionPixelSize2, color);
        return gradientDrawable;
    }

    private ColorStateList colorStateList(int i7, int i8) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_activated}, new int[]{R.attr.state_pressed}, new int[0]}, new int[]{i7, i7, i8});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downvoteArticle() {
        if (this.articleId == null) {
            a.k("ViewArticleActivity", "Cannot downvote article, articleId is null. Make sure you've called bindTo()!", new Object[0]);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("hcp == null -> ");
        sb.append(this.helpCenterProvider == null);
        a.e("ViewArticleActivity", sb.toString(), new Object[0]);
        this.helpCenterProvider.downvoteArticle(this.articleId, new f() { // from class: zendesk.support.guide.ArticleVotingView.4
            @Override // d5.f
            public void onError(d5.a aVar) {
                a.b("ViewArticleActivity", "Failed to downvote article. " + aVar, new Object[0]);
                ArticleVotingView articleVotingView = ArticleVotingView.this;
                articleVotingView.announceForAccessibility(articleVotingView.getResources().getString(R$string.zs_view_article_voted_failed_accessibility_announce));
                ArticleVotingView articleVotingView2 = ArticleVotingView.this;
                articleVotingView2.updateButtons(VoteState.fromArticleVote(articleVotingView2.articleVote));
                ArticleVotingView.this.setVotingButtonsClickable(true);
            }

            @Override // d5.f
            public void onSuccess(ArticleVote articleVote) {
                a.b("ViewArticleActivity", "Successfully downvoted article!", new Object[0]);
                ArticleVotingView.this.articleVote = articleVote;
                ArticleVotingView articleVotingView = ArticleVotingView.this;
                articleVotingView.announceForAccessibility(articleVotingView.getResources().getString(R$string.zs_view_article_voted_no_accessibility_announce));
                ArticleVotingView.this.articleVoteStorage.storeArticleVote(ArticleVotingView.this.articleId, articleVote);
                ArticleVotingView.this.setVotingButtonsClickable(true);
            }
        });
    }

    private StateListDrawable getVotingButtonBackground(int i7) {
        GradientDrawable gradientDrawableBuildButtonBackground = buildButtonBackground(getContext(), i7);
        GradientDrawable gradientDrawableBuildButtonBackground2 = buildButtonBackground(getContext(), -1);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_activated}, gradientDrawableBuildButtonBackground);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawableBuildButtonBackground);
        stateListDrawable.addState(new int[0], gradientDrawableBuildButtonBackground2);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeVote() {
        if (this.articleId == null) {
            a.k("ViewArticleActivity", "Article vote was null, could not remove vote", new Object[0]);
        } else if (this.articleVote.getId() != null) {
            this.helpCenterProvider.deleteVote(this.articleVote.getId(), new f() { // from class: zendesk.support.guide.ArticleVotingView.5
                @Override // d5.f
                public void onError(d5.a aVar) {
                    a.b("ViewArticleActivity", "Failed to remove vote. " + aVar.e() + "\n" + aVar.a() + "\n" + aVar.c(), new Object[0]);
                    ArticleVotingView articleVotingView = ArticleVotingView.this;
                    articleVotingView.updateButtons(VoteState.fromArticleVote(articleVotingView.articleVote));
                    ArticleVotingView.this.setVotingButtonsClickable(true);
                }

                @Override // d5.f
                public void onSuccess(Void r32) {
                    a.b("ViewArticleActivity", "Successfully removed vote!", new Object[0]);
                    ArticleVotingView.this.articleVote = null;
                    ArticleVotingView.this.articleVoteStorage.removeStoredArticleVote(ArticleVotingView.this.articleId);
                    ArticleVotingView.this.setVotingButtonsClickable(true);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVotingButtonsClickable(boolean z7) {
        this.upvoteButton.setClickable(z7);
        this.downvoteButton.setClickable(z7);
    }

    private void setupViews(Context context) {
        LayoutInflater.from(context).inflate(R$layout.zs_view_article_voting, this);
        this.upvoteButtonFrame = (ViewGroup) findViewById(R$id.upvote_button_frame);
        this.upvoteButton = (ImageButton) findViewById(R$id.upvote_button);
        this.downvoteButtonFrame = (ViewGroup) findViewById(R$id.downvote_button_frame);
        this.downvoteButton = (ImageButton) findViewById(R$id.downvote_button);
        int iThemeAttributeToColor = UiUtils.themeAttributeToColor(R$attr.colorPrimary, getContext(), R$color.zs_fallback_text_color);
        themeVotingButton(this.upvoteButton, R$drawable.zs_ic_thumb_up, iThemeAttributeToColor);
        themeVotingButton(this.downvoteButton, R$drawable.zs_ic_thumb_down, iThemeAttributeToColor);
        this.upvoteButton.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.guide.ArticleVotingView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VoteState voteState;
                ArticleVotingView.this.setVotingButtonsClickable(false);
                if (ArticleVotingView.this.articleVote == null || ArticleVotingView.this.articleVote.getValue() == null || !ArticleVotingView.this.articleVote.getValue().equals(1)) {
                    voteState = VoteState.UPVOTED;
                    ArticleVotingView.this.upvoteArticle();
                } else {
                    voteState = VoteState.NONE;
                    ArticleVotingView.this.removeVote();
                }
                ArticleVotingView.this.updateButtons(voteState);
            }
        });
        this.downvoteButton.setOnClickListener(new View.OnClickListener() { // from class: zendesk.support.guide.ArticleVotingView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                VoteState voteState;
                ArticleVotingView.this.setVotingButtonsClickable(false);
                if (ArticleVotingView.this.articleVote == null || ArticleVotingView.this.articleVote.getValue() == null || !ArticleVotingView.this.articleVote.getValue().equals(-1)) {
                    voteState = VoteState.DOWNVOTED;
                    ArticleVotingView.this.downvoteArticle();
                } else {
                    voteState = VoteState.NONE;
                    ArticleVotingView.this.removeVote();
                }
                ArticleVotingView.this.updateButtons(voteState);
            }
        });
    }

    private void themeVotingButton(ImageButton imageButton, int i7, int i8) {
        ViewCompat.setBackground(imageButton, getVotingButtonBackground(i8));
        Drawable drawableWrap = DrawableCompat.wrap(ContextCompat.getDrawable(getContext(), i7));
        DrawableCompat.setTintList(drawableWrap, colorStateList(-1, i8));
        DrawableCompat.setTintMode(drawableWrap, PorterDuff.Mode.SRC_IN);
        imageButton.setImageDrawable(drawableWrap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateButtons(VoteState voteState) {
        if (voteState == VoteState.NONE) {
            this.upvoteButtonFrame.setActivated(false);
            this.downvoteButtonFrame.setActivated(false);
        } else if (voteState == VoteState.UPVOTED) {
            this.upvoteButtonFrame.setActivated(true);
            this.downvoteButtonFrame.setActivated(false);
        } else if (voteState == VoteState.DOWNVOTED) {
            this.upvoteButtonFrame.setActivated(false);
            this.downvoteButtonFrame.setActivated(true);
        }
        updateContentDesc(voteState);
    }

    private void updateContentDesc(VoteState voteState) {
        int i7 = AnonymousClass6.$SwitchMap$zendesk$support$guide$ArticleVotingView$VoteState[voteState.ordinal()];
        if (i7 == 1) {
            this.upvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_yes_accessibility));
            this.downvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_no_accessibility));
        } else if (i7 == 2) {
            this.upvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_no_remove_accessibility));
            this.downvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_no_accessibility));
        } else if (i7 != 3) {
            a.b("ViewArticleActivity", "Unhandled voteState case", new Object[0]);
        } else {
            this.upvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_yes_accessibility));
            this.downvoteButton.setContentDescription(getResources().getString(R$string.zs_view_article_vote_yes_remove_accessibility));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upvoteArticle() {
        Long l7 = this.articleId;
        if (l7 == null) {
            a.k("ViewArticleActivity", "Cannot upvote article, articleId is null. Make sure you've called bindTo()!", new Object[0]);
        } else {
            this.helpCenterProvider.upvoteArticle(l7, new f() { // from class: zendesk.support.guide.ArticleVotingView.3
                @Override // d5.f
                public void onError(d5.a aVar) {
                    a.b("ViewArticleActivity", "Failed to upvote article. " + aVar, new Object[0]);
                    ArticleVotingView articleVotingView = ArticleVotingView.this;
                    articleVotingView.announceForAccessibility(articleVotingView.getResources().getString(R$string.zs_view_article_voted_failed_accessibility_announce));
                    ArticleVotingView articleVotingView2 = ArticleVotingView.this;
                    articleVotingView2.updateButtons(VoteState.fromArticleVote(articleVotingView2.articleVote));
                    ArticleVotingView.this.setVotingButtonsClickable(true);
                }

                @Override // d5.f
                public void onSuccess(ArticleVote articleVote) {
                    a.b("ViewArticleActivity", "Successfully upvoted article!", new Object[0]);
                    ArticleVotingView.this.articleVote = articleVote;
                    ArticleVotingView articleVotingView = ArticleVotingView.this;
                    articleVotingView.announceForAccessibility(articleVotingView.getResources().getString(R$string.zs_view_article_voted_yes_accessibility_announce));
                    ArticleVotingView.this.articleVoteStorage.storeArticleVote(ArticleVotingView.this.articleId, articleVote);
                    ArticleVotingView.this.setVotingButtonsClickable(true);
                }
            });
        }
    }

    public void bindTo(Long l7, ArticleVoteStorage articleVoteStorage, HelpCenterProvider helpCenterProvider) {
        this.articleVoteStorage = articleVoteStorage;
        this.helpCenterProvider = helpCenterProvider;
        this.articleId = l7;
        if (l7 != null) {
            ArticleVote storedArticleVote = articleVoteStorage.getStoredArticleVote(l7);
            this.articleVote = storedArticleVote;
            updateButtons(VoteState.fromArticleVote(storedArticleVote));
        }
    }

    public ArticleVotingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setupViews(context);
    }

    public ArticleVotingView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        setupViews(context);
    }
}
