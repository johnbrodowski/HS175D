package zendesk.support;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
interface HelpCenterSessionCache {
    @NonNull
    LastSearch getLastSearch();

    boolean isUniqueSearchResultClick();

    void setLastSearch(String str, int i7);

    void unsetUniqueSearchResultClick();
}
