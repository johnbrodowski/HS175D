package okhttp3;

import kotlin.jvm.internal.j;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i7, String reason) {
        j.e(webSocket, "webSocket");
        j.e(reason, "reason");
    }

    public void onClosing(WebSocket webSocket, int i7, String reason) {
        j.e(webSocket, "webSocket");
        j.e(reason, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable t7, Response response) {
        j.e(webSocket, "webSocket");
        j.e(t7, "t");
    }

    public void onMessage(WebSocket webSocket, String text) {
        j.e(webSocket, "webSocket");
        j.e(text, "text");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        j.e(webSocket, "webSocket");
        j.e(response, "response");
    }

    public void onMessage(WebSocket webSocket, ByteString bytes) {
        j.e(webSocket, "webSocket");
        j.e(bytes, "bytes");
    }
}
