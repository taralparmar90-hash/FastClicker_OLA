package x;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.fastclicker.R;
import com.fastclicker.link.core.LinkWire;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class jn {
    public z1 A;
    public z1 B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public ln L;
    public final pc M;
    public boolean b;
    public ArrayList d;
    public ArrayList e;
    public androidx.activity.b g;
    public final z4 l;
    public final CopyOnWriteArrayList m;
    public final zm n;
    public final zm o;
    public final zm p;
    public final zm q;
    public final cn r;
    public int s;
    public tm t;
    public va0 u;
    public rm v;
    public rm w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final dn f25x;
    public final an y;
    public z1 z;
    public final ArrayList a = new ArrayList();
    public final aj0 c = new aj0(4);
    public final ym f = new ym(this);
    public final bn h = new bn(this);
    public final AtomicInteger i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());
    public final Map k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [x.zm] */
    /* JADX WARN: Type inference failed for: r0v13, types: [x.zm] */
    /* JADX WARN: Type inference failed for: r0v14, types: [x.zm] */
    /* JADX WARN: Type inference failed for: r0v15, types: [x.zm] */
    public jn() {
        Collections.synchronizedMap(new HashMap());
        this.l = new z4(this);
        this.m = new CopyOnWriteArrayList();
        final int i = 0;
        this.n = new ae(this) { // from class: x.zm
            public final /* synthetic */ jn b;

            {
                this.b = this;
            }

            @Override // x.ae
            public final void accept(Object obj) {
                int i2 = i;
                jn jnVar = this.b;
                switch (i2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (jnVar.H()) {
                            jnVar.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jnVar.H() && num.intValue() == 80) {
                            jnVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        jz jzVar = (jz) obj;
                        if (jnVar.H()) {
                            jnVar.m(jzVar.a, false);
                        }
                        break;
                    default:
                        z30 z30Var = (z30) obj;
                        if (jnVar.H()) {
                            jnVar.r(z30Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i2 = 1;
        this.o = new ae(this) { // from class: x.zm
            public final /* synthetic */ jn b;

            {
                this.b = this;
            }

            @Override // x.ae
            public final void accept(Object obj) {
                int i3 = i2;
                jn jnVar = this.b;
                switch (i3) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (jnVar.H()) {
                            jnVar.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jnVar.H() && num.intValue() == 80) {
                            jnVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        jz jzVar = (jz) obj;
                        if (jnVar.H()) {
                            jnVar.m(jzVar.a, false);
                        }
                        break;
                    default:
                        z30 z30Var = (z30) obj;
                        if (jnVar.H()) {
                            jnVar.r(z30Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i3 = 2;
        this.p = new ae(this) { // from class: x.zm
            public final /* synthetic */ jn b;

            {
                this.b = this;
            }

            @Override // x.ae
            public final void accept(Object obj) {
                int i4 = i3;
                jn jnVar = this.b;
                switch (i4) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (jnVar.H()) {
                            jnVar.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jnVar.H() && num.intValue() == 80) {
                            jnVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        jz jzVar = (jz) obj;
                        if (jnVar.H()) {
                            jnVar.m(jzVar.a, false);
                        }
                        break;
                    default:
                        z30 z30Var = (z30) obj;
                        if (jnVar.H()) {
                            jnVar.r(z30Var.a, false);
                        }
                        break;
                }
            }
        };
        final int i4 = 3;
        this.q = new ae(this) { // from class: x.zm
            public final /* synthetic */ jn b;

            {
                this.b = this;
            }

            @Override // x.ae
            public final void accept(Object obj) {
                int i5 = i4;
                jn jnVar = this.b;
                switch (i5) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (jnVar.H()) {
                            jnVar.h(false, configuration);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (jnVar.H() && num.intValue() == 80) {
                            jnVar.l(false);
                            break;
                        }
                        break;
                    case 2:
                        jz jzVar = (jz) obj;
                        if (jnVar.H()) {
                            jnVar.m(jzVar.a, false);
                        }
                        break;
                    default:
                        z30 z30Var = (z30) obj;
                        if (jnVar.H()) {
                            jnVar.r(z30Var.a, false);
                        }
                        break;
                }
            }
        };
        this.r = new cn(this);
        this.s = -1;
        this.f25x = new dn(this);
        this.y = new an(this, i2);
        this.C = new ArrayDeque();
        this.M = new pc(9, this);
    }

    public static boolean G(rm rmVar) {
        boolean zG = false;
        for (rm rmVar2 : rmVar.y.c.k()) {
            if (rmVar2 != null) {
                zG = G(rmVar2);
            }
            if (zG) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(rm rmVar) {
        if (rmVar == null) {
            return true;
        }
        return rmVar.G && (rmVar.w == null || I(rmVar.z));
    }

    public static boolean J(rm rmVar) {
        if (rmVar == null) {
            return true;
        }
        jn jnVar = rmVar.w;
        return rmVar.equals(jnVar.w) && J(jnVar.v);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x023b A[PHI: r13
  0x023b: PHI (r13v16 int) = (r13v14 int), (r13v17 int) binds: [B:111:0x022b, B:116:0x0237] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    public final void A(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        ArrayList arrayList3;
        int i3;
        ViewGroup viewGroup;
        aj0 aj0Var;
        aj0 aj0Var2;
        int i4;
        rm rmVar;
        int i5;
        ArrayList arrayList4 = arrayList;
        boolean z = ((x7) arrayList4.get(i)).o;
        ArrayList arrayList5 = this.K;
        if (arrayList5 == null) {
            this.K = new ArrayList();
        } else {
            arrayList5.clear();
        }
        ArrayList arrayList6 = this.K;
        aj0 aj0Var3 = this.c;
        arrayList6.addAll(aj0Var3.l());
        rm rmVar2 = this.w;
        int i6 = i;
        boolean z2 = false;
        while (true) {
            int i7 = 1;
            if (i6 >= i2) {
                aj0 aj0Var4 = aj0Var3;
                this.K.clear();
                if (z || this.s < 1) {
                    arrayList3 = arrayList;
                    i3 = i2;
                } else {
                    int i8 = i;
                    i3 = i2;
                    while (true) {
                        arrayList3 = arrayList;
                        if (i8 < i3) {
                            Iterator it = ((x7) arrayList3.get(i8)).a.iterator();
                            while (it.hasNext()) {
                                rm rmVar3 = ((sn) it.next()).b;
                                if (rmVar3 == null || rmVar3.w == null) {
                                    aj0Var = aj0Var4;
                                } else {
                                    aj0Var = aj0Var4;
                                    aj0Var.n(f(rmVar3));
                                }
                                aj0Var4 = aj0Var;
                            }
                            i8++;
                        }
                    }
                }
                for (int i9 = i; i9 < i3; i9++) {
                    x7 x7Var = (x7) arrayList3.get(i9);
                    if (((Boolean) arrayList2.get(i9)).booleanValue()) {
                        x7Var.c(-1);
                        for (int size = x7Var.a.size() - 1; size >= 0; size--) {
                            sn snVar = (sn) x7Var.a.get(size);
                            rm rmVar4 = snVar.b;
                            if (rmVar4 != null) {
                                if (rmVar4.M != null) {
                                    rmVar4.d().a = true;
                                }
                                int i10 = x7Var.f;
                                int i11 = 8194;
                                int i12 = 4097;
                                if (i10 != 4097) {
                                    if (i10 != 8194) {
                                        i11 = 4100;
                                        i12 = 8197;
                                        if (i10 != 8197) {
                                            if (i10 == 4099) {
                                                i11 = 4099;
                                            } else if (i10 != 4100) {
                                                i11 = 0;
                                            } else {
                                                i11 = i12;
                                            }
                                        }
                                    } else {
                                        i11 = i12;
                                    }
                                }
                                if (rmVar4.M != null || i11 != 0) {
                                    rmVar4.d();
                                    rmVar4.M.f = i11;
                                }
                                ArrayList arrayList7 = x7Var.n;
                                ArrayList arrayList8 = x7Var.m;
                                rmVar4.d();
                                pm pmVar = rmVar4.M;
                                pmVar.g = arrayList7;
                                pmVar.h = arrayList8;
                            }
                            int i13 = snVar.a;
                            jn jnVar = x7Var.p;
                            switch (i13) {
                                case 1:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.U(rmVar4, true);
                                    jnVar.P(rmVar4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + snVar.a);
                                case LinkWire.F_EXIT /* 3 */:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.a(rmVar4);
                                    break;
                                case LinkWire.F_ERROR /* 4 */:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.getClass();
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Objects.toString(rmVar4);
                                    }
                                    if (rmVar4.D) {
                                        rmVar4.D = false;
                                        rmVar4.N = !rmVar4.N;
                                    }
                                    break;
                                case LinkWire.F_STDIN_CLOSE /* 5 */:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.U(rmVar4, true);
                                    jnVar.F(rmVar4);
                                    break;
                                case LinkWire.F_DESTROY /* 6 */:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.c(rmVar4);
                                    break;
                                case 7:
                                    rmVar4.D(snVar.d, snVar.e, snVar.f, snVar.g);
                                    jnVar.U(rmVar4, true);
                                    jnVar.g(rmVar4);
                                    break;
                                case 8:
                                    jnVar.W(null);
                                    break;
                                case 9:
                                    jnVar.W(rmVar4);
                                    break;
                                case LinkWire.IN_TAP /* 10 */:
                                    jnVar.V(rmVar4, snVar.h);
                                    break;
                            }
                        }
                    } else {
                        x7Var.c(1);
                        int size2 = x7Var.a.size();
                        for (int i14 = 0; i14 < size2; i14++) {
                            sn snVar2 = (sn) x7Var.a.get(i14);
                            rm rmVar5 = snVar2.b;
                            if (rmVar5 != null) {
                                if (rmVar5.M != null) {
                                    rmVar5.d().a = false;
                                }
                                int i15 = x7Var.f;
                                if (rmVar5.M != null || i15 != 0) {
                                    rmVar5.d();
                                    rmVar5.M.f = i15;
                                }
                                ArrayList arrayList9 = x7Var.m;
                                ArrayList arrayList10 = x7Var.n;
                                rmVar5.d();
                                pm pmVar2 = rmVar5.M;
                                pmVar2.g = arrayList9;
                                pmVar2.h = arrayList10;
                            }
                            int i16 = snVar2.a;
                            jn jnVar2 = x7Var.p;
                            switch (i16) {
                                case 1:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.U(rmVar5, false);
                                    jnVar2.a(rmVar5);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + snVar2.a);
                                case LinkWire.F_EXIT /* 3 */:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.P(rmVar5);
                                    break;
                                case LinkWire.F_ERROR /* 4 */:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.F(rmVar5);
                                    break;
                                case LinkWire.F_STDIN_CLOSE /* 5 */:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.U(rmVar5, false);
                                    if (Log.isLoggable("FragmentManager", 2)) {
                                        Objects.toString(rmVar5);
                                    }
                                    if (rmVar5.D) {
                                        rmVar5.D = false;
                                        rmVar5.N = !rmVar5.N;
                                    }
                                    break;
                                case LinkWire.F_DESTROY /* 6 */:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.g(rmVar5);
                                    break;
                                case 7:
                                    rmVar5.D(snVar2.d, snVar2.e, snVar2.f, snVar2.g);
                                    jnVar2.U(rmVar5, false);
                                    jnVar2.c(rmVar5);
                                    break;
                                case 8:
                                    jnVar2.W(rmVar5);
                                    break;
                                case 9:
                                    jnVar2.W(null);
                                    break;
                                case LinkWire.IN_TAP /* 10 */:
                                    jnVar2.V(rmVar5, snVar2.i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i3 - 1)).booleanValue();
                for (int i17 = i; i17 < i3; i17++) {
                    x7 x7Var2 = (x7) arrayList3.get(i17);
                    if (zBooleanValue) {
                        for (int size3 = x7Var2.a.size() - 1; size3 >= 0; size3--) {
                            rm rmVar6 = ((sn) x7Var2.a.get(size3)).b;
                            if (rmVar6 != null) {
                                f(rmVar6).k();
                            }
                        }
                    } else {
                        Iterator it2 = x7Var2.a.iterator();
                        while (it2.hasNext()) {
                            rm rmVar7 = ((sn) it2.next()).b;
                            if (rmVar7 != null) {
                                f(rmVar7).k();
                            }
                        }
                    }
                }
                K(this.s, true);
                HashSet<ci0> hashSet = new HashSet();
                for (int i18 = i; i18 < i3; i18++) {
                    Iterator it3 = ((x7) arrayList3.get(i18)).a.iterator();
                    while (it3.hasNext()) {
                        rm rmVar8 = ((sn) it3.next()).b;
                        if (rmVar8 != null && (viewGroup = rmVar8.I) != null) {
                            hashSet.add(ci0.f(viewGroup, E()));
                        }
                    }
                }
                for (ci0 ci0Var : hashSet) {
                    ci0Var.d = zBooleanValue;
                    ci0Var.g();
                    ci0Var.c();
                }
                for (int i19 = i; i19 < i3; i19++) {
                    x7 x7Var3 = (x7) arrayList3.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue() && x7Var3.r >= 0) {
                        x7Var3.r = -1;
                    }
                    x7Var3.getClass();
                }
                return;
            }
            x7 x7Var4 = (x7) arrayList4.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                aj0Var2 = aj0Var3;
                int i20 = 1;
                ArrayList arrayList11 = this.K;
                int size4 = x7Var4.a.size() - 1;
                while (size4 >= 0) {
                    sn snVar3 = (sn) x7Var4.a.get(size4);
                    int i21 = snVar3.a;
                    if (i21 != i20) {
                        if (i21 != 3) {
                            switch (i21) {
                                case LinkWire.F_DESTROY /* 6 */:
                                    arrayList11.add(snVar3.b);
                                    break;
                                case 8:
                                    rmVar2 = null;
                                    break;
                                case 9:
                                    rmVar2 = snVar3.b;
                                    break;
                                case LinkWire.IN_TAP /* 10 */:
                                    snVar3.i = snVar3.h;
                                    break;
                            }
                        } else {
                            arrayList11.add(snVar3.b);
                        }
                        size4--;
                        i20 = 1;
                    }
                    arrayList11.remove(snVar3.b);
                    size4--;
                    i20 = 1;
                }
            } else {
                ArrayList arrayList12 = this.K;
                int i22 = 0;
                while (i22 < x7Var4.a.size()) {
                    sn snVar4 = (sn) x7Var4.a.get(i22);
                    int i23 = snVar4.a;
                    if (i23 != i7) {
                        if (i23 != 2) {
                            if (i23 == 3 || i23 == 6) {
                                arrayList12.remove(snVar4.b);
                                rm rmVar9 = snVar4.b;
                                if (rmVar9 == rmVar2) {
                                    x7Var4.a.add(i22, new sn(9, rmVar9));
                                    i22++;
                                    aj0Var3 = aj0Var3;
                                    i4 = 1;
                                    rmVar2 = null;
                                }
                                i22 += i4;
                                i7 = i4;
                                aj0Var3 = aj0Var3;
                            } else if (i23 == 7) {
                                i4 = 1;
                            } else if (i23 == 8) {
                                x7Var4.a.add(i22, new sn(9, rmVar2, 0));
                                snVar4.c = true;
                                i22++;
                                rmVar2 = snVar4.b;
                            }
                            aj0Var3 = aj0Var3;
                        } else {
                            rmVar = snVar4.b;
                            int i24 = rmVar.B;
                            int size5 = arrayList12.size() - 1;
                            boolean z3 = false;
                            while (size5 >= 0) {
                                aj0 aj0Var5 = aj0Var3;
                                rm rmVar10 = (rm) arrayList12.get(size5);
                                if (rmVar10.B != i24) {
                                    i24 = i24;
                                } else if (rmVar10 == rmVar) {
                                    i24 = i24;
                                    z3 = true;
                                } else {
                                    if (rmVar10 == rmVar2) {
                                        i5 = 0;
                                        x7Var4.a.add(i22, new sn(9, rmVar10, 0));
                                        i22++;
                                        rmVar2 = null;
                                    } else {
                                        i5 = 0;
                                    }
                                    sn snVar5 = new sn(3, rmVar10, i5);
                                    snVar5.d = snVar4.d;
                                    snVar5.f = snVar4.f;
                                    snVar5.e = snVar4.e;
                                    snVar5.g = snVar4.g;
                                    x7Var4.a.add(i22, snVar5);
                                    arrayList12.remove(rmVar10);
                                    i22++;
                                }
                                size5--;
                                i24 = i24;
                                aj0Var3 = aj0Var5;
                            }
                            aj0Var3 = aj0Var3;
                            if (z3) {
                                x7Var4.a.remove(i22);
                                i22--;
                            } else {
                                i4 = 1;
                                snVar4.a = 1;
                                snVar4.c = true;
                                arrayList12.add(rmVar);
                                i22 += i4;
                                i7 = i4;
                                aj0Var3 = aj0Var3;
                            }
                        }
                        i4 = 1;
                        i22 += i4;
                        i7 = i4;
                        aj0Var3 = aj0Var3;
                    } else {
                        i4 = i7;
                    }
                    rmVar = snVar4.b;
                    arrayList12.add(rmVar);
                    i22 += i4;
                    i7 = i4;
                    aj0Var3 = aj0Var3;
                }
                aj0Var2 = aj0Var3;
            }
            z2 = z2 || x7Var4.g;
            i6++;
            arrayList4 = arrayList;
            aj0Var3 = aj0Var2;
        }
    }

    public final rm B(int i) {
        aj0 aj0Var = this.c;
        for (int size = ((ArrayList) aj0Var.c).size() - 1; size >= 0; size--) {
            rm rmVar = (rm) ((ArrayList) aj0Var.c).get(size);
            if (rmVar != null && rmVar.A == i) {
                return rmVar;
            }
        }
        for (androidx.fragment.app.a aVar : ((HashMap) aj0Var.a).values()) {
            if (aVar != null) {
                rm rmVar2 = aVar.c;
                if (rmVar2.A == i) {
                    return rmVar2;
                }
            }
        }
        return null;
    }

    public final ViewGroup C(rm rmVar) {
        ViewGroup viewGroup = rmVar.I;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rmVar.B > 0 && this.u.b0()) {
            View viewY = this.u.Y(rmVar.B);
            if (viewY instanceof ViewGroup) {
                return (ViewGroup) viewY;
            }
        }
        return null;
    }

    public final dn D() {
        rm rmVar = this.v;
        return rmVar != null ? rmVar.w.D() : this.f25x;
    }

    public final an E() {
        rm rmVar = this.v;
        return rmVar != null ? rmVar.w.E() : this.y;
    }

    public final void F(rm rmVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
        }
        if (rmVar.D) {
            return;
        }
        rmVar.D = true;
        rmVar.N = true ^ rmVar.N;
        X(rmVar);
    }

    public final boolean H() {
        rm rmVar = this.v;
        if (rmVar == null) {
            return true;
        }
        return rmVar.m() && this.v.j().H();
    }

    public final void K(int i, boolean z) {
        tm tmVar;
        if (this.t == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.s) {
            this.s = i;
            aj0 aj0Var = this.c;
            Iterator it = ((ArrayList) aj0Var.c).iterator();
            while (it.hasNext()) {
                androidx.fragment.app.a aVar = (androidx.fragment.app.a) ((HashMap) aj0Var.a).get(((rm) it.next()).j);
                if (aVar != null) {
                    aVar.k();
                }
            }
            for (androidx.fragment.app.a aVar2 : ((HashMap) aj0Var.a).values()) {
                if (aVar2 != null) {
                    aVar2.k();
                    rm rmVar = aVar2.c;
                    if (rmVar.q && !rmVar.o()) {
                        aj0Var.o(aVar2);
                    }
                }
            }
            Y();
            if (this.D && (tmVar = this.t) != null && this.s == 7) {
                tmVar.D.invalidateOptionsMenu();
                this.D = false;
            }
        }
    }

    public final void L() {
        if (this.t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.h = false;
        for (rm rmVar : this.c.l()) {
            if (rmVar != null) {
                rmVar.y.L();
            }
        }
    }

    public final boolean M(int i, int i2) {
        y(false);
        x(true);
        rm rmVar = this.w;
        if (rmVar != null && i < 0 && rmVar.f().N()) {
            return true;
        }
        boolean zO = O(this.I, this.J, i, i2);
        if (zO) {
            this.b = true;
            try {
                Q(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        b0();
        u();
        ((HashMap) this.c.a).values().removeAll(Collections.singleton(null));
        return zO;
    }

    public final boolean N() {
        return M(-1, 0);
    }

    public final boolean O(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        ArrayList arrayList3 = this.d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.d.size() - 1;
            } else {
                int size2 = this.d.size() - 1;
                while (size2 >= 0) {
                    x7 x7Var = (x7) this.d.get(size2);
                    if (i >= 0 && i == x7Var.r) {
                        break;
                    }
                    size2--;
                }
                if (size2 >= 0) {
                    if (z) {
                        while (size2 > 0) {
                            x7 x7Var2 = (x7) this.d.get(size2 - 1);
                            if (i < 0 || i != x7Var2.r) {
                                break;
                            }
                            size2--;
                        }
                    } else if (size2 != this.d.size() - 1) {
                        size2++;
                    }
                    size = size2;
                } else {
                    size = size2;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.d.size() - 1; size3 >= size; size3--) {
            arrayList.add((x7) this.d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void P(rm rmVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
        }
        boolean z = !rmVar.o();
        if (!rmVar.E || z) {
            this.c.q(rmVar);
            if (G(rmVar)) {
                this.D = true;
            }
            rmVar.q = true;
            X(rmVar);
        }
    }

    public final void Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((x7) arrayList.get(i)).o) {
                if (i2 != i) {
                    A(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((x7) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                A(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            A(arrayList, arrayList2, i2, size);
        }
    }

    public final void R(Parcelable parcelable) {
        z4 z4Var;
        int i;
        androidx.fragment.app.a aVar;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.t.A.getClassLoader());
                this.k.put(str.substring(7), bundle2);
            }
        }
        ArrayList<nn> arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.t.A.getClassLoader());
                arrayList.add((nn) bundle.getParcelable("state"));
            }
        }
        aj0 aj0Var = this.c;
        ((HashMap) aj0Var.b).clear();
        for (nn nnVar : arrayList) {
            ((HashMap) aj0Var.b).put(nnVar.g, nnVar);
        }
        kn knVar = (kn) bundle3.getParcelable("state");
        if (knVar == null) {
            return;
        }
        ((HashMap) aj0Var.a).clear();
        Iterator it = knVar.f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            z4Var = this.l;
            if (!zHasNext) {
                break;
            }
            nn nnVarR = aj0Var.r((String) it.next(), null);
            if (nnVarR != null) {
                rm rmVar = (rm) this.L.c.get(nnVarR.g);
                if (rmVar != null) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        rmVar.toString();
                    }
                    aVar = new androidx.fragment.app.a(z4Var, aj0Var, rmVar, nnVarR);
                } else {
                    aVar = new androidx.fragment.app.a(this.l, this.c, this.t.A.getClassLoader(), D(), nnVarR);
                }
                rm rmVar2 = aVar.c;
                rmVar2.w = this;
                if (Log.isLoggable("FragmentManager", 2)) {
                    rmVar2.toString();
                }
                aVar.m(this.t.A.getClassLoader());
                aj0Var.n(aVar);
                aVar.e = this.s;
            }
        }
        ln lnVar = this.L;
        lnVar.getClass();
        for (rm rmVar3 : new ArrayList(lnVar.c.values())) {
            if (((HashMap) aj0Var.a).get(rmVar3.j) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    rmVar3.toString();
                    Objects.toString(knVar.f);
                }
                this.L.c(rmVar3);
                rmVar3.w = this;
                androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(z4Var, aj0Var, rmVar3);
                aVar2.e = 1;
                aVar2.k();
                rmVar3.q = true;
                aVar2.k();
            }
        }
        ArrayList<String> arrayList2 = knVar.g;
        ((ArrayList) aj0Var.c).clear();
        if (arrayList2 != null) {
            for (String str3 : arrayList2) {
                rm rmVarG = aj0Var.g(str3);
                if (rmVarG == null) {
                    throw new IllegalStateException(th0.i("No instantiated fragment for (", str3, ")"));
                }
                if (Log.isLoggable("FragmentManager", 2)) {
                    rmVarG.toString();
                }
                aj0Var.e(rmVarG);
            }
        }
        if (knVar.h != null) {
            this.d = new ArrayList(knVar.h.length);
            int i2 = 0;
            while (true) {
                y7[] y7VarArr = knVar.h;
                if (i2 >= y7VarArr.length) {
                    break;
                }
                y7 y7Var = y7VarArr[i2];
                y7Var.getClass();
                x7 x7Var = new x7(this);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    int[] iArr = y7Var.f;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    sn snVar = new sn();
                    int i5 = i3 + 1;
                    snVar.a = iArr[i3];
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(x7Var);
                        int i6 = iArr[i5];
                    }
                    snVar.h = ct.values()[y7Var.h[i4]];
                    snVar.i = ct.values()[y7Var.i[i4]];
                    int i7 = i3 + 2;
                    snVar.c = iArr[i5] != 0;
                    int i8 = iArr[i7];
                    snVar.d = i8;
                    int i9 = iArr[i3 + 3];
                    snVar.e = i9;
                    int i10 = i3 + 5;
                    int i11 = iArr[i3 + 4];
                    snVar.f = i11;
                    i3 += 6;
                    int i12 = iArr[i10];
                    snVar.g = i12;
                    x7Var.b = i8;
                    x7Var.c = i9;
                    x7Var.d = i11;
                    x7Var.e = i12;
                    x7Var.b(snVar);
                    i4++;
                }
                x7Var.f = y7Var.j;
                x7Var.h = y7Var.k;
                x7Var.g = true;
                x7Var.i = y7Var.m;
                x7Var.j = y7Var.n;
                x7Var.k = y7Var.o;
                x7Var.l = y7Var.p;
                x7Var.m = y7Var.q;
                x7Var.n = y7Var.r;
                x7Var.o = y7Var.s;
                x7Var.r = y7Var.l;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList3 = y7Var.g;
                    if (i13 >= arrayList3.size()) {
                        break;
                    }
                    String str4 = (String) arrayList3.get(i13);
                    if (str4 != null) {
                        ((sn) x7Var.a.get(i13)).b = aj0Var.g(str4);
                    }
                    i13++;
                }
                x7Var.c(1);
                if (Log.isLoggable("FragmentManager", 2)) {
                    x7Var.toString();
                    PrintWriter printWriter = new PrintWriter(new vu());
                    x7Var.e("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(x7Var);
                i2++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = null;
        }
        this.i.set(knVar.i);
        String str5 = knVar.j;
        if (str5 != null) {
            rm rmVarG2 = aj0Var.g(str5);
            this.w = rmVarG2;
            q(rmVarG2);
        }
        ArrayList arrayList4 = knVar.k;
        if (arrayList4 != null) {
            for (int i14 = i; i14 < arrayList4.size(); i14++) {
                this.j.put((String) arrayList4.get(i14), (z7) knVar.l.get(i14));
            }
        }
        this.C = new ArrayDeque(knVar.m);
    }

    public final Bundle S() {
        int i;
        ArrayList arrayList;
        y7[] y7VarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ci0 ci0Var = (ci0) it.next();
            if (ci0Var.e) {
                Log.isLoggable("FragmentManager", 2);
                ci0Var.e = false;
                ci0Var.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((ci0) it2.next()).e();
        }
        y(true);
        this.E = true;
        this.L.h = true;
        aj0 aj0Var = this.c;
        aj0Var.getClass();
        ArrayList arrayList2 = new ArrayList(((HashMap) aj0Var.a).size());
        for (androidx.fragment.app.a aVar : ((HashMap) aj0Var.a).values()) {
            if (aVar != null) {
                aVar.o();
                rm rmVar = aVar.c;
                arrayList2.add(rmVar.j);
                if (Log.isLoggable("FragmentManager", 2)) {
                    rmVar.toString();
                    Objects.toString(rmVar.g);
                }
            }
        }
        aj0 aj0Var2 = this.c;
        aj0Var2.getClass();
        ArrayList<nn> arrayList3 = new ArrayList(((HashMap) aj0Var2.b).values());
        if (arrayList3.isEmpty()) {
            Log.isLoggable("FragmentManager", 2);
        } else {
            aj0 aj0Var3 = this.c;
            synchronized (((ArrayList) aj0Var3.c)) {
                try {
                    if (((ArrayList) aj0Var3.c).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) aj0Var3.c).size());
                        for (rm rmVar2 : (ArrayList) aj0Var3.c) {
                            arrayList.add(rmVar2.j);
                            if (Log.isLoggable("FragmentManager", 2)) {
                                rmVar2.toString();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList4 = this.d;
            if (arrayList4 == null || (size = arrayList4.size()) <= 0) {
                y7VarArr = null;
            } else {
                y7VarArr = new y7[size];
                for (i = 0; i < size; i++) {
                    y7VarArr[i] = new y7((x7) this.d.get(i));
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Objects.toString(this.d.get(i));
                    }
                }
            }
            kn knVar = new kn();
            knVar.j = null;
            ArrayList arrayList5 = new ArrayList();
            knVar.k = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            knVar.l = arrayList6;
            knVar.f = arrayList2;
            knVar.g = arrayList;
            knVar.h = y7VarArr;
            knVar.i = this.i.get();
            rm rmVar3 = this.w;
            if (rmVar3 != null) {
                knVar.j = rmVar3.j;
            }
            arrayList5.addAll(this.j.keySet());
            arrayList6.addAll(this.j.values());
            knVar.m = new ArrayList(this.C);
            bundle.putParcelable("state", knVar);
            for (String str : this.k.keySet()) {
                bundle.putBundle(th0.q("result_", str), (Bundle) this.k.get(str));
            }
            for (nn nnVar : arrayList3) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", nnVar);
                bundle.putBundle("fragment_" + nnVar.g, bundle2);
            }
        }
        return bundle;
    }

    public final void T() {
        synchronized (this.a) {
            try {
                if (this.a.size() == 1) {
                    this.t.B.removeCallbacks(this.M);
                    this.t.B.post(this.M);
                    b0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void U(rm rmVar, boolean z) {
        ViewGroup viewGroupC = C(rmVar);
        if (viewGroupC == null || !(viewGroupC instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupC).setDrawDisappearingViewsLast(!z);
    }

    public final void V(rm rmVar, ct ctVar) {
        if (rmVar.equals(this.c.g(rmVar.j)) && (rmVar.f41x == null || rmVar.w == this)) {
            rmVar.Q = ctVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + rmVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void W(rm rmVar) {
        if (rmVar != null) {
            if (!rmVar.equals(this.c.g(rmVar.j)) || (rmVar.f41x != null && rmVar.w != this)) {
                throw new IllegalArgumentException("Fragment " + rmVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        rm rmVar2 = this.w;
        this.w = rmVar;
        q(rmVar2);
        q(this.w);
    }

    public final void X(rm rmVar) {
        ViewGroup viewGroupC = C(rmVar);
        if (viewGroupC != null) {
            pm pmVar = rmVar.M;
            if ((pmVar == null ? 0 : pmVar.e) + (pmVar == null ? 0 : pmVar.d) + (pmVar == null ? 0 : pmVar.c) + (pmVar == null ? 0 : pmVar.b) > 0) {
                if (viewGroupC.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupC.setTag(R.id.visible_removing_fragment_view_tag, rmVar);
                }
                rm rmVar2 = (rm) viewGroupC.getTag(R.id.visible_removing_fragment_view_tag);
                pm pmVar2 = rmVar.M;
                boolean z = pmVar2 != null ? pmVar2.a : false;
                if (rmVar2.M == null) {
                    return;
                }
                rmVar2.d().a = z;
            }
        }
    }

    public final void Y() {
        for (androidx.fragment.app.a aVar : this.c.j()) {
            rm rmVar = aVar.c;
            if (rmVar.K) {
                if (this.b) {
                    this.H = true;
                } else {
                    rmVar.K = false;
                    aVar.k();
                }
            }
        }
    }

    public final void Z(IllegalStateException illegalStateException) {
        illegalStateException.getMessage();
        PrintWriter printWriter = new PrintWriter(new vu());
        tm tmVar = this.t;
        try {
            if (tmVar != null) {
                tmVar.D.dump("  ", null, printWriter, new String[0]);
            } else {
                v("  ", null, printWriter, new String[0]);
            }
            throw illegalStateException;
        } catch (Exception unused) {
            throw illegalStateException;
        }
    }

    public final androidx.fragment.app.a a(rm rmVar) {
        String str = rmVar.P;
        if (str != null) {
            qn.c(rmVar, str);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            rmVar.toString();
        }
        androidx.fragment.app.a aVarF = f(rmVar);
        rmVar.w = this;
        aj0 aj0Var = this.c;
        aj0Var.n(aVarF);
        if (!rmVar.E) {
            aj0Var.e(rmVar);
            rmVar.q = false;
            if (rmVar.J == null) {
                rmVar.N = false;
            }
            if (G(rmVar)) {
                this.D = true;
            }
        }
        return aVarF;
    }

    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        rm rmVar = this.v;
        if (rmVar == null) {
            tm tmVar = this.t;
            if (tmVar != null) {
                sb.append(tmVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.t;
            } else {
                sb.append("null");
            }
            sb.append("}}");
            return sb.toString();
        }
        sb.append(rmVar.getClass().getSimpleName());
        sb.append("{");
        obj = this.v;
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public final void b(tm tmVar, va0 va0Var, rm rmVar) {
        ln lnVar;
        if (this.t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.t = tmVar;
        this.u = va0Var;
        this.v = rmVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.m;
        if (rmVar != null) {
            copyOnWriteArrayList.add(new en(rmVar));
        } else if (tmVar instanceof mn) {
            copyOnWriteArrayList.add(tmVar);
        }
        if (this.v != null) {
            b0();
        }
        if (tmVar instanceof z20) {
            androidx.activity.b bVarP = tmVar.D.p();
            this.g = bVarP;
            bVarP.a(rmVar != null ? rmVar : tmVar, this.h);
        }
        int i = 0;
        if (rmVar != null) {
            ln lnVar2 = rmVar.w.L;
            HashMap map = lnVar2.d;
            ln lnVar3 = (ln) map.get(rmVar.j);
            if (lnVar3 == null) {
                lnVar3 = new ln(lnVar2.f);
                map.put(rmVar.j, lnVar3);
            }
            this.L = lnVar3;
        } else {
            if (tmVar instanceof xp0) {
                z1 z1Var = new z1(tmVar.D.e(), ln.i, 0);
                String canonicalName = ln.class.getCanonicalName();
                if (canonicalName == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                lnVar = (ln) z1Var.f(ln.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
            } else {
                lnVar = new ln(false);
            }
            this.L = lnVar;
        }
        ln lnVar4 = this.L;
        lnVar4.h = this.E || this.F;
        this.c.d = lnVar4;
        tm tmVar2 = this.t;
        int i2 = 2;
        if ((tmVar2 instanceof xf0) && rmVar == null) {
            uf0 uf0VarB = tmVar2.b();
            uf0VarB.b("android:support:fragments", new mc(i2, this));
            Bundle bundleA = uf0VarB.a("android:support:fragments");
            if (bundleA != null) {
                R(bundleA);
            }
        }
        tm tmVar3 = this.t;
        if (tmVar3 instanceof b2) {
            oc ocVar = tmVar3.D.o;
            String strQ = th0.q("FragmentManager:", rmVar != null ? th0.j(new StringBuilder(), rmVar.j, ":") : "");
            this.z = ocVar.b(th0.h(strQ, "StartActivityForResult"), new y1(), new an(this, i2));
            this.A = ocVar.b(th0.h(strQ, "StartIntentSenderForResult"), new fn(), new an(this, 3));
            this.B = ocVar.b(th0.h(strQ, "RequestPermissions"), new x1(), new an(this, i));
        }
        tm tmVar4 = this.t;
        if (tmVar4 instanceof a30) {
            tmVar4.q0(this.n);
        }
        tm tmVar5 = this.t;
        if (tmVar5 instanceof g30) {
            tmVar5.t0(this.o);
        }
        tm tmVar6 = this.t;
        if (tmVar6 instanceof d30) {
            tmVar6.r0(this.p);
        }
        tm tmVar7 = this.t;
        if (tmVar7 instanceof e30) {
            tmVar7.s0(this.q);
        }
        tm tmVar8 = this.t;
        if ((tmVar8 instanceof dy) && rmVar == null) {
            tmVar8.p0(this.r);
        }
    }

    public final void b0() {
        synchronized (this.a) {
            try {
                if (!this.a.isEmpty()) {
                    bn bnVar = this.h;
                    bnVar.a = true;
                    io ioVar = bnVar.c;
                    if (ioVar != null) {
                        ioVar.a();
                    }
                    return;
                }
                bn bnVar2 = this.h;
                ArrayList arrayList = this.d;
                bnVar2.a = arrayList != null && arrayList.size() > 0 && J(this.v);
                io ioVar2 = bnVar2.c;
                if (ioVar2 != null) {
                    ioVar2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(rm rmVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
        }
        if (rmVar.E) {
            rmVar.E = false;
            if (rmVar.p) {
                return;
            }
            this.c.e(rmVar);
            if (Log.isLoggable("FragmentManager", 2)) {
                rmVar.toString();
            }
            if (G(rmVar)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        Iterator it = this.c.j().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((androidx.fragment.app.a) it.next()).c.I;
            if (viewGroup != null) {
                hashSet.add(ci0.f(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final androidx.fragment.app.a f(rm rmVar) {
        String str = rmVar.j;
        aj0 aj0Var = this.c;
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) ((HashMap) aj0Var.a).get(str);
        if (aVar != null) {
            return aVar;
        }
        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(this.l, aj0Var, rmVar);
        aVar2.m(this.t.A.getClassLoader());
        aVar2.e = this.s;
        return aVar2;
    }

    public final void g(rm rmVar) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(rmVar);
        }
        if (rmVar.E) {
            return;
        }
        rmVar.E = true;
        if (rmVar.p) {
            if (Log.isLoggable("FragmentManager", 2)) {
                rmVar.toString();
            }
            this.c.q(rmVar);
            if (G(rmVar)) {
                this.D = true;
            }
            X(rmVar);
        }
    }

    public final void h(boolean z, Configuration configuration) {
        if (z && (this.t instanceof a30)) {
            Z(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null) {
                rmVar.onConfigurationChanged(configuration);
                if (z) {
                    rmVar.y.h(true, configuration);
                }
            }
        }
    }

    public final boolean i() {
        if (this.s < 1) {
            return false;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && !rmVar.D && rmVar.y.i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && I(rmVar) && !rmVar.D && rmVar.y.j()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(rmVar);
                z = true;
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                rm rmVar2 = (rm) this.e.get(i);
                if (arrayList == null || !arrayList.contains(rmVar2)) {
                    rmVar2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[LOOP:2: B:17:0x0058->B:19:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9 A[LOOP:3: B:38:0x00c3->B:40:0x00c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:62:0x0158  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public final void k() {
        boolean zIsChangingConfigurations;
        tm tmVar;
        tm tmVar2;
        tm tmVar3;
        tm tmVar4;
        tm tmVar5;
        z1 z1Var;
        oc ocVar;
        String str;
        HashMap map;
        Bundle bundle;
        oc ocVar2;
        String str2;
        HashMap map2;
        Bundle bundle2;
        oc ocVar3;
        String str3;
        HashMap map3;
        Bundle bundle3;
        Integer num;
        Integer num2;
        Integer num3;
        Iterator it;
        Iterator it2;
        this.G = true;
        y(true);
        Iterator it3 = e().iterator();
        while (it3.hasNext()) {
            ((ci0) it3.next()).e();
        }
        tm tmVar6 = this.t;
        boolean z = tmVar6 instanceof xp0;
        aj0 aj0Var = this.c;
        if (!z) {
            Context context = tmVar6.A;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            } else {
                it2 = this.j.values().iterator();
                while (it2.hasNext()) {
                    for (String str4 : ((z7) it2.next()).f) {
                        ln lnVar = (ln) aj0Var.d;
                        lnVar.getClass();
                        Log.isLoggable("FragmentManager", 3);
                        lnVar.b(str4);
                    }
                }
            }
            t(-1);
            tmVar = this.t;
            if (tmVar instanceof g30) {
                tmVar.y0(this.o);
            }
            tmVar2 = this.t;
            if (tmVar2 instanceof a30) {
                tmVar2.v0(this.n);
            }
            tmVar3 = this.t;
            if (tmVar3 instanceof d30) {
                tmVar3.w0(this.p);
            }
            tmVar4 = this.t;
            if (tmVar4 instanceof e30) {
                tmVar4.x0(this.q);
            }
            tmVar5 = this.t;
            if (tmVar5 instanceof dy) {
                tmVar5.u0(this.r);
            }
            this.t = null;
            this.u = null;
            this.v = null;
            if (this.g != null) {
                it = this.h.b.iterator();
                while (it.hasNext()) {
                    ((ca) it.next()).cancel();
                }
                this.g = null;
            }
            z1Var = this.z;
            if (z1Var != null) {
                ocVar = (oc) z1Var.i;
                str = (String) z1Var.g;
                if (!ocVar.d.contains(str) && (num3 = (Integer) ocVar.b.remove(str)) != null) {
                    ocVar.a.remove(num3);
                }
                ocVar.e.remove(str);
                map = ocVar.f;
                if (map.containsKey(str)) {
                    Objects.toString(map.get(str));
                    map.remove(str);
                }
                bundle = ocVar.g;
                if (bundle.containsKey(str)) {
                    Objects.toString(bundle.getParcelable(str));
                    bundle.remove(str);
                }
                th0.n(ocVar.c.get(str));
                z1 z1Var2 = this.A;
                ocVar2 = (oc) z1Var2.i;
                str2 = (String) z1Var2.g;
                if (!ocVar2.d.contains(str2) && (num2 = (Integer) ocVar2.b.remove(str2)) != null) {
                    ocVar2.a.remove(num2);
                }
                ocVar2.e.remove(str2);
                map2 = ocVar2.f;
                if (map2.containsKey(str2)) {
                    Objects.toString(map2.get(str2));
                    map2.remove(str2);
                }
                bundle2 = ocVar2.g;
                if (bundle2.containsKey(str2)) {
                    Objects.toString(bundle2.getParcelable(str2));
                    bundle2.remove(str2);
                }
                th0.n(ocVar2.c.get(str2));
                z1 z1Var3 = this.B;
                ocVar3 = (oc) z1Var3.i;
                str3 = (String) z1Var3.g;
                if (!ocVar3.d.contains(str3) && (num = (Integer) ocVar3.b.remove(str3)) != null) {
                    ocVar3.a.remove(num);
                }
                ocVar3.e.remove(str3);
                map3 = ocVar3.f;
                if (map3.containsKey(str3)) {
                    Objects.toString(map3.get(str3));
                    map3.remove(str3);
                }
                bundle3 = ocVar3.g;
                if (bundle3.containsKey(str3)) {
                    Objects.toString(bundle3.getParcelable(str3));
                    bundle3.remove(str3);
                }
                th0.n(ocVar3.c.get(str3));
            }
        }
        zIsChangingConfigurations = ((ln) aj0Var.d).g;
        if (zIsChangingConfigurations) {
            it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                while (r1.hasNext()) {
                    ln lnVar2 = (ln) aj0Var.d;
                    lnVar2.getClass();
                    Log.isLoggable("FragmentManager", 3);
                    lnVar2.b(str4);
                }
            }
        }
        t(-1);
        tmVar = this.t;
        if (tmVar instanceof g30) {
            tmVar.y0(this.o);
        }
        tmVar2 = this.t;
        if (tmVar2 instanceof a30) {
            tmVar2.v0(this.n);
        }
        tmVar3 = this.t;
        if (tmVar3 instanceof d30) {
            tmVar3.w0(this.p);
        }
        tmVar4 = this.t;
        if (tmVar4 instanceof e30) {
            tmVar4.x0(this.q);
        }
        tmVar5 = this.t;
        if (tmVar5 instanceof dy) {
            tmVar5.u0(this.r);
        }
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.g != null) {
            it = this.h.b.iterator();
            while (it.hasNext()) {
                ((ca) it.next()).cancel();
            }
            this.g = null;
        }
        z1Var = this.z;
        if (z1Var != null) {
            ocVar = (oc) z1Var.i;
            str = (String) z1Var.g;
            if (!ocVar.d.contains(str)) {
                ocVar.a.remove(num3);
            }
            ocVar.e.remove(str);
            map = ocVar.f;
            if (map.containsKey(str)) {
                Objects.toString(map.get(str));
                map.remove(str);
            }
            bundle = ocVar.g;
            if (bundle.containsKey(str)) {
                Objects.toString(bundle.getParcelable(str));
                bundle.remove(str);
            }
            th0.n(ocVar.c.get(str));
            z1 z1Var4 = this.A;
            ocVar2 = (oc) z1Var4.i;
            str2 = (String) z1Var4.g;
            if (!ocVar2.d.contains(str2)) {
                ocVar2.a.remove(num2);
            }
            ocVar2.e.remove(str2);
            map2 = ocVar2.f;
            if (map2.containsKey(str2)) {
                Objects.toString(map2.get(str2));
                map2.remove(str2);
            }
            bundle2 = ocVar2.g;
            if (bundle2.containsKey(str2)) {
                Objects.toString(bundle2.getParcelable(str2));
                bundle2.remove(str2);
            }
            th0.n(ocVar2.c.get(str2));
            z1 z1Var5 = this.B;
            ocVar3 = (oc) z1Var5.i;
            str3 = (String) z1Var5.g;
            if (!ocVar3.d.contains(str3)) {
                ocVar3.a.remove(num);
            }
            ocVar3.e.remove(str3);
            map3 = ocVar3.f;
            if (map3.containsKey(str3)) {
                Objects.toString(map3.get(str3));
                map3.remove(str3);
            }
            bundle3 = ocVar3.g;
            if (bundle3.containsKey(str3)) {
                Objects.toString(bundle3.getParcelable(str3));
                bundle3.remove(str3);
            }
            th0.n(ocVar3.c.get(str3));
        }
    }

    public final void l(boolean z) {
        if (z && (this.t instanceof g30)) {
            Z(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null) {
                rmVar.onLowMemory();
                if (z) {
                    rmVar.y.l(true);
                }
            }
        }
    }

    public final void m(boolean z, boolean z2) {
        if (z2 && (this.t instanceof d30)) {
            Z(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && z2) {
                rmVar.y.m(z, true);
            }
        }
    }

    public final void n() {
        for (rm rmVar : this.c.k()) {
            if (rmVar != null) {
                rmVar.n();
                rmVar.y.n();
            }
        }
    }

    public final boolean o() {
        if (this.s < 1) {
            return false;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && !rmVar.D && rmVar.y.o()) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        if (this.s < 1) {
            return;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && !rmVar.D) {
                rmVar.y.p();
            }
        }
    }

    public final void q(rm rmVar) {
        if (rmVar != null) {
            if (rmVar.equals(this.c.g(rmVar.j))) {
                rmVar.w.getClass();
                boolean zJ = J(rmVar);
                Boolean bool = rmVar.o;
                if (bool == null || bool.booleanValue() != zJ) {
                    rmVar.o = Boolean.valueOf(zJ);
                    jn jnVar = rmVar.y;
                    jnVar.b0();
                    jnVar.q(jnVar.w);
                }
            }
        }
    }

    public final void r(boolean z, boolean z2) {
        if (z2 && (this.t instanceof e30)) {
            Z(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (rm rmVar : this.c.l()) {
            if (rmVar != null && z2) {
                rmVar.y.r(z, true);
            }
        }
    }

    public final boolean s() {
        boolean z = false;
        if (this.s >= 1) {
            for (rm rmVar : this.c.l()) {
                if (rmVar != null && I(rmVar) && !rmVar.D && rmVar.y.s()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void t(int i) {
        try {
            this.b = true;
            for (androidx.fragment.app.a aVar : ((HashMap) this.c.a).values()) {
                if (aVar != null) {
                    aVar.e = i;
                }
            }
            K(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((ci0) it.next()).e();
            }
            this.b = false;
            y(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            Y();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String strH = th0.h(str, "    ");
        aj0 aj0Var = this.c;
        aj0Var.getClass();
        String str3 = str + "    ";
        if (!((HashMap) aj0Var.a).isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (androidx.fragment.app.a aVar : ((HashMap) aj0Var.a).values()) {
                printWriter.print(str);
                if (aVar != null) {
                    rm rmVar = aVar.c;
                    printWriter.println(rmVar);
                    rmVar.getClass();
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(rmVar.A));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(rmVar.B));
                    printWriter.print(" mTag=");
                    printWriter.println(rmVar.C);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(rmVar.f);
                    printWriter.print(" mWho=");
                    printWriter.print(rmVar.j);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(rmVar.v);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(rmVar.p);
                    printWriter.print(" mRemoving=");
                    printWriter.print(rmVar.q);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(rmVar.r);
                    printWriter.print(" mInLayout=");
                    printWriter.println(rmVar.s);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(rmVar.D);
                    printWriter.print(" mDetached=");
                    printWriter.print(rmVar.E);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(rmVar.G);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(rmVar.F);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(rmVar.L);
                    if (rmVar.w != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(rmVar.w);
                    }
                    if (rmVar.f41x != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(rmVar.f41x);
                    }
                    if (rmVar.z != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(rmVar.z);
                    }
                    if (rmVar.k != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(rmVar.k);
                    }
                    if (rmVar.g != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(rmVar.g);
                    }
                    if (rmVar.h != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(rmVar.h);
                    }
                    if (rmVar.i != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(rmVar.i);
                    }
                    Object objG = rmVar.l;
                    if (objG == null) {
                        jn jnVar = rmVar.w;
                        objG = (jnVar == null || (str2 = rmVar.m) == null) ? null : jnVar.c.g(str2);
                    }
                    if (objG != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(objG);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(rmVar.n);
                    }
                    printWriter.print(str3);
                    printWriter.print("mPopDirection=");
                    pm pmVar = rmVar.M;
                    printWriter.println(pmVar == null ? false : pmVar.a);
                    pm pmVar2 = rmVar.M;
                    if (pmVar2 != null && pmVar2.b != 0) {
                        printWriter.print(str3);
                        printWriter.print("getEnterAnim=");
                        pm pmVar3 = rmVar.M;
                        printWriter.println(pmVar3 == null ? 0 : pmVar3.b);
                    }
                    pm pmVar4 = rmVar.M;
                    if (pmVar4 != null && pmVar4.c != 0) {
                        printWriter.print(str3);
                        printWriter.print("getExitAnim=");
                        pm pmVar5 = rmVar.M;
                        printWriter.println(pmVar5 == null ? 0 : pmVar5.c);
                    }
                    pm pmVar6 = rmVar.M;
                    if (pmVar6 != null && pmVar6.d != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopEnterAnim=");
                        pm pmVar7 = rmVar.M;
                        printWriter.println(pmVar7 == null ? 0 : pmVar7.d);
                    }
                    pm pmVar8 = rmVar.M;
                    if (pmVar8 != null && pmVar8.e != 0) {
                        printWriter.print(str3);
                        printWriter.print("getPopExitAnim=");
                        pm pmVar9 = rmVar.M;
                        printWriter.println(pmVar9 == null ? 0 : pmVar9.e);
                    }
                    if (rmVar.I != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(rmVar.I);
                    }
                    if (rmVar.J != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(rmVar.J);
                    }
                    if (rmVar.g() != null) {
                        va0.K(rmVar).p0(str3, fileDescriptor, printWriter, strArr);
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + rmVar.y + ":");
                    rmVar.y.v(th0.h(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = ((ArrayList) aj0Var.c).size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size3; i++) {
                rm rmVar2 = (rm) ((ArrayList) aj0Var.c).get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(rmVar2.toString());
            }
        }
        ArrayList arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size2; i2++) {
                rm rmVar3 = (rm) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(rmVar3.toString());
            }
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size; i3++) {
                x7 x7Var = (x7) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(x7Var.toString());
                x7Var.e(strH, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            try {
                int size4 = this.a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (hn) this.a.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(hn hnVar, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.E || this.F) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            try {
                if (this.t != null) {
                    this.a.add(hnVar);
                    T();
                } else if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x(boolean z) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.t == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.t.B.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && (this.E || this.F)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z) {
        x(z);
        boolean z2 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    break;
                }
                try {
                    int size = this.a.size();
                    boolean zA = false;
                    for (int i = 0; i < size; i++) {
                        zA |= ((hn) this.a.get(i)).a(arrayList, arrayList2);
                    }
                    this.a.clear();
                    this.t.B.removeCallbacks(this.M);
                    if (!zA) {
                        break;
                    }
                    z2 = true;
                    this.b = true;
                    try {
                        Q(this.I, this.J);
                        d();
                    } catch (Throwable th) {
                        d();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.a.clear();
                    this.t.B.removeCallbacks(this.M);
                    throw th2;
                }
            }
        }
        b0();
        u();
        ((HashMap) this.c.a).values().removeAll(Collections.singleton(null));
        return z2;
    }

    public final void z(hn hnVar, boolean z) {
        if (z && (this.t == null || this.G)) {
            return;
        }
        x(z);
        if (hnVar.a(this.I, this.J)) {
            this.b = true;
            try {
                Q(this.I, this.J);
                d();
            } catch (Throwable th) {
                d();
                throw th;
            }
        }
        b0();
        u();
        ((HashMap) this.c.a).values().removeAll(Collections.singleton(null));
    }
}
