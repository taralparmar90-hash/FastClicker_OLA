package x;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ay implements cj0 {
    public static final int[] y = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public yx e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public fy v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f15x;
    public int l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public ay(Context context) {
        Resources resources;
        int identifier;
        boolean z = false;
        this.a = context;
        Resources resources2 = context.getResources();
        this.b = resources2;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources2.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = mp0.a;
            if (Build.VERSION.SDK_INT < 28 ? !((identifier = (resources = context.getResources()).getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android")) == 0 || !resources.getBoolean(identifier)) : ig.n(viewConfiguration)) {
                z = true;
            }
        }
        this.d = z;
    }

    public fy a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (y[i5] << 16) | (65535 & i3);
        fy fyVar = new fy(this, i, i2, i3, i6, charSequence, this.l);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((fy) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, fyVar);
                p(true);
                return fyVar;
            }
        }
        i4 = 0;
        arrayList.add(i4, fyVar);
        p(true);
        return fyVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            fy fyVarA = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            fyVarA.setIcon(resolveInfo.loadIcon(packageManager));
            fyVarA.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = fyVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    public final void b(ty tyVar, Context context) {
        this.u.add(new WeakReference(tyVar));
        tyVar.n(context, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ty tyVar = (ty) weakReference.get();
            if (tyVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                tyVar.b(this, z);
            }
        }
        this.s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        fy fyVar = this.v;
        if (fyVar != null) {
            d(fyVar);
        }
        this.f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(fy fyVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zD = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == fyVar) {
            w();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ty tyVar = (ty) weakReference.get();
                if (tyVar != null) {
                    zD = tyVar.d(fyVar);
                    if (zD) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zD) {
                this.v = null;
            }
        }
        return zD;
    }

    public boolean e(ay ayVar, MenuItem menuItem) {
        yx yxVar = this.e;
        return yxVar != null && yxVar.n(ayVar, menuItem);
    }

    public boolean f(fy fyVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zI = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ty tyVar = (ty) weakReference.get();
            if (tyVar != null) {
                zI = tyVar.i(fyVar);
                if (zI) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zI) {
            this.v = fyVar;
        }
        return zI;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) arrayList.get(i2);
            if (fyVar.a == i) {
                return fyVar;
            }
            if (fyVar.hasSubMenu() && (menuItemFindItem = fyVar.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final fy g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (fy) arrayList.get(0);
        }
        boolean zN = n();
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) arrayList.get(i2);
            char c = zN ? fyVar.j : fyVar.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zN && c == '\b' && i == 67))) {
                return fyVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public final void h(ArrayList arrayList, int i, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                fy fyVar = (fy) arrayList2.get(i2);
                if (fyVar.hasSubMenu()) {
                    fyVar.o.h(arrayList, i, keyEvent);
                }
                char c = zN ? fyVar.j : fyVar.h;
                if ((modifiers & 69647) == ((zN ? fyVar.k : fyVar.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if (c != cArr[0] && c != cArr[2]) {
                        if (zN && c == '\b') {
                            if (i == 67) {
                            }
                        }
                    }
                    if (fyVar.isEnabled()) {
                        arrayList.add(fyVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f15x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((fy) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListL = l();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zE = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ty tyVar = (ty) weakReference.get();
                if (tyVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zE |= tyVar.e();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            arrayList.clear();
            arrayList2.clear();
            if (zE) {
                int size = arrayListL.size();
                for (int i = 0; i < size; i++) {
                    fy fyVar = (fy) arrayListL.get(i);
                    if (fyVar.f()) {
                        arrayList.add(fyVar);
                    } else {
                        arrayList2.add(fyVar);
                    }
                }
            } else {
                arrayList2.addAll(l());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public ay k() {
        return this;
    }

    public final ArrayList l() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            fy fyVar = (fy) arrayList2.get(i);
            if (fyVar.isVisible()) {
                arrayList.add(fyVar);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean m() {
        return this.w;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        return this.d;
    }

    public final void p(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ty tyVar = (ty) weakReference.get();
            if (tyVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                tyVar.m(z);
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return q(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        fy fyVarG = g(i, keyEvent);
        boolean zQ = fyVarG != null ? q(fyVarG, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:30:0x0049  */
    /* JADX WARN: Code duplicated, block: B:33:0x0050  */
    /* JADX WARN: Code duplicated, block: B:35:0x0057 A[PHI: r1
  0x0057: PHI (r1v11 boolean) = (r1v9 boolean), (r1v8 boolean), (r1v12 boolean) binds: [B:66:0x00c6, B:41:0x0067, B:34:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:43:0x006a  */
    /* JADX WARN: Code duplicated, block: B:45:0x006e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0077  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00a6 A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, ty tyVar, int i) {
        gy gyVar;
        boolean zExpandActionView;
        gy gyVar2;
        boolean z;
        yi0 yi0Var;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        ty tyVar2;
        fy fyVar = (fy) menuItem;
        boolean zH = false;
        if (fyVar == null || !fyVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = fyVar.p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(fyVar)) {
            ay ayVar = fyVar.n;
            if (ayVar.e(ayVar, fyVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = fyVar.g;
                if (intent != null) {
                    try {
                        ayVar.a.startActivity(intent);
                    } catch (ActivityNotFoundException unused) {
                        gyVar = fyVar.A;
                        if (gyVar == null) {
                        }
                        zExpandActionView = false;
                        gyVar2 = fyVar.A;
                        if (gyVar2 == null) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (fyVar.e()) {
                            zExpandActionView |= fyVar.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (fyVar.hasSubMenu()) {
                            if ((i & 4) == 0) {
                                c(false);
                            }
                            if (!fyVar.hasSubMenu()) {
                                yi0 yi0Var2 = new yi0(this.a, this, fyVar);
                                fyVar.o = yi0Var2;
                                yi0Var2.setHeaderTitle(fyVar.e);
                            }
                            yi0Var = fyVar.o;
                            if (z) {
                                gyVar2.c.getClass();
                                gyVar2.b.onPrepareSubMenu(yi0Var);
                            }
                            copyOnWriteArrayList = this.u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (tyVar != null) {
                                }
                                for (WeakReference weakReference : copyOnWriteArrayList) {
                                    tyVar2 = (ty) weakReference.get();
                                    if (tyVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zH) {
                                        zH = tyVar2.h(yi0Var);
                                    }
                                }
                            }
                            zExpandActionView |= zH;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i & 4) == 0) {
                                c(false);
                            }
                            if (!fyVar.hasSubMenu()) {
                                yi0 yi0Var3 = new yi0(this.a, this, fyVar);
                                fyVar.o = yi0Var3;
                                yi0Var3.setHeaderTitle(fyVar.e);
                            }
                            yi0Var = fyVar.o;
                            if (z) {
                                gyVar2.c.getClass();
                                gyVar2.b.onPrepareSubMenu(yi0Var);
                            }
                            copyOnWriteArrayList = this.u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zH = tyVar != null ? tyVar.h(yi0Var) : false;
                                while (r8.hasNext()) {
                                    tyVar2 = (ty) weakReference.get();
                                    if (tyVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zH) {
                                        zH = tyVar2.h(yi0Var);
                                    }
                                }
                            }
                            zExpandActionView |= zH;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    gyVar = fyVar.A;
                    if (gyVar == null && gyVar.b.onPerformDefaultAction()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        gyVar2 = fyVar.A;
        if (gyVar2 == null && gyVar2.b.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (fyVar.e()) {
            zExpandActionView |= fyVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (fyVar.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!fyVar.hasSubMenu()) {
                yi0 yi0Var4 = new yi0(this.a, this, fyVar);
                fyVar.o = yi0Var4;
                yi0Var4.setHeaderTitle(fyVar.e);
            }
            yi0Var = fyVar.o;
            if (z) {
                gyVar2.c.getClass();
                gyVar2.b.onPrepareSubMenu(yi0Var);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (tyVar != null) {
                }
                while (r8.hasNext()) {
                    tyVar2 = (ty) weakReference.get();
                    if (tyVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zH) {
                        zH = tyVar2.h(yi0Var);
                    }
                }
            }
            zExpandActionView |= zH;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(ty tyVar) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ty tyVar2 = (ty) weakReference.get();
            if (tyVar2 == null || tyVar2 == tyVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((fy) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((fy) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.f;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((fy) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((yi0) item.getSubMenu()).s(bundle);
            }
        }
        int i2 = bundle.getInt("android:menu:expandedactionview");
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) arrayList.get(i2);
            if (fyVar.b == i) {
                fyVar.g(z2);
                fyVar.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) arrayList.get(i2);
            if (fyVar.b == i) {
                fyVar.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            fy fyVar = (fy) arrayList.get(i2);
            if (fyVar.b == i) {
                int i3 = fyVar.f21x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                fyVar.f21x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((yi0) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i > 0) {
                this.m = this.b.getText(i);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i2 > 0) {
                this.n = this.a.getDrawable(i2);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        p(false);
    }

    public final void v() {
        this.p = false;
        if (this.q) {
            this.q = false;
            p(this.r);
        }
    }

    public final void w() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        fy fyVarA = a(i, i2, i3, charSequence);
        yi0 yi0Var = new yi0(this.a, this, fyVarA);
        fyVarA.o = yi0Var;
        yi0Var.setHeaderTitle(fyVarA.e);
        return yi0Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }
}
