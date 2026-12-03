package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class lh implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lh(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                if (n50.b) {
                    n50.B();
                } else {
                    n50.k(((nh) this.g).a, new f60(2, this));
                }
                ((nh) this.g).h();
                break;
            default:
                Runnable runnable = (Runnable) this.g;
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
