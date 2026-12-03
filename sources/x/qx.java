package x;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qx implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qx(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                int i2 = rx.L0;
                ((rx) obj).H();
                throw null;
            case 1:
                sb sbVar = (sb) obj;
                EditText editText = sbVar.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                sbVar.q();
                return;
            case 2:
                ((fi) obj).u();
                return;
            default:
                w30 w30Var = (w30) obj;
                EditText editText2 = w30Var.f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = w30Var.f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    w30Var.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    w30Var.f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    w30Var.f.setSelection(selectionEnd);
                }
                w30Var.q();
                return;
        }
    }
}
