package x;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends tq0 {
    @Override // x.oo0
    public final float T(View view) {
        return view.getTransitionAlpha();
    }

    @Override // x.oo0
    public final void g1(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // x.tq0, x.oo0
    public final void h1(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // x.oq0
    public final void w1(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // x.oq0
    public final void x1(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    @Override // x.qq0
    public final void y1(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }
}
