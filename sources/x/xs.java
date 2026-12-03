package x;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes.dex */
public final class xs extends oo0 {
    public final /* synthetic */ int v;
    public final SideSheetBehavior w;

    public /* synthetic */ xs(SideSheetBehavior sideSheetBehavior, int i) {
        this.v = i;
        this.w = sideSheetBehavior;
    }

    public final boolean A1(View view) {
        switch (this.v) {
            case 0:
                return view.getRight() < (x1() - y1()) / 2;
            default:
                return view.getLeft() > (x1() + y1()) / 2;
        }
    }

    public final boolean B1(float f, float f2) {
        int i = this.v;
        SideSheetBehavior sideSheetBehavior = this.w;
        switch (i) {
            case 0:
                if (Math.abs(f) <= Math.abs(f2)) {
                    return false;
                }
                float fAbs = Math.abs(f);
                sideSheetBehavior.getClass();
                return fAbs > ((float) 500);
            default:
                if (Math.abs(f) <= Math.abs(f2)) {
                    return false;
                }
                float fAbs2 = Math.abs(f);
                sideSheetBehavior.getClass();
                return fAbs2 > ((float) 500);
        }
    }

    public final boolean C1(View view, float f) {
        int i = this.v;
        SideSheetBehavior sideSheetBehavior = this.w;
        switch (i) {
            case 0:
                return Math.abs((f * sideSheetBehavior.k) + ((float) view.getLeft())) > 0.5f;
            default:
                return Math.abs((f * sideSheetBehavior.k) + ((float) view.getRight())) > 0.5f;
        }
    }

    public final float w1(int i) {
        switch (this.v) {
            case 0:
                float fY1 = y1();
                return (i - fY1) / (x1() - fY1);
            default:
                float fY2 = y1();
                return (fY2 - i) / (fY2 - x1());
        }
    }

    public final int x1() {
        int i = this.v;
        SideSheetBehavior sideSheetBehavior = this.w;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (y1() - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }

    public final int y1() {
        int i = this.v;
        SideSheetBehavior sideSheetBehavior = this.w;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    public final boolean z1(float f) {
        switch (this.v) {
            case 0:
                return f > 0.0f;
            default:
                return f < 0.0f;
        }
    }
}
