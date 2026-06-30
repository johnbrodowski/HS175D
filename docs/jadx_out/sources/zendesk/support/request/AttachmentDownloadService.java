package zendesk.support.request;

import androidx.annotation.NonNull;
import c5.a;
import d5.b;
import d5.f;
import java.io.IOException;
import java.util.concurrent.Executor;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.Okio;
import zendesk.belvedere.MediaResult;
import zendesk.support.Streams;

/* JADX INFO: loaded from: classes2.dex */
class AttachmentDownloadService {
    private final Executor executor;
    private final OkHttpClient okHttpClient;

    private static class SaveToFileTask implements Runnable {
        private final f callback;
        private final MediaResult destFile;
        private final ResponseBody responseBody;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v8, types: [d5.f] */
        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ?? r12;
            Throwable th;
            BufferedSink bufferedSinkBuffer;
            IOException e8;
            b bVar = null;
            try {
                try {
                    bufferedSinkBuffer = Okio.buffer(Okio.sink(this.destFile.B()));
                    try {
                        bufferedSinkBuffer.writeAll(this.responseBody.source());
                        Streams.closeQuietly(bufferedSinkBuffer);
                        Streams.closeQuietly(this.responseBody);
                    } catch (IOException e9) {
                        e8 = e9;
                        a.e("RequestActivity", "Unable to save attachment to disk. Error: '%s'", e8.getMessage());
                        b bVar2 = new b(e8.getMessage());
                        Streams.closeQuietly(bufferedSinkBuffer);
                        Streams.closeQuietly(this.responseBody);
                        bVar = bVar2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Streams.closeQuietly(r12);
                    Streams.closeQuietly(this.responseBody);
                    throw th;
                }
            } catch (IOException e10) {
                bufferedSinkBuffer = null;
                e8 = e10;
            } catch (Throwable th3) {
                r12 = 0;
                th = th3;
                Streams.closeQuietly(r12);
                Streams.closeQuietly(this.responseBody);
                throw th;
            }
            r12 = this.callback;
            if (r12 != 0) {
                if (bVar == null) {
                    r12.onSuccess(this.destFile);
                } else {
                    r12.onError(bVar);
                }
            }
        }

        private SaveToFileTask(ResponseBody responseBody, MediaResult mediaResult, f fVar) {
            this.responseBody = responseBody;
            this.destFile = mediaResult;
            this.callback = fVar;
        }
    }

    AttachmentDownloadService(OkHttpClient okHttpClient, Executor executor) {
        this.okHttpClient = okHttpClient;
        this.executor = executor;
    }

    void downloadAttachment(String str, final f fVar) {
        this.okHttpClient.newCall(new Request.Builder().get().url(str).build()).enqueue(new Callback() { // from class: zendesk.support.request.AttachmentDownloadService.1
            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                fVar.onError(new b(iOException.getMessage()));
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful()) {
                    fVar.onSuccess(response.body());
                } else {
                    fVar.onError(new b(response.message()));
                }
            }
        });
    }

    void storeAttachment(ResponseBody responseBody, MediaResult mediaResult, f fVar) {
        this.executor.execute(new SaveToFileTask(responseBody, mediaResult, fVar));
    }
}
