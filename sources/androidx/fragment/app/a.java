package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.fastclicker.R;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;
import x.aj0;
import x.ap0;
import x.bi0;
import x.bt;
import x.ci0;
import x.ct;
import x.dn;
import x.ft;
import x.go;
import x.ht;
import x.jn;
import x.ln;
import x.lp0;
import x.mn;
import x.nm;
import x.nn;
import x.on;
import x.oo0;
import x.pm;
import x.pn;
import x.qn;
import x.rm;
import x.rn;
import x.th0;
import x.tm;
import x.va0;
import x.xm;
import x.xp0;
import x.z4;
import x.zi0;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final z4 a;
    public final aj0 b;
    public final rm c;
    public boolean d = false;
    public int e = -1;

    public a(z4 z4Var, aj0 aj0Var, ClassLoader classLoader, dn dnVar, nn nnVar) {
        this.a = z4Var;
        this.b = aj0Var;
        rm rmVarA = dnVar.a(nnVar.f);
        Bundle bundle = nnVar.o;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        rmVarA.E(bundle);
        rmVarA.j = nnVar.g;
        rmVarA.r = nnVar.h;
        rmVarA.t = true;
        rmVarA.A = nnVar.i;
        rmVarA.B = nnVar.j;
        rmVarA.C = nnVar.k;
        rmVarA.F = nnVar.l;
        rmVarA.q = nnVar.m;
        rmVarA.E = nnVar.n;
        rmVarA.D = nnVar.p;
        rmVarA.Q = ct.values()[nnVar.q];
        Bundle bundle2 = nnVar.r;
        rmVarA.g = bundle2 == null ? new Bundle() : bundle2;
        this.c = rmVarA;
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVarA);
        }
    }

    public final void a() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        Bundle bundle = rmVar.g;
        rmVar.y.L();
        rmVar.f = 3;
        rmVar.H = false;
        rmVar.p();
        if (!rmVar.H) {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onActivityCreated()");
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            rmVar.toString();
        }
        View view = rmVar.J;
        if (view != null) {
            Bundle bundle2 = rmVar.g;
            SparseArray<Parcelable> sparseArray = rmVar.h;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                rmVar.h = null;
            }
            if (rmVar.J != null) {
                rmVar.S.i.b(rmVar.i);
                rmVar.i = null;
            }
            rmVar.H = false;
            rmVar.z(bundle2);
            if (!rmVar.H) {
                throw new zi0("Fragment " + rmVar + " did not call through to super.onViewStateRestored()");
            }
            if (rmVar.J != null) {
                rmVar.S.c(bt.ON_CREATE);
            }
        }
        rmVar.g = null;
        jn jnVar = rmVar.y;
        jnVar.E = false;
        jnVar.F = false;
        jnVar.L.h = false;
        jnVar.t(4);
        this.a.d(false);
    }

    public final void b() {
        View view;
        View view2;
        aj0 aj0Var = this.b;
        aj0Var.getClass();
        rm rmVar = this.c;
        ViewGroup viewGroup = rmVar.I;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = ((ArrayList) aj0Var.c).indexOf(rmVar);
            for (int i = iIndexOf - 1; i >= 0; i--) {
                rm rmVar2 = (rm) ((ArrayList) aj0Var.c).get(i);
                if (rmVar2.I == viewGroup && (view2 = rmVar2.J) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                }
            }
            while (true) {
                iIndexOf++;
                if (iIndexOf >= ((ArrayList) aj0Var.c).size()) {
                    break;
                }
                rm rmVar3 = (rm) ((ArrayList) aj0Var.c).get(iIndexOf);
                if (rmVar3.I == viewGroup && (view = rmVar3.J) != null) {
                    iIndexOfChild = viewGroup.indexOfChild(view);
                    break;
                }
            }
        }
        rmVar.I.addView(rmVar.J, iIndexOfChild);
    }

    public final void c() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        rm rmVar2 = rmVar.l;
        a aVar = null;
        aj0 aj0Var = this.b;
        if (rmVar2 != null) {
            a aVar2 = (a) ((HashMap) aj0Var.a).get(rmVar2.j);
            if (aVar2 == null) {
                throw new IllegalStateException("Fragment " + rmVar + " declared target fragment " + rmVar.l + " that does not belong to this FragmentManager!");
            }
            rmVar.m = rmVar.l.j;
            rmVar.l = null;
            aVar = aVar2;
        } else {
            String str = rmVar.m;
            if (str != null && (aVar = (a) ((HashMap) aj0Var.a).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(rmVar);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(th0.j(sb, rmVar.m, " that does not belong to this FragmentManager!"));
            }
        }
        if (aVar != null) {
            aVar.k();
        }
        jn jnVar = rmVar.w;
        rmVar.f41x = jnVar.t;
        rmVar.z = jnVar.v;
        z4 z4Var = this.a;
        z4Var.m(false);
        ArrayList arrayList = rmVar.V;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            rm rmVar3 = ((nm) it.next()).a;
            rmVar3.U.a();
            oo0.A(rmVar3);
        }
        arrayList.clear();
        rmVar.y.b(rmVar.f41x, rmVar.c(), rmVar);
        rmVar.f = 0;
        rmVar.H = false;
        rmVar.q(rmVar.f41x.A);
        if (!rmVar.H) {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onAttach()");
        }
        Iterator it2 = rmVar.w.m.iterator();
        while (it2.hasNext()) {
            ((mn) it2.next()).d();
        }
        jn jnVar2 = rmVar.y;
        jnVar2.E = false;
        jnVar2.F = false;
        jnVar2.L.h = false;
        jnVar2.t(0);
        z4Var.g(false);
    }

    public final int d() {
        bi0 bi0Var;
        rm rmVar = this.c;
        if (rmVar.w == null) {
            return rmVar.f;
        }
        int iMin = this.e;
        int iOrdinal = rmVar.Q.ordinal();
        int i = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (rmVar.r) {
            if (rmVar.s) {
                iMin = Math.max(this.e, 2);
                View view = rmVar.J;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.e < 4 ? Math.min(iMin, rmVar.f) : Math.min(iMin, 1);
            }
        }
        if (!rmVar.p) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = rmVar.I;
        if (viewGroup != null) {
            ci0 ci0VarF = ci0.f(viewGroup, rmVar.j().E());
            ci0VarF.getClass();
            bi0 bi0VarD = ci0VarF.d(rmVar);
            i = bi0VarD != null ? bi0VarD.b : 0;
            Iterator it = ci0VarF.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bi0Var = null;
                    break;
                }
                bi0Var = (bi0) it.next();
                if (bi0Var.c.equals(rmVar) && !bi0Var.f) {
                    break;
                }
            }
            if (bi0Var != null && (i == 0 || i == 1)) {
                i = bi0Var.b;
            }
        }
        if (i == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i == 3) {
            iMin = Math.max(iMin, 3);
        } else if (rmVar.q) {
            iMin = rmVar.o() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (rmVar.K && rmVar.f < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
        }
        return iMin;
    }

    public final void e() {
        Parcelable parcelable;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        final rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        if (rmVar.O) {
            Bundle bundle = rmVar.g;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                rmVar.y.R(parcelable);
                jn jnVar = rmVar.y;
                jnVar.E = false;
                jnVar.F = false;
                jnVar.L.h = false;
                jnVar.t(1);
            }
            rmVar.f = 1;
            return;
        }
        z4 z4Var = this.a;
        z4Var.n(false);
        Bundle bundle2 = rmVar.g;
        rmVar.y.L();
        rmVar.f = 1;
        rmVar.H = false;
        rmVar.R.b(new ft() { // from class: androidx.fragment.app.Fragment$6
            @Override // x.ft
            public final void b(ht htVar, bt btVar) {
                View view;
                if (btVar != bt.ON_STOP || (view = rmVar.J) == null) {
                    return;
                }
                view.cancelPendingInputEvents();
            }
        });
        rmVar.U.b(bundle2);
        rmVar.r(bundle2);
        rmVar.O = true;
        if (rmVar.H) {
            rmVar.R.c0(bt.ON_CREATE);
            z4Var.i(false);
        } else {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onCreate()");
        }
    }

    public final void f() {
        String resourceName;
        rm rmVar = this.c;
        if (rmVar.r) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(rmVar);
        }
        LayoutInflater layoutInflaterV = rmVar.v(rmVar.g);
        ViewGroup viewGroup = rmVar.I;
        if (viewGroup == null) {
            int i = rmVar.B;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + rmVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) rmVar.w.u.Y(i);
                if (viewGroup == null) {
                    if (!rmVar.t) {
                        try {
                            resourceName = rmVar.B().getResources().getResourceName(rmVar.B);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(rmVar.B) + " (" + resourceName + ") for fragment " + rmVar);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    pn pnVar = qn.a;
                    rn rnVar = new rn(rmVar, viewGroup, 1);
                    if (Log.isLoggable("FragmentManager", 3)) {
                        rnVar.f.getClass();
                    }
                    pn pnVarA = qn.a(rmVar);
                    if (pnVarA.a.contains(on.j) && qn.d(pnVarA, rmVar.getClass(), rn.class)) {
                        qn.b(pnVarA, rnVar);
                    }
                }
            }
        }
        rmVar.I = viewGroup;
        rmVar.A(layoutInflaterV, viewGroup, rmVar.g);
        View view = rmVar.J;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            rmVar.J.setTag(R.id.fragment_container_view_tag, rmVar);
            if (viewGroup != null) {
                b();
            }
            if (rmVar.D) {
                rmVar.J.setVisibility(8);
            }
            View view2 = rmVar.J;
            WeakHashMap weakHashMap = lp0.a;
            if (view2.isAttachedToWindow()) {
                ap0.c(rmVar.J);
            } else {
                View view3 = rmVar.J;
                view3.addOnAttachStateChangeListener(new xm(this, view3));
            }
            rmVar.y.t(2);
            this.a.s(false);
            int visibility = rmVar.J.getVisibility();
            rmVar.d().l = rmVar.J.getAlpha();
            if (rmVar.I != null && visibility == 0) {
                View viewFindFocus = rmVar.J.findFocus();
                if (viewFindFocus != null) {
                    rmVar.d().m = viewFindFocus;
                    if (Log.isLoggable("FragmentManager", 2)) {
                        viewFindFocus.toString();
                        Objects.toString(rmVar);
                    }
                }
                rmVar.J.setAlpha(0.0f);
            }
        }
        rmVar.f = 2;
    }

    public final void g() {
        boolean z;
        rm rmVarG;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        boolean z2 = rmVar.q && !rmVar.o();
        aj0 aj0Var = this.b;
        if (z2) {
            aj0Var.r(rmVar.j, null);
        }
        if (!z2) {
            ln lnVar = (ln) aj0Var.d;
            if (lnVar.c.containsKey(rmVar.j) && lnVar.f && !lnVar.g) {
                String str = rmVar.m;
                if (str != null && (rmVarG = aj0Var.g(str)) != null && rmVarG.F) {
                    rmVar.l = rmVarG;
                }
                rmVar.f = 0;
                return;
            }
        }
        tm tmVar = rmVar.f41x;
        if (tmVar instanceof xp0) {
            z = ((ln) aj0Var.d).g;
        } else {
            Context context = tmVar.A;
            z = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ln lnVar2 = (ln) aj0Var.d;
            lnVar2.getClass();
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(rmVar);
            }
            lnVar2.b(rmVar.j);
        }
        rmVar.y.k();
        rmVar.R.c0(bt.ON_DESTROY);
        rmVar.f = 0;
        rmVar.O = false;
        rmVar.H = true;
        this.a.j(false);
        for (a aVar : aj0Var.j()) {
            if (aVar != null) {
                String str2 = rmVar.j;
                rm rmVar2 = aVar.c;
                if (str2.equals(rmVar2.m)) {
                    rmVar2.l = rmVar;
                    rmVar2.m = null;
                }
            }
        }
        String str3 = rmVar.m;
        if (str3 != null) {
            rmVar.l = aj0Var.g(str3);
        }
        aj0Var.o(this);
    }

    public final void h() {
        View view;
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        ViewGroup viewGroup = rmVar.I;
        if (viewGroup != null && (view = rmVar.J) != null) {
            viewGroup.removeView(view);
        }
        rmVar.y.t(1);
        if (rmVar.J != null) {
            go goVar = rmVar.S;
            goVar.d();
            if (goVar.h.q.compareTo(ct.h) >= 0) {
                rmVar.S.c(bt.ON_DESTROY);
            }
        }
        rmVar.f = 1;
        rmVar.H = false;
        rmVar.t();
        if (!rmVar.H) {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onDestroyView()");
        }
        va0.K(rmVar).q0();
        rmVar.u = false;
        this.a.t(false);
        rmVar.I = null;
        rmVar.J = null;
        rmVar.S = null;
        rmVar.T.e(null);
        rmVar.s = false;
    }

    public final void i() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        rmVar.f = -1;
        rmVar.H = false;
        rmVar.u();
        if (!rmVar.H) {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onDetach()");
        }
        jn jnVar = rmVar.y;
        if (!jnVar.G) {
            jnVar.k();
            rmVar.y = new jn();
        }
        this.a.k(false);
        rmVar.f = -1;
        rmVar.f41x = null;
        rmVar.z = null;
        rmVar.w = null;
        if (!rmVar.q || rmVar.o()) {
            ln lnVar = (ln) this.b.d;
            if (lnVar.c.containsKey(rmVar.j) && lnVar.f && !lnVar.g) {
                return;
            }
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Objects.toString(rmVar);
        }
        rmVar.l();
    }

    public final void j() {
        rm rmVar = this.c;
        if (rmVar.r && rmVar.s && !rmVar.u) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Objects.toString(rmVar);
            }
            rmVar.A(rmVar.v(rmVar.g), null, rmVar.g);
            View view = rmVar.J;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                rmVar.J.setTag(R.id.fragment_container_view_tag, rmVar);
                if (rmVar.D) {
                    rmVar.J.setVisibility(8);
                }
                rmVar.y.t(2);
                this.a.s(false);
                rmVar.f = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        aj0 aj0Var = this.b;
        boolean z = this.d;
        rm rmVar = this.c;
        if (z) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(rmVar);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iD = d();
                int i = rmVar.f;
                if (iD == i) {
                    if (!z2 && i == -1 && rmVar.q && !rmVar.o()) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Objects.toString(rmVar);
                        }
                        ln lnVar = (ln) aj0Var.d;
                        lnVar.getClass();
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Objects.toString(rmVar);
                        }
                        lnVar.b(rmVar.j);
                        aj0Var.o(this);
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Objects.toString(rmVar);
                        }
                        rmVar.l();
                    }
                    if (rmVar.N) {
                        if (rmVar.J != null && (viewGroup = rmVar.I) != null) {
                            ci0 ci0VarF = ci0.f(viewGroup, rmVar.j().E());
                            if (rmVar.D) {
                                ci0VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Objects.toString(rmVar);
                                }
                                ci0VarF.a(3, 1, this);
                            } else {
                                ci0VarF.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Objects.toString(rmVar);
                                }
                                ci0VarF.a(2, 1, this);
                            }
                        }
                        jn jnVar = rmVar.w;
                        if (jnVar != null && rmVar.p && jn.G(rmVar)) {
                            jnVar.D = true;
                        }
                        rmVar.N = false;
                        rmVar.y.n();
                    }
                    return;
                }
                if (iD <= i) {
                    switch (i - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            rmVar.f = 1;
                            break;
                        case 2:
                            rmVar.s = false;
                            rmVar.f = 2;
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            if (Log.isLoggable("FragmentManager", 3)) {
                                Objects.toString(rmVar);
                            }
                            if (rmVar.J != null && rmVar.h == null) {
                                p();
                            }
                            if (rmVar.J != null && (viewGroup2 = rmVar.I) != null) {
                                ci0 ci0VarF2 = ci0.f(viewGroup2, rmVar.j().E());
                                ci0VarF2.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Objects.toString(rmVar);
                                }
                                ci0VarF2.a(1, 3, this);
                            }
                            rmVar.f = 3;
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            r();
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            rmVar.f = 5;
                            break;
                        case LinkWire.F_DESTROY /* 6 */:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            a();
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (rmVar.J != null && (viewGroup3 = rmVar.I) != null) {
                                ci0 ci0VarF3 = ci0.f(viewGroup3, rmVar.j().E());
                                int iB = th0.b(rmVar.J.getVisibility());
                                ci0VarF3.getClass();
                                if (Log.isLoggable("FragmentManager", 2)) {
                                    Objects.toString(rmVar);
                                }
                                ci0VarF3.a(iB, 2, this);
                            }
                            rmVar.f = 4;
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            q();
                            break;
                        case LinkWire.F_DESTROY /* 6 */:
                            rmVar.f = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        rmVar.y.t(5);
        if (rmVar.J != null) {
            rmVar.S.c(bt.ON_PAUSE);
        }
        rmVar.R.c0(bt.ON_PAUSE);
        rmVar.f = 6;
        rmVar.H = true;
        this.a.l(false);
    }

    public final void m(ClassLoader classLoader) {
        rm rmVar = this.c;
        Bundle bundle = rmVar.g;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        rmVar.h = rmVar.g.getSparseParcelableArray("android:view_state");
        rmVar.i = rmVar.g.getBundle("android:view_registry_state");
        String string = rmVar.g.getString("android:target_state");
        rmVar.m = string;
        if (string != null) {
            rmVar.n = rmVar.g.getInt("android:target_req_state", 0);
        }
        boolean z = rmVar.g.getBoolean("android:user_visible_hint", true);
        rmVar.L = z;
        if (z) {
            return;
        }
        rmVar.K = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public final void n() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        pm pmVar = rmVar.M;
        View view = pmVar == null ? null : pmVar.m;
        if (view != null) {
            if (view == rmVar.J) {
                view.requestFocus();
                if (Log.isLoggable("FragmentManager", 2)) {
                    view.toString();
                    Objects.toString(rmVar);
                    Objects.toString(rmVar.J.findFocus());
                }
            } else {
                ViewParent parent = view.getParent();
                while (true) {
                    if (parent != null) {
                        if (parent == rmVar.J) {
                            view.requestFocus();
                            if (Log.isLoggable("FragmentManager", 2)) {
                                view.toString();
                                Objects.toString(rmVar);
                                Objects.toString(rmVar.J.findFocus());
                            }
                        } else {
                            parent = parent.getParent();
                        }
                    }
                }
            }
        }
        rmVar.d().m = null;
        rmVar.y.L();
        rmVar.y.y(true);
        rmVar.f = 7;
        rmVar.H = true;
        androidx.lifecycle.a aVar = rmVar.R;
        bt btVar = bt.ON_RESUME;
        aVar.c0(btVar);
        if (rmVar.J != null) {
            rmVar.S.h.c0(btVar);
        }
        jn jnVar = rmVar.y;
        jnVar.E = false;
        jnVar.F = false;
        jnVar.L.h = false;
        jnVar.t(7);
        this.a.o(false);
        rmVar.g = null;
        rmVar.h = null;
        rmVar.i = null;
    }

    public final void o() {
        rm rmVar = this.c;
        nn nnVar = new nn(rmVar);
        if (rmVar.f <= -1 || nnVar.r != null) {
            nnVar.r = rmVar.g;
        } else {
            Bundle bundle = new Bundle();
            rmVar.w(bundle);
            rmVar.U.c(bundle);
            bundle.putParcelable("android:support:fragments", rmVar.y.S());
            this.a.p(false);
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (rmVar.J != null) {
                p();
            }
            if (rmVar.h != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray("android:view_state", rmVar.h);
            }
            if (rmVar.i != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("android:view_registry_state", rmVar.i);
            }
            if (!rmVar.L) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android:user_visible_hint", rmVar.L);
            }
            nnVar.r = bundle;
            if (rmVar.m != null) {
                if (bundle == null) {
                    nnVar.r = new Bundle();
                }
                nnVar.r.putString("android:target_state", rmVar.m);
                int i = rmVar.n;
                if (i != 0) {
                    nnVar.r.putInt("android:target_req_state", i);
                }
            }
        }
        this.b.r(rmVar.j, nnVar);
    }

    public final void p() {
        rm rmVar = this.c;
        if (rmVar.J == null) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
            Objects.toString(rmVar.J);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        rmVar.J.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            rmVar.h = sparseArray;
        }
        Bundle bundle = new Bundle();
        rmVar.S.i.c(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        rmVar.i = bundle;
    }

    public final void q() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        rmVar.y.L();
        rmVar.y.y(true);
        rmVar.f = 5;
        rmVar.H = false;
        rmVar.x();
        if (!rmVar.H) {
            throw new zi0("Fragment " + rmVar + " did not call through to super.onStart()");
        }
        androidx.lifecycle.a aVar = rmVar.R;
        bt btVar = bt.ON_START;
        aVar.c0(btVar);
        if (rmVar.J != null) {
            rmVar.S.h.c0(btVar);
        }
        jn jnVar = rmVar.y;
        jnVar.E = false;
        jnVar.F = false;
        jnVar.L.h = false;
        jnVar.t(5);
        this.a.q(false);
    }

    public final void r() {
        boolean zIsLoggable = Log.isLoggable("FragmentManager", 3);
        rm rmVar = this.c;
        if (zIsLoggable) {
            Objects.toString(rmVar);
        }
        jn jnVar = rmVar.y;
        jnVar.F = true;
        jnVar.L.h = true;
        jnVar.t(4);
        if (rmVar.J != null) {
            rmVar.S.c(bt.ON_STOP);
        }
        rmVar.R.c0(bt.ON_STOP);
        rmVar.f = 4;
        rmVar.H = false;
        rmVar.y();
        if (rmVar.H) {
            this.a.r(false);
            return;
        }
        throw new zi0("Fragment " + rmVar + " did not call through to super.onStop()");
    }

    public a(z4 z4Var, aj0 aj0Var, rm rmVar) {
        this.a = z4Var;
        this.b = aj0Var;
        this.c = rmVar;
    }

    public a(z4 z4Var, aj0 aj0Var, rm rmVar, nn nnVar) {
        this.a = z4Var;
        this.b = aj0Var;
        this.c = rmVar;
        rmVar.h = null;
        rmVar.i = null;
        rmVar.v = 0;
        rmVar.s = false;
        rmVar.p = false;
        rm rmVar2 = rmVar.l;
        rmVar.m = rmVar2 != null ? rmVar2.j : null;
        rmVar.l = null;
        Bundle bundle = nnVar.r;
        rmVar.g = bundle == null ? new Bundle() : bundle;
    }
}
