package x;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class w30 extends zj {
    public final int e;
    public EditText f;
    public final qx g;

    public w30(yj yjVar, int i) {
        super(yjVar);
        this.e = R.drawable.design_password_eye;
        this.g = new qx(3, this);
        if (i != 0) {
            this.e = i;
        }
    }

    @Override // x.zj
    public final void b() {
        q();
    }

    @Override // x.zj
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // x.zj
    public final int d() {
        return this.e;
    }

    @Override // x.zj
    public final View.OnClickListener f() {
        return this.g;
    }

    @Override // x.zj
    public final boolean k() {
        return true;
    }

    @Override // x.zj
    public final boolean l() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // x.zj
    public final void m(EditText editText) {
        this.f = editText;
        q();
    }

    @Override // x.zj
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // x.zj
    public final void s() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
