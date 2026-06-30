package zendesk.support.request;

import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.PatternsCompat;
import com.google.android.material.textfield.TextInputLayout;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$integer;
import com.zendesk.sdk.R$string;
import e5.a;
import e5.f;
import java.util.List;
import zendesk.belvedere.KeyboardHelper;
import zendesk.support.request.RequestViewConversationsDisabled;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;

/* JADX INFO: loaded from: classes2.dex */
class ComponentInputForm implements Listener<InputFormModel>, RequestViewConversationsDisabled.MenuItemsDelegate, KeyboardHelper.c {
    private final ActionFactory actionFactory;
    private final AttachmentHelper attachmentHelper;
    private final Dispatcher dispatcher;
    private final EditText emailField;
    private final TextInputLayout emailLayout;
    private final Validator<String> emailValidator;
    private boolean inlineValidation = false;
    private final View logo;
    private final EditText messageField;
    private final TextInputLayout messageLayout;
    private final EditText nameField;
    private final TextInputLayout nameLayout;
    private MenuItem sendButton;

    private static class EditTextTextWatcher implements TextWatcher {
        private final ComponentInputForm componentInputForm;

        private EditTextTextWatcher(ComponentInputForm componentInputForm) {
            this.componentInputForm = componentInputForm;
        }

        static void install(ComponentInputForm componentInputForm, EditText... editTextArr) {
            for (EditText editText : editTextArr) {
                editText.addTextChangedListener(new EditTextTextWatcher(componentInputForm));
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            if (this.componentInputForm.inlineValidation) {
                this.componentInputForm.updateEmailValidation();
            }
            this.componentInputForm.updateSendButton();
        }
    }

    private static class EmailFieldFocusListener implements View.OnFocusChangeListener {
        private final ComponentInputForm componentInputForm;
        private final EditText editText;

        private EmailFieldFocusListener(ComponentInputForm componentInputForm, EditText editText) {
            this.componentInputForm = componentInputForm;
            this.editText = editText;
        }

        static void install(ComponentInputForm componentInputForm, EditText editText) {
            editText.setOnFocusChangeListener(new EmailFieldFocusListener(componentInputForm, editText));
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z7) {
            if (z7 || !f.b(this.editText.getText().toString())) {
                return;
            }
            this.componentInputForm.updateEmailValidation();
            this.componentInputForm.updateSendButton();
        }
    }

    static class InputFormModel {
        private final boolean hasIdentityEmailAddress;
        private final boolean hasIdentityName;
        private final boolean isLoading;
        private final boolean neverRequestEmail;
        private final String referrerUrl;
        private final boolean showZendeskLogo;

        InputFormModel(boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, String str) {
            this.neverRequestEmail = z7;
            this.hasIdentityEmailAddress = z8;
            this.hasIdentityName = z9;
            this.isLoading = z10;
            this.showZendeskLogo = z11;
            this.referrerUrl = str;
        }

        private boolean isEmailFieldEnabled() {
            return (this.hasIdentityEmailAddress || this.neverRequestEmail) ? false : true;
        }

        private boolean isNameFieldEnabled() {
            return !this.hasIdentityName;
        }

        int getEmailFieldVisibility() {
            return isEmailFieldEnabled() ? 0 : 8;
        }

        int getLogoVisibility() {
            return isLogoEnabled() ? 0 : 8;
        }

        int getMessageFieldVisibility() {
            return 0;
        }

        int getNameFieldVisibility() {
            return isNameFieldEnabled() ? 0 : 8;
        }

        String getReferrerUrl() {
            return this.referrerUrl;
        }

        public boolean isLoading() {
            return this.isLoading;
        }

        boolean isLogoEnabled() {
            return this.showZendeskLogo;
        }
    }

    static class InputFormSelector implements StateSelector<InputFormModel> {
        InputFormSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        @Nullable
        public InputFormModel selectData(@NonNull State state) {
            StateSettings settings = StateConfig.fromState(state).getSettings();
            return new InputFormModel(settings.isNeverRequestEmailOn(), settings.hasIdentityEmailAddress(), settings.hasIdentityName(), StateProgress.fomState(state).getRunningRequests() > 0, settings.isShowZendeskLogo(), settings.getReferrerUrl());
        }
    }

    interface Validator<T> {
        boolean isValid(T t7);
    }

    ComponentInputForm(View view, EditText editText, TextInputLayout textInputLayout, EditText editText2, TextInputLayout textInputLayout2, Validator<String> validator, EditText editText3, TextInputLayout textInputLayout3, Dispatcher dispatcher, ActionFactory actionFactory, AttachmentHelper attachmentHelper) {
        this.logo = view;
        this.nameField = editText;
        this.emailField = editText2;
        this.messageField = editText3;
        this.nameLayout = textInputLayout;
        this.emailLayout = textInputLayout2;
        this.messageLayout = textInputLayout3;
        this.emailValidator = validator;
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.attachmentHelper = attachmentHelper;
        EditTextTextWatcher.install(this, editText, editText2, editText3);
        EmailFieldFocusListener.install(this, editText2);
    }

