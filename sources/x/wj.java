package x;

import android.text.Editable;

/* JADX INFO: loaded from: classes.dex */
public final class wj extends nk0 {
    public final /* synthetic */ yj f;

    public wj(yj yjVar) {
        this.f = yjVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f.b().a();
    }

    @Override // x.nk0, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.f.b().b();
    }
}
