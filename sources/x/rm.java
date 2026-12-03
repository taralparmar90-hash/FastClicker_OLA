package x;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class rm implements ComponentCallbacks, View.OnCreateContextMenuListener, ht, xp0, vp, xf0 {
    public static final Object X = new Object();
    public int A;
    public int B;
    public String C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;
    public ViewGroup I;
    public View J;
    public boolean K;
    public pm M;
    public boolean N;
    public boolean O;
    public String P;
    public androidx.lifecycle.a R;
    public go S;
    public wf0 U;
    public final ArrayList V;
    public final nm W;
    public Bundle g;
    public SparseArray h;
    public Bundle i;
    public Bundle k;
    public rm l;
    public int n;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public jn w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public tm f41x;
    public rm z;
    public int f = -1;
    public String j = UUID.randomUUID().toString();
    public String m = null;
    public Boolean o = null;
    public jn y = new jn();
    public final boolean G = true;
    public boolean L = true;
    public ct Q = ct.j;
    public final androidx.lifecycle.b T = new androidx.lifecycle.b();

    public rm() {
        new AtomicInteger();
        this.V = new ArrayList();
        this.W = new nm(this);
        k();
    }

    public void A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.y.L();
        this.u = true;
        this.S = new go(this, e());
        View viewS = s(layoutInflater, viewGroup);
        this.J = viewS;
        if (viewS == null) {
            if (this.S.h != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.S = null;
            return;
        }
        this.S.d();
        eq.M(this.J, this.S);
        View view = this.J;
        go goVar = this.S;
        yn0.m(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, goVar);
        eq.O(this.J, this.S);
        this.T.e(this.S);
    }

    public final Context B() {
        Context contextG = g();
        if (contextG != null) {
            return contextG;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View C() {
        View view = this.J;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void D(int i, int i2, int i3, int i4) {
        if (this.M == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        d().b = i;
        d().c = i2;
        d().d = i3;
        d().e = i4;
    }

    public final void E(Bundle bundle) {
        jn jnVar = this.w;
        if (jnVar != null && (jnVar.E || jnVar.F)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.k = bundle;
    }

    @Override // x.vp
    public final kz a() {
        Application application;
        Context applicationContext = B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(B().getApplicationContext());
        }
        kz kzVar = new kz();
        LinkedHashMap linkedHashMap = kzVar.a;
        if (application != null) {
            linkedHashMap.put(ek.h, application);
        }
        linkedHashMap.put(oo0.m, this);
        linkedHashMap.put(oo0.n, this);
        Bundle bundle = this.k;
        if (bundle != null) {
            linkedHashMap.put(oo0.o, bundle);
        }
        return kzVar;
    }

    @Override // x.xf0
    public final uf0 b() {
        return this.U.b;
    }

    public va0 c() {
        return new om(this);
    }

    public final pm d() {
        if (this.M == null) {
            pm pmVar = new pm();
            Object obj = X;
            pmVar.i = obj;
            pmVar.j = obj;
            pmVar.k = obj;
            pmVar.l = 1.0f;
            pmVar.m = null;
            this.M = pmVar;
        }
        return this.M;
    }

    @Override // x.xp0
    public final wp0 e() {
        if (this.w == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (i() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.w.L.e;
        wp0 wp0Var = (wp0) map.get(this.j);
        if (wp0Var != null) {
            return wp0Var;
        }
        wp0 wp0Var2 = new wp0();
        map.put(this.j, wp0Var2);
        return wp0Var2;
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final jn f() {
        if (this.f41x != null) {
            return this.y;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context g() {
        tm tmVar = this.f41x;
        if (tmVar == null) {
            return null;
        }
        return tmVar.A;
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        return this.R;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final int i() {
        ct ctVar = this.Q;
        return (ctVar == ct.g || this.z == null) ? ctVar.ordinal() : Math.min(ctVar.ordinal(), this.z.i());
    }

    public final jn j() {
        jn jnVar = this.w;
        if (jnVar != null) {
            return jnVar;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void k() {
        this.R = new androidx.lifecycle.a(this);
        this.U = vf0.l(this);
        ArrayList arrayList = this.V;
        nm nmVar = this.W;
        if (arrayList.contains(nmVar)) {
            return;
        }
        if (this.f < 0) {
            arrayList.add(nmVar);
            return;
        }
        rm rmVar = nmVar.a;
        rmVar.U.a();
        oo0.A(rmVar);
    }

    public final void l() {
        k();
        this.P = this.j;
        this.j = UUID.randomUUID().toString();
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.v = 0;
        this.w = null;
        this.y = new jn();
        this.f41x = null;
        this.A = 0;
        this.B = 0;
        this.C = null;
        this.D = false;
        this.E = false;
    }

    public final boolean m() {
        return this.f41x != null && this.p;
    }

    public final boolean n() {
        if (!this.D) {
            jn jnVar = this.w;
            if (jnVar != null) {
                rm rmVar = this.z;
                jnVar.getClass();
                if (rmVar != null && rmVar.n()) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean o() {
        return this.v > 0;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.H = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        tm tmVar = this.f41x;
        um umVar = tmVar == null ? null : (um) tmVar.z;
        if (umVar != null) {
            umVar.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.H = true;
    }

    public void p() {
        this.H = true;
    }

    public void q(Context context) {
        this.H = true;
        tm tmVar = this.f41x;
        if ((tmVar == null ? null : tmVar.z) != null) {
            this.H = true;
        }
    }

    public void r(Bundle bundle) {
        Parcelable parcelable;
        this.H = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.y.R(parcelable);
            jn jnVar = this.y;
            jnVar.E = false;
            jnVar.F = false;
            jnVar.L.h = false;
            jnVar.t(1);
        }
        jn jnVar2 = this.y;
        if (jnVar2.s >= 1) {
            return;
        }
        jnVar2.E = false;
        jnVar2.F = false;
        jnVar2.L.h = false;
        jnVar2.t(1);
    }

    public View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void t() {
        this.H = true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.j);
        if (this.A != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.A));
        }
        if (this.C != null) {
            sb.append(" tag=");
            sb.append(this.C);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.H = true;
    }

    public LayoutInflater v(Bundle bundle) {
        tm tmVar = this.f41x;
        if (tmVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        um umVar = tmVar.D;
        LayoutInflater layoutInflaterCloneInContext = umVar.getLayoutInflater().cloneInContext(umVar);
        layoutInflaterCloneInContext.setFactory2(this.y.f);
        return layoutInflaterCloneInContext;
    }

    public abstract void w(Bundle bundle);

    public void x() {
        this.H = true;
    }

    public void y() {
        this.H = true;
    }

    public void z(Bundle bundle) {
        this.H = true;
    }
}
