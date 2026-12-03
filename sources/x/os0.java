package x;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class os0 extends li {
    public final Window h;
    public final vs i;

    public os0(Window window, vs vsVar) {
        super(7);
        this.h = window;
        this.i = vsVar;
    }

    public final void A(int i) {
        View decorView = this.h.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    @Override // x.li
    public final void y() {
        for (int i = 1; i <= 256; i <<= 1) {
            if ((8 & i) != 0) {
                if (i == 1) {
                    A(4);
                    this.h.clearFlags(1024);
                } else if (i == 2) {
                    A(2);
                } else if (i == 8) {
                    ((li) this.i.g).x();
                }
            }
        }
    }
}
