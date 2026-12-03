package x;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class wj0 extends oo0 {
    public final /* synthetic */ Context v;
    public final /* synthetic */ TextPaint w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ oo0 f58x;
    public final /* synthetic */ xj0 y;

    public wj0(xj0 xj0Var, Context context, TextPaint textPaint, oo0 oo0Var) {
        this.y = xj0Var;
        this.v = context;
        this.w = textPaint;
        this.f58x = oo0Var;
    }

    @Override // x.oo0
    public final void H0(int i) {
        this.f58x.H0(i);
    }

    @Override // x.oo0
    public final void I0(Typeface typeface, boolean z) {
        this.y.g(this.v, this.w, typeface);
        this.f58x.I0(typeface, z);
    }
}
