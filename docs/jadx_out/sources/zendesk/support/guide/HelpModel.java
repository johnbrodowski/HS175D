package zendesk.support.guide;

import d5.a;
import d5.b;
import d5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zendesk.support.Article;
import zendesk.support.ArticleItem;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpRequest;
import zendesk.support.SectionItem;

/* JADX INFO: loaded from: classes2.dex */
class HelpModel implements HelpMvp$Model {
    private HelpCenterProvider provider;

    HelpModel(HelpCenterProvider helpCenterProvider) {
        this.provider = helpCenterProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArticleItem convertArticle(Article article) {
        return new ArticleItem(article.getId(), article.getSectionId(), article.getTitle());
    }

    @Override // zendesk.support.guide.HelpMvp$Model
    public void getArticles(List<Long> list, List<Long> list2, String[] strArr, f fVar) {
        this.provider.getHelp(new HelpRequest.Builder().withCategoryIds(list).withSectionIds(list2).withLabelNames(strArr).includeCategories().includeSections().build(), fVar);
    }

    @Override // zendesk.support.guide.HelpMvp$Model
    public void getArticlesForSection(SectionItem sectionItem, String[] strArr, final f fVar) {
        if (sectionItem == null || sectionItem.getId() == null) {
            fVar.onError(new b("SectionItem or its ID was null, cannot load more articles."));
        } else {
            this.provider.getArticles(sectionItem.getId(), e5.f.g(strArr), new f() { // from class: zendesk.support.guide.HelpModel.1
                @Override // d5.f
                public void onError(a aVar) {
                    f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.onError(aVar);
                    }
                }

                @Override // d5.f
                public void onSuccess(List<Article> list) {
                    ArrayList arrayList = new ArrayList(list.size());
                    Iterator<Article> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(HelpModel.this.convertArticle(it.next()));
                    }
                    f fVar2 = fVar;
                    if (fVar2 != null) {
                        fVar2.onSuccess(arrayList);
                    }
                }
            });
        }
    }
}
