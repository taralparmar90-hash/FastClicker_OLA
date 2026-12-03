package x;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ii0 extends p1 implements yx {
    public Context h;
    public ActionBarContextView i;
    public o1 j;
    public WeakReference k;
    public boolean l;
    public ay m;

    @Override // x.p1
    public final void a() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.j.b(this);
    }

    @Override // x.p1
    public final View b() {
        WeakReference weakReference = this.k;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // x.p1
    public final ay c() {
        return this.m;
    }

    @Override // x.p1
    public final MenuInflater d() {
        return new fj0(this.i.getContext());
    }

    @Override // x.p1
    public final CharSequence e() {
        return this.i.getSubtitle();
    }

    @Override // x.p1
    public final CharSequence f() {
        return this.i.getTitle();
    }

    @Override // x.p1
    public final void g() {
        this.j.a(this, this.m);
    }

    @Override // x.p1
    public final boolean h() {
        return this.i.f0x;
    }

    @Override // x.p1
    public final void i(View view) {
        this.i.setCustomView(view);
        this.k = view != null ? new WeakReference(view) : null;
    }

    @Override // x.yx
    public final void j(ay ayVar) {
        g();
        k1 k1Var = this.i.i;
        if (k1Var != null) {
            k1Var.o();
        }
    }

    @Override // x.p1
    public final void k(int i) {
        l(this.h.getString(i));
    }

    @Override // x.p1
    public final void l(CharSequence charSequence) {
        this.i.setSubtitle(charSequence);
    }

    @Override // x.p1
    public final void m(int i) {
        o(this.h.getString(i));
    }

    @Override // x.yx
    public final boolean n(ay ayVar, MenuItem menuItem) {
        return this.j.d(this, menuItem);
    }

    @Override // x.p1
    public final void o(CharSequence charSequence) {
        this.i.setTitle(charSequence);
    }

    @Override // x.p1
    public final void p(boolean z) {
        this.g = z;
        this.i.setTitleOptional(z);
    }
}
