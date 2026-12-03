package x;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class al0 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Toolbar g;

    public /* synthetic */ al0(Toolbar toolbar, int i) {
        this.f = i;
        this.g = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Toolbar toolbar = this.g;
        switch (i) {
            case 0:
                toolbar.n();
                break;
            default:
                dl0 dl0Var = toolbar.Q;
                fy fyVar = dl0Var == null ? null : dl0Var.g;
                if (fyVar != null) {
                    fyVar.collapseActionView();
                }
                break;
        }
    }
}
