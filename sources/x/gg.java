package x;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class gg extends ci0 {
    public static void i(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                i(arrayList, childAt);
            }
        }
    }

    public static void j(e7 e7Var, View view) {
        WeakHashMap weakHashMap = lp0.a;
        String strF = cp0.f(view);
        if (strF != null) {
            e7Var.put(strF, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    j(e7Var, childAt);
                }
            }
        }
    }

    public static void k(e7 e7Var, Collection collection) {
        Iterator it = ((z6) e7Var.entrySet()).iterator();
        while (true) {
            c7 c7Var = (c7) it;
            if (!c7Var.hasNext()) {
                return;
            }
            c7Var.next();
            View view = (View) c7Var.getValue();
            WeakHashMap weakHashMap = lp0.a;
            if (!collection.contains(cp0.f(view))) {
                c7Var.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:168:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:170:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:173:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:174:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:237:0x0659  */
    /* JADX WARN: Code duplicated, block: B:250:0x0691  */
    /* JADX WARN: Code duplicated, block: B:254:0x069d  */
    /* JADX WARN: Code duplicated, block: B:255:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:258:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:261:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:266:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:270:0x0706  */
    /* JADX WARN: Code duplicated, block: B:272:0x070d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x0729  */
    /* JADX WARN: Code duplicated, block: B:279:0x0730  */
    /* JADX WARN: Code duplicated, block: B:281:0x074a  */
    /* JADX WARN: Code duplicated, block: B:286:0x0764 A[LOOP:7: B:284:0x075e->B:286:0x0764, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:289:0x077e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:323:0x0678 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0674 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x068a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x0716 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x0700 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x070f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    @Override // x.ci0
    public final void b(ArrayList arrayList, boolean z) {
        ArrayList<eg> arrayList2;
        HashMap map;
        bi0 bi0Var;
        boolean z2;
        bi0 bi0Var2;
        String str;
        bi0 bi0Var3;
        Object obj;
        View view;
        View view2;
        Rect rect;
        e7 e7Var;
        View view3;
        Rect rect2;
        ao aoVar;
        HashMap map2;
        ArrayList<String> arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList<String> arrayList6;
        int i;
        View view4;
        boolean zContainsValue;
        Context context;
        ArrayList<eg> arrayList7;
        boolean z3;
        bi0 bi0Var4;
        rm rmVar;
        View view5;
        Animation animation;
        vm vmVarH;
        Animator animator;
        bi0 bi0Var5;
        rm rmVar2;
        boolean z4;
        ArrayList arrayList8;
        boolean z5 = z;
        Iterator it = arrayList.iterator();
        bi0 bi0Var6 = null;
        bi0 bi0Var7 = null;
        while (it.hasNext()) {
            bi0 bi0Var8 = (bi0) it.next();
            int iC = th0.c(bi0Var8.c.J);
            int iU = th0.u(bi0Var8.a);
            if (iU != 0) {
                if (iU != 1) {
                    if (iU == 2 || iU == 3) {
                    }
                } else if (iC != 2) {
                    bi0Var7 = bi0Var8;
                }
            }
            if (iC == 2 && bi0Var6 == null) {
                bi0Var6 = bi0Var8;
            }
        }
        String str2 = "FragmentManager";
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString(bi0Var6);
            Objects.toString(bi0Var7);
        }
        ArrayList arrayList9 = new ArrayList();
        ArrayList<fg> arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList(arrayList);
        rm rmVar3 = ((bi0) arrayList.get(arrayList.size() - 1)).c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            pm pmVar = ((bi0) it2.next()).c.M;
            pm pmVar2 = rmVar3.M;
            pmVar.b = pmVar2.b;
            pmVar.c = pmVar2.c;
            pmVar.d = pmVar2.d;
            pmVar.e = pmVar2.e;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            boolean z6 = false;
            if (!it3.hasNext()) {
                break;
            }
            bi0 bi0Var9 = (bi0) it3.next();
            ea eaVar = new ea();
            bi0Var9.d();
            HashSet hashSet = bi0Var9.e;
            hashSet.add(eaVar);
            eg egVar = new eg(bi0Var9, eaVar);
            egVar.d = false;
            egVar.c = z5;
            arrayList9.add(egVar);
            ea eaVar2 = new ea();
            bi0Var9.d();
            hashSet.add(eaVar2);
            if (z5) {
                if (bi0Var9 == bi0Var6) {
                    z6 = true;
                }
            } else if (bi0Var9 == bi0Var7) {
                z6 = true;
            }
            arrayList10.add(new fg(bi0Var9, eaVar2, z5, z6));
            bi0Var9.d.add(new z9(this, arrayList11, bi0Var9, 3));
        }
        HashMap map3 = new HashMap();
        Iterator it4 = arrayList10.iterator();
        ao aoVar2 = null;
        while (it4.hasNext()) {
            fg fgVar = (fg) it4.next();
            if (!fgVar.e()) {
                Object obj2 = fgVar.c;
                ao aoVarH = fgVar.h(obj2);
                Object obj3 = fgVar.e;
                ao aoVarH2 = fgVar.h(obj3);
                Iterator it5 = it4;
                ArrayList arrayList12 = arrayList11;
                if (aoVarH != null && aoVarH2 != null && aoVarH != aoVarH2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((bi0) fgVar.a).c + " returned Transition " + obj2 + " which uses a different Transition  type than its shared element transition " + obj3);
                }
                if (aoVarH == null) {
                    aoVarH = aoVarH2;
                }
                if (aoVar2 == null) {
                    aoVar2 = aoVarH;
                } else if (aoVarH != null && aoVar2 != aoVarH) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + ((bi0) fgVar.a).c + " returned Transition " + obj2 + " which uses a different Transition  type than other Fragments.");
                }
                it4 = it5;
                arrayList11 = arrayList12;
            }
        }
        ArrayList arrayList13 = arrayList11;
        ViewGroup viewGroup = this.a;
        if (aoVar2 == null) {
            for (fg fgVar2 : arrayList10) {
                map3.put((bi0) fgVar2.a, Boolean.FALSE);
                fgVar2.b();
            }
            bi0Var = bi0Var7;
            map = map3;
            arrayList2 = arrayList9;
        } else {
            View view6 = new View(viewGroup.getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList14 = new ArrayList();
            ArrayList arrayList15 = new ArrayList();
            e7 e7Var2 = new e7(0);
            Iterator it6 = arrayList10.iterator();
            ArrayList arrayList16 = arrayList10;
            arrayList2 = arrayList9;
            boolean z7 = false;
            View view7 = null;
            Object objR = null;
            while (it6.hasNext()) {
                View view8 = view7;
                Object obj4 = ((fg) it6.next()).e;
                if (obj4 == null || bi0Var6 == null || bi0Var7 == null) {
                    e7Var = e7Var2;
                    view3 = view6;
                    rect2 = rect3;
                    arrayList16 = arrayList16;
                    arrayList13 = arrayList13;
                    aoVar = aoVar2;
                    arrayList14 = arrayList14;
                    map2 = map3;
                    arrayList15 = arrayList15;
                    view7 = view8;
                    z7 = z7;
                } else {
                    objR = aoVar2.r(aoVar2.f(obj4));
                    rm rmVar4 = bi0Var7.c;
                    boolean z8 = z7;
                    pm pmVar3 = rmVar4.M;
                    if (pmVar3 == null || (arrayList3 = pmVar3.g) == null) {
                        arrayList3 = new ArrayList();
                    }
                    rm rmVar5 = bi0Var6.c;
                    HashMap map4 = map3;
                    pm pmVar4 = rmVar5.M;
                    if (pmVar4 == null || (arrayList4 = pmVar4.g) == null) {
                        arrayList4 = new ArrayList();
                    }
                    view3 = view6;
                    pm pmVar5 = rmVar5.M;
                    if (pmVar5 == null || (arrayList5 = pmVar5.h) == null) {
                        arrayList5 = new ArrayList();
                    }
                    ao aoVar3 = aoVar2;
                    rect2 = rect3;
                    int i2 = 0;
                    while (i2 < arrayList5.size()) {
                        int iIndexOf = arrayList3.indexOf(arrayList5.get(i2));
                        ArrayList arrayList17 = arrayList5;
                        if (iIndexOf != -1) {
                            arrayList3.set(iIndexOf, (String) arrayList4.get(i2));
                        }
                        i2++;
                        arrayList5 = arrayList17;
                    }
                    pm pmVar6 = rmVar4.M;
                    if (pmVar6 == null || (arrayList6 = pmVar6.h) == null) {
                        arrayList6 = new ArrayList();
                    }
                    int i3 = 0;
                    for (int size = arrayList3.size(); i3 < size; size = size) {
                        e7Var2.put((String) arrayList3.get(i3), (String) arrayList6.get(i3));
                        i3++;
                    }
                    if (Log.isLoggable("FragmentManager", 2)) {
                        for (String str3 : arrayList6) {
                        }
                        for (String str4 : arrayList3) {
                        }
                    }
                    e7 e7Var3 = new e7(0);
                    j(e7Var3, rmVar5.J);
                    e7Var3.l(arrayList3);
                    e7Var2.l(e7Var3.keySet());
                    e7 e7Var4 = new e7(0);
                    j(e7Var4, rmVar4.J);
                    e7Var4.l(arrayList6);
                    e7Var4.l(e7Var2.values());
                    yn ynVar = tn.a;
                    for (int i4 = e7Var2.h - 1; i4 >= 0; i4--) {
                        if (!e7Var4.containsKey((String) e7Var2.i(i4))) {
                            e7Var2.g(i4);
                        }
                    }
                    k(e7Var3, e7Var2.keySet());
                    k(e7Var4, e7Var2.values());
                    if (e7Var2.isEmpty()) {
                        arrayList14.clear();
                        arrayList15.clear();
                        e7Var = e7Var2;
                        arrayList15 = arrayList15;
                        arrayList14 = arrayList14;
                        arrayList16 = arrayList16;
                        arrayList13 = arrayList13;
                        aoVar = aoVar3;
                        view7 = view8;
                        z7 = z8;
                        view3 = view3;
                        map2 = map4;
                        objR = null;
                    } else {
                        i30.a(viewGroup, new dg(bi0Var7, bi0Var6, z5, e7Var4));
                        arrayList14.addAll(e7Var3.values());
                        if (arrayList3.isEmpty()) {
                            aoVar = aoVar3;
                            i = 0;
                        } else {
                            i = 0;
                            View view9 = (View) e7Var3.get((String) arrayList3.get(0));
                            aoVar = aoVar3;
                            aoVar.m(view9, objR);
                            view8 = view9;
                        }
                        arrayList15.addAll(e7Var4.values());
                        if (arrayList6.isEmpty() || (view4 = (View) e7Var4.get((String) arrayList6.get(i))) == null) {
                            e7Var = e7Var2;
                            z7 = z8;
                        } else {
                            e7Var = e7Var2;
                            i30.a(viewGroup, new pa(this, aoVar, view4, rect2, 1));
                            z7 = true;
                        }
                        aoVar.p(objR, view3, arrayList14);
                        aoVar.l(objR, null, null, objR, arrayList15);
                        Boolean bool = Boolean.TRUE;
                        map2 = map4;
                        map2.put(bi0Var6, bool);
                        map2.put(bi0Var7, bool);
                        view7 = view8;
                    }
                }
                arrayList13 = arrayList13;
                arrayList14 = arrayList14;
                arrayList15 = arrayList15;
                rect3 = rect2;
                arrayList16 = arrayList16;
                z5 = z;
                map3 = map2;
                aoVar2 = aoVar;
                view6 = view3;
                e7Var2 = e7Var;
            }
            boolean z9 = z7;
            e7 e7Var5 = e7Var2;
            View view10 = view7;
            View view11 = view6;
            Rect rect4 = rect3;
            ArrayList arrayList18 = arrayList16;
            ArrayList arrayList19 = arrayList13;
            ao aoVar4 = aoVar2;
            ArrayList<View> arrayList20 = arrayList14;
            map = map3;
            ArrayList<View> arrayList21 = arrayList15;
            ArrayList arrayList22 = new ArrayList();
            Iterator it7 = arrayList18.iterator();
            Object objJ = null;
            Object objJ2 = null;
            while (true) {
                str2 = str2;
                if (!it7.hasNext()) {
                    break;
                }
                fg fgVar3 = (fg) it7.next();
                if (fgVar3.e()) {
                    map.put((bi0) fgVar3.a, Boolean.FALSE);
                    fgVar3.b();
                    it7 = it7;
                } else {
                    Iterator it8 = it7;
                    Object objF = aoVar4.f(fgVar3.c);
                    bi0 bi0Var10 = (bi0) fgVar3.a;
                    boolean z10 = objR != null && (bi0Var10 == bi0Var6 || bi0Var10 == bi0Var7);
                    if (objF == null) {
                        if (!z10) {
                            map.put(bi0Var10, Boolean.FALSE);
                            fgVar3.b();
                        }
                        view = view11;
                        arrayList19 = arrayList19;
                        bi0Var3 = bi0Var7;
                        obj = objR;
                        view2 = view10;
                        rect = rect4;
                    } else {
                        bi0Var3 = bi0Var7;
                        ArrayList arrayList23 = new ArrayList();
                        obj = objR;
                        i(arrayList23, bi0Var10.c.J);
                        if (z10) {
                            if (bi0Var10 == bi0Var6) {
                                arrayList23.removeAll(arrayList20);
                            } else {
                                arrayList23.removeAll(arrayList21);
                            }
                        }
                        if (arrayList23.isEmpty()) {
                            aoVar4.a(view11, objF);
                            view = view11;
                        } else {
                            aoVar4.b(objF, arrayList23);
                            aoVar4.l(objF, objF, arrayList23, null, null);
                            view = view11;
                            if (bi0Var10.a == 3) {
                                arrayList19.remove(bi0Var10);
                                ArrayList arrayList24 = new ArrayList(arrayList23);
                                rm rmVar6 = bi0Var10.c;
                                arrayList24.remove(rmVar6.J);
                                aoVar4.k(objF, rmVar6.J, arrayList24);
                                i30.a(viewGroup, new g1(this, 4, arrayList23));
                            }
                            if (bi0Var10.a == 2) {
                                arrayList22.addAll(arrayList23);
                                rect = rect4;
                                if (z9) {
                                    aoVar4.n(objF, rect);
                                }
                                view2 = view10;
                            } else {
                                view2 = view10;
                                rect = rect4;
                                aoVar4.m(view2, objF);
                            }
                            map.put(bi0Var10, Boolean.TRUE);
                            if (fgVar3.d) {
                                objJ = aoVar4.j(objJ, objF);
                            } else {
                                objJ2 = aoVar4.j(objJ2, objF);
                            }
                        }
                        if (bi0Var10.a == 2) {
                            arrayList22.addAll(arrayList23);
                            rect = rect4;
                            if (z9) {
                                aoVar4.n(objF, rect);
                            }
                            view2 = view10;
                        } else {
                            view2 = view10;
                            rect = rect4;
                            aoVar4.m(view2, objF);
                        }
                        map.put(bi0Var10, Boolean.TRUE);
                        if (fgVar3.d) {
                            objJ = aoVar4.j(objJ, objF);
                        } else {
                            objJ2 = aoVar4.j(objJ2, objF);
                        }
                    }
                    it7 = it8;
                    rect4 = rect;
                    view10 = view2;
                    arrayList19 = arrayList19;
                    view11 = view;
                    bi0Var7 = bi0Var3;
                    objR = obj;
                }
            }
            arrayList13 = arrayList19;
            bi0Var = bi0Var7;
            Object objI = aoVar4.i(objJ, objJ2, objR);
            if (objI != null) {
                Iterator it9 = arrayList18.iterator();
                while (it9.hasNext()) {
                    fg fgVar4 = (fg) it9.next();
                    if (!fgVar4.e()) {
                        bi0 bi0Var11 = (bi0) fgVar4.a;
                        bi0Var = bi0Var;
                        boolean z11 = objR != null && (bi0Var11 == bi0Var6 || bi0Var11 == bi0Var);
                        if (fgVar4.c != null || z11) {
                            WeakHashMap weakHashMap = lp0.a;
                            if (viewGroup.isLaidOut()) {
                                str = str2;
                                rm rmVar7 = ((bi0) fgVar4.a).c;
                                it9 = it9;
                                bi0Var = bi0Var;
                                aoVar4.o(objI, (ea) fgVar4.b, new z9(this, fgVar4, bi0Var11, 4));
                            } else {
                                str = str2;
                                if (Log.isLoggable(str, 2)) {
                                    Objects.toString(viewGroup);
                                    Objects.toString(bi0Var11);
                                }
                                fgVar4.b();
                            }
                            it9 = it9;
                            str2 = str;
                        } else {
                            str = str2;
                        }
                        it9 = it9;
                        str2 = str;
                    }
                }
                str2 = str2;
                WeakHashMap weakHashMap2 = lp0.a;
                if (viewGroup.isLaidOut()) {
                    tn.a(arrayList22, 4);
                    ArrayList arrayList25 = new ArrayList();
                    int size2 = arrayList21.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        View view12 = (View) arrayList21.get(i5);
                        WeakHashMap weakHashMap3 = lp0.a;
                        arrayList25.add(cp0.f(view12));
                        cp0.m(view12, null);
                    }
                    if (Log.isLoggable(str2, 2)) {
                        for (View view13 : arrayList20) {
                            Objects.toString(view13);
                            cp0.f(view13);
                        }
                        for (View view14 : arrayList21) {
                            Objects.toString(view14);
                            cp0.f(view14);
                        }
                    }
                    aoVar4.c(viewGroup, objI);
                    int size3 = arrayList21.size();
                    ArrayList arrayList26 = new ArrayList();
                    int i6 = 0;
                    while (i6 < size3) {
                        View view15 = (View) arrayList20.get(i6);
                        WeakHashMap weakHashMap4 = lp0.a;
                        String strF = cp0.f(view15);
                        arrayList26.add(strF);
                        if (strF == null) {
                            bi0Var2 = bi0Var6;
                        } else {
                            bi0Var2 = bi0Var6;
                            cp0.m(view15, null);
                            e7 e7Var6 = e7Var5;
                            String str5 = (String) e7Var6.get(strF);
                            e7Var5 = e7Var6;
                            for (int i7 = 0; i7 < size3; i7++) {
                                if (str5.equals(arrayList25.get(i7))) {
                                    cp0.m((View) arrayList21.get(i7), strF);
                                    break;
                                }
                            }
                        }
                        i6++;
                        bi0Var6 = bi0Var2;
                    }
                    bi0Var6 = bi0Var6;
                    i30.a(viewGroup, new zn(size3, arrayList21, arrayList25, arrayList20, arrayList26));
                    z2 = false;
                    tn.a(arrayList22, 0);
                    aoVar4.q(objR, arrayList20, arrayList21);
                }
                zContainsValue = map.containsValue(Boolean.TRUE);
                context = viewGroup.getContext();
                arrayList7 = new ArrayList();
                z3 = z2;
                for (eg egVar2 : arrayList2) {
                    if (egVar2.e() || (vmVarH = egVar2.h(context)) == null) {
                        egVar2.b();
                    } else {
                        animator = vmVarH.b;
                        if (animator == null) {
                            arrayList7.add(egVar2);
                        } else {
                            bi0Var5 = (bi0) egVar2.a;
                            rmVar2 = bi0Var5.c;
                            if (Boolean.TRUE.equals(map.get(bi0Var5))) {
                                if (Log.isLoggable(str2, 2)) {
                                    Objects.toString(rmVar2);
                                }
                                egVar2.b();
                            } else {
                                if (bi0Var5.a == 3) {
                                    z4 = true;
                                } else {
                                    z4 = z2;
                                }
                                arrayList8 = arrayList13;
                                if (z4) {
                                    arrayList8.remove(bi0Var5);
                                }
                                View view16 = rmVar2.J;
                                viewGroup.startViewTransition(view16);
                                animator.addListener(new ag(viewGroup, view16, z4, bi0Var5, egVar2));
                                animator.setTarget(view16);
                                animator.start();
                                if (Log.isLoggable(str2, 2)) {
                                    bi0Var5.toString();
                                }
                                ((ea) egVar2.b).a(new z1(this, animator, bi0Var5));
                                arrayList13 = arrayList8;
                                z3 = true;
                            }
                        }
                    }
                }
                ArrayList<bi0> arrayList27 = arrayList13;
                for (eg egVar3 : arrayList7) {
                    bi0Var4 = (bi0) egVar3.a;
                    rmVar = bi0Var4.c;
                    if (zContainsValue) {
                        if (Log.isLoggable(str2, 2)) {
                            Objects.toString(rmVar);
                        }
                        egVar3.b();
                    } else if (z3) {
                        if (Log.isLoggable(str2, 2)) {
                            Objects.toString(rmVar);
                        }
                        egVar3.b();
                    } else {
                        view5 = rmVar.J;
                        vm vmVarH2 = egVar3.h(context);
                        vmVarH2.getClass();
                        animation = vmVarH2.a;
                        animation.getClass();
                        if (bi0Var4.a != 1) {
                            view5.startAnimation(animation);
                            egVar3.b();
                        } else {
                            viewGroup.startViewTransition(view5);
                            wm wmVar = new wm(animation, viewGroup, view5);
                            wmVar.setAnimationListener(new bg(view5, viewGroup, egVar3, bi0Var4));
                            view5.startAnimation(wmVar);
                            if (Log.isLoggable(str2, 2)) {
                                bi0Var4.toString();
                            }
                        }
                        ((ea) egVar3.b).a(new cg(view5, viewGroup, egVar3, bi0Var4));
                    }
                }
                for (bi0 bi0Var12 : arrayList27) {
                    th0.a(bi0Var12.a, bi0Var12.c.J);
                }
                arrayList27.clear();
                if (Log.isLoggable(str2, 2)) {
                    Objects.toString(bi0Var6);
                    Objects.toString(bi0Var);
                }
            }
            str2 = str2;
        }
        z2 = false;
        zContainsValue = map.containsValue(Boolean.TRUE);
        context = viewGroup.getContext();
        arrayList7 = new ArrayList();
        z3 = z2;
        while (r5.hasNext()) {
            if (egVar2.e()) {
                animator = vmVarH.b;
                if (animator == null) {
                    arrayList7.add(egVar2);
                } else {
                    bi0Var5 = (bi0) egVar2.a;
                    rmVar2 = bi0Var5.c;
                    if (Boolean.TRUE.equals(map.get(bi0Var5))) {
                        if (Log.isLoggable(str2, 2)) {
                            Objects.toString(rmVar2);
                        }
                        egVar2.b();
                    } else {
                        if (bi0Var5.a == 3) {
                            z4 = true;
                        } else {
                            z4 = z2;
                        }
                        arrayList8 = arrayList13;
                        if (z4) {
                            arrayList8.remove(bi0Var5);
                        }
                        View view17 = rmVar2.J;
                        viewGroup.startViewTransition(view17);
                        animator.addListener(new ag(viewGroup, view17, z4, bi0Var5, egVar2));
                        animator.setTarget(view17);
                        animator.start();
                        if (Log.isLoggable(str2, 2)) {
                            bi0Var5.toString();
                        }
                        ((ea) egVar2.b).a(new z1(this, animator, bi0Var5));
                        arrayList13 = arrayList8;
                        z3 = true;
                    }
                }
            }
            egVar2.b();
        }
        ArrayList<bi0> arrayList28 = arrayList13;
        while (r1.hasNext()) {
            bi0Var4 = (bi0) egVar3.a;
            rmVar = bi0Var4.c;
            if (zContainsValue) {
                if (Log.isLoggable(str2, 2)) {
                    Objects.toString(rmVar);
                }
                egVar3.b();
            } else if (z3) {
                if (Log.isLoggable(str2, 2)) {
                    Objects.toString(rmVar);
                }
                egVar3.b();
            } else {
                view5 = rmVar.J;
                vm vmVarH3 = egVar3.h(context);
                vmVarH3.getClass();
                animation = vmVarH3.a;
                animation.getClass();
                if (bi0Var4.a != 1) {
                    view5.startAnimation(animation);
                    egVar3.b();
                } else {
                    viewGroup.startViewTransition(view5);
                    wm wmVar2 = new wm(animation, viewGroup, view5);
                    wmVar2.setAnimationListener(new bg(view5, viewGroup, egVar3, bi0Var4));
                    view5.startAnimation(wmVar2);
                    if (Log.isLoggable(str2, 2)) {
                        bi0Var4.toString();
                    }
                }
                ((ea) egVar3.b).a(new cg(view5, viewGroup, egVar3, bi0Var4));
            }
        }
        while (r0.hasNext()) {
            th0.a(bi0Var12.a, bi0Var12.c.J);
        }
        arrayList28.clear();
        if (Log.isLoggable(str2, 2)) {
            Objects.toString(bi0Var6);
            Objects.toString(bi0Var);
        }
    }
}
