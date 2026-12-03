package x;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements fq0 {
    public boolean f;
    public int g;
    public Object h;

    @Override // x.fq0
    public final void a() {
        this.f = true;
    }

    @Override // x.fq0
    public final void c() {
        if (this.f) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.h;
        actionBarContextView.k = null;
        super/*android.view.View*/.setVisibility(this.g);
    }

    @Override // x.fq0
    public final void f() {
        super/*android.view.View*/.setVisibility(0);
        this.f = false;
    }
}
