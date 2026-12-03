package x;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class is0 extends hs0 {
    public is0(ns0 ns0Var, WindowInsets windowInsets) {
        super(ns0Var, windowInsets);
    }

    @Override // x.ls0
    public ns0 a() {
        return ns0.g(null, this.c.consumeDisplayCutout());
    }

    @Override // x.ls0
    public dh e() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new dh(displayCutout);
    }

    @Override // x.gs0, x.ls0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is0)) {
            return false;
        }
        is0 is0Var = (is0) obj;
        return Objects.equals(this.c, is0Var.c) && Objects.equals(this.g, is0Var.g);
    }

    @Override // x.ls0
    public int hashCode() {
        return this.c.hashCode();
    }
}
