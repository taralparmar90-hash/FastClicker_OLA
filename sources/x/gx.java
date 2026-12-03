package x;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class gx implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gx(int i, int i2, Object obj) {
        this.f = i2;
        this.h = obj;
        this.g = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x90 x90Var;
        int i = this.f;
        int i2 = this.g;
        Object obj = this.h;
        switch (i) {
            case 0:
                RecyclerView recyclerView = ((lx) obj).f0;
                if (!recyclerView.z && (x90Var = recyclerView.q) != null) {
                    x90Var.x0(recyclerView, i2);
                }
                break;
            default:
                int[] iArr = qz.L;
                ((qz) obj).j(i2);
                break;
        }
    }
}
