package x;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class cg implements da {
    public final /* synthetic */ View f;
    public final /* synthetic */ ViewGroup g;
    public final /* synthetic */ eg h;
    public final /* synthetic */ bi0 i;

    public cg(View view, ViewGroup viewGroup, eg egVar, bi0 bi0Var) {
        this.f = view;
        this.g = viewGroup;
        this.h = egVar;
        this.i = bi0Var;
    }

    @Override // x.da
    public final void p() {
        View view = this.f;
        view.clearAnimation();
        this.g.endViewTransition(view);
        this.h.b();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(this.i);
        }
    }
}
