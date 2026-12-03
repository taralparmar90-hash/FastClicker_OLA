package x;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.SpinnerAdapter;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends lu implements s5 {
    public CharSequence H;
    public ListAdapter I;
    public final Rect J;
    public int K;
    public final /* synthetic */ t5 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(t5 t5Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.L = t5Var;
        this.J = new Rect();
        this.t = t5Var;
        this.D = true;
        this.E.setFocusable(true);
        this.u = new r2(this, 1, t5Var);
    }

    @Override // x.s5
    public final void e(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        f5 f5Var = this.E;
        boolean zIsShowing = f5Var.isShowing();
        s();
        this.E.setInputMethodMode(2);
        g();
        bi biVar = this.h;
        biVar.setChoiceMode(1);
        biVar.setTextDirection(i);
        biVar.setTextAlignment(i2);
        t5 t5Var = this.L;
        int selectedItemPosition = t5Var.getSelectedItemPosition();
        bi biVar2 = this.h;
        if (f5Var.isShowing() && biVar2 != null) {
            biVar2.setListSelectionHidden(false);
            biVar2.setSelection(selectedItemPosition);
            if (biVar2.getChoiceMode() != 0) {
                biVar2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = t5Var.getViewTreeObserver()) == null) {
            return;
        }
        na naVar = new na(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(naVar);
        this.E.setOnDismissListener(new p5(this, naVar));
    }

    @Override // x.s5
    public final CharSequence i() {
        return this.H;
    }

    @Override // x.s5
    public final void j(CharSequence charSequence) {
        this.H = charSequence;
    }

    @Override // x.lu, x.s5
    public final void n(ListAdapter listAdapter) {
        super.n(listAdapter);
        this.I = listAdapter;
    }

    @Override // x.s5
    public final void p(int i) {
        this.K = i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0085  */
    public final void s() {
        int i;
        int iMax;
        int i2;
        f5 f5Var = this.E;
        Drawable background = f5Var.getBackground();
        t5 t5Var = this.L;
        if (background != null) {
            background.getPadding(t5Var.m);
            boolean z = lq0.a;
            int layoutDirection = t5Var.getLayoutDirection();
            Rect rect = t5Var.m;
            i = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = t5Var.m;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = t5Var.getPaddingLeft();
        int paddingRight = t5Var.getPaddingRight();
        int width = t5Var.getWidth();
        int i3 = t5Var.l;
        if (i3 != -2) {
            if (i3 == -1) {
                iMax = (width - paddingLeft) - paddingRight;
            } else {
                r(i3);
            }
            boolean z2 = lq0.a;
            if (t5Var.getLayoutDirection() == 1) {
                i2 = (((width - paddingRight) - this.j) - this.K) + i;
            } else {
                i2 = paddingLeft + this.K + i;
            }
            this.k = i2;
        }
        int iA = t5Var.a((SpinnerAdapter) this.I, f5Var.getBackground());
        int i4 = t5Var.getContext().getResources().getDisplayMetrics().widthPixels;
        Rect rect3 = t5Var.m;
        int i5 = (i4 - rect3.left) - rect3.right;
        if (iA > i5) {
            iA = i5;
        }
        iMax = Math.max(iA, (width - paddingLeft) - paddingRight);
        r(iMax);
        boolean z3 = lq0.a;
        if (t5Var.getLayoutDirection() == 1) {
            i2 = (((width - paddingRight) - this.j) - this.K) + i;
        } else {
            i2 = paddingLeft + this.K + i;
        }
        this.k = i2;
    }
}
