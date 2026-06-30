package zendesk.support.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.suas.State;

/* JADX INFO: loaded from: classes2.dex */
class StateConfig implements Serializable {
    static final long MAX_ATTACHMENTS_SIZE_UNAVAILABLE = -1;
    private final StateSettings settings;
    private final String subject;
    private final List<String> tags;
    private final StateRequestTicketForm ticketForm;

    static class Builder {
        private StateSettings settings;
        private String subject;
        private List<String> tags;
        private StateRequestTicketForm ticketForm;

        StateConfig build() {
            return new StateConfig(this.settings, this.tags, this.subject, this.ticketForm);
        }

        Builder setSettings(StateSettings stateSettings) {
            this.settings = stateSettings;
            return this;
        }

        Builder setSubject(String str) {
            this.subject = str;
            return this;
        }

        Builder setTags(List<String> list) {
            this.tags = list;
            return this;
        }

        Builder setTicketForm(StateRequestTicketForm stateRequestTicketForm) {
            this.ticketForm = stateRequestTicketForm;
            return this;
        }

        private Builder(StateSettings stateSettings, List<String> list, String str, StateRequestTicketForm stateRequestTicketForm) {
            this.settings = stateSettings;
            this.tags = list;
            this.subject = str;
            this.ticketForm = stateRequestTicketForm;
        }
    }

    static StateConfig fromState(State state) {
        StateConfig stateConfig = (StateConfig) state.getState(StateConfig.class);
        return stateConfig != null ? stateConfig : new StateConfig();
    }

    StateSettings getSettings() {
        return this.settings;
    }

    String getSubject() {
        return this.subject;
    }

    List<String> getTags() {
        return this.tags;
    }

    StateRequestTicketForm getTicketForm() {
        return this.ticketForm;
    }

    Builder newBuilder() {
        return new Builder(this.settings, this.tags, this.subject, this.ticketForm);
    }

    public String toString() {
        return "Config{settings=" + this.settings + ", subject='" + this.subject + "', ticketForm=" + this.ticketForm + ", tags=" + this.tags + '}';
    }

    private StateConfig(StateSettings stateSettings, List<String> list, String str, StateRequestTicketForm stateRequestTicketForm) {
        this.settings = stateSettings;
        this.tags = list;
        this.subject = str;
        this.ticketForm = stateRequestTicketForm;
    }

    StateConfig() {
        this.settings = new StateSettings();
        this.tags = new ArrayList();
        this.subject = "";
        this.ticketForm = null;
    }
}
