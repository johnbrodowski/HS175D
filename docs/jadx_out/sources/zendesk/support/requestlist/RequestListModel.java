package zendesk.support.requestlist;

import androidx.annotation.Nullable;
import b5.a;
import d5.f;
import java.util.List;
import zendesk.core.MemoryCache;
import zendesk.support.AggregatedCallback;
import zendesk.support.SupportBlipsProvider;
import zendesk.support.SupportSdkSettings;
import zendesk.support.SupportSettingsProvider;

/* JADX INFO: loaded from: classes2.dex */
class RequestListModel {
    static final String REQUEST_LIST_ITEMS_CACHE_KEY = "request_list_items";
    static final String SETTINGS_CACHE_KEY = "request_list_settings";
    private final SupportBlipsProvider blipsProvider;
    private final MemoryCache cache;
    private final RequestInfoDataSource requestInfoDataSource;
    private final SupportSettingsProvider settingsProvider;
    private final AggregatedCallback<SupportSdkSettings> settingsAggregatedCallback = new AggregatedCallback<>();
    private final a mapper = new a() { // from class: zendesk.support.requestlist.RequestListModel.2
        @Override // b5.a
        public RequestListItem apply(RequestInfo requestInfo) {
            return new RequestListItem(requestInfo);
        }
    };

    RequestListModel(RequestInfoDataSource requestInfoDataSource, MemoryCache memoryCache, SupportBlipsProvider supportBlipsProvider, SupportSettingsProvider supportSettingsProvider) {
        this.requestInfoDataSource = requestInfoDataSource;
        this.cache = memoryCache;
        this.blipsProvider = supportBlipsProvider;
        this.settingsProvider = supportSettingsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<RequestInfo> filterClosedRequests(List<RequestInfo> list, boolean z7) {
        return z7 ? list : e5.a.f(list, new a() { // from class: zendesk.support.requestlist.RequestListModel.3
            @Override // b5.a
            public Boolean apply(RequestInfo requestInfo) {
                return Boolean.valueOf(!requestInfo.isClosed());
            }
        });
    }

    void cacheSupportSdkSettings(SupportSdkSettings supportSdkSettings) {
        this.cache.put(SETTINGS_CACHE_KEY, supportSdkSettings);
    }

    void cleanup() {
        this.cache.remove(SETTINGS_CACHE_KEY);
        this.cache.remove(REQUEST_LIST_ITEMS_CACHE_KEY);
    }

    @Nullable
    List<RequestListItem> getCachedRequestInfos() {
        return (List) this.cache.get(REQUEST_LIST_ITEMS_CACHE_KEY);
    }

    @Nullable
    SupportSdkSettings getCachedSettings() {
        return (SupportSdkSettings) this.cache.get(SETTINGS_CACHE_KEY);
    }

    void loadItems(boolean z7, final SupportSdkSettings supportSdkSettings, final f fVar) {
        if (z7 || getCachedRequestInfos() == null) {
            this.requestInfoDataSource.load(new f() { // from class: zendesk.support.requestlist.RequestListModel.1
                @Override // d5.f
                public void onError(d5.a aVar) {
                    fVar.onError(aVar);
                }

                @Override // d5.f
                public void onSuccess(List<RequestInfo> list) {
                    List listK = e5.a.k(RequestListModel.this.filterClosedRequests(list, supportSdkSettings.isShowClosedRequests()), RequestListModel.this.mapper);
                    RequestListModel.this.cache.put(RequestListModel.REQUEST_LIST_ITEMS_CACHE_KEY, listK);
                    fVar.onSuccess(listK);
                }
            });
        } else {
            fVar.onSuccess(getCachedRequestInfos());
        }
    }

    void loadSettings(f fVar) {
        if (this.settingsAggregatedCallback.add(fVar)) {
            this.settingsProvider.getSettings(this.settingsAggregatedCallback);
        }
    }

    void trackRequestListViewed() {
        this.blipsProvider.requestListViewed();
    }
}
