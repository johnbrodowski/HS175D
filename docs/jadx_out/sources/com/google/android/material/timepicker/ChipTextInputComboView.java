package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.l;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f2839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f2840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EditText f2841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextWatcher f2842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f2843e;

    private class b extends l {
        private b() {
        }

        @Override // com.google.android.material.internal.l, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f2839a.setText(ChipTextInputComboView.this.c("00"));
            } else {
                ChipTextInputComboView.this.f2839a.setText(ChipTextInputComboView.this.c(editable));
            }
        }
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return TimeModel.d(getResources(), charSequence);
    }

    private void d() {
        this.f2841c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2839a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z7) {
        this.f2839a.setChecked(z7);
        this.f2841c.setVisibility(z7 ? 0 : 4);
        this.f2839a.setVisibility(z7 ? 8 : 0);
        if (isChecked()) {
            this.f2841c.requestFocus();
            if (TextUtils.isEmpty(this.f2841c.getText())) {
                return;
            }
            EditText editText = this.f2841c;
            editText.setSelection(editText.getText().length());
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f2839a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i7, Object obj) {
        this.f2839a.setTag(i7, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f2839a.toggle();
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(R$layout.material_time_chip, (ViewGroup) this, false);
        this.f2839a = chip;
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(R$layout.material_time_input, (ViewGroup) this, false);
        this.f2840b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f2841c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f2842d = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f2843e = (TextView) findViewById(R$id.material_label);
        editText.setSaveEnabled(false);
    }
}
