package x;

import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bl implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ml g;

    public /* synthetic */ bl(ml mlVar, int i) {
        this.f = i;
        this.g = mlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolQ1;
        int i = this.f;
        ml mlVar = this.g;
        switch (i) {
            case 0:
                mlVar.d();
                break;
            case 1:
                mlVar.p();
                break;
            case 2:
                mlVar.getClass();
                try {
                    boolQ1 = oo0.q1(mlVar.a, mlVar.b, true);
                } catch (Throwable unused) {
                    boolQ1 = null;
                }
                ml.A.post(new c4(mlVar, 11, boolQ1));
                break;
            default:
                int i2 = hl.g;
                if (mlVar.e != null) {
                    mlVar.d();
                    Rect rectQ = mlVar.q();
                    WindowManager.LayoutParams layoutParams = mlVar.f;
                    layoutParams.x = mlVar.u ? Math.max(rectQ.left, rectQ.right - layoutParams.width) : rectQ.left;
                    WindowManager.LayoutParams layoutParams2 = mlVar.f;
                    layoutParams2.y = o6.h(layoutParams2.y, rectQ.top, rectQ.bottom, layoutParams2.height);
                    mlVar.f();
                    break;
                }
                break;
        }
    }
}
