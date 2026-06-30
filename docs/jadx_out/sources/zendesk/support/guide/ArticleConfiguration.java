package zendesk.support.guide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import e7.a;
import e7.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import zendesk.messaging.Engine;
import zendesk.messaging.EngineListRegistry;
import zendesk.support.Article;

/* JADX INFO: loaded from: classes2.dex */
public class ArticleConfiguration implements a {
    static final int ARTICLE_ID = 1;
    static final int ARTICLE_MODEL = 2;
    static final int UNKNOWN = -1;
    private final ArticleViewModel article;
    private final long articleId;
    private final int configurationState;
    private final List<a> configurations;
    private final boolean contactUsVisible;
    private final String engineRegistryId;

    public static class Builder {
        private ArticleViewModel article;
        private long articleId;
        private boolean contactUsVisible = true;
        private List<a> configurations = Collections.emptyList();
        private List<Engine> engines = Collections.emptyList();
        private int configurationState = -1;

        public Builder(long j7) {
            this.articleId = j7;
        }

        private void setConfigurations(@NonNull List<a> list) {
            if (e5.a.i(list)) {
                this.configurations = list;
                ArticleConfiguration articleConfiguration = (ArticleConfiguration) b.h().e(list, ArticleConfiguration.class);
                if (articleConfiguration != null) {
                    this.contactUsVisible = articleConfiguration.isContactUsButtonVisible();
                    this.engines = EngineListRegistry.INSTANCE.retrieveEngineList(articleConfiguration.engineRegistryId);
                }
            }
        }

        @NonNull
        public a config() {
            return new ArticleConfiguration(this, EngineListRegistry.INSTANCE.register(this.engines));
        }

        public Intent intent(@NonNull Context context, a... aVarArr) {
            return intent(context, Arrays.asList(aVarArr));
        }

        public void show(@NonNull Context context, a... aVarArr) {
            context.startActivity(intent(context, aVarArr));
        }

        public Builder withContactUsButtonVisible(boolean z7) {
            this.contactUsVisible = z7;
            return this;
        }

        public Builder withEngines(List<Engine> list) {
            this.engines = list;
            return this;
        }

        public Intent intent(@NonNull Context context, List<a> list) {
            setConfigurations(list);
            a aVarConfig = config();
            Intent intent = new Intent(context, (Class<?>) ViewArticleActivity.class);
            b.h().c(intent, aVarConfig);
            return intent;
        }

        public void show(@NonNull Context context, List<a> list) {
            context.startActivity(intent(context, list));
        }

        public Builder withEngines(Engine... engineArr) {
            return withEngines(Arrays.asList(engineArr));
        }

        public Builder(@NonNull Article article) {
            this.article = new ArticleViewModel(article);
        }

        public Builder() {
        }
    }

    ArticleViewModel getArticle() {
        return this.article;
    }

    long getArticleId() {
        return this.articleId;
    }

    int getConfigurationState() {
        return this.configurationState;
    }

    @Override // e7.a
    @SuppressLint({"RestrictedApi"})
    public List<a> getConfigurations() {
        return b.h().a(this.configurations, this);
    }

    @Nullable
    public List<Engine> getEngines() {
        return EngineListRegistry.INSTANCE.retrieveEngineList(this.engineRegistryId);
    }

    public boolean isContactUsButtonVisible() {
        return this.contactUsVisible;
    }

    private ArticleConfiguration(Builder builder, String str) {
        this.configurationState = builder.configurationState;
        this.article = builder.article;
        this.articleId = builder.articleId;
        this.contactUsVisible = builder.contactUsVisible;
        this.configurations = builder.configurations;
        this.engineRegistryId = str;
    }
}
