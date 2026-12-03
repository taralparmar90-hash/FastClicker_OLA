package x;

import android.view.ActionProvider;

/* JADX INFO: loaded from: classes.dex */
public final class gy implements ActionProvider.VisibilityListener {
    public vs a;
    public final ActionProvider b;
    public final /* synthetic */ ky c;

    public gy(ky kyVar, ActionProvider actionProvider) {
        this.c = kyVar;
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        vs vsVar = this.a;
        if (vsVar != null) {
            ay ayVar = ((fy) vsVar.g).n;
            ayVar.h = true;
            ayVar.p(true);
        }
    }
}
