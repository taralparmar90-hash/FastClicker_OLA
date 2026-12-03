package x;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class mj implements TextWatcher {
    public final EditText f;
    public jj0 h;
    public final boolean g = false;
    public boolean i = true;

    public mj(EditText editText) {
        this.f = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            ui uiVarA = ui.a();
            if (editableText == null) {
                length = 0;
            } else {
                uiVarA.getClass();
                length = editableText.length();
            }
            uiVarA.f(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.f;
        if (editText.isInEditMode() || !this.i) {
            return;
        }
        if ((this.g || ui.k != null) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int iB = ui.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    ui.a().f(i, i3 + i, (Spannable) charSequence);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            ui uiVarA = ui.a();
            if (this.h == null) {
                this.h = new jj0(editText);
            }
            uiVarA.g(this.h);
        }
    }
}
