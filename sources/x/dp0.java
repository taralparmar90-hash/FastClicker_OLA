package x;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class dp0 {
    public static ns0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        ns0 ns0VarG = ns0.g(null, rootWindowInsets);
        ls0 ls0Var = ns0VarG.a;
        ls0Var.p(ns0VarG);
        ls0Var.d(view.getRootView());
        return ns0VarG;
    }

    public static void b(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
