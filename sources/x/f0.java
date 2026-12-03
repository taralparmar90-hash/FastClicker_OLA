package x;

import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.OvershootInterpolator;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements r0, jq0, ax, yx, xs0 {
    public final Object f;

    public /* synthetic */ f0(int i) {
        switch (i) {
            case LinkWire.IN_TAP /* 10 */:
                this.f = new hi(0);
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                yn0.m(timeUnit, "timeUnit");
                this.f = new h90(uj0.i, timeUnit);
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                this.f = new LinkedHashSet();
                break;
            default:
                this.f = new ArrayList();
                break;
        }
    }

    public static f0 e(int i, int i2, int i3, int i4, boolean z) {
        return new f0(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z));
    }

    @Override // x.jq0
    public ns0 a(View view, ns0 ns0Var, t90 t90Var) {
        t90Var.d = ns0Var.a() + t90Var.d;
        WeakHashMap weakHashMap = lp0.a;
        boolean z = view.getLayoutDirection() == 1;
        int iB = ns0Var.b();
        int iC = ns0Var.c();
        int i = t90Var.a + (z ? iC : iB);
        t90Var.a = i;
        int i2 = t90Var.c;
        if (!z) {
            iB = iC;
        }
        int i3 = i2 + iB;
        t90Var.c = i3;
        view.setPaddingRelative(i, t90Var.b, i3, t90Var.d);
        return ns0Var;
    }

    @Override // x.r0
    public boolean b(View view) {
        if (!((SwipeDismissBehavior) this.f).r(view)) {
            return false;
        }
        WeakHashMap weakHashMap = lp0.a;
        boolean z = view.getLayoutDirection() == 1;
        int i = ((SwipeDismissBehavior) this.f).d;
        view.offsetLeftAndRight((!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        ((SwipeDismissBehavior) this.f).getClass();
        return true;
    }

    @Override // x.xs0
    public t8 c(String str, d8 d8Var, int i, int i2) {
        if (d8Var == d8.q) {
            return ((hi) this.f).c(th0.q("0", str), d8.m, i, i2);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got " + d8Var);
    }

    public void d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (((ArrayList) this.f).size() >= 256) {
                throw new b80();
            }
            ((ArrayList) this.f).add(str);
        }
    }

    @Override // x.yx
    public void j(ay ayVar) {
    }

    @Override // x.yx
    public boolean n(ay ayVar, MenuItem menuItem) {
        View viewFindViewById;
        yz yzVar = (yz) this.f;
        int i = yz.k;
        yzVar.getClass();
        Object obj = this.f;
        if (((yz) obj).j == null) {
            return false;
        }
        lv lvVar = (lv) ((yz) obj).j;
        lvVar.getClass();
        int i2 = MainActivity.Q3;
        MainActivity mainActivity = lvVar.b;
        mainActivity.getClass();
        mainActivity.Z1(menuItem.getItemId());
        if (mainActivity.F3 == null) {
            return false;
        }
        BottomNavigationView bottomNavigationView = mainActivity.w1;
        int itemId = menuItem.getItemId();
        if (bottomNavigationView == null || (viewFindViewById = bottomNavigationView.findViewById(itemId)) == null) {
            return false;
        }
        viewFindViewById.animate().cancel();
        viewFindViewById.setScaleX(0.86f);
        viewFindViewById.setScaleY(0.86f);
        viewFindViewById.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(420L).setInterpolator(new OvershootInterpolator(2.6f)).start();
        return false;
    }

    public /* synthetic */ f0(Object obj) {
        this.f = obj;
    }
}
