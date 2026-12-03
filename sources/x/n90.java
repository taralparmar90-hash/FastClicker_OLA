package x;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n90 implements Runnable {
    public final /* synthetic */ RecyclerView f;

    public /* synthetic */ n90(RecyclerView recyclerView) {
        this.f = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        long j;
        RecyclerView recyclerView = this.f;
        u90 u90Var = recyclerView.M;
        if (u90Var != null) {
            xf xfVar = (xf) u90Var;
            ArrayList arrayList2 = xfVar.h;
            boolean z = !arrayList2.isEmpty();
            ArrayList arrayList3 = xfVar.j;
            boolean z2 = !arrayList3.isEmpty();
            ArrayList arrayList4 = xfVar.k;
            boolean z3 = !arrayList4.isEmpty();
            ArrayList arrayList5 = xfVar.i;
            boolean z4 = !arrayList5.isEmpty();
            if (z || z2 || z4 || z3) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    arrayList = arrayList3;
                    j = xfVar.d;
                    if (!zHasNext) {
                        break;
                    }
                    ma0 ma0Var = (ma0) it.next();
                    View view = ma0Var.a;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    xfVar.q.add(ma0Var);
                    viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new sf(xfVar, ma0Var, viewPropertyAnimatorAnimate, view)).start();
                    arrayList3 = arrayList;
                }
                arrayList2.clear();
                if (z2) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.addAll(arrayList);
                    xfVar.m.add(arrayList6);
                    arrayList.clear();
                    rf rfVar = new rf(xfVar, arrayList6, 0);
                    if (z) {
                        View view2 = ((wf) arrayList6.get(0)).a.a;
                        WeakHashMap weakHashMap = lp0.a;
                        view2.postOnAnimationDelayed(rfVar, j);
                    } else {
                        rfVar.run();
                    }
                }
                if (z3) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.addAll(arrayList4);
                    xfVar.n.add(arrayList7);
                    arrayList4.clear();
                    rf rfVar2 = new rf(xfVar, arrayList7, 1);
                    if (z) {
                        View view3 = ((vf) arrayList7.get(0)).a.a;
                        WeakHashMap weakHashMap2 = lp0.a;
                        view3.postOnAnimationDelayed(rfVar2, j);
                    } else {
                        rfVar2.run();
                    }
                }
                if (z4) {
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.addAll(arrayList5);
                    xfVar.l.add(arrayList8);
                    arrayList5.clear();
                    rf rfVar3 = new rf(xfVar, arrayList8, 2);
                    if (z || z2 || z3) {
                        if (!z) {
                            j = 0;
                        }
                        long jMax = Math.max(z2 ? xfVar.e : 0L, z3 ? xfVar.f : 0L) + j;
                        View view4 = ((ma0) arrayList8.get(0)).a;
                        WeakHashMap weakHashMap3 = lp0.a;
                        view4.postOnAnimationDelayed(rfVar3, jMax);
                    } else {
                        rfVar3.run();
                    }
                }
            }
        }
        recyclerView.n0 = false;
    }
}
