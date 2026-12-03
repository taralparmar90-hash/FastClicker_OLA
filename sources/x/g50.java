package x;

import android.content.Context;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g50 implements Runnable {
    public final /* synthetic */ int f = 0;
    public final boolean g;
    public final Object h;
    public final /* synthetic */ Object i;

    public g50(Context context, boolean z, String str) {
        this.h = context;
        this.g = z;
        this.i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.g;
        int i = this.f;
        Object obj = this.h;
        Object obj2 = this.i;
        switch (i) {
            case 0:
                try {
                    h50.f((Context) obj, z, (String) obj2);
                } catch (Throwable th) {
                    wt.b((Context) obj, "smart setup end", th);
                    return;
                }
                break;
            default:
                op0 op0Var = ((SwipeDismissBehavior) obj2).a;
                if (op0Var != null && op0Var.f()) {
                    WeakHashMap weakHashMap = lp0.a;
                    ((View) obj).postOnAnimation(this);
                    break;
                }
                break;
        }
    }

    public g50(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.i = swipeDismissBehavior;
        this.h = view;
        this.g = z;
    }
}
