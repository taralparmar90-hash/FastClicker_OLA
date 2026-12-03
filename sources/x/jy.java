package x;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class jy implements MenuItem.OnMenuItemClickListener {
    public final MenuItem.OnMenuItemClickListener a;
    public final /* synthetic */ ky b;

    public jy(ky kyVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.b = kyVar;
        this.a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.a.onMenuItemClick(this.b.c(menuItem));
    }
}
