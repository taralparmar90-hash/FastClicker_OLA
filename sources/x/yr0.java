package x;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yr0 extends WindowInsetsAnimation$Callback {
    public final gs a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public yr0(gs gsVar) {
        super(0);
        this.d = new HashMap();
        this.a = gsVar;
    }

    public final bs0 a(WindowInsetsAnimation windowInsetsAnimation) {
        bs0 bs0Var = (bs0) this.d.get(windowInsetsAnimation);
        if (bs0Var == null) {
            bs0Var = new bs0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                bs0Var.a = new zr0(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, bs0Var);
        }
        return bs0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        gs gsVar = this.a;
        a(windowInsetsAnimation);
        gsVar.b.setTranslationY(0.0f);
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        gs gsVar = this.a;
        a(windowInsetsAnimation);
        View view = gsVar.b;
        int[] iArr = gsVar.e;
        view.getLocationOnScreen(iArr);
        gsVar.c = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationE = xr0.e(list.get(size));
            bs0 bs0VarA = a(windowInsetsAnimationE);
            bs0VarA.a.d(windowInsetsAnimationE.getFraction());
            this.c.add(bs0VarA);
        }
        gs gsVar = this.a;
        ns0 ns0VarG = ns0.g(null, windowInsets);
        gsVar.a(ns0VarG, this.b);
        return ns0VarG.f();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        gs gsVar = this.a;
        a(windowInsetsAnimation);
        fs fsVarC = fs.c(bounds.getLowerBound());
        fs fsVarC2 = fs.c(bounds.getUpperBound());
        View view = gsVar.b;
        int[] iArr = gsVar.e;
        view.getLocationOnScreen(iArr);
        int i = gsVar.c - iArr[1];
        gsVar.d = i;
        view.setTranslationY(i);
        a0.t();
        return a0.l(fsVarC.d(), fsVarC2.d());
    }
}
