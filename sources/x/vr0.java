package x;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class vr0 implements View.OnApplyWindowInsetsListener {
    public final gs a;
    public ns0 b;

    public vr0(View view, gs gsVar) {
        ns0 ns0VarB;
        this.a = gsVar;
        WeakHashMap weakHashMap = lp0.a;
        ns0 ns0VarA = dp0.a(view);
        if (ns0VarA != null) {
            int i = Build.VERSION.SDK_INT;
            ns0VarB = (i >= 30 ? new es0(ns0VarA) : i >= 29 ? new ds0(ns0VarA) : new cs0(ns0VarA)).b();
        } else {
            ns0VarB = null;
        }
        this.b = ns0VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ls0 ls0Var;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = ns0.g(view, windowInsets);
            return wr0.i(view, windowInsets);
        }
        ns0 ns0VarG = ns0.g(view, windowInsets);
        if (this.b == null) {
            WeakHashMap weakHashMap = lp0.a;
            this.b = dp0.a(view);
        }
        if (this.b == null) {
            this.b = ns0VarG;
            return wr0.i(view, windowInsets);
        }
        gs gsVarJ = wr0.j(view);
        if (gsVarJ != null && Objects.equals(gsVarJ.a, windowInsets)) {
            return wr0.i(view, windowInsets);
        }
        ns0 ns0Var = this.b;
        int i = 1;
        int i2 = 0;
        while (true) {
            ls0Var = ns0VarG.a;
            if (i > 256) {
                break;
            }
            if (!ls0Var.f(i).equals(ns0Var.a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return wr0.i(view, windowInsets);
        }
        ns0 ns0Var2 = this.b;
        if ((i2 & 8) != 0) {
            interpolator = ls0Var.f(8).d > ns0Var2.a.f(8).d ? wr0.e : wr0.f;
        } else {
            interpolator = wr0.g;
        }
        bs0 bs0Var = new bs0(i2, interpolator, 160L);
        bs0Var.a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(bs0Var.a.a());
        fs fsVarF = ls0Var.f(i2);
        fs fsVarF2 = ns0Var2.a.f(i2);
        int iMin = Math.min(fsVarF.a, fsVarF2.a);
        int i3 = fsVarF.b;
        int i4 = fsVarF2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = fsVarF.c;
        int i6 = fsVarF2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = fsVarF.d;
        int i8 = i2;
        int i9 = fsVarF2.d;
        z4 z4Var = new z4(fs.b(iMin, iMin2, iMin3, Math.min(i7, i9)), 4, fs.b(Math.max(fsVarF.a, fsVarF2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
        wr0.f(view, windowInsets, false);
        duration.addUpdateListener(new tr0(bs0Var, ns0VarG, ns0Var2, i8, view));
        duration.addListener(new bq0(this, bs0Var, view, 1));
        i30.a(view, new ur0(view, bs0Var, z4Var, duration));
        this.b = ns0VarG;
        return wr0.i(view, windowInsets);
    }
}
