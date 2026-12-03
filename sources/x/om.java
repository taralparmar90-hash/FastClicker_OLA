package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class om extends va0 {
    public final /* synthetic */ rm z;

    public om(rm rmVar) {
        this.z = rmVar;
    }

    @Override // x.va0
    public final View Y(int i) {
        rm rmVar = this.z;
        View view = rmVar.J;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + rmVar + " does not have a view");
    }

    @Override // x.va0
    public final boolean b0() {
        return this.z.J != null;
    }
}
