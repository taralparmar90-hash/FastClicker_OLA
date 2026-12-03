package x;

import android.content.Context;
import android.graphics.Color;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class ni {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public ni(Context context) {
        boolean zA1 = oo0.a1(context, R.attr.elevationOverlayEnabled, false);
        int iM = oo0.M(context, R.attr.elevationOverlayColor, 0);
        int iM2 = oo0.M(context, R.attr.elevationOverlayAccentColor, 0);
        int iM3 = oo0.M(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zA1;
        this.b = iM;
        this.c = iM2;
        this.d = iM3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || hc.d(i, 255) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iU0 = oo0.u0(fMin, hc.d(i, 255), this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iU0 = hc.b(hc.d(i2, f), iU0);
        }
        return hc.d(iU0, iAlpha);
    }
}
