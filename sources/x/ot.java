package x;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ot {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int iC;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((ma0) this.k.get(i2)).a;
            y90 y90Var = (y90) view3.getLayoutParams();
            if (view3 != view && !y90Var.a.j() && (iC = (y90Var.a.c() - this.d) * this.e) >= 0 && iC < i) {
                view2 = view3;
                if (iC == 0) {
                    break;
                } else {
                    i = iC;
                }
            }
        }
        this.d = view2 == null ? -1 : ((y90) view2.getLayoutParams()).a.c();
    }

    public final View b(ea0 ea0Var) {
        List list = this.k;
        if (list == null) {
            View viewD = ea0Var.d(this.d);
            this.d += this.e;
            return viewD;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((ma0) this.k.get(i)).a;
            y90 y90Var = (y90) view.getLayoutParams();
            if (!y90Var.a.j() && this.d == y90Var.a.c()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
