package zendesk.core;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public interface SessionStorage {
    void clear();

    BaseStorage getAdditionalSdkStorage();

    File getZendeskCacheDir();

    File getZendeskDataDir();
}
