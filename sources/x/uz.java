package x;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;

/* JADX INFO: loaded from: classes.dex */
public final class uz implements ty {
    public sz f;
    public boolean g;
    public int h;

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
    }

    @Override // x.ty
    public final int c() {
        return this.h;
    }

    @Override // x.ty
    public final boolean d(fy fyVar) {
        return false;
    }

    @Override // x.ty
    public final boolean e() {
        return false;
    }

    @Override // x.ty
    public final Parcelable f() {
        tz tzVar = new tz();
        tzVar.f = this.f.getSelectedItemId();
        SparseArray<a8> badgeDrawables = this.f.getBadgeDrawables();
        v30 v30Var = new v30();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            a8 a8VarValueAt = badgeDrawables.valueAt(i);
            v30Var.put(iKeyAt, a8VarValueAt != null ? a8VarValueAt.j.a : null);
        }
        tzVar.g = v30Var;
        return tzVar;
    }

    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        return false;
    }

    @Override // x.ty
    public final boolean i(fy fyVar) {
        return false;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
        SparseArray sparseArray;
        if (parcelable instanceof tz) {
            sz szVar = this.f;
            tz tzVar = (tz) parcelable;
            int i = tzVar.f;
            int size = szVar.J.f.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = szVar.J.getItem(i2);
                if (i == item.getItemId()) {
                    szVar.l = i;
                    szVar.m = i2;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f.getContext();
            v30 v30Var = tzVar.g;
            SparseArray sparseArray2 = new SparseArray(v30Var.size());
            for (int i3 = 0; i3 < v30Var.size(); i3++) {
                int iKeyAt = v30Var.keyAt(i3);
                b8 b8Var = (b8) v30Var.valueAt(i3);
                sparseArray2.put(iKeyAt, b8Var != null ? new a8(context, b8Var) : null);
            }
            sz szVar2 = this.f;
            szVar2.getClass();
            int i4 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = szVar2.f45x;
                if (i4 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i4);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, (a8) sparseArray2.get(iKeyAt2));
                }
                i4++;
            }
            qz[] qzVarArr = szVar2.k;
            if (qzVarArr != null) {
                for (qz qzVar : qzVarArr) {
                    a8 a8Var = (a8) sparseArray.get(qzVar.getId());
                    if (a8Var != null) {
                        qzVar.setBadge(a8Var);
                    }
                }
            }
        }
    }

    @Override // x.ty
    public final void m(boolean z) {
        v7 v7Var;
        if (this.g) {
            return;
        }
        if (z) {
            this.f.b();
            return;
        }
        sz szVar = this.f;
        ay ayVar = szVar.J;
        if (ayVar == null || szVar.k == null) {
            return;
        }
        int size = ayVar.f.size();
        if (size != szVar.k.length) {
            szVar.b();
            return;
        }
        int i = szVar.l;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = szVar.J.getItem(i2);
            if (item.isChecked()) {
                szVar.l = item.getItemId();
                szVar.m = i2;
            }
        }
        if (i != szVar.l && (v7Var = szVar.f) != null) {
            xl0.a(szVar, v7Var);
        }
        int i3 = szVar.j;
        boolean z2 = i3 != -1 ? i3 == 0 : szVar.J.l().size() > 3;
        for (int i4 = 0; i4 < size; i4++) {
            szVar.I.g = true;
            szVar.k[i4].setLabelVisibilityMode(szVar.j);
            szVar.k[i4].setShifting(z2);
            szVar.k[i4].c((fy) szVar.J.getItem(i4));
            szVar.I.g = false;
        }
    }

    @Override // x.ty
    public final void n(Context context, ay ayVar) {
        this.f.J = ayVar;
    }
}
