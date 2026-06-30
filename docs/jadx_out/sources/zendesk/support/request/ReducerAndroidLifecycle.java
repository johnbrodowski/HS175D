package zendesk.support.request;

import androidx.annotation.NonNull;
import zendesk.support.suas.Action;
import zendesk.support.suas.Reducer;

/* JADX INFO: loaded from: classes2.dex */
class ReducerAndroidLifecycle extends Reducer<StateAndroidLifecycle> {
    ReducerAndroidLifecycle() {
    }

    @Override // zendesk.support.suas.Reducer
    public /* bridge */ /* synthetic */ StateAndroidLifecycle reduce(@NonNull StateAndroidLifecycle stateAndroidLifecycle, @NonNull Action action) {
        return reduce2(stateAndroidLifecycle, (Action<?>) action);
    }

    @Override // zendesk.support.suas.Reducer
    @NonNull
    public StateAndroidLifecycle getInitialState() {
        return new StateAndroidLifecycle();
    }

    /* JADX INFO: renamed from: reduce, reason: avoid collision after fix types in other method */
    public StateAndroidLifecycle reduce2(@NonNull StateAndroidLifecycle stateAndroidLifecycle, @NonNull Action<?> action) {
        String actionType = action.getActionType();
        actionType.hashCode();
        if (actionType.equals("ANDROID_ON_PAUSE")) {
            return new StateAndroidLifecycle(2);
        }
        if (actionType.equals("ANDROID_ON_RESUME")) {
            return new StateAndroidLifecycle(1);
        }
        return null;
    }
}
