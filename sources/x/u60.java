package x;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class u60 extends oj {
    final /* synthetic */ x60 this$0;

    public u60(x60 x60Var) {
        this.this$0 = x60Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        yn0.m(activity, "activity");
        this.this$0.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        yn0.m(activity, "activity");
        x60 x60Var = this.this$0;
        int i = x60Var.f + 1;
        x60Var.f = i;
        if (i == 1 && x60Var.i) {
            x60Var.k.c0(bt.ON_START);
            x60Var.i = false;
        }
    }
}
