package x;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oa implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ oa(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f) {
            case 0:
            case 1:
                break;
            default:
                yj yjVar = (yj) this.g;
                int i = yj.B;
                if (yjVar.z != null && (accessibilityManager = yjVar.y) != null) {
                    WeakHashMap weakHashMap = lp0.a;
                    if (yjVar.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new w(yjVar.z));
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                ra raVar = (ra) obj;
                ViewTreeObserver viewTreeObserver = raVar.D;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        raVar.D = view.getViewTreeObserver();
                    }
                    raVar.D.removeGlobalOnLayoutListener(raVar.o);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                ki0 ki0Var = (ki0) obj;
                ViewTreeObserver viewTreeObserver2 = ki0Var.u;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        ki0Var.u = view.getViewTreeObserver();
                    }
                    ki0Var.u.removeGlobalOnLayoutListener(ki0Var.o);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                yj yjVar = (yj) obj;
                int i2 = yj.B;
                zr zrVar = yjVar.z;
                if (zrVar != null && (accessibilityManager = yjVar.y) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new w(zrVar));
                    break;
                }
                break;
        }
    }
}
