package org.libsdl.app;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;

/* JADX INFO: loaded from: classes.dex */
class SDLInputConnection extends BaseInputConnection {
    public SDLInputConnection(View view, boolean z7) {
        super(view, z7);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i7) {
        nativeCommitText(charSequence.toString(), i7);
        return super.commitText(charSequence, i7);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i7, int i8) {
        return (i7 == 1 && i8 == 0) ? super.sendKeyEvent(new KeyEvent(0, 67)) && super.sendKeyEvent(new KeyEvent(1, 67)) : super.deleteSurroundingText(i7, i8);
    }

    public native void nativeCommitText(String str, int i7);

    public native void nativeSetComposingText(String str, int i7);

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            if (keyEvent.getAction() != 1) {
                return super.sendKeyEvent(keyEvent);
            }
            SDLActivity.onNativeKeyUp(keyCode);
            return true;
        }
        if (keyEvent.isPrintingKey() || keyCode == 62) {
            commitText(String.valueOf((char) keyEvent.getUnicodeChar()), 1);
        }
        SDLActivity.onNativeKeyDown(keyCode);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i7) {
        nativeSetComposingText(charSequence.toString(), i7);
        return super.setComposingText(charSequence, i7);
    }
}
