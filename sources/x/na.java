package x;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class na implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ na(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                ra raVar = (ra) obj;
                if (raVar.a()) {
                    ArrayList arrayList = raVar.n;
                    if (arrayList.size() > 0 && !((qa) arrayList.get(0)).a.D) {
                        View view = raVar.u;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((qa) it.next()).a.g();
                            }
                        } else {
                            raVar.dismiss();
                        }
                        break;
                    }
                }
                break;
            case 1:
                ki0 ki0Var = (ki0) obj;
                if (ki0Var.a()) {
                    ry ryVar = ki0Var.n;
                    if (!ryVar.D) {
                        View view2 = ki0Var.s;
                        if (view2 != null && view2.isShown()) {
                            ryVar.g();
                        } else {
                            ki0Var.dismiss();
                        }
                    }
                }
                break;
            case 2:
                t5 t5Var = (t5) obj;
                if (!t5Var.getInternalPopup().a()) {
                    t5Var.k.e(t5Var.getTextDirection(), t5Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = t5Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            default:
                q5 q5Var = (q5) obj;
                t5 t5Var2 = q5Var.L;
                if (t5Var2.isAttachedToWindow() && t5Var2.getGlobalVisibleRect(q5Var.J)) {
                    q5Var.s();
                    q5Var.g();
                } else {
                    q5Var.dismiss();
                }
                break;
        }
    }
}
