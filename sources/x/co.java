package x;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class co implements rl0 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ArrayList b;

    public co(View view, ArrayList arrayList) {
        this.a = view;
        this.b = arrayList;
    }

    @Override // x.rl0
    public final void a(tl0 tl0Var) {
    }

    @Override // x.rl0
    public final void b(tl0 tl0Var) {
        tl0Var.z(this);
        this.a.setVisibility(8);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // x.rl0
    public final void c(tl0 tl0Var) {
        tl0Var.z(this);
        tl0Var.a(this);
    }

    @Override // x.rl0
    public final void d() {
    }

    @Override // x.rl0
    public final void f() {
    }
}
