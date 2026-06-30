package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c5.a;
import d5.b;
import d5.d;
import d5.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import zendesk.core.ZendeskLocaleConverter;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskHelpCenterService {
    private static final String LOG_TAG = "ZendeskHelpCenterService";
    private static final int NUMBER_PER_PAGE = 1000;
    private final HelpCenterService helpCenterService;
    private final ZendeskLocaleConverter localeConverter;

    ZendeskHelpCenterService(HelpCenterService helpCenterService, ZendeskLocaleConverter zendeskLocaleConverter) {
        this.helpCenterService = helpCenterService;
        this.localeConverter = zendeskLocaleConverter;
    }

    public void deleteVote(Long l7, f fVar) {
        if (l7 != null) {
            this.helpCenterService.deleteVote(l7).enqueue(new d(fVar));
            return;
        }
        a.e(LOG_TAG, "The vote id was null, can not delete the vote", new Object[0]);
        if (fVar != null) {
            fVar.onError(new b("The vote id was null, can not delete the vote"));
        }
    }

    public void downvoteArticle(Long l7, String str, f fVar) {
        if (l7 != null) {
            this.helpCenterService.downvoteArticle(l7, str).enqueue(new d(fVar));
            return;
        }
        a.e(LOG_TAG, "The article id was null, can not create down vote", new Object[0]);
        if (fVar != null) {
            fVar.onError(new b("The article id was null, can not create down vote"));
        }
    }

    public void getArticle(Long l7, Locale locale, String str, f fVar) {
        String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(locale);
        this.helpCenterService.getArticle(helpCenterLocaleString, l7, str).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.4
            @Override // d5.d.b
            public Article extract(ArticleResponse articleResponse) {
                return ZendeskHelpCenterService.this.matchArticleWithUsers(articleResponse.getArticle(), e5.a.e(articleResponse.getUsers()));
            }
        }));
    }

    void getArticlesForSection(Long l7, Locale locale, String str, String str2, f fVar) {
        this.helpCenterService.getArticles(this.localeConverter.toHelpCenterLocaleString(locale), l7, str2, str, 1000).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.3
            @Override // d5.d.b
            public List<Article> extract(ArticlesListResponse articlesListResponse) {
                return ZendeskHelpCenterService.this.matchArticlesWithUsers(articlesListResponse.getUsers(), articlesListResponse.getArticles());
            }
        }));
    }

    public void getAttachments(Locale locale, Long l7, AttachmentType attachmentType, f fVar) {
        if (attachmentType != null) {
            this.helpCenterService.getAttachments(this.localeConverter.toHelpCenterLocaleString(locale), l7, attachmentType.getAttachmentType()).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.7
                @Override // d5.d.b
                public List<HelpCenterAttachment> extract(AttachmentResponse attachmentResponse) {
                    return attachmentResponse.getArticleAttachments();
                }
            }));
        } else {
            a.e(LOG_TAG, "getAttachments() was called with null attachment type", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("getAttachments() was called with null attachment type"));
            }
        }
    }

    public void getCategories(Locale locale, f fVar) {
        this.helpCenterService.getCategories(this.localeConverter.toHelpCenterLocaleString(locale)).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.1
            @Override // d5.d.b
            public List<Category> extract(CategoriesResponse categoriesResponse) {
                return categoriesResponse.getCategories();
            }
        }));
    }

    public void getCategoryById(Long l7, Locale locale, f fVar) {
        this.helpCenterService.getCategoryById(this.localeConverter.toHelpCenterLocaleString(locale), l7).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.6
            @Override // d5.d.b
            public Category extract(CategoryResponse categoryResponse) {
                return categoryResponse.getCategory();
            }
        }));
    }

    void getHelp(Locale locale, String str, String str2, String str3, int i7, String str4, f fVar) {
        this.helpCenterService.getHelp(this.localeConverter.toHelpCenterLocaleString(locale), str, str2, str3, i7, str4, 1000, SortBy.CREATED_AT.getApiValue(), SortOrder.DESCENDING.getApiValue()).enqueue(new d(fVar));
    }

    public void getSectionById(Long l7, Locale locale, f fVar) {
        this.helpCenterService.getSectionById(this.localeConverter.toHelpCenterLocaleString(locale), l7).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.5
            @Override // d5.d.b
            public Section extract(SectionResponse sectionResponse) {
                return sectionResponse.getSection();
            }
        }));
    }

    public void getSectionsForCategory(Long l7, Locale locale, f fVar) {
        this.helpCenterService.getSections(this.localeConverter.toHelpCenterLocaleString(locale), l7, 1000).enqueue(new d(fVar, new d.b() { // from class: zendesk.support.ZendeskHelpCenterService.2
            @Override // d5.d.b
            public List<Section> extract(SectionsResponse sectionsResponse) {
                return sectionsResponse.getSections();
            }
        }));
    }

    public void getSuggestedArticles(String str, Locale locale, String str2, Long l7, Long l8, f fVar) {
        String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(locale);
        this.helpCenterService.getSuggestedArticles(str, helpCenterLocaleString, str2, l7, l8).enqueue(new d(fVar));
    }

    public void listArticles(String str, Locale locale, String str2, String str3, String str4, Integer num, Integer num2, f fVar) {
        this.helpCenterService.listArticles(this.localeConverter.toHelpCenterLocaleString(locale), str, str2, str3, str4, num, num2).enqueue(new d(fVar));
    }

    @NonNull
    Article matchArticleWithUsers(@Nullable Article article, @NonNull List<zendesk.core.User> list) {
        if (article == null) {
            return new Article();
        }
        Iterator<zendesk.core.User> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            zendesk.core.User next = it.next();
            if (next.getId() != null && next.getId().equals(article.getAuthorId())) {
                article.setAuthor(next);
                break;
            }
        }
        return article;
    }

    List<Article> matchArticlesWithUsers(List<zendesk.core.User> list, List<Article> list2) {
        HashMap map = new HashMap();
        for (zendesk.core.User user : list) {
            map.put(user.getId(), user);
        }
        ArrayList arrayList = new ArrayList();
        for (Article article : list2) {
            zendesk.core.User user2 = (zendesk.core.User) map.get(article.getAuthorId());
            if (user2 != null) {
                article.setAuthor(user2);
            }
            arrayList.add(article);
        }
        return arrayList;
    }

    public void searchArticles(String str, Locale locale, String str2, String str3, String str4, String str5, Integer num, Integer num2, f fVar) {
        this.helpCenterService.searchArticles(str, this.localeConverter.toHelpCenterLocaleString(locale), str2, str3, str4, str5, num, num2).enqueue(new d(fVar));
    }

    public void submitRecordArticleView(Long l7, Locale locale, RecordArticleViewRequest recordArticleViewRequest, @Nullable f fVar) {
        this.helpCenterService.submitRecordArticleView(l7, this.localeConverter.toHelpCenterLocaleString(locale), recordArticleViewRequest).enqueue(new d(fVar));
    }

    public void upvoteArticle(Long l7, String str, f fVar) {
        if (l7 != null) {
            this.helpCenterService.upvoteArticle(l7, str).enqueue(new d(fVar));
            return;
        }
        a.e(LOG_TAG, "The article id was null, can not create up vote", new Object[0]);
        if (fVar != null) {
            fVar.onError(new b("The article id was null, can not create up vote"));
        }
    }
}
