package x;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class qs0 extends ps0 {
    @Override // x.li
    public final void u(boolean z) {
        if (!z) {
            A(16);
            return;
        }
        Window window = this.h;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
    }
}
