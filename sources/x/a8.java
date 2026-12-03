package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fastclicker.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a8 extends Drawable implements ck0 {
    public final WeakReference f;
    public final ux g;
    public final dk0 h;
    public final Rect i;
    public final c8 j;
    public float k;
    public float l;
    public final int m;
    public float n;
    public float o;
    public float p;
    public WeakReference q;
    public WeakReference r;

    public a8(Context context, b8 b8Var) {
        xj0 xj0Var;
        WeakReference weakReference = new WeakReference(context);
        this.f = weakReference;
        va0.w(context, va0.y, "Theme.MaterialComponents");
        this.i = new Rect();
        dk0 dk0Var = new dk0(this);
        this.h = dk0Var;
        TextPaint textPaint = dk0Var.a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        c8 c8Var = new c8(context, b8Var);
        this.j = c8Var;
        boolean zE = e();
        b8 b8Var2 = c8Var.b;
        ux uxVar = new ux(tg0.a(context, zE ? b8Var2.l.intValue() : b8Var2.j.intValue(), e() ? b8Var2.m.intValue() : b8Var2.k.intValue(), new f(0)).a());
        this.g = uxVar;
        g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && dk0Var.g != (xj0Var = new xj0(context2, b8Var2.i.intValue()))) {
            dk0Var.b(xj0Var, context2);
            textPaint.setColor(b8Var2.h.intValue());
            invalidateSelf();
            i();
            invalidateSelf();
        }
        int i = b8Var2.q;
        if (i != -2) {
            this.m = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.m = b8Var2.r;
        }
        dk0Var.e = true;
        i();
        invalidateSelf();
        dk0Var.e = true;
        g();
        i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(b8Var2.g.intValue());
        if (uxVar.f.c != colorStateListValueOf) {
            uxVar.l(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(b8Var2.h.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.q;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.q.get();
            WeakReference weakReference3 = this.r;
            h(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        i();
        setVisible(b8Var2.y.booleanValue(), false);
    }

    @Override // x.ck0
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        c8 c8Var = this.j;
        b8 b8Var = c8Var.b;
        String str = b8Var.o;
        boolean z = str != null;
        WeakReference weakReference = this.f;
        if (z) {
            int i = b8Var.q;
            if (i == -2 || str == null || str.length() <= i) {
                return str;
            }
            Context context = (Context) weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i - 1), "…");
        }
        if (!f()) {
            return null;
        }
        int i2 = this.m;
        b8 b8Var2 = c8Var.b;
        if (i2 == -2 || d() <= this.m) {
            return NumberFormat.getInstance(b8Var2.s).format(d());
        }
        Context context2 = (Context) weakReference.get();
        return context2 == null ? "" : String.format(b8Var2.s, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.m), "+");
    }

    public final FrameLayout c() {
        WeakReference weakReference = this.r;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int d() {
        int i = this.j.b.p;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.g.draw(canvas);
        if (!e() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        dk0 dk0Var = this.h;
        dk0Var.a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.l - rect.exactCenterY();
        canvas.drawText(strB, this.k, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), dk0Var.a);
    }

    public final boolean e() {
        return this.j.b.o != null || f();
    }

    public final boolean f() {
        b8 b8Var = this.j.b;
        return b8Var.o == null && b8Var.p != -1;
    }

    public final void g() {
        Context context = (Context) this.f.get();
        if (context == null) {
            return;
        }
        boolean zE = e();
        c8 c8Var = this.j;
        this.g.setShapeAppearanceModel(tg0.a(context, zE ? c8Var.b.l.intValue() : c8Var.b.j.intValue(), e() ? c8Var.b.m.intValue() : c8Var.b.k.intValue(), new f(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j.b.n;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.i.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.i.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(View view, FrameLayout frameLayout) {
        this.q = new WeakReference(view);
        this.r = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        i();
        invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0209  */
    /* JADX WARN: Code duplicated, block: B:102:0x0221  */
    /* JADX WARN: Code duplicated, block: B:105:0x022a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0242  */
    /* JADX WARN: Code duplicated, block: B:109:0x0247  */
    /* JADX WARN: Code duplicated, block: B:112:0x0254  */
    /* JADX WARN: Code duplicated, block: B:115:0x0261  */
    /* JADX WARN: Code duplicated, block: B:118:0x026e  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    public final void i() {
        float f;
        float y;
        float x2;
        float y2;
        float x3;
        float height;
        float width;
        WeakReference weakReference = this.f;
        Context context = (Context) weakReference.get();
        WeakReference weakReference2 = this.q;
        View view = weakReference2 != null ? (View) weakReference2.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.i;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference3 = this.r;
        ViewGroup viewGroup = weakReference3 != null ? (ViewGroup) weakReference3.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        boolean zE = e();
        c8 c8Var = this.j;
        float fRound = zE ? c8Var.d : c8Var.c;
        this.n = fRound;
        if (fRound != -1.0f) {
            this.o = fRound;
        } else {
            this.o = Math.round((e() ? c8Var.g : c8Var.e) / 2.0f);
            fRound = Math.round((e() ? c8Var.h : c8Var.f) / 2.0f);
        }
        this.p = fRound;
        if (e()) {
            String strB = b();
            float f2 = this.o;
            dk0 dk0Var = this.h;
            if (dk0Var.e) {
                dk0Var.a(strB);
            }
            this.o = Math.max(f2, (dk0Var.c / 2.0f) + c8Var.b.z.intValue());
            float f3 = this.p;
            if (dk0Var.e) {
                dk0Var.a(strB);
            }
            float fMax = Math.max(f3, (dk0Var.d / 2.0f) + c8Var.b.A.intValue());
            this.p = fMax;
            this.o = Math.max(this.o, fMax);
        }
        int iIntValue = c8Var.b.C.intValue();
        boolean zE2 = e();
        b8 b8Var = c8Var.b;
        if (zE2) {
            iIntValue = b8Var.E.intValue();
            Context context2 = (Context) weakReference.get();
            if (context2 != null) {
                iIntValue = m3.c(m3.b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f), iIntValue, iIntValue - b8Var.H.intValue());
            }
        }
        int i = c8Var.k;
        if (i == 0) {
            iIntValue -= Math.round(this.p);
        }
        int iIntValue2 = b8Var.G.intValue() + iIntValue;
        int iIntValue3 = b8Var.f16x.intValue();
        this.l = (iIntValue3 == 8388691 || iIntValue3 == 8388693) ? rect3.bottom - iIntValue2 : rect3.top + iIntValue2;
        int iIntValue4 = e() ? b8Var.D.intValue() : b8Var.B.intValue();
        if (i == 1) {
            iIntValue4 += e() ? c8Var.j : c8Var.i;
        }
        int iIntValue5 = b8Var.F.intValue() + iIntValue4;
        int iIntValue6 = b8Var.f16x.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = lp0.a;
            if (view.getLayoutDirection() == 0) {
                f = (rect3.left - this.o) + iIntValue5;
            } else {
                f = (rect3.right + this.o) - iIntValue5;
            }
        } else {
            WeakHashMap weakHashMap2 = lp0.a;
            if (view.getLayoutDirection() == 0) {
                f = (rect3.right + this.o) - iIntValue5;
            } else {
                f = (rect3.left - this.o) + iIntValue5;
            }
        }
        this.k = f;
        if (b8Var.I.booleanValue()) {
            View viewC = c();
            if (viewC != null) {
                FrameLayout frameLayoutC = c();
                if (frameLayoutC == null || frameLayoutC.getId() != R.id.mtrl_anchor_parent) {
                    y = 0.0f;
                    x2 = 0.0f;
                } else if (viewC.getParent() instanceof View) {
                    y = viewC.getY();
                    x2 = viewC.getX();
                    viewC = (View) viewC.getParent();
                }
                y2 = viewC.getY() + (this.l - this.p) + y;
                x3 = viewC.getX() + (this.k - this.o) + x2;
                if (viewC.getParent() instanceof View) {
                    height = ((this.l + this.p) - (((View) viewC.getParent()).getHeight() - viewC.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewC.getParent() instanceof View) {
                    width = ((this.k + this.o) - (((View) viewC.getParent()).getWidth() - viewC.getX())) + x2;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.l = Math.abs(y2) + this.l;
                }
                if (x3 < 0.0f) {
                    this.k = Math.abs(x3) + this.k;
                }
                if (height > 0.0f) {
                    this.l -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.k -= Math.abs(width);
                }
            } else if (view.getParent() instanceof View) {
                float y3 = view.getY();
                x2 = view.getX();
                View view2 = (View) view.getParent();
                y = y3;
                viewC = view2;
                y2 = viewC.getY() + (this.l - this.p) + y;
                x3 = viewC.getX() + (this.k - this.o) + x2;
                if (viewC.getParent() instanceof View) {
                    height = ((this.l + this.p) - (((View) viewC.getParent()).getHeight() - viewC.getY())) + y;
                } else {
                    height = 0.0f;
                }
                if (viewC.getParent() instanceof View) {
                    width = ((this.k + this.o) - (((View) viewC.getParent()).getWidth() - viewC.getX())) + x2;
                } else {
                    width = 0.0f;
                }
                if (y2 < 0.0f) {
                    this.l = Math.abs(y2) + this.l;
                }
                if (x3 < 0.0f) {
                    this.k = Math.abs(x3) + this.k;
                }
                if (height > 0.0f) {
                    this.l -= Math.abs(height);
                }
                if (width > 0.0f) {
                    this.k -= Math.abs(width);
                }
            }
        }
        float f4 = this.k;
        float f5 = this.l;
        float f6 = this.o;
        float f7 = this.p;
        rect2.set((int) (f4 - f6), (int) (f5 - f7), (int) (f4 + f6), (int) (f5 + f7));
        float f8 = this.n;
        ux uxVar = this.g;
        if (f8 != -1.0f) {
            sg0 sg0VarE = uxVar.f.a.e();
            sg0VarE.e = new f(f8);
            sg0VarE.f = new f(f8);
            sg0VarE.g = new f(f8);
            sg0VarE.h = new f(f8);
            uxVar.setShapeAppearanceModel(sg0VarE.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        uxVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, x.ck0
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        c8 c8Var = this.j;
        c8Var.a.n = i;
        c8Var.b.n = i;
        this.h.a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
