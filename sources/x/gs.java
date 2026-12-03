package x;

import android.view.View;
import android.view.WindowInsets;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class gs {
    public WindowInsets a;
    public final View b;
    public int c;
    public int d;
    public final int[] e = new int[2];

    public gs(View view) {
        this.b = view;
    }

    public final void a(ns0 ns0Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bs0 bs0Var = (bs0) it.next();
            if ((bs0Var.a.c() & 8) != 0) {
                this.b.setTranslationY(m3.c(bs0Var.a.b(), this.d, 0));
                return;
            }
        }
    }
}
