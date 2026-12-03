package x;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class tr0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ ns0 b;
    public final /* synthetic */ ns0 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public tr0(bs0 bs0Var, ns0 ns0Var, ns0 ns0Var2, int i, View view) {
        this.a = bs0Var;
        this.b = ns0Var;
        this.c = ns0Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        fs fsVarE;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        bs0 bs0Var = this.a;
        bs0Var.a.d(animatedFraction);
        float fB = bs0Var.a.b();
        PathInterpolator pathInterpolator = wr0.e;
        int i = Build.VERSION.SDK_INT;
        ns0 ns0Var = this.b;
        fs0 es0Var = i >= 30 ? new es0(ns0Var) : i >= 29 ? new ds0(ns0Var) : new cs0(ns0Var);
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((this.d & i2) == 0) {
                fsVarE = ns0Var.a.f(i2);
            } else {
                fs fsVarF = ns0Var.a.f(i2);
                fs fsVarF2 = this.c.a.f(i2);
                float f = 1.0f - fB;
                fsVarE = ns0.e(fsVarF, (int) (((double) ((fsVarF.a - fsVarF2.a) * f)) + 0.5d), (int) (((double) ((fsVarF.b - fsVarF2.b) * f)) + 0.5d), (int) (((double) ((fsVarF.c - fsVarF2.c) * f)) + 0.5d), (int) (((double) ((fsVarF.d - fsVarF2.d) * f)) + 0.5d));
            }
            es0Var.c(i2, fsVarE);
        }
        wr0.g(this.e, es0Var.b(), Collections.singletonList(bs0Var));
    }
}
