package x;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class m30 extends n30 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m30(x90 x90Var, int i) {
        super(x90Var);
        this.d = i;
    }

    @Override // x.n30
    public final int b(View view) {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                x90Var.getClass();
                return view.getRight() + ((y90) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) y90Var).rightMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                x90Var.getClass();
                return view.getBottom() + ((y90) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) y90Var2).bottomMargin;
        }
    }

    @Override // x.n30
    public final int c(View view) {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                x90Var.getClass();
                return x90.A(view) + ((ViewGroup.MarginLayoutParams) y90Var).leftMargin + ((ViewGroup.MarginLayoutParams) y90Var).rightMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                x90Var.getClass();
                return x90.z(view) + ((ViewGroup.MarginLayoutParams) y90Var2).topMargin + ((ViewGroup.MarginLayoutParams) y90Var2).bottomMargin;
        }
    }

    @Override // x.n30
    public final int d(View view) {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                x90Var.getClass();
                return (view.getLeft() - ((y90) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) y90Var).leftMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                x90Var.getClass();
                return (view.getTop() - ((y90) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) y90Var2).topMargin;
        }
    }

    @Override // x.n30
    public final int e() {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                return x90Var.n - x90Var.F();
            default:
                return x90Var.o - x90Var.D();
        }
    }

    @Override // x.n30
    public final int f() {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                return x90Var.E();
            default:
                return x90Var.G();
        }
    }

    @Override // x.n30
    public final int g() {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                return (x90Var.n - x90Var.E()) - x90Var.F();
            default:
                return (x90Var.o - x90Var.G()) - x90Var.D();
        }
    }

    @Override // x.n30
    public final int i(View view) {
        int i = this.d;
        Rect rect = this.c;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                x90Var.K(view, rect);
                return rect.right;
            default:
                x90Var.K(view, rect);
                return rect.bottom;
        }
    }

    @Override // x.n30
    public final int j(View view) {
        int i = this.d;
        Rect rect = this.c;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                x90Var.K(view, rect);
                return rect.left;
            default:
                x90Var.K(view, rect);
                return rect.top;
        }
    }

    @Override // x.n30
    public final void k(int i) {
        int i2 = this.d;
        x90 x90Var = this.a;
        switch (i2) {
            case 0:
                x90Var.O(i);
                break;
            default:
                x90Var.P(i);
                break;
        }
    }

    public final int l(View view) {
        int i = this.d;
        x90 x90Var = this.a;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                x90Var.getClass();
                return x90.z(view) + ((ViewGroup.MarginLayoutParams) y90Var).topMargin + ((ViewGroup.MarginLayoutParams) y90Var).bottomMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                x90Var.getClass();
                return x90.A(view) + ((ViewGroup.MarginLayoutParams) y90Var2).leftMargin + ((ViewGroup.MarginLayoutParams) y90Var2).rightMargin;
        }
    }
}
