package x;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class ts0 {
    public final li a;

    public ts0(Window window, View view) {
        li qs0Var;
        vs vsVar = new vs(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            ss0 ss0Var = new ss0(window.getInsetsController(), vsVar);
            ss0Var.j = window;
            qs0Var = ss0Var;
        } else if (i >= 30) {
            rs0 rs0Var = new rs0(window.getInsetsController(), vsVar);
            rs0Var.j = window;
            qs0Var = rs0Var;
        } else {
            qs0Var = i >= 26 ? new qs0(window, vsVar) : new ps0(window, vsVar);
        }
        this.a = qs0Var;
    }

    public ts0(WindowInsetsController windowInsetsController) {
        li rs0Var;
        if (Build.VERSION.SDK_INT >= 35) {
            rs0Var = new ss0(windowInsetsController, new vs(windowInsetsController));
        } else {
            rs0Var = new rs0(windowInsetsController, new vs(windowInsetsController));
        }
        this.a = rs0Var;
    }
}
