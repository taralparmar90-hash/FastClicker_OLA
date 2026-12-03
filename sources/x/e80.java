package x;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e80 implements jq0 {
    public boolean f;
    public final Object g;

    public e80() {
        this.g = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007c A[DONT_INVERT] */
    @Override // x.jq0
    public final ns0 a(View view, ns0 ns0Var, t90 t90Var) {
        boolean z;
        ls0 ls0Var = ns0Var.a;
        fs fsVarF = ls0Var.f(7);
        fs fsVarF2 = ls0Var.f(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.g;
        bottomSheetBehavior.w = fsVarF.b;
        boolean zG = yn0.G(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.o) {
            int iA = ns0Var.a();
            bottomSheetBehavior.v = iA;
            paddingBottom = iA + t90Var.d;
        }
        boolean z2 = bottomSheetBehavior.p;
        int i = fsVarF.a;
        if (z2) {
            paddingLeft = (zG ? t90Var.c : t90Var.a) + i;
        }
        boolean z3 = bottomSheetBehavior.q;
        int i2 = fsVarF.c;
        if (z3) {
            paddingRight = (zG ? t90Var.a : t90Var.c) + i2;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z4 = true;
        if (!bottomSheetBehavior.s || marginLayoutParams.leftMargin == i) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i;
            z = true;
        }
        if (!bottomSheetBehavior.t || marginLayoutParams.rightMargin == i2) {
            z4 = z;
        } else {
            marginLayoutParams.rightMargin = i2;
        }
        if (bottomSheetBehavior.u) {
            int i3 = marginLayoutParams.topMargin;
            int i4 = fsVarF.b;
            if (i3 != i4) {
                marginLayoutParams.topMargin = i4;
            } else if (z4) {
            }
            view.setLayoutParams(marginLayoutParams);
        } else if (z4) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z5 = this.f;
        if (z5) {
            bottomSheetBehavior.m = fsVarF2.d;
        }
        if (bottomSheetBehavior.o || z5) {
            bottomSheetBehavior.I();
        }
        return ns0Var;
    }

    public e80(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.g = bottomSheetBehavior;
        this.f = z;
    }
}
