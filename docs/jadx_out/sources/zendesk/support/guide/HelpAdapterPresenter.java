package zendesk.support.guide;

import androidx.annotation.Nullable;
import d5.a;
import d5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zendesk.core.NetworkInfoProvider;
import zendesk.core.RetryAction;
import zendesk.support.ArticleItem;
import zendesk.support.CategoryItem;
import zendesk.support.HelpItem;
import zendesk.support.SectionItem;
import zendesk.support.SeeAllArticlesItem;

/* JADX INFO: loaded from: classes2.dex */
class HelpAdapterPresenter implements HelpMvp$Presenter {
    private static final Integer RETRY_ACTION_ID = 5;
    private HelpCenterMvp$Presenter contentPresenter;
    private boolean hasError;
    private HelpCenterConfiguration helpCenterUiConfig;
    private HelpMvp$Model model;
    private NetworkInfoProvider networkInfoProvider;
    private boolean noResults;
    private RetryAction retryAction;
    private HelpMvp$View view;
    private List<HelpItem> helpItems = new ArrayList();
    private List<HelpItem> filteredItems = new ArrayList();
    private f callback = new f() { // from class: zendesk.support.guide.HelpAdapterPresenter.2
        @Override // d5.f
        public void onError(a aVar) {
            HelpAdapterPresenter.this.contentPresenter.onErrorWithRetry(e5.a.i(HelpAdapterPresenter.this.helpCenterUiConfig.getCategoryIds()) ? HelpCenterMvp$ErrorType.CATEGORY_LOAD : e5.a.i(HelpAdapterPresenter.this.helpCenterUiConfig.getSectionIds()) ? HelpCenterMvp$ErrorType.SECTION_LOAD : HelpCenterMvp$ErrorType.ARTICLES_LOAD, new RetryAction() { // from class: zendesk.support.guide.HelpAdapterPresenter.2.1
                @Override // zendesk.core.RetryAction
                public void onRetry() {
                    HelpAdapterPresenter.this.hasError = false;
                    HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
                    HelpAdapterPresenter.this.requestHelpContent();
                }
            });
            HelpAdapterPresenter.this.hasError = true;
            HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
        }

        @Override // d5.f
        public void onSuccess(List<HelpItem> list) {
            HelpAdapterPresenter.this.hasError = false;
            HelpAdapterPresenter.this.helpItems = e5.a.c(list);
            if (HelpAdapterPresenter.this.helpCenterUiConfig.isCollapseCategories()) {
                HelpAdapterPresenter helpAdapterPresenter = HelpAdapterPresenter.this;
                helpAdapterPresenter.filteredItems = helpAdapterPresenter.getCollapsedCategories(helpAdapterPresenter.helpItems);
            } else {
                HelpAdapterPresenter helpAdapterPresenter2 = HelpAdapterPresenter.this;
                helpAdapterPresenter2.filteredItems = e5.a.c(helpAdapterPresenter2.helpItems);
            }
            HelpAdapterPresenter helpAdapterPresenter3 = HelpAdapterPresenter.this;
            helpAdapterPresenter3.noResults = e5.a.g(helpAdapterPresenter3.filteredItems);
            HelpAdapterPresenter.this.view.showItems(HelpAdapterPresenter.this.filteredItems);
            HelpAdapterPresenter.this.contentPresenter.onLoad();
        }
    };

    public HelpAdapterPresenter(HelpMvp$View helpMvp$View, HelpMvp$Model helpMvp$Model, NetworkInfoProvider networkInfoProvider, HelpCenterConfiguration helpCenterConfiguration) {
        this.view = helpMvp$View;
        this.model = helpMvp$Model;
        this.networkInfoProvider = networkInfoProvider;
        this.helpCenterUiConfig = helpCenterConfiguration;
    }

    private void addItem(int i7, HelpItem helpItem) {
        this.filteredItems.add(i7, helpItem);
        this.view.addItem(i7, helpItem);
    }

    private void collapseItem(int i7) {
        if (i7 >= getItemCount() - 1) {
            return;
        }
        int i8 = i7 + 1;
        while (i8 < this.filteredItems.size() && 1 != this.filteredItems.get(i8).getViewType()) {
            removeItem(i8);
        }
    }

