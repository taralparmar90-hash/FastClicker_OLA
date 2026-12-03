package x;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ih0 extends af0 {
    public final /* synthetic */ SideSheetBehavior s;

    public ih0(SideSheetBehavior sideSheetBehavior) {
        this.s = sideSheetBehavior;
    }

    @Override // x.af0
    public final boolean H(View view, int i) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.s;
        return (sideSheetBehavior.h == 1 || (weakReference = sideSheetBehavior.p) == null || weakReference.get() != view) ? false : true;
    }

    @Override // x.af0
    public final int c(View view, int i) {
        int iX1;
        int i2;
        SideSheetBehavior sideSheetBehavior = this.s;
        xs xsVar = sideSheetBehavior.a;
        switch (xsVar.v) {
            case 0:
                iX1 = -xsVar.w.l;
                break;
            default:
                iX1 = xsVar.x1();
                break;
        }
        xs xsVar2 = sideSheetBehavior.a;
        int i3 = xsVar2.v;
        SideSheetBehavior sideSheetBehavior2 = xsVar2.w;
        switch (i3) {
            case 0:
                i2 = sideSheetBehavior2.o;
                break;
            default:
                i2 = sideSheetBehavior2.m;
                break;
        }
        return vt.h(i, iX1, i2);
    }

    @Override // x.af0
    public final int d(View view, int i) {
        return view.getTop();
    }

    @Override // x.af0
    public final int k(View view) {
        SideSheetBehavior sideSheetBehavior = this.s;
        return sideSheetBehavior.l + sideSheetBehavior.o;
    }

    @Override // x.af0
    public final void r(int i) {
        if (i == 1) {
            SideSheetBehavior sideSheetBehavior = this.s;
            if (sideSheetBehavior.g) {
                sideSheetBehavior.r(1);
            }
        }
    }

    @Override // x.af0
    public final void s(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.s;
        WeakReference weakReference = sideSheetBehavior.q;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
            xs xsVar = sideSheetBehavior.a;
            int left = view.getLeft();
            int right = view.getRight();
            int i3 = xsVar.v;
            SideSheetBehavior sideSheetBehavior2 = xsVar.w;
            switch (i3) {
                case 0:
                    if (left <= sideSheetBehavior2.m) {
                        marginLayoutParams.leftMargin = right;
                    }
                    break;
                default:
                    int i4 = sideSheetBehavior2.m;
                    if (left <= i4) {
                        marginLayoutParams.rightMargin = i4 - left;
                    }
                    break;
            }
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet linkedHashSet = sideSheetBehavior.u;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        sideSheetBehavior.a.w1(i);
        Iterator it = linkedHashSet.iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // x.af0
    public final void t(View view, float f, float f2) {
        SideSheetBehavior sideSheetBehavior = this.s;
        int i = 3;
        if (!sideSheetBehavior.a.z1(f)) {
            if (sideSheetBehavior.a.C1(view, f)) {
                if (sideSheetBehavior.a.B1(f, f2) || sideSheetBehavior.a.A1(view)) {
                    i = 5;
                }
            } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                int left = view.getLeft();
                if (Math.abs(left - sideSheetBehavior.a.x1()) >= Math.abs(left - sideSheetBehavior.a.y1())) {
                    i = 5;
                }
            } else {
                i = 5;
            }
        }
        sideSheetBehavior.t(view, i, true);
    }
}
