package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class t90 {
    public int a;
    public int b;
    public int c;
    public int d;

    public /* synthetic */ t90(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final void a(ma0 ma0Var) {
        View view = ma0Var.a;
        this.a = view.getLeft();
        this.b = view.getTop();
        this.c = view.getRight();
        this.d = view.getBottom();
    }
}
