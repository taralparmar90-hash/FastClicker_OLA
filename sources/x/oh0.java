package x;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class oh0 extends ba0 {
    public boolean a = false;
    public final /* synthetic */ s30 b;

    public oh0(s30 s30Var) {
        this.b = s30Var;
    }

    @Override // x.ba0
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.f();
        }
    }

    @Override // x.ba0
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
