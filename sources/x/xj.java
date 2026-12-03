package x;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class xj {
    public final /* synthetic */ yj a;

    public xj(yj yjVar) {
        this.a = yjVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        yj yjVar = this.a;
        if (yjVar.f62x == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = yjVar.f62x;
        wj wjVar = yjVar.A;
        if (editText != null) {
            editText.removeTextChangedListener(wjVar);
            if (yjVar.f62x.getOnFocusChangeListener() == yjVar.b().e()) {
                yjVar.f62x.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        yjVar.f62x = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(wjVar);
        }
        yjVar.b().m(yjVar.f62x);
        yjVar.j(yjVar.b());
    }
}
