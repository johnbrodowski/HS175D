package zendesk.support.request;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
class StateMessageStatus implements Serializable {
    static final int DELIVERED = 2;
    static final int ERROR = 1;
    static final int PENDING = 3;
    private final String errorResponse;
    private final int status;

    private StateMessageStatus(int i7, String str) {
        this.status = i7;
        this.errorResponse = str;
    }

    static StateMessageStatus delivered() {
        return new StateMessageStatus(2, null);
    }

    static StateMessageStatus error(String str) {
        return new StateMessageStatus(1, str);
    }

    static StateMessageStatus pending() {
        return new StateMessageStatus(3, null);
    }

    String getErrorResponse() {
        return this.errorResponse;
    }

    int getStatus() {
        return this.status;
    }

    public String toString() {
        int i7 = this.status;
        return "MessageState{status=" + (i7 != 1 ? i7 != 2 ? i7 != 3 ? "Unknown" : "Pending" : "Delivered" : "Error") + ", errorResponse=" + this.errorResponse + '}';
    }
}
