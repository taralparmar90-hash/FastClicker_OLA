package x;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class uk extends ba0 {
    public final /* synthetic */ xk a;

    public uk(xk xkVar) {
        this.a = xkVar;
    }

    @Override // x.ba0
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        xk xkVar = this.a;
        int iComputeVerticalScrollRange = xkVar.s.computeVerticalScrollRange();
        int i3 = xkVar.r;
        int i4 = iComputeVerticalScrollRange - i3;
        int i5 = xkVar.a;
        xkVar.t = i4 > 0 && i3 >= i5;
        int iComputeHorizontalScrollRange = xkVar.s.computeHorizontalScrollRange();
        int i6 = xkVar.q;
        boolean z = iComputeHorizontalScrollRange - i6 > 0 && i6 >= i5;
        xkVar.u = z;
        boolean z2 = xkVar.t;
        if (!z2 && !z) {
            if (xkVar.v != 0) {
                xkVar.f(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            xkVar.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            xkVar.k = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (xkVar.u) {
            float f2 = iComputeHorizontalScrollOffset;
            float f3 = i6;
            xkVar.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
            xkVar.n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
        }
        int i7 = xkVar.v;
        if (i7 == 0 || i7 == 1) {
            xkVar.f(1);
        }
    }
}
