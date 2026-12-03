package x;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class tl0 implements Cloneable {
    public static final Animator[] C = new Animator[0];
    public static final int[] D = {2, 1, 3, 4};
    public static final vf0 E = new vf0();
    public static final ThreadLocal F = new ThreadLocal();
    public oo0 A;
    public ArrayList p;
    public ArrayList q;
    public rl0[] r;
    public final String f = getClass().getName();
    public long g = -1;
    public long h = -1;
    public TimeInterpolator i = null;
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public aj0 l = new aj0(5);
    public aj0 m = new aj0(5);
    public zl0 n = null;
    public final int[] o = D;
    public final ArrayList s = new ArrayList();
    public Animator[] t = C;
    public int u = 0;
    public boolean v = false;
    public boolean w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public tl0 f47x = null;
    public ArrayList y = null;
    public ArrayList z = new ArrayList();
    public vf0 B = E;

    public static void c(aj0 aj0Var, View view, cm0 cm0Var) {
        ((e7) aj0Var.a).put(view, cm0Var);
        int id = view.getId();
        if (id >= 0) {
            if (((SparseArray) aj0Var.b).indexOfKey(id) >= 0) {
                ((SparseArray) aj0Var.b).put(id, null);
            } else {
                ((SparseArray) aj0Var.b).put(id, view);
            }
        }
        WeakHashMap weakHashMap = lp0.a;
        String strF = cp0.f(view);
        if (strF != null) {
            if (((e7) aj0Var.d).containsKey(strF)) {
                ((e7) aj0Var.d).put(strF, null);
            } else {
                ((e7) aj0Var.d).put(strF, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                wu wuVar = (wu) aj0Var.c;
                if (wuVar.f) {
                    int i = wuVar.i;
                    long[] jArr = wuVar.g;
                    Object[] objArr = wuVar.h;
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        Object obj = objArr[i3];
                        if (obj != xu.a) {
                            if (i3 != i2) {
                                jArr[i2] = jArr[i3];
                                objArr[i2] = obj;
                                objArr[i3] = null;
                            }
                            i2++;
                        }
                    }
                    wuVar.f = false;
                    wuVar.i = i2;
                }
                if (yn0.i(wuVar.g, wuVar.i, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    ((wu) aj0Var.c).e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) ((wu) aj0Var.c).c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    ((wu) aj0Var.c).e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static e7 q() {
        ThreadLocal threadLocal = F;
        e7 e7Var = (e7) threadLocal.get();
        if (e7Var != null) {
            return e7Var;
        }
        e7 e7Var2 = new e7();
        threadLocal.set(e7Var2);
        return e7Var2;
    }

    public static boolean w(cm0 cm0Var, cm0 cm0Var2, String str) {
        Object obj = cm0Var.a.get(str);
        Object obj2 = cm0Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        this.k.remove(view);
    }

    public void B(ViewGroup viewGroup) {
        if (this.v) {
            if (!this.w) {
                ArrayList arrayList = this.s;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.t);
                this.t = C;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.t = animatorArr;
                x(this, sl0.e);
            }
            this.v = false;
        }
    }

    public void C() {
        J();
        e7 e7VarQ = q();
        for (Animator animator : this.z) {
            if (e7VarQ.containsKey(animator)) {
                J();
                if (animator != null) {
                    animator.addListener(new pl0(this, e7VarQ));
                    long j = this.h;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.g;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.i;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new v0(1, this));
                    animator.start();
                }
            }
        }
        this.z.clear();
        n();
    }

    public void D(long j) {
        this.h = j;
    }

    public void E(oo0 oo0Var) {
        this.A = oo0Var;
    }

    public void F(TimeInterpolator timeInterpolator) {
        this.i = timeInterpolator;
    }

    public void G(vf0 vf0Var) {
        if (vf0Var == null) {
            vf0Var = E;
        }
        this.B = vf0Var;
    }

    public void H() {
    }

    public void I(long j) {
        this.g = j;
    }

    public final void J() {
        if (this.u == 0) {
            x(this, sl0.a);
            this.w = false;
        }
        this.u++;
    }

    public String K(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.h != -1) {
            sb.append("dur(");
            sb.append(this.h);
            sb.append(") ");
        }
        if (this.g != -1) {
            sb.append("dly(");
            sb.append(this.g);
            sb.append(") ");
        }
        if (this.i != null) {
            sb.append("interp(");
            sb.append(this.i);
            sb.append(") ");
        }
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        ArrayList arrayList2 = this.k;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(rl0 rl0Var) {
        if (this.y == null) {
            this.y = new ArrayList();
        }
        this.y.add(rl0Var);
    }

    public void b(View view) {
        this.k.add(view);
    }

    public void d() {
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.t);
        this.t = C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.t = animatorArr;
        x(this, sl0.c);
    }

    public abstract void e(cm0 cm0Var);

    public final void f(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            cm0 cm0Var = new cm0(view);
            if (z) {
                h(cm0Var);
            } else {
                e(cm0Var);
            }
            cm0Var.c.add(this);
            g(cm0Var);
            c(z ? this.l : this.m, view, cm0Var);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), z);
            }
        }
    }

    public void g(cm0 cm0Var) {
    }

    public abstract void h(cm0 cm0Var);

    public final void i(ViewGroup viewGroup, boolean z) {
        j(z);
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        ArrayList arrayList2 = this.k;
        if (size <= 0 && arrayList2.size() <= 0) {
            f(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                cm0 cm0Var = new cm0(viewFindViewById);
                if (z) {
                    h(cm0Var);
                } else {
                    e(cm0Var);
                }
                cm0Var.c.add(this);
                g(cm0Var);
                c(z ? this.l : this.m, viewFindViewById, cm0Var);
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            cm0 cm0Var2 = new cm0(view);
            if (z) {
                h(cm0Var2);
            } else {
                e(cm0Var2);
            }
            cm0Var2.c.add(this);
            g(cm0Var2);
            c(z ? this.l : this.m, view, cm0Var2);
        }
    }

    public final void j(boolean z) {
        aj0 aj0Var;
        if (z) {
            ((e7) this.l.a).clear();
            ((SparseArray) this.l.b).clear();
            aj0Var = this.l;
        } else {
            ((e7) this.m.a).clear();
            ((SparseArray) this.m.b).clear();
            aj0Var = this.m;
        }
        ((wu) aj0Var.c).a();
    }

    @Override // 
    /* JADX INFO: renamed from: k */
    public tl0 clone() {
        try {
            tl0 tl0Var = (tl0) super.clone();
            tl0Var.z = new ArrayList();
            tl0Var.l = new aj0(5);
            tl0Var.m = new aj0(5);
            tl0Var.p = null;
            tl0Var.q = null;
            tl0Var.f47x = this;
            tl0Var.y = null;
            return tl0Var;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public Animator l(ViewGroup viewGroup, cm0 cm0Var, cm0 cm0Var2) {
        return null;
    }

    public void m(ViewGroup viewGroup, aj0 aj0Var, aj0 aj0Var2, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        View view;
        cm0 cm0Var;
        Animator animator;
        cm0 cm0Var2;
        e7 e7VarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        p().getClass();
        int i2 = 0;
        while (i2 < size) {
            cm0 cm0Var3 = (cm0) arrayList.get(i2);
            cm0 cm0Var4 = (cm0) arrayList2.get(i2);
            if (cm0Var3 != null && !cm0Var3.c.contains(this)) {
                cm0Var3 = null;
            }
            if (cm0Var4 != null && !cm0Var4.c.contains(this)) {
                cm0Var4 = null;
            }
            if ((cm0Var3 != null || cm0Var4 != null) && (cm0Var3 == null || cm0Var4 == null || u(cm0Var3, cm0Var4))) {
                Animator animatorL = l(viewGroup, cm0Var3, cm0Var4);
                if (animatorL != null) {
                    String str = this.f;
                    if (cm0Var4 != null) {
                        String[] strArrR = r();
                        view = cm0Var4.b;
                        if (strArrR != null && strArrR.length > 0) {
                            cm0Var2 = new cm0(view);
                            cm0 cm0Var5 = (cm0) ((e7) aj0Var2.a).get(view);
                            i = size;
                            if (cm0Var5 != null) {
                                int i3 = 0;
                                while (i3 < strArrR.length) {
                                    HashMap map = cm0Var2.a;
                                    String str2 = strArrR[i3];
                                    map.put(str2, cm0Var5.a.get(str2));
                                    i3++;
                                    strArrR = strArrR;
                                }
                            }
                            int i4 = e7VarQ.h;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= i4) {
                                    animator = animatorL;
                                    break;
                                }
                                ql0 ql0Var = (ql0) e7VarQ.get((Animator) e7VarQ.f(i5));
                                if (ql0Var.c != null && ql0Var.a == view && ql0Var.b.equals(str) && ql0Var.c.equals(cm0Var2)) {
                                    animator = null;
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            i = size;
                            animator = animatorL;
                            cm0Var2 = null;
                        }
                        animatorL = animator;
                        cm0Var = cm0Var2;
                    } else {
                        i = size;
                        view = cm0Var3.b;
                        cm0Var = null;
                    }
                    if (animatorL != null) {
                        WindowId windowId = viewGroup.getWindowId();
                        ql0 ql0Var2 = new ql0();
                        ql0Var2.a = view;
                        ql0Var2.b = str;
                        ql0Var2.c = cm0Var;
                        ql0Var2.d = windowId;
                        ql0Var2.e = this;
                        ql0Var2.f = animatorL;
                        e7VarQ.put(animatorL, ql0Var2);
                        this.z.add(animatorL);
                    }
                }
                i2++;
                size = i;
            }
            i = size;
            i2++;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                ql0 ql0Var3 = (ql0) e7VarQ.get((Animator) this.z.get(sparseIntArray.keyAt(i6)));
                ql0Var3.f.setStartDelay(ql0Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i6)) - Long.MAX_VALUE));
            }
        }
    }

    public final void n() {
        int i = this.u - 1;
        this.u = i;
        if (i == 0) {
            x(this, sl0.b);
            for (int i2 = 0; i2 < ((wu) this.l.c).f(); i2++) {
                View view = (View) ((wu) this.l.c).g(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((wu) this.m.c).f(); i3++) {
                View view2 = (View) ((wu) this.m.c).g(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.w = true;
        }
    }

    public final cm0 o(View view, boolean z) {
        zl0 zl0Var = this.n;
        if (zl0Var != null) {
            return zl0Var.o(view, z);
        }
        ArrayList arrayList = z ? this.p : this.q;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            cm0 cm0Var = (cm0) arrayList.get(i);
            if (cm0Var == null) {
                return null;
            }
            if (cm0Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (cm0) (z ? this.q : this.p).get(i);
        }
        return null;
    }

    public final tl0 p() {
        zl0 zl0Var = this.n;
        return zl0Var != null ? zl0Var.p() : this;
    }

    public String[] r() {
        return null;
    }

    public final cm0 s(View view, boolean z) {
        zl0 zl0Var = this.n;
        if (zl0Var != null) {
            return zl0Var.s(view, z);
        }
        return (cm0) ((e7) (z ? this.l : this.m).a).get(view);
    }

    public boolean t() {
        return !this.s.isEmpty();
    }

    public final String toString() {
        return K("");
    }

    public boolean u(cm0 cm0Var, cm0 cm0Var2) {
        if (cm0Var == null || cm0Var2 == null) {
            return false;
        }
        String[] strArrR = r();
        if (strArrR == null) {
            Iterator it = cm0Var.a.keySet().iterator();
            while (it.hasNext()) {
                if (w(cm0Var, cm0Var2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrR) {
            if (!w(cm0Var, cm0Var2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean v(View view) {
        int id = view.getId();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        ArrayList arrayList2 = this.k;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void x(tl0 tl0Var, zg zgVar) {
        tl0 tl0Var2 = this.f47x;
        if (tl0Var2 != null) {
            tl0Var2.x(tl0Var, zgVar);
        }
        ArrayList arrayList = this.y;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.y.size();
        rl0[] rl0VarArr = this.r;
        if (rl0VarArr == null) {
            rl0VarArr = new rl0[size];
        }
        this.r = null;
        rl0[] rl0VarArr2 = (rl0[]) this.y.toArray(rl0VarArr);
        for (int i = 0; i < size; i++) {
            rl0 rl0Var = rl0VarArr2[i];
            switch (zgVar.f) {
                case 2:
                    rl0Var.e(tl0Var);
                    break;
                case LinkWire.F_EXIT /* 3 */:
                    rl0Var.b(tl0Var);
                    break;
                case LinkWire.F_ERROR /* 4 */:
                    rl0Var.a(tl0Var);
                    break;
                case LinkWire.F_STDIN_CLOSE /* 5 */:
                    rl0Var.d();
                    break;
                default:
                    rl0Var.f();
                    break;
            }
            rl0VarArr2[i] = null;
        }
        this.r = rl0VarArr2;
    }

    public void y(View view) {
        if (this.w) {
            return;
        }
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.t);
        this.t = C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.t = animatorArr;
        x(this, sl0.d);
        this.v = true;
    }

    public tl0 z(rl0 rl0Var) {
        tl0 tl0Var;
        ArrayList arrayList = this.y;
        if (arrayList == null) {
            return this;
        }
        if (!arrayList.remove(rl0Var) && (tl0Var = this.f47x) != null) {
            tl0Var.z(rl0Var);
        }
        if (this.y.size() == 0) {
            this.y = null;
        }
        return this;
    }
}
