package x;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends ViewGroup.MarginLayoutParams {
    public int a;

    public s0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.a = 0;
    }

    public s0(s0 s0Var) {
        super((ViewGroup.MarginLayoutParams) s0Var);
        this.a = 0;
        this.a = s0Var.a;
    }
}
