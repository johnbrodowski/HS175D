package zendesk.support.request;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.util.Pair;
import androidx.transition.Fade;
import androidx.transition.TransitionManager;
import com.squareup.picasso.q;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$string;
import e5.a;
import e5.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentToolbar implements Listener<ToolbarModel> {
    private final ViewToolbarAvatar avatarContainer;
    private final View container;
    private final Context context;
    private final q picasso;
    private final ViewAlmostRealProgressBar progressBar;
    private final TextView subTitle;
    private final TextView title;
    private final Toolbar toolbar;
    private ToolbarModel toolbarModel;
    private final Fade fadeTransition = new Fade();
    private final ToolbarSelector toolbarSelector = new ToolbarSelector();

    static class ToolbarModel {
        static int STATE_AGENT_INFO = 3;
        static int STATE_LOADING = 1;
        static int STATE_TITLE = 2;
        private final List<StateRequestUser> agent;
        private final boolean isProgressEnabled;
        private final Date lastReply;
        private final int toolbarContentState;

        ToolbarModel(boolean z7, int i7, List<StateRequestUser> list, Date date) {
            this.isProgressEnabled = z7;
            this.toolbarContentState = i7;
            this.agent = list;
            this.lastReply = date;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ToolbarModel toolbarModel = (ToolbarModel) obj;
            if (this.isProgressEnabled != toolbarModel.isProgressEnabled || this.toolbarContentState != toolbarModel.toolbarContentState) {
                return false;
            }
            List<StateRequestUser> list = this.agent;
            if (list == null ? toolbarModel.agent != null : !list.equals(toolbarModel.agent)) {
                return false;
            }
            Date date = this.lastReply;
            Date date2 = toolbarModel.lastReply;
            return date != null ? date.equals(date2) : date2 == null;
        }

        List<StateRequestUser> getAgents() {
            return this.agent;
        }

        List<Pair<String, String>> getAvatarUrls() {
            ArrayList arrayList = new ArrayList();
            for (StateRequestUser stateRequestUser : this.agent) {
                arrayList.add(Pair.create(stateRequestUser.getAvatar(), stateRequestUser.getName()));
            }
            return arrayList;
        }

        Date getLastReply() {
            return this.lastReply;
        }

        String getNameOfFirstAgent() {
            return a.i(this.agent) ? this.agent.get(0).getName() : "";
        }

        int getToolbarContentState() {
            return this.toolbarContentState;
        }

        public int hashCode() {
            int i7 = (((this.isProgressEnabled ? 1 : 0) * 31) + this.toolbarContentState) * 31;
            List<StateRequestUser> list = this.agent;
            int iHashCode = (i7 + (list != null ? list.hashCode() : 0)) * 31;
            Date date = this.lastReply;
            return iHashCode + (date != null ? date.hashCode() : 0);
        }

        boolean isProgressEnabled() {
            return this.isProgressEnabled;
        }
    }

    static class ToolbarSelector implements StateSelector<ToolbarModel> {
        ToolbarSelector() {
        }

        private StateMessage findLastAgentReply(List<StateMessage> list, Map<Long, StateRequestUser> map) {
            for (int size = list.size() - 1; size >= 0; size--) {
                StateMessage stateMessage = list.get(size);
                if (map.containsKey(Long.valueOf(stateMessage.getUserId()))) {
                    return stateMessage;
                }
            }
            return null;
        }

        private List<StateRequestUser> getInvolvedAgents(List<StateMessage> list, Map<Long, StateRequestUser> map) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int size = list.size() - 1; size >= 0; size--) {
                StateMessage stateMessage = list.get(size);
                if (map.containsKey(Long.valueOf(stateMessage.getUserId()))) {
                    linkedHashSet.add(map.get(Long.valueOf(stateMessage.getUserId())));
                }
            }
            return new ArrayList(linkedHashSet);
        }

        private boolean isProgressEnabled(State state) {
            return StateProgress.fomState(state).getRunningRequests() > 0;
        }

        @SuppressLint({"UseSparseArrays"})
        private Map<Long, StateRequestUser> mapAgents(List<StateRequestUser> list) {
            HashMap map = new HashMap();
            for (StateRequestUser stateRequestUser : list) {
                if (stateRequestUser.isAgent()) {
                    map.put(Long.valueOf(stateRequestUser.getId()), stateRequestUser);
                }
            }
            return map;
        }

        @Override // zendesk.support.suas.StateSelector
        @Nullable
        public ToolbarModel selectData(@NonNull State state) {
            int i7;
            boolean zIsProgressEnabled = isProgressEnabled(state);
            StateConversation stateConversationFromState = StateConversation.fromState(state);
            Map<Long, StateRequestUser> mapMapAgents = mapAgents(stateConversationFromState.getUsers());
            ArrayList arrayList = new ArrayList();
            if (!f.b(stateConversationFromState.getLocalId()) && !f.b(stateConversationFromState.getRemoteId())) {
                i7 = ToolbarModel.STATE_LOADING;
            } else if (stateConversationFromState.hasAgentReplies() && mapMapAgents.size() == 0) {
                i7 = ToolbarModel.STATE_LOADING;
            } else if (!stateConversationFromState.hasAgentReplies() || mapMapAgents.size() <= 0) {
                i7 = ToolbarModel.STATE_TITLE;
            } else {
                int i8 = ToolbarModel.STATE_AGENT_INFO;
                StateMessage stateMessageFindLastAgentReply = findLastAgentReply(stateConversationFromState.getMessages(), mapMapAgents);
                date = stateMessageFindLastAgentReply != null ? stateMessageFindLastAgentReply.getDate() : null;
                arrayList.addAll(getInvolvedAgents(stateConversationFromState.getMessages(), mapMapAgents));
                i7 = i8;
            }
            return new ToolbarModel(zIsProgressEnabled, i7, arrayList, date);
        }
    }

    ComponentToolbar(q qVar, Toolbar toolbar, ViewAlmostRealProgressBar viewAlmostRealProgressBar) {
        this.picasso = qVar;
        this.progressBar = viewAlmostRealProgressBar;
        this.toolbar = toolbar;
        this.context = toolbar.getContext();
        this.container = toolbar.findViewById(R$id.activity_request_toolbar_container);
        this.title = (TextView) toolbar.findViewById(R$id.activity_request_toolbar_custom_title);
        this.subTitle = (TextView) toolbar.findViewById(R$id.activity_request_toolbar_custom_sub_title);
        this.avatarContainer = (ViewToolbarAvatar) toolbar.findViewById(R$id.activity_request_toolbar_avatar_holder);
    }

    private void updateProgressBar(boolean z7) {
        if (z7) {
            this.progressBar.start(ViewAlmostRealProgressBar.DONT_STOP_MOVING);
        } else {
            this.progressBar.stop(300L);
        }
    }

    private void updateToolbar(ToolbarModel toolbarModel) {
        if (toolbarModel.getToolbarContentState() == ToolbarModel.STATE_LOADING) {
            this.container.setVisibility(8);
            this.toolbar.setTitle("");
            return;
        }
        if (toolbarModel.getToolbarContentState() != ToolbarModel.STATE_AGENT_INFO) {
            if (toolbarModel.getToolbarContentState() == ToolbarModel.STATE_TITLE) {
                this.container.setVisibility(8);
                this.toolbar.setTitle(R$string.request_activity_title);
                return;
            }
            return;
        }
        this.title.setText(toolbarModel.getNameOfFirstAgent());
        CharSequence relativeTimeSpanString = DateUtils.getRelativeTimeSpanString(this.context, toolbarModel.getLastReply().getTime(), true);
        this.subTitle.setText(this.context.getString(R$string.request_toolbar_last_reply, relativeTimeSpanString));
        this.toolbar.setTitle("");
        this.avatarContainer.setImageUrls(this.picasso, toolbarModel.getAvatarUrls());
        TransitionManager.beginDelayedTransition(this.toolbar, this.fadeTransition);
        this.container.setVisibility(0);
        this.container.setContentDescription(this.container.getContext().getString(R$string.zs_request_toolbar_accessibility, toolbarModel.getNameOfFirstAgent(), relativeTimeSpanString));
    }

    ToolbarSelector getToolbarSelector() {
        return this.toolbarSelector;
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull ToolbarModel toolbarModel) {
        if (toolbarModel.equals(this.toolbarModel)) {
            return;
        }
        this.toolbarModel = toolbarModel;
        updateProgressBar(toolbarModel.isProgressEnabled());
        updateToolbar(toolbarModel);
    }
}
