package x;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class ps0 extends os0 {
    @Override // x.li
    public final void v(boolean z) {
        if (!z) {
            A(8192);
            return;
        }
        Window window = this.h;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
    }
}
