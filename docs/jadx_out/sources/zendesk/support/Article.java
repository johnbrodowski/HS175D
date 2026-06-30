package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.a;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Article implements Serializable {
    private static final String LOG_TAG = "Article";
    public static final int UNKNOWN_VOTE_COUNT = -1;
    private zendesk.core.User author;
    private Long authorId;
    private String body;
    private boolean commentsDisabled;
    private Date createdAt;
    private boolean draft;
    private String htmlUrl;
    private Long id;
    private List<String> labelNames;
    private String locale;
    private boolean outdated;
    private Integer position;
    private Long sectionId;
    private String sourceLocale;
    private String title;
    private Date updatedAt;
    private String url;
    private Integer voteCount;
    private Integer voteSum;

    @Nullable
    public zendesk.core.User getAuthor() {
        return this.author;
    }

    @Nullable
    public Long getAuthorId() {
        return this.authorId;
    }

    @Nullable
    public String getBody() {
        return this.body;
    }

    @Nullable
    public Date getCreatedAt() {
        if (this.createdAt == null) {
            return null;
        }
        return new Date(this.createdAt.getTime());
    }

    public int getDownvoteCount() {
        Integer num = this.voteSum;
        if (num != null && this.voteCount != null) {
            return Math.abs(num.intValue() - this.voteCount.intValue()) / 2;
        }
        a.e(LOG_TAG, "Cannot determine vote count because vote_sum and / or vote_count are null", new Object[0]);
        return -1;
    }

    @Nullable
    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public Long getId() {
        return this.id;
    }

    @NonNull
    public List<String> getLabelNames() {
        return e5.a.c(this.labelNames);
    }

    @Nullable
    public String getLocale() {
        return this.locale;
    }

    public Integer getPosition() {
        Integer num = this.position;
        return Integer.valueOf(num == null ? 0 : num.intValue());
    }

    @Nullable
    public Long getSectionId() {
        return this.sectionId;
    }

    @Nullable
    public String getSourceLocale() {
        return this.sourceLocale;
    }

    @Nullable
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public Date getUpdatedAt() {
        if (this.updatedAt == null) {
            return null;
        }
        return new Date(this.updatedAt.getTime());
    }

    public int getUpvoteCount() {
        Integer num = this.voteSum;
        if (num != null && this.voteCount != null) {
            return (num.intValue() + this.voteCount.intValue()) / 2;
        }
        a.e(LOG_TAG, "Cannot determine vote count because vote_sum and / or vote_count are null", new Object[0]);
        return -1;
    }

    @Nullable
    public String getUrl() {
        return this.url;
    }

    public int getVoteCount() {
        Integer num = this.voteCount;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int getVoteSum() {
        Integer num = this.voteSum;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public boolean isCommentsDisabled() {
        return this.commentsDisabled;
    }

    public boolean isDraft() {
        return this.draft;
    }

    public boolean isOutdated() {
        return this.outdated;
    }

    public void setAuthor(zendesk.core.User user) {
        this.author = user;
    }
}
