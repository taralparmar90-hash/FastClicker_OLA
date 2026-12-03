package x;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class za0 extends Fragment {
    public static final /* synthetic */ int g = 0;
    public w60 f;

    public final void a(bt btVar) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            yn0.l(activity, "activity");
            li.f(activity, btVar);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(bt.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(bt.ON_DESTROY);
        this.f = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(bt.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        w60 w60Var = this.f;
        if (w60Var != null) {
            w60Var.a.a();
        }
        a(bt.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        w60 w60Var = this.f;
        if (w60Var != null) {
            x60 x60Var = w60Var.a;
            int i = x60Var.f + 1;
            x60Var.f = i;
            if (i == 1 && x60Var.i) {
                x60Var.k.c0(bt.ON_START);
                x60Var.i = false;
            }
        }
        a(bt.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(bt.ON_STOP);
    }
}
