package x;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class bp0 implements View.OnApplyWindowInsetsListener {
    public ns0 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ q20 c;

    public bp0(View view, q20 q20Var) {
        this.b = view;
        this.c = q20Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ns0 ns0VarG = ns0.g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        q20 q20Var = this.c;
        if (i < 30) {
            cp0.a(windowInsets, this.b);
            if (ns0VarG.equals(this.a)) {
                return q20Var.e(view, ns0VarG).f();
            }
        }
        this.a = ns0VarG;
        ns0 ns0VarE = q20Var.e(view, ns0VarG);
        if (i >= 30) {
            return ns0VarE.f();
        }
        WeakHashMap weakHashMap = lp0.a;
        ap0.c(view);
        return ns0VarE.f();
    }
}
