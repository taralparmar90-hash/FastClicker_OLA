package x;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class lj extends li {
    public final kj h;

    public lj(TextView textView) {
        super(18);
        this.h = new kj(textView);
    }

    @Override // x.li
    public final InputFilter[] j(InputFilter[] inputFilterArr) {
        return (ui.k != null) ^ true ? inputFilterArr : this.h.j(inputFilterArr);
    }

    @Override // x.li
    public final boolean o() {
        return this.h.j;
    }

    @Override // x.li
    public final void t(boolean z) {
        if (!(ui.k != null)) {
            return;
        }
        this.h.t(z);
    }

    @Override // x.li
    public final void w(boolean z) {
        boolean z2 = !(ui.k != null);
        kj kjVar = this.h;
        if (z2) {
            kjVar.j = z;
        } else {
            kjVar.w(z);
        }
    }

    @Override // x.li
    public final TransformationMethod z(TransformationMethod transformationMethod) {
        return (ui.k != null) ^ true ? transformationMethod : this.h.z(transformationMethod);
    }
}
