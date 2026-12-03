package x;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public class rs0 extends li {
    public final WindowInsetsController h;
    public final vs i;
    public Window j;

    public rs0(WindowInsetsController windowInsetsController, vs vsVar) {
        super(7);
        this.h = windowInsetsController;
        this.i = vsVar;
    }

    @Override // x.li
    public final void u(boolean z) {
        Window window = this.j;
        WindowInsetsController windowInsetsController = this.h;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            windowInsetsController.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        windowInsetsController.setSystemBarsAppearance(0, 16);
    }

    @Override // x.li
    public final void v(boolean z) {
        Window window = this.j;
        WindowInsetsController windowInsetsController = this.h;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        windowInsetsController.setSystemBarsAppearance(0, 8);
    }

    @Override // x.li
    public final void y() {
        ((li) this.i.g).x();
        this.h.show(0);
    }
}
