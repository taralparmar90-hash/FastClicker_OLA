package x;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.fastclicker.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wr0 extends as0 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final qk f = new qk();
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view) {
        gs gsVarJ = j(view);
        if (gsVarJ != null) {
            gsVarJ.b.setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z) {
        gs gsVarJ = j(view);
        if (gsVarJ != null) {
            gsVarJ.a = windowInsets;
            if (!z) {
                View view2 = gsVarJ.b;
                int[] iArr = gsVarJ.e;
                view2.getLocationOnScreen(iArr);
                z = true;
                gsVarJ.c = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void g(View view, ns0 ns0Var, List list) {
        gs gsVarJ = j(view);
        if (gsVarJ != null) {
            gsVarJ.a(ns0Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i), ns0Var, list);
            }
        }
    }

    public static void h(View view, z4 z4Var) {
        gs gsVarJ = j(view);
        if (gsVarJ != null) {
            View view2 = gsVarJ.b;
            int[] iArr = gsVarJ.e;
            view2.getLocationOnScreen(iArr);
            int i = gsVarJ.c - iArr[1];
            gsVarJ.d = i;
            view2.setTranslationY(i);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), z4Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static gs j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof vr0) {
            return ((vr0) tag).a;
        }
        return null;
    }
}
