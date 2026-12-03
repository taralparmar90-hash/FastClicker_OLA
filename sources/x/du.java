package x;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class du implements ty, AdapterView.OnItemClickListener {
    public Context f;
    public LayoutInflater g;
    public ay h;
    public ExpandedMenuView i;
    public sy j;
    public cu k;

    public du(Context context) {
        this.f = context;
        this.g = LayoutInflater.from(context);
    }

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
        sy syVar = this.j;
        if (syVar != null) {
            syVar.b(ayVar, z);
        }
    }

    @Override // x.ty
    public final int c() {
        return 0;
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
        if (this.i == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.i;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        if (!yi0Var.hasVisibleItems()) {
            return false;
        }
        cy cyVar = new cy();
        cyVar.f = yi0Var;
        Context context = yi0Var.a;
        w2 w2Var = new w2(context);
        Object obj = w2Var.h;
        s2 s2Var = (s2) obj;
        du duVar = new du(s2Var.a);
        cyVar.h = duVar;
        duVar.j = cyVar;
        yi0Var.b(duVar, context);
        du duVar2 = cyVar.h;
        if (duVar2.k == null) {
            duVar2.k = new cu(duVar2);
        }
        s2Var.j = duVar2.k;
        s2Var.k = cyVar;
        View view = yi0Var.o;
        if (view != null) {
            s2Var.e = view;
        } else {
            s2Var.c = yi0Var.n;
            ((s2) obj).d = yi0Var.m;
        }
        s2Var.i = cyVar;
        x2 x2VarD = w2Var.d();
        cyVar.g = x2VarD;
        x2VarD.setOnDismissListener(cyVar);
        WindowManager.LayoutParams attributes = cyVar.g.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        cyVar.g.show();
        sy syVar = this.j;
        if (syVar == null) {
            return true;
        }
        syVar.s(yi0Var);
        return true;
    }

    @Override // x.ty
    public final boolean i(fy fyVar) {
        return false;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.i.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // x.ty
    public final void k(sy syVar) {
        this.j = syVar;
    }

    @Override // x.ty
    public final void m(boolean z) {
        cu cuVar = this.k;
        if (cuVar != null) {
            cuVar.notifyDataSetChanged();
        }
    }

    @Override // x.ty
    public final void n(Context context, ay ayVar) {
        if (this.f != null) {
            this.f = context;
            if (this.g == null) {
                this.g = LayoutInflater.from(context);
            }
        }
        this.h = ayVar;
        cu cuVar = this.k;
        if (cuVar != null) {
            cuVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.h.q(this.k.getItem(i), this, 0);
    }
}
