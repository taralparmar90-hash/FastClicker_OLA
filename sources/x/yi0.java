package x;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class yi0 extends ay implements SubMenu {
    public final fy A;
    public final ay z;

    public yi0(Context context, ay ayVar, fy fyVar) {
        super(context);
        this.z = ayVar;
        this.A = fyVar;
    }

    @Override // x.ay
    public final boolean d(fy fyVar) {
        return this.z.d(fyVar);
    }

    @Override // x.ay
    public final boolean e(ay ayVar, MenuItem menuItem) {
        return super.e(ayVar, menuItem) || this.z.e(ayVar, menuItem);
    }

    @Override // x.ay
    public final boolean f(fy fyVar) {
        return this.z.f(fyVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // x.ay
    public final String j() {
        fy fyVar = this.A;
        int i = fyVar != null ? fyVar.a : 0;
        if (i == 0) {
            return null;
        }
        return th0.f("android:menu:actionviewstates:", i);
    }

    @Override // x.ay
    public final ay k() {
        return this.z.k();
    }

    @Override // x.ay
    public final boolean m() {
        return this.z.m();
    }

    @Override // x.ay
    public final boolean n() {
        return this.z.n();
    }

    @Override // x.ay
    public final boolean o() {
        return this.z.o();
    }

    @Override // x.ay, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // x.ay, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }
}