    private void expandItem(CategoryItem categoryItem, int i7) {
        int i8 = i7 + 1;
        for (SectionItem sectionItem : categoryItem.getSections()) {
            addItem(i8, sectionItem);
            i8++;
            try {
                Iterator<HelpItem> it = sectionItem.getChildren().iterator();
                while (it.hasNext()) {
                    addItem(i8, it.next());
                    i8++;
                }
            } catch (ClassCastException e8) {
                c5.a.d("HelpCenterActivity", "Error expanding item", e8, new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<HelpItem> getCollapsedCategories(List<HelpItem> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (1 == list.get(i7).getViewType()) {
                    arrayList.add(list.get(i7));
                    ((CategoryItem) list.get(i7)).setExpanded(false);
                }
            }
        }
        return arrayList;
    }

    private int getPaddingItemCount() {
        return this.helpCenterUiConfig.isContactUsButtonVisible() ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadMoreArticles(final SeeAllArticlesItem seeAllArticlesItem) {
        final SectionItem section = seeAllArticlesItem.getSection();
        final RetryAction retryAction = new RetryAction() { // from class: zendesk.support.guide.HelpAdapterPresenter.3
            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpAdapterPresenter.this.loadMoreArticles(seeAllArticlesItem);
            }
        };
        if (this.networkInfoProvider.isNetworkAvailable()) {
            this.model.getArticlesForSection(section, this.helpCenterUiConfig.getLabelNames(), new f() { // from class: zendesk.support.guide.HelpAdapterPresenter.4
                @Override // d5.f
                public void onError(a aVar) {
                    HelpAdapterPresenter.this.helpItems.remove(seeAllArticlesItem);
                    c5.a.e("HelpCenterActivity", "Failed to load more articles", aVar);
                    HelpAdapterPresenter.this.contentPresenter.onErrorWithRetry(HelpCenterMvp$ErrorType.ARTICLES_LOAD, retryAction);
                }

                @Override // d5.f
                public void onSuccess(List<ArticleItem> list) {
                    int iIndexOf = HelpAdapterPresenter.this.helpItems.indexOf(seeAllArticlesItem);
                    int iIndexOf2 = HelpAdapterPresenter.this.filteredItems.indexOf(seeAllArticlesItem);
                    for (ArticleItem articleItem : list) {
                        if (!HelpAdapterPresenter.this.helpItems.contains(articleItem)) {
                            int i7 = iIndexOf + 1;
                            HelpAdapterPresenter.this.helpItems.add(iIndexOf, articleItem);
                            section.addArticle(articleItem);
                            if (iIndexOf2 != -1) {
                                HelpAdapterPresenter.this.filteredItems.add(iIndexOf2, articleItem);
                                HelpAdapterPresenter.this.view.addItem(iIndexOf2, articleItem);
                                iIndexOf2++;
                            }
                            iIndexOf = i7;
                        }
                    }
                    HelpAdapterPresenter.this.helpItems.remove(seeAllArticlesItem);
                    int iIndexOf3 = HelpAdapterPresenter.this.filteredItems.indexOf(seeAllArticlesItem);
                    HelpAdapterPresenter.this.filteredItems.remove(seeAllArticlesItem);
                    HelpAdapterPresenter.this.view.removeItem(iIndexOf3);
                }
            });
        } else {
            this.retryAction = retryAction;
            this.networkInfoProvider.addRetryAction(RETRY_ACTION_ID, retryAction);
        }
    }

    private void removeItem(int i7) {
        this.filteredItems.remove(i7);
        this.view.removeItem(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestHelpContent() {
        if (!this.networkInfoProvider.isNetworkAvailable()) {
            RetryAction retryAction = new RetryAction() { // from class: zendesk.support.guide.HelpAdapterPresenter.1
                @Override // zendesk.core.RetryAction
                public void onRetry() {
                    HelpAdapterPresenter.this.requestHelpContent();
                }
            };
            this.retryAction = retryAction;
            this.networkInfoProvider.addRetryAction(RETRY_ACTION_ID, retryAction);
        }
        this.model.getArticles(this.helpCenterUiConfig.getCategoryIds(), this.helpCenterUiConfig.getSectionIds(), this.helpCenterUiConfig.getLabelNames(), this.callback);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public HelpItem getItem(int i7) {
        return this.filteredItems.get(i7);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public int getItemCount() {
        if (this.hasError) {
            return 0;
        }
        return Math.max(this.filteredItems.size() + getPaddingItemCount(), 1);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    @Nullable
    public HelpItem getItemForBinding(int i7) {
        if (this.filteredItems.size() <= 0 || i7 >= this.filteredItems.size()) {
            return null;
        }
        return this.filteredItems.get(i7);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public int getItemViewType(int i7) {
        if (this.noResults) {
            return 7;
        }
        if (this.filteredItems.size() <= 0) {
            return 5;
        }
        if (i7 == this.filteredItems.size()) {
            return 8;
        }
        return this.filteredItems.get(i7).getViewType();
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onAttached() {
        this.networkInfoProvider.register();
        if (e5.a.g(this.helpItems)) {
            requestHelpContent();
        }
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public boolean onCategoryClick(CategoryItem categoryItem, int i7) {
        if (categoryItem == null) {
            return false;
        }
        boolean expanded = categoryItem.setExpanded(!categoryItem.isExpanded());
        if (expanded) {
            expandItem(categoryItem, this.filteredItems.indexOf(categoryItem));
        } else {
            collapseItem(this.filteredItems.indexOf(categoryItem));
        }
        return expanded;
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onDetached() {
        this.networkInfoProvider.removeRetryAction(RETRY_ACTION_ID);
        this.networkInfoProvider.unregister();
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void onSeeAllClick(SeeAllArticlesItem seeAllArticlesItem) {
        loadMoreArticles(seeAllArticlesItem);
    }

    @Override // zendesk.support.guide.HelpMvp$Presenter
    public void setContentPresenter(HelpCenterMvp$Presenter helpCenterMvp$Presenter) {
        this.contentPresenter = helpCenterMvp$Presenter;
    }
}
