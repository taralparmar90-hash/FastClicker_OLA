package x;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
public final class w7 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;

    public w7(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        n3 n3Var = n3.a;
        float fD = n3Var.d(backEvent);
        float fE = n3Var.e(backEvent);
        float fB = n3Var.b(backEvent);
        int iC = n3Var.c(backEvent);
        this.a = fD;
        this.b = fE;
        this.c = fB;
        this.d = iC;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.a + ", touchY=" + this.b + ", progress=" + this.c + ", swipeEdge=" + this.d + '}';
    }
}
