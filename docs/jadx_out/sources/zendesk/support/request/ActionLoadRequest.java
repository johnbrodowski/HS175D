package zendesk.support.request;

import c5.a;
import e5.f;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;

/* JADX INFO: loaded from: classes2.dex */
class ActionLoadRequest implements AsyncMiddleware.AsyncAction {
    private final ActionFactory af;
    private final RequestProvider requestProvider;

    ActionLoadRequest(ActionFactory actionFactory, RequestProvider requestProvider) {
        this.af = actionFactory;
        this.requestProvider = requestProvider;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.af.loadRequest());
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(final Dispatcher dispatcher, GetState getState, final AsyncMiddleware.Callback callback) {
        StateConversation stateConversationFromState = StateConversation.fromState(getState.getState());
        String remoteId = stateConversationFromState.getRemoteId();
        if (!f.b(remoteId)) {
            a.b("RequestActivity", "Skip loading request. No remote id found.", new Object[0]);
            dispatcher.dispatch(this.af.skipAction());
            callback.done();
        } else {
            if (stateConversationFromState.getStatus() == null) {
                this.requestProvider.getRequest(remoteId, new d5.f() { // from class: zendesk.support.request.ActionLoadRequest.1
                    @Override // d5.f
                    public void onError(d5.a aVar) {
                        a.k("RequestActivity", "Error loading request. Error: '%s'", aVar.d());
                        dispatcher.dispatch(ActionLoadRequest.this.af.loadRequestError(aVar));
                        callback.done();
                    }

                    @Override // d5.f
                    public void onSuccess(Request request) {
                        dispatcher.dispatch(ActionLoadRequest.this.af.loadRequestSuccess(request));
                        callback.done();
                    }
                });
                return;
            }
            a.b("RequestActivity", "Skip loading request. Request status already available.", new Object[0]);
            dispatcher.dispatch(this.af.skipAction());
            callback.done();
        }
    }
}
