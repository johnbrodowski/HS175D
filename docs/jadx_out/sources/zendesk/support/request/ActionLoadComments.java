package zendesk.support.request;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import d5.f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import zendesk.belvedere.MediaResult;
import zendesk.belvedere.a;
import zendesk.support.Attachment;
import zendesk.support.CommentResponse;
import zendesk.support.CommentsResponse;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;

/* JADX INFO: loaded from: classes2.dex */
class ActionLoadComments implements AsyncMiddleware.AsyncAction {
    private final ActionFactory actionFactory;
    private final a belvedere;
    private final Handler handler;
    private final boolean initialLoad;
    private final RequestProvider requestProvider;

    private static abstract class MinimumTimeCallback<E> extends f {
        private final Handler handler;
        private final long minTime;
        private final TimeUnit minTimeUnit;
        private final long start = System.nanoTime();

        MinimumTimeCallback(Handler handler, long j7, TimeUnit timeUnit) {
            this.handler = handler;
            this.minTime = j7;
            this.minTimeUnit = timeUnit;
        }

        private long remainingTime() {
            long jNanoTime = System.nanoTime() - this.start;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jConvert = timeUnit.convert(this.minTime, this.minTimeUnit);
            if (jNanoTime < jConvert) {
                return TimeUnit.MILLISECONDS.convert(jConvert - jNanoTime, timeUnit);
            }
            return 0L;
        }

        public abstract void onDelayedError(d5.a aVar);

        public abstract void onDelayedSuccess(E e8);

        @Override // d5.f
        public void onError(final d5.a aVar) {
            this.handler.postDelayed(new Runnable() { // from class: zendesk.support.request.ActionLoadComments.MinimumTimeCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    MinimumTimeCallback.this.onDelayedError(aVar);
                }
            }, remainingTime());
        }

        @Override // d5.f
        public void onSuccess(final E e8) {
            this.handler.postDelayed(new Runnable() { // from class: zendesk.support.request.ActionLoadComments.MinimumTimeCallback.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    MinimumTimeCallback.this.onDelayedSuccess(e8);
                }
            }, remainingTime());
        }
    }

    ActionLoadComments(ActionFactory actionFactory, RequestProvider requestProvider, a aVar, boolean z7) {
        this(actionFactory, requestProvider, aVar, new Handler(Looper.getMainLooper()), z7);
    }

    @Nullable
    private StateMessage find2ndLastDeliveredMessage(List<StateMessage> list) {
        ListIterator<StateMessage> listIterator = list.listIterator(list.size());
        int i7 = 0;
        while (listIterator.hasPrevious()) {
            StateMessage stateMessagePrevious = listIterator.previous();
            if (stateMessagePrevious.getState().getStatus() == 2 && (i7 = i7 + 1) == 2) {
                return stateMessagePrevious;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UseSparseArrays"})
    public Map<Long, MediaResult> findAttachments(String str, CommentsResponse commentsResponse) {
        List<CommentResponse> comments = commentsResponse.getComments();
        HashMap map = new HashMap();
        Iterator<CommentResponse> it = comments.iterator();
        while (it.hasNext()) {
            for (Attachment attachment : it.next().getAttachments()) {
                MediaResult localFile = UtilsAttachment.getLocalFile(this.belvedere, str, attachment.getId().longValue(), attachment.getFileName());
                if (attachment.getSize().longValue() == localFile.B().length()) {
                    map.put(attachment.getId(), localFile);
                }
            }
        }
        return map;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.actionFactory.loadComments(this.initialLoad));
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(final Dispatcher dispatcher, GetState getState, final AsyncMiddleware.Callback callback) {
        final StateConversation stateConversationFromState = StateConversation.fromState(getState.getState());
        if (!e5.f.b(stateConversationFromState.getRemoteId())) {
            c5.a.b("RequestActivity", "Skip loading comments. No remote id found.", new Object[0]);
            dispatcher.dispatch(this.actionFactory.skipAction());
            callback.done();
        } else {
            MinimumTimeCallback<CommentsResponse> minimumTimeCallback = new MinimumTimeCallback<CommentsResponse>(this.handler, 1L, TimeUnit.SECONDS) { // from class: zendesk.support.request.ActionLoadComments.1
                @Override // zendesk.support.request.ActionLoadComments.MinimumTimeCallback
                public void onDelayedError(d5.a aVar) {
                    c5.a.k("RequestActivity", "Unable to load comments. Error: '%s'", aVar.d());
                    dispatcher.dispatch(ActionLoadComments.this.actionFactory.loadCommentsError(ActionLoadComments.this.initialLoad, aVar));
                    callback.done();
                }

                @Override // zendesk.support.request.ActionLoadComments.MinimumTimeCallback
                public void onDelayedSuccess(CommentsResponse commentsResponse) {
                    HashSet hashSet = new HashSet(stateConversationFromState.getMessageIdMapper().getRemoteIds());
                    Iterator<CommentResponse> it = commentsResponse.getComments().iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().getId());
                    }
                    ActionLoadComments.this.requestProvider.markRequestAsRead(stateConversationFromState.getRemoteId(), hashSet.size());
                    dispatcher.dispatch(ActionLoadComments.this.actionFactory.loadCommentsSuccess(ActionLoadComments.this.initialLoad, commentsResponse, ActionLoadComments.this.findAttachments(stateConversationFromState.getLocalId(), commentsResponse)));
                    callback.done();
                }
            };
            StateMessage stateMessageFind2ndLastDeliveredMessage = find2ndLastDeliveredMessage(stateConversationFromState.getMessages());
            if (stateMessageFind2ndLastDeliveredMessage != null) {
                this.requestProvider.getCommentsSince(stateConversationFromState.getRemoteId(), stateMessageFind2ndLastDeliveredMessage.getDate(), false, minimumTimeCallback);
            } else {
                this.requestProvider.getComments(stateConversationFromState.getRemoteId(), minimumTimeCallback);
            }
        }
    }

    @VisibleForTesting
    ActionLoadComments(ActionFactory actionFactory, RequestProvider requestProvider, a aVar, Handler handler, boolean z7) {
        this.actionFactory = actionFactory;
        this.requestProvider = requestProvider;
        this.belvedere = aVar;
        this.handler = handler;
        this.initialLoad = z7;
    }
}
