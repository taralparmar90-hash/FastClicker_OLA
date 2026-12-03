package x;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class r30 extends rt {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r30(Object obj, Context context, int i) {
        super(context);
        this.p = i;
        this.q = obj;
    }

    @Override // x.rt
    public final int b(View view, int i) {
        switch (this.p) {
            case 1:
                ((CarouselLayoutManager) this.q).getClass();
                return 0;
            default:
                return super.b(view, i);
        }
    }

    @Override // x.rt
    public final int c(View view, int i) {
        switch (this.p) {
            case 1:
                ((CarouselLayoutManager) this.q).getClass();
                return 0;
            default:
                return super.c(view, i);
        }
    }

    @Override // x.rt
    public final float d(DisplayMetrics displayMetrics) {
        switch (this.p) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            case 1:
            default:
                return 25.0f / displayMetrics.densityDpi;
            case 2:
                return 100.0f / displayMetrics.densityDpi;
        }
    }

    @Override // x.rt
    public final int e(int i) {
        switch (this.p) {
            case 0:
                return Math.min(100, super.e(i));
            default:
                return super.e(i);
        }
    }

    @Override // x.rt
    public final PointF f(int i) {
        switch (this.p) {
            case 1:
                ((CarouselLayoutManager) this.q).getClass();
                return null;
            default:
                return super.f(i);
        }
    }

    @Override // x.rt
    public final void h(View view, ja0 ja0Var, ha0 ha0Var) {
        switch (this.p) {
            case 0:
                s30 s30Var = (s30) this.q;
                int[] iArrA = s30Var.a(s30Var.a.getLayoutManager(), view);
                int i = iArrA[0];
                int i2 = iArrA[1];
                int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
                if (iCeil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.i;
                    ha0Var.a = i;
                    ha0Var.b = i2;
                    ha0Var.c = iCeil;
                    ha0Var.e = decelerateInterpolator;
                    ha0Var.f = true;
                }
                break;
            default:
                super.h(view, ja0Var, ha0Var);
                break;
        }
    }
}
