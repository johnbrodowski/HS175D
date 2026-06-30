package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import d5.f;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public interface UploadProvider {
    void deleteAttachment(@NonNull String str, @Nullable f fVar);

    void uploadAttachment(@NonNull String str, @NonNull File file, @NonNull String str2, @Nullable f fVar);
}
