package x;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class eq0 {
    public Interpolator c;
    public fq0 d;
    public boolean e;
    public long b = -1;
    public final dq0 f = new dq0(this);
    public final ArrayList a = new ArrayList();

    public final void a() {
        if (this.e) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((cq0) it.next()).b();
            }
            this.e = false;
        }
    }

    public final void b() {
        View view;
        if (this.e) {
            return;
        }
        for (cq0 cq0Var : this.a) {
            long j = this.b;
            if (j >= 0) {
                cq0Var.c(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = (View) cq0Var.a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.d != null) {
                cq0Var.d(this.f);
            }
            View view2 = (View) cq0Var.a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.e = true;
    }
}
