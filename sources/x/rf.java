package x;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class rf implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ xf h;

    public /* synthetic */ rf(xf xfVar, ArrayList arrayList, int i) {
        this.f = i;
        this.h = xfVar;
        this.g = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        int i = this.f;
        xf xfVar = this.h;
        ArrayList<wf> arrayList = this.g;
        switch (i) {
            case 0:
                for (wf wfVar : arrayList) {
                    ma0 ma0Var = wfVar.a;
                    xfVar.getClass();
                    View view = ma0Var.a;
                    int i2 = wfVar.d - wfVar.b;
                    int i3 = wfVar.e - wfVar.c;
                    if (i2 != 0) {
                        view.animate().translationX(0.0f);
                    }
                    if (i3 != 0) {
                        view.animate().translationY(0.0f);
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    xfVar.p.add(ma0Var);
                    viewPropertyAnimatorAnimate.setDuration(xfVar.e).setListener(new tf(xfVar, ma0Var, i2, view, i3, viewPropertyAnimatorAnimate)).start();
                }
                arrayList.clear();
                xfVar.m.remove(arrayList);
                break;
            case 1:
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    vf vfVar = (vf) it.next();
                    xfVar.getClass();
                    ma0 ma0Var2 = vfVar.a;
                    View view2 = ma0Var2 == null ? null : ma0Var2.a;
                    ma0 ma0Var3 = vfVar.b;
                    View view3 = ma0Var3 != null ? ma0Var3.a : null;
                    ArrayList arrayList2 = xfVar.r;
                    long j = xfVar.f;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j);
                        arrayList2.add(vfVar.a);
                        duration.translationX(vfVar.e - vfVar.c);
                        duration.translationY(vfVar.f - vfVar.d);
                        duration.alpha(0.0f).setListener(new uf(xfVar, vfVar, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                        arrayList2.add(vfVar.b);
                        c = 0;
                        viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new uf(xfVar, vfVar, viewPropertyAnimatorAnimate2, view3, 1)).start();
                    } else {
                        c = 0;
                    }
                }
                arrayList.clear();
                xfVar.n.remove(arrayList);
                break;
            default:
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ma0 ma0Var4 = (ma0) it2.next();
                    xfVar.getClass();
                    View view4 = ma0Var4.a;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                    xfVar.o.add(ma0Var4);
                    viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(xfVar.c).setListener(new sf(xfVar, ma0Var4, view4, viewPropertyAnimatorAnimate3)).start();
                }
                arrayList.clear();
                xfVar.l.remove(arrayList);
                break;
        }
    }
}
