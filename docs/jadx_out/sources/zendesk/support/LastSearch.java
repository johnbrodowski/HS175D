package zendesk.support;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
class LastSearch {
    private final String origin = "mobile_sdk";
    private final String query;
    private final int resultsCount;

    LastSearch(String str, int i7) {
        this.query = str;
        this.resultsCount = i7;
    }

    @Nullable
    String getQuery() {
        return this.query;
    }

    int getResultsCount() {
        return this.resultsCount;
    }
}
