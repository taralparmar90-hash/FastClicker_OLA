package x;

import android.text.Spannable;
import android.text.SpannableString;

/* JADX INFO: loaded from: classes.dex */
public final class gj implements hj {
    public tn0 f;
    public final li g;

    public gj(tn0 tn0Var, li liVar) {
        this.f = tn0Var;
        this.g = liVar;
    }

    @Override // x.hj
    public final Object a() {
        return this.f;
    }

    @Override // x.hj
    public final boolean r(CharSequence charSequence, int i, int i2, sm0 sm0Var) {
        if ((sm0Var.c & 4) > 0) {
            return true;
        }
        if (this.f == null) {
            this.f = new tn0(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        this.g.getClass();
        this.f.setSpan(new tm0(sm0Var), i, i2, 33);
        return true;
    }
}
