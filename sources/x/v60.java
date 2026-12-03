package x;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class v60 extends oj {
    final /* synthetic */ x60 this$0;

    public v60(x60 x60Var) {
        this.this$0 = x60Var;
    }

    @Override // x.oj, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        yn0.m(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i = za0.g;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            yn0.k(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((za0) fragmentFindFragmentByTag).f = this.this$0.m;
        }
    }

    @Override // x.oj, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        yn0.m(activity, "activity");
        x60 x60Var = this.this$0;
        int i = x60Var.g - 1;
        x60Var.g = i;
        if (i == 0) {
            Handler handler = x60Var.j;
            yn0.j(handler);
            handler.postDelayed(x60Var.l, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        yn0.m(activity, "activity");
        t60.a(activity, new u60(this.this$0));
    }

    @Override // x.oj, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        yn0.m(activity, "activity");
        x60 x60Var = this.this$0;
        int i = x60Var.f - 1;
        x60Var.f = i;
        if (i == 0 && x60Var.h) {
            x60Var.k.c0(bt.ON_STOP);
            x60Var.i = true;
        }
    }
}
