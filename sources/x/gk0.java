package x;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class gk0 extends v {
    public final TextInputLayout d;

    public gk0(TextInputLayout textInputLayout) {
        this.d = textInputLayout;
    }

    @Override // x.v
    public final void d(View view, g0 g0Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean z = !zIsEmpty;
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(hint);
        boolean z4 = !textInputLayout.z0;
        boolean z5 = !TextUtils.isEmpty(error);
        if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
            z2 = false;
        }
        String string = z3 ? hint.toString() : "";
        li0 li0Var = textInputLayout.g;
        View view2 = li0Var.g;
        if (view2.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(view2);
        } else {
            view2 = li0Var.i;
        }
        accessibilityNodeInfo.setTraversalAfter(view2);
        if (z) {
            g0Var.k(text);
        } else if (!TextUtils.isEmpty(string)) {
            g0Var.k(string);
            if (z4 && placeholderText != null) {
                placeholderText = string + ", " + ((Object) placeholderText);
                g0Var.k(placeholderText);
            }
        } else if (placeholderText != null) {
            g0Var.k(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                g0Var.j(string);
            } else {
                if (z) {
                    string = ((Object) text) + ", " + string;
                }
                g0Var.k(string);
            }
            if (i >= 26) {
                accessibilityNodeInfo.setShowingHintText(zIsEmpty);
            } else {
                g0Var.h(4, zIsEmpty);
            }
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            if (!z5) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        e6 e6Var = textInputLayout.o.y;
        if (e6Var != null) {
            accessibilityNodeInfo.setLabelFor(e6Var);
        }
        textInputLayout.h.b().n(g0Var);
    }

    @Override // x.v
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        super.e(view, accessibilityEvent);
        this.d.h.b().o(accessibilityEvent);
    }
}
