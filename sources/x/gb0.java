package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.fastclicker.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class gb0 {
    public static gb0 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public v4 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final fb0 h = new fb0(6);

    public static synchronized gb0 c() {
        try {
            if (g == null) {
                g = new gb0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter g(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        fb0 fb0Var = h;
        fb0Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) fb0Var.a(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final synchronized void a(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                wu wuVar = (wu) this.b.get(context);
                if (wuVar == null) {
                    wuVar = new wu();
                    this.b.put(context, wuVar);
                }
                wuVar.e(j, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable b(Context context, int i) {
        int i2;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableD = d(context, j);
        if (drawableD != null) {
            return drawableD;
        }
        LayerDrawable layerDrawableC = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{e(context, R.drawable.abc_cab_background_internal_bg), e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else {
                if (i == R.drawable.abc_ratingbar_material) {
                    i2 = R.dimen.abc_star_big;
                } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                    i2 = R.dimen.abc_star_medium;
                } else if (i == R.drawable.abc_ratingbar_small_material) {
                    i2 = R.dimen.abc_star_small;
                }
                layerDrawableC = v4.c(this, context, i2);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable d(Context context, long j) {
        wu wuVar = (wu) this.b.get(context);
        if (wuVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) wuVar.c(j);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int i = yn0.i(wuVar.g, wuVar.i, j);
            if (i >= 0) {
                Object[] objArr = wuVar.h;
                Object obj = objArr[i];
                Object obj2 = xu.a;
                if (obj != obj2) {
                    objArr[i] = obj2;
                    wuVar.f = true;
                }
            }
        }
        return null;
    }

    public final synchronized Drawable e(Context context, int i) {
        return f(context, i, false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c4 A[Catch: all -> 0x00d3, TryCatch #0 {, blocks: (B:3:0x0001, B:12:0x0026, B:14:0x002c, B:16:0x0032, B:18:0x0039, B:25:0x004e, B:23:0x004a, B:26:0x0053, B:30:0x006a, B:31:0x008d, B:38:0x00a0, B:39:0x00c4, B:44:0x00cf, B:6:0x0006, B:8:0x0012, B:10:0x0016, B:51:0x00d8, B:52:0x00e1), top: B:55:0x0001 }] */
    public final synchronized Drawable f(Context context, int i, boolean z) {
        Drawable drawableB;
        PorterDuff.Mode mode;
        Drawable drawableFindDrawableByLayerId;
        int iC;
        if (!this.d) {
            this.d = true;
            Drawable drawableE = e(context, R.drawable.abc_vector_test);
            if (drawableE == null || (!(drawableE instanceof ho0) && !"android.graphics.drawable.VectorDrawable".equals(drawableE.getClass().getName()))) {
                this.d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableB = b(context, i);
        if (drawableB == null) {
            drawableB = context.getDrawable(i);
        }
        if (drawableB != null) {
            ColorStateList colorStateListH = h(context, i);
            PorterDuff.Mode mode2 = null;
            if (colorStateListH != null) {
                drawableB = drawableB.mutate();
                drawableB.setTintList(colorStateListH);
                if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                    mode2 = PorterDuff.Mode.MULTIPLY;
                }
                if (mode2 != null) {
                    drawableB.setTintMode(mode2);
                }
            } else if (this.e != null) {
                if (i == R.drawable.abc_seekbar_track_material) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawableB;
                    Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(android.R.id.background);
                    int iC2 = ok0.c(context, R.attr.colorControlNormal);
                    mode = w4.b;
                    v4.f(drawableFindDrawableByLayerId2, iC2, mode);
                    v4.f(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), ok0.c(context, R.attr.colorControlNormal), mode);
                    drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.progress);
                    iC = ok0.c(context, R.attr.colorControlActivated);
                } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                    LayerDrawable layerDrawable2 = (LayerDrawable) drawableB;
                    Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                    int iB = ok0.b(context, R.attr.colorControlNormal);
                    mode = w4.b;
                    v4.f(drawableFindDrawableByLayerId3, iB, mode);
                    v4.f(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), ok0.c(context, R.attr.colorControlActivated), mode);
                    drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(android.R.id.progress);
                    iC = ok0.c(context, R.attr.colorControlActivated);
                } else if (!i(context, i, drawableB)) {
                    drawableB = null;
                }
                v4.f(drawableFindDrawableByLayerId, iC, mode);
            } else if (!i(context, i, drawableB) && z) {
                drawableB = null;
            }
        }
        if (drawableB != null) {
            uh.a(drawableB);
        }
        return drawableB;
    }

    public final synchronized ColorStateList h(Context context, int i) {
        ColorStateList colorStateList;
        yh0 yh0Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (yh0Var = (yh0) weakHashMap.get(context)) == null) ? null : (ColorStateList) yh0Var.c(i);
        if (colorStateList == null) {
            v4 v4Var = this.e;
            if (v4Var != null) {
                colorStateListD = v4Var.d(context, i);
            }
            if (colorStateListD != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                yh0 yh0Var2 = (yh0) this.a.get(context);
                if (yh0Var2 == null) {
                    yh0Var2 = new yh0();
                    this.a.put(context, yh0Var2);
                }
                yh0Var2.a(i, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x006c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    public final boolean i(Context context, int i, Drawable drawable) {
        int i2;
        boolean z;
        int iRound;
        Drawable drawableMutate;
        int iC;
        v4 v4Var = this.e;
        if (v4Var == null) {
            return false;
        }
        PorterDuff.Mode mode = w4.b;
        if (v4.a((int[]) v4Var.b, i)) {
            i2 = R.attr.colorControlNormal;
        } else if (v4.a((int[]) v4Var.d, i)) {
            i2 = R.attr.colorControlActivated;
        } else {
            if (!v4.a((int[]) v4Var.e, i)) {
                if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                    z = true;
                    iRound = Math.round(40.8f);
                    i2 = 16842800;
                } else {
                    if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        z = false;
                    }
                    iRound = -1;
                }
                if (z) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                iC = ok0.c(context, i2);
                synchronized (w4.class) {
                    PorterDuffColorFilter porterDuffColorFilterG = g(iC, mode);
                }
                drawableMutate.setColorFilter(porterDuffColorFilterG);
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i2 = 16842801;
        }
        z = true;
        iRound = -1;
        if (z) {
            return false;
        }
        drawableMutate = drawable.mutate();
        iC = ok0.c(context, i2);
        synchronized (w4.class) {
            PorterDuffColorFilter porterDuffColorFilterG2 = g(iC, mode);
            drawableMutate.setColorFilter(porterDuffColorFilterG2);
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }
    }
}
