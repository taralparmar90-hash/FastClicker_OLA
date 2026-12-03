package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ux extends Drawable implements eh0 {
    public static final Paint B;
    public final boolean A;
    public tx f;
    public final ch0[] g;
    public final ch0[] h;
    public final BitSet i;
    public boolean j;
    public final Matrix k;
    public final Path l;
    public final Path m;
    public final RectF n;
    public final RectF o;
    public final Region p;
    public final Region q;
    public tg0 r;
    public final Paint s;
    public final Paint t;
    public final rg0 u;
    public final f0 v;
    public final vg0 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public PorterDuffColorFilter f50x;
    public PorterDuffColorFilter y;
    public final RectF z;

    static {
        Paint paint = new Paint(1);
        B = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public ux() {
        this(new tg0());
    }

    public final void b(RectF rectF, Path path) {
        vg0 vg0Var = this.w;
        tx txVar = this.f;
        vg0Var.a(txVar.a, txVar.j, rectF, this.v, path);
        if (this.f.i != 1.0f) {
            Matrix matrix = this.k;
            matrix.reset();
            float f = this.f.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.z, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int iD;
        if (colorStateList == null || mode == null) {
            return (!z || (iD = d((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iD, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int d(int i) {
        tx txVar = this.f;
        float f = txVar.n + txVar.o + txVar.m;
        ni niVar = txVar.b;
        return niVar != null ? niVar.a(i, f) : i;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth;
        Paint paint = this.s;
        paint.setColorFilter(this.f50x);
        int alpha = paint.getAlpha();
        int i = this.f.l;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.t;
        paint2.setColorFilter(this.y);
        paint2.setStrokeWidth(this.f.k);
        int alpha2 = paint2.getAlpha();
        int i2 = this.f.l;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.j;
        Path path = this.l;
        if (z) {
            float f = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            tg0 tg0Var = this.f.a;
            sg0 sg0VarE = tg0Var.e();
            se p2Var = tg0Var.e;
            if (!(p2Var instanceof ta0)) {
                p2Var = new p2(f, p2Var);
            }
            sg0VarE.e = p2Var;
            se p2Var2 = tg0Var.f;
            if (!(p2Var2 instanceof ta0)) {
                p2Var2 = new p2(f, p2Var2);
            }
            sg0VarE.f = p2Var2;
            se p2Var3 = tg0Var.h;
            if (!(p2Var3 instanceof ta0)) {
                p2Var3 = new p2(f, p2Var3);
            }
            sg0VarE.h = p2Var3;
            se p2Var4 = tg0Var.g;
            if (!(p2Var4 instanceof ta0)) {
                p2Var4 = new p2(f, p2Var4);
            }
            sg0VarE.g = p2Var4;
            tg0 tg0VarA = sg0VarE.a();
            this.r = tg0VarA;
            vg0 vg0Var = this.w;
            float f2 = this.f.j;
            RectF rectF = this.o;
            rectF.set(h());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            vg0Var.a(tg0VarA, f2, rectF, null, this.m);
            b(h(), path);
            this.j = false;
        }
        tx txVar = this.f;
        int i3 = txVar.p;
        if (i3 != 1 && txVar.q > 0) {
            if (i3 != 2) {
                int i4 = Build.VERSION.SDK_INT;
                if (!txVar.a.d(h()) && !path.isConvex() && i4 < 29) {
                    canvas.save();
                    tx txVar2 = this.f;
                    int iSin = (int) (Math.sin(Math.toRadians(txVar2.s)) * ((double) txVar2.r));
                    tx txVar3 = this.f;
                    canvas.translate(iSin, (int) (Math.cos(Math.toRadians(txVar3.s)) * ((double) txVar3.r)));
                    if (!this.A) {
                        RectF rectF2 = this.z;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f.q * 2) + ((int) rectF2.width()) + iWidth, (this.f.q * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f3 = (getBounds().left - this.f.q) - iWidth;
                        float f4 = (getBounds().top - this.f.q) - iHeight;
                        canvas2.translate(-f3, -f4);
                        e(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                        bitmapCreateBitmap.recycle();
                    } else {
                        e(canvas);
                    }
                    canvas.restore();
                }
            } else {
                canvas.save();
                tx txVar4 = this.f;
                int iSin2 = (int) (Math.sin(Math.toRadians(txVar4.s)) * ((double) txVar4.r));
                tx txVar5 = this.f;
                canvas.translate(iSin2, (int) (Math.cos(Math.toRadians(txVar5.s)) * ((double) txVar5.r)));
                if (!this.A) {
                    RectF rectF3 = this.z;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                e(canvas);
                canvas.restore();
            }
        }
        tx txVar6 = this.f;
        Paint.Style style = txVar6.u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            f(canvas, paint, path, txVar6.a, h());
        }
        if (i()) {
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        this.i.cardinality();
        int i = this.f.r;
        Path path = this.l;
        rg0 rg0Var = this.u;
        if (i != 0) {
            canvas.drawPath(path, rg0Var.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            ch0 ch0Var = this.g[i2];
            int i3 = this.f.q;
            Matrix matrix = ch0.b;
            ch0Var.a(matrix, rg0Var, i3, canvas);
            this.h[i2].a(matrix, rg0Var, this.f.q, canvas);
        }
        if (this.A) {
            tx txVar = this.f;
            int iSin = (int) (Math.sin(Math.toRadians(txVar.s)) * ((double) txVar.r));
            tx txVar2 = this.f;
            int iCos = (int) (Math.cos(Math.toRadians(txVar2.s)) * ((double) txVar2.r));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, B);
            canvas.translate(iSin, iCos);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, tg0 tg0Var, RectF rectF) {
        if (!tg0Var.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = tg0Var.f.a(rectF) * this.f.j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void g(Canvas canvas) {
        Paint paint = this.t;
        Path path = this.m;
        tg0 tg0Var = this.r;
        RectF rectF = this.o;
        rectF.set(h());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        f(canvas, paint, path, tg0Var, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        tx txVar = this.f;
        if (txVar.p == 2) {
            return;
        }
        if (txVar.a.d(h())) {
            outline.setRoundRect(getBounds(), this.f.a.e.a(h()) * this.f.j);
            return;
        }
        RectF rectFH = h();
        Path path = this.l;
        b(rectFH, path);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            th.a(outline, path);
            return;
        }
        if (i >= 29) {
            try {
                sh.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            sh.a(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.p;
        region.set(bounds);
        RectF rectFH = h();
        Path path = this.l;
        b(rectFH, path);
        Region region2 = this.q;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        RectF rectF = this.n;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean i() {
        Paint.Style style = this.f.u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.t.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.j = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f.f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f.e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f.d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f.c) != null && colorStateList4.isStateful())));
    }

    public final void j(Context context) {
        this.f.b = new ni(context);
        o();
    }

    public final void k(float f) {
        tx txVar = this.f;
        if (txVar.n != f) {
            txVar.n = f;
            o();
        }
    }

    public final void l(ColorStateList colorStateList) {
        tx txVar = this.f;
        if (txVar.c != colorStateList) {
            txVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean m(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f.c == null || color2 == (colorForState2 = this.f.c.getColorForState(iArr, (color2 = (paint2 = this.s).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f.d == null || color == (colorForState = this.f.d.getColorForState(iArr, (color = (paint = this.t).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f = new tx(this.f);
        return this;
    }

    public final boolean n() {
        PorterDuffColorFilter porterDuffColorFilter = this.f50x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.y;
        tx txVar = this.f;
        this.f50x = c(txVar.f, txVar.g, this.s, true);
        tx txVar2 = this.f;
        this.y = c(txVar2.e, txVar2.g, this.t, false);
        tx txVar3 = this.f;
        if (txVar3.t) {
            int colorForState = txVar3.f.getColorForState(getState(), 0);
            rg0 rg0Var = this.u;
            rg0Var.getClass();
            rg0Var.d = hc.d(colorForState, 68);
            rg0Var.e = hc.d(colorForState, 20);
            rg0Var.f = hc.d(colorForState, 0);
            rg0Var.a.setColor(rg0Var.d);
        }
        return (Objects.equals(porterDuffColorFilter, this.f50x) && Objects.equals(porterDuffColorFilter2, this.y)) ? false : true;
    }

    public final void o() {
        tx txVar = this.f;
        float f = txVar.n + txVar.o;
        txVar.q = (int) Math.ceil(0.75f * f);
        this.f.r = (int) Math.ceil(f * 0.25f);
        n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.j = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, x.ck0
    public boolean onStateChange(int[] iArr) {
        boolean z = m(iArr) || n();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        tx txVar = this.f;
        if (txVar.l != i) {
            txVar.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f.getClass();
        super.invalidateSelf();
    }

    @Override // x.eh0
    public final void setShapeAppearanceModel(tg0 tg0Var) {
        this.f.a = tg0Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f.f = colorStateList;
        n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        tx txVar = this.f;
        if (txVar.g != mode) {
            txVar.g = mode;
            n();
            super.invalidateSelf();
        }
    }

    public ux(Context context, AttributeSet attributeSet, int i, int i2) {
        this(tg0.b(context, attributeSet, i, i2).a());
    }

    public ux(tx txVar) {
        vg0 vg0Var;
        this.g = new ch0[4];
        this.h = new ch0[4];
        this.i = new BitSet(8);
        this.k = new Matrix();
        this.l = new Path();
        this.m = new Path();
        this.n = new RectF();
        this.o = new RectF();
        this.p = new Region();
        this.q = new Region();
        Paint paint = new Paint(1);
        this.s = paint;
        Paint paint2 = new Paint(1);
        this.t = paint2;
        this.u = new rg0();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            vg0Var = ug0.a;
        } else {
            vg0Var = new vg0();
        }
        this.w = vg0Var;
        this.z = new RectF();
        this.A = true;
        this.f = txVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        n();
        m(getState());
        this.v = new f0(this);
    }

    public ux(tg0 tg0Var) {
        this(new tx(tg0Var));
    }
}
