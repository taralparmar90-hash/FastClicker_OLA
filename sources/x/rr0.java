package x;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class rr0 extends p1 implements yx {
    public final Context h;
    public final ay i;
    public o1 j;
    public WeakReference k;
    public final /* synthetic */ sr0 l;

    public rr0(sr0 sr0Var, Context context, j4 j4Var) {
        this.l = sr0Var;
        this.h = context;
        this.j = j4Var;
        ay ayVar = new ay(context);
        ayVar.l = 1;
        this.i = ayVar;
        ayVar.e = this;
    }

    @Override // x.p1
    public final void a() {
        sr0 sr0Var = this.l;
        if (sr0Var.D != this) {
            return;
        }
        if (sr0Var.K) {
            sr0Var.E = this;
            sr0Var.F = this.j;
        } else {
            this.j.b(this);
        }
        this.j = null;
        sr0Var.w1(false);
        ActionBarContextView actionBarContextView = sr0Var.A;
        if (actionBarContextView.p == null) {
            actionBarContextView.e();
        }
        sr0Var.f44x.setHideOnContentScrollEnabled(sr0Var.P);
        sr0Var.D = null;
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
        return this.i;
    }

    @Override // x.p1
    public final MenuInflater d() {
        return new fj0(this.h);
    }

    @Override // x.p1
    public final CharSequence e() {
        return this.l.A.getSubtitle();
    }

    @Override // x.p1
    public final CharSequence f() {
        return this.l.A.getTitle();
    }

    @Override // x.p1
    public final void g() {
        if (this.l.D != this) {
            return;
        }
        ay ayVar = this.i;
        ayVar.w();
        try {
            this.j.a(this, ayVar);
        } finally {
            ayVar.v();
        }
    }

    @Override // x.p1
    public final boolean h() {
        return this.l.A.f0x;
    }

    @Override // x.p1
    public final void i(View view) {
        this.l.A.setCustomView(view);
        this.k = new WeakReference(view);
    }

    @Override // x.yx
    public final void j(ay ayVar) {
        if (this.j == null) {
            return;
        }
        g();
        k1 k1Var = this.l.A.i;
        if (k1Var != null) {
            k1Var.o();
        }
    }

    @Override // x.p1
    public final void k(int i) {
        l(this.l.v.getResources().getString(i));
    }

    @Override // x.p1
    public final void l(CharSequence charSequence) {
        this.l.A.setSubtitle(charSequence);
    }

    @Override // x.p1
    public final void m(int i) {
        o(this.l.v.getResources().getString(i));
    }

    @Override // x.yx
    public final boolean n(ay ayVar, MenuItem menuItem) {
        o1 o1Var = this.j;
        if (o1Var != null) {
            return o1Var.d(this, menuItem);
        }
        return false;
    }

    @Override // x.p1
    public final void o(CharSequence charSequence) {
        this.l.A.setTitle(charSequence);
    }

    @Override // x.p1
    public final void p(boolean z) {
        this.g = z;
        this.l.A.setTitleOptional(z);
    }
}
