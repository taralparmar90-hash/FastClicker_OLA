package x;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class wy extends g8 implements Menu {
    public final cj0 c;

    public wy(Context context, cj0 cj0Var) {
        super(context);
        if (cj0Var == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.c = cj0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return c(((ay) this.c).add(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = ((ay) this.c).addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = c(menuItemArr2[i5]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return ((ay) this.c).addSubMenu(i);
    }

    @Override // android.view.Menu
    public final void clear() {
        kh0 kh0Var = this.b;
        if (kh0Var != null) {
            kh0Var.clear();
        }
        ((ay) this.c).clear();
    }

    @Override // android.view.Menu
    public final void close() {
        ((ay) this.c).c(true);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return c(((ay) this.c).findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return c(((ay) this.c).getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return ((ay) this.c).hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return ((ay) this.c).isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return ((ay) this.c).performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return ((ay) this.c).performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (this.b != null) {
            int i2 = 0;
            while (true) {
                kh0 kh0Var = this.b;
                if (i2 >= kh0Var.h) {
                    break;
                }
                if (((gj0) kh0Var.f(i2)).getGroupId() == i) {
                    this.b.g(i2);
                    i2--;
                }
                i2++;
            }
        }
        ((ay) this.c).removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (this.b != null) {
            int i2 = 0;
            while (true) {
                kh0 kh0Var = this.b;
                if (i2 >= kh0Var.h) {
                    break;
                }
                if (((gj0) kh0Var.f(i2)).getItemId() == i) {
                    this.b.g(i2);
                    break;
                }
                i2++;
            }
        }
        ((ay) this.c).removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ((ay) this.c).setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ((ay) this.c).setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ((ay) this.c).setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.c.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return ((ay) this.c).f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return c(((ay) this.c).add(i, i2, i3, i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return ((ay) this.c).addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return c(((ay) this.c).a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.c.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return ((ay) this.c).addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return c(((ay) this.c).a(0, 0, 0, charSequence));
    }
}