    static ComponentInputForm create(View view, Dispatcher dispatcher, ActionFactory actionFactory, AttachmentHelper attachmentHelper) {
        Validator<String> validator = new Validator<String>() { // from class: zendesk.support.request.ComponentInputForm.1
            @Override // zendesk.support.request.ComponentInputForm.Validator
            public boolean isValid(String str) {
                return PatternsCompat.EMAIL_ADDRESS.matcher(str).matches();
            }
        };
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(R$id.request_name_layout);
        EditText editText = (EditText) view.findViewById(R$id.request_name_field);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(R$id.request_email_layout);
        EditText editText2 = (EditText) view.findViewById(R$id.request_email_field);
        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(R$id.request_message_layout);
        return new ComponentInputForm(view.findViewById(R$id.request_zendesk_logo), editText, textInputLayout, editText2, textInputLayout2, validator, (EditText) view.findViewById(R$id.request_message_field), textInputLayout3, dispatcher, actionFactory, attachmentHelper);
    }

    private boolean doFieldsContainText() {
        return (!isNameFieldVisible() || f.b(this.nameField.getText().toString())) && (!isEmailFieldVisible() || f.b(this.emailField.getText().toString())) && f.b(this.messageField.getText().toString());
    }

    private boolean isEmailFieldVisible() {
        return this.emailLayout.getVisibility() == 0;
    }

    private boolean isEmailInputValid() {
        return !isEmailFieldVisible() || this.emailValidator.isValid(this.emailField.getText().toString());
    }

    private boolean isNameFieldVisible() {
        return this.nameLayout.getVisibility() == 0;
    }

    private void setSendButtonEnabled(boolean z7) {
        if (this.sendButton != null) {
            this.sendButton.getIcon().setAlpha(z7 ? 255 : (this.messageLayout.getContext().getResources().getInteger(R$integer.zs_request_menu_send_btn_alpha_inactive) * 255) / 100);
            this.sendButton.setEnabled(z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEmailValidation() {
        if (isEmailInputValid()) {
            this.emailLayout.setError(null);
        } else {
            this.inlineValidation = true;
            this.emailLayout.setError(this.emailField.getContext().getString(R$string.error_msg_invalid_email));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSendButton() {
        setSendButtonEnabled(this.inlineValidation ? doFieldsContainText() && isEmailInputValid() : doFieldsContainText());
    }

    StateSelector<InputFormModel> getSelector() {
        return new InputFormSelector();
    }

    boolean hasUnsavedInput() {
        String string = this.nameField.getText().toString();
        String string2 = this.emailField.getText().toString();
        String string3 = this.messageField.getText().toString();
        if (this.nameField.isEnabled() && f.b(string)) {
            return true;
        }
        return (this.emailField.isEnabled() && f.b(string2)) || f.b(string3) || a.i(this.attachmentHelper.getSelectedAttachments());
    }

    @Override // zendesk.belvedere.KeyboardHelper.c
    public void onKeyboardDismissed() {
        if (this.logo.getVisibility() != 8) {
            this.logo.post(new Runnable() { // from class: zendesk.support.request.ComponentInputForm.3
                @Override // java.lang.Runnable
                public void run() {
                    ComponentInputForm.this.logo.setVisibility(0);
                }
            });
        }
    }

    @Override // zendesk.belvedere.KeyboardHelper.c
    public void onKeyboardVisible() {
        if (this.logo.getVisibility() != 8) {
            this.logo.setVisibility(4);
        }
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsClicked(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.request_conversations_disabled_menu_ic_send) {
            onSendMessageRequested();
        }
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsInflated(MenuItem menuItem, MenuItem menuItem2) {
        this.sendButton = menuItem;
        updateSendButton();
    }

    void onSendMessageRequested() {
        if (!doFieldsContainText() || !isEmailInputValid()) {
            updateEmailValidation();
            updateSendButton();
            return;
        }
        if (isNameFieldVisible() || isEmailFieldVisible()) {
            this.dispatcher.dispatch(this.actionFactory.updateNameEmailAsync(this.nameField.getText().toString(), this.emailField.getText().toString()));
        }
        String string = this.messageField.getText().toString();
        List<StateRequestAttachment> listE = a.e(this.attachmentHelper.getSelectedAttachments());
        this.dispatcher.dispatch(this.actionFactory.clearMessages());
        this.dispatcher.dispatch(this.actionFactory.createCommentAsync(string, listE));
    }

    @Override // zendesk.support.suas.Listener
    public void update(@NonNull final InputFormModel inputFormModel) {
        this.logo.setVisibility(inputFormModel.getLogoVisibility());
        this.nameLayout.setVisibility(inputFormModel.getNameFieldVisibility());
        this.emailLayout.setVisibility(inputFormModel.getEmailFieldVisibility());
        this.messageLayout.setVisibility(inputFormModel.getMessageFieldVisibility());
        this.nameLayout.setEnabled(!inputFormModel.isLoading());
        this.emailLayout.setEnabled(!inputFormModel.isLoading());
        this.messageLayout.setEnabled(!inputFormModel.isLoading());
        if (inputFormModel.isLoading()) {
            setSendButtonEnabled(false);
        } else {
            this.logo.setOnClickListener((inputFormModel.isLogoEnabled() && f.b(inputFormModel.getReferrerUrl())) ? new View.OnClickListener() { // from class: zendesk.support.request.ComponentInputForm.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(inputFormModel.getReferrerUrl())));
                }
            } : null);
            updateSendButton();
        }
    }
}
