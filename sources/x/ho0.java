package x;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ho0 extends xn0 {
    public static final PorterDuff.Mode o = PorterDuff.Mode.SRC_IN;
    public fo0 g;
    public PorterDuffColorFilter h;
    public ColorFilter i;
    public boolean j;
    public boolean k;
    public final float[] l;
    public final Matrix m;
    public final Rect n;

    public ho0() {
        this.k = true;
        this.l = new float[9];
        this.m = new Matrix();
        this.n = new Rect();
        fo0 fo0Var = new fo0();
        fo0Var.c = null;
        fo0Var.d = o;
        fo0Var.b = new eo0();
        this.g = fo0Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.n;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.i;
        if (colorFilter == null) {
            colorFilter = this.h;
        }
        Matrix matrix = this.m;
        canvas.getMatrix(matrix);
        float[] fArr = this.l;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        fo0 fo0Var = this.g;
        Bitmap bitmap = fo0Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != fo0Var.f.getHeight()) {
            fo0Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            fo0Var.k = true;
        }
        if (this.k) {
            fo0 fo0Var2 = this.g;
            if (fo0Var2.k || fo0Var2.g != fo0Var2.c || fo0Var2.h != fo0Var2.d || fo0Var2.j != fo0Var2.e || fo0Var2.i != fo0Var2.b.getRootAlpha()) {
                fo0 fo0Var3 = this.g;
                fo0Var3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(fo0Var3.f);
                eo0 eo0Var = fo0Var3.b;
                eo0Var.a(eo0Var.g, eo0.p, canvas2, iMin, iMin2);
                fo0 fo0Var4 = this.g;
                fo0Var4.g = fo0Var4.c;
                fo0Var4.h = fo0Var4.d;
                fo0Var4.i = fo0Var4.b.getRootAlpha();
                fo0Var4.j = fo0Var4.e;
                fo0Var4.k = false;
            }
        } else {
            fo0 fo0Var5 = this.g;
            fo0Var5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(fo0Var5.f);
            eo0 eo0Var2 = fo0Var5.b;
            eo0Var2.a(eo0Var2.g, eo0.p, canvas3, iMin, iMin2);
        }
        fo0 fo0Var6 = this.g;
        if (fo0Var6.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (fo0Var6.l == null) {
                Paint paint2 = new Paint();
                fo0Var6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            fo0Var6.l.setAlpha(fo0Var6.b.getRootAlpha());
            fo0Var6.l.setColorFilter(colorFilter);
            paint = fo0Var6.l;
        }
        canvas.drawBitmap(fo0Var6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.getAlpha() : this.g.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.getColorFilter() : this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f != null) {
            return new go0(this.f.getConstantState());
        }
        this.g.a = getChangingConfigurations();
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.g.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.g.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f;
        return drawable != null ? drawable.isAutoMirrored() : this.g.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            fo0 fo0Var = this.g;
            if (fo0Var != null) {
                eo0 eo0Var = fo0Var.b;
                if (eo0Var.n == null) {
                    eo0Var.n = Boolean.valueOf(eo0Var.g.a());
                }
                if (eo0Var.n.booleanValue() || ((colorStateList = this.g.c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.j && super.mutate() == this) {
            fo0 fo0Var = this.g;
            fo0 fo0Var2 = new fo0();
            fo0Var2.c = null;
            fo0Var2.d = o;
            if (fo0Var != null) {
                fo0Var2.a = fo0Var.a;
                eo0 eo0Var = new eo0(fo0Var.b);
                fo0Var2.b = eo0Var;
                if (fo0Var.b.e != null) {
                    eo0Var.e = new Paint(fo0Var.b.e);
                }
                if (fo0Var.b.d != null) {
                    fo0Var2.b.d = new Paint(fo0Var.b.d);
                }
                fo0Var2.c = fo0Var.c;
                fo0Var2.d = fo0Var.d;
                fo0Var2.e = fo0Var.e;
            }
            this.g = fo0Var2;
            this.j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        fo0 fo0Var = this.g;
        ColorStateList colorStateList = fo0Var.c;
        if (colorStateList == null || (mode = fo0Var.d) == null) {
            z = false;
        } else {
            this.h = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        eo0 eo0Var = fo0Var.b;
        if (eo0Var.n == null) {
            eo0Var.n = Boolean.valueOf(eo0Var.g.a());
        }
        if (eo0Var.n.booleanValue()) {
            boolean zB = fo0Var.b.g.b(iArr);
            fo0Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.g.b.getRootAlpha() != i) {
            this.g.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.g.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.i = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f;
        if (drawable != null) {
            vt.I(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        fo0 fo0Var = this.g;
        if (fo0Var.c != colorStateList) {
            fo0Var.c = colorStateList;
            this.h = a(colorStateList, fo0Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        fo0 fo0Var = this.g;
        if (fo0Var.d != mode) {
            fo0Var.d = mode;
            this.h = a(fo0Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public ho0(fo0 fo0Var) {
        this.k = true;
        this.l = new float[9];
        this.m = new Matrix();
        this.n = new Rect();
        this.g = fo0Var;
        this.h = a(fo0Var.c, fo0Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        eo0 eo0Var;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        fo0 fo0Var = this.g;
        fo0Var.b = new eo0();
        TypedArray typedArrayE = vt.E(resources, theme, attributeSet, eq.b);
        fo0 fo0Var2 = this.g;
        eo0 eo0Var2 = fo0Var2.b;
        int i4 = !vt.x(xmlPullParser, "tintMode") ? -1 : typedArrayE.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i5 = 3;
        if (i4 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i4 != 5) {
            if (i4 != 9) {
                switch (i4) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        fo0Var2.d = mode;
        int i6 = 1;
        ColorStateList colorStateListA = null;
        boolean z3 = false;
        if (vt.x(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayE.getValue(1, typedValue);
            int i7 = typedValue.type;
            if (i7 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i7 < 28 || i7 > 31) {
                Resources resources2 = typedArrayE.getResources();
                int resourceId = typedArrayE.getResourceId(1, 0);
                ThreadLocal threadLocal = gc.a;
                try {
                    colorStateListA = gc.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            fo0Var2.c = colorStateList;
        }
        boolean z4 = fo0Var2.e;
        if (vt.x(xmlPullParser, "autoMirrored")) {
            z4 = typedArrayE.getBoolean(5, z4);
        }
        fo0Var2.e = z4;
        float f = eo0Var2.j;
        if (vt.x(xmlPullParser, "viewportWidth")) {
            f = typedArrayE.getFloat(7, f);
        }
        eo0Var2.j = f;
        float f2 = eo0Var2.k;
        if (vt.x(xmlPullParser, "viewportHeight")) {
            f2 = typedArrayE.getFloat(8, f2);
        }
        eo0Var2.k = f2;
        if (eo0Var2.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        eo0Var2.h = typedArrayE.getDimension(3, eo0Var2.h);
        float dimension = typedArrayE.getDimension(2, eo0Var2.i);
        eo0Var2.i = dimension;
        if (eo0Var2.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayE.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = eo0Var2.getAlpha();
        if (vt.x(xmlPullParser, "alpha")) {
            alpha = typedArrayE.getFloat(4, alpha);
        }
        eo0Var2.setAlpha(alpha);
        String string = typedArrayE.getString(0);
        if (string != null) {
            eo0Var2.m = string;
            eo0Var2.o.put(string, eo0Var2);
        }
        typedArrayE.recycle();
        fo0Var.a = getChangingConfigurations();
        fo0Var.k = true;
        fo0 fo0Var3 = this.g;
        eo0 eo0Var3 = fo0Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(eo0Var3.g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z5 = true;
        while (eventType != i6 && (xmlPullParser.getDepth() >= depth || eventType != i5)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                bo0 bo0Var = (bo0) arrayDeque.peek();
                boolean zEquals = "path".equals(name);
                i = depth;
                e7 e7Var = eo0Var3.o;
                if (zEquals) {
                    ao0 ao0Var = new ao0();
                    ao0Var.f = 0.0f;
                    ao0Var.h = 1.0f;
                    ao0Var.i = 1.0f;
                    ao0Var.j = 0.0f;
                    ao0Var.k = 1.0f;
                    ao0Var.l = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    ao0Var.m = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    ao0Var.n = join2;
                    eo0Var = eo0Var3;
                    ao0Var.o = 4.0f;
                    TypedArray typedArrayE2 = vt.E(resources, theme, attributeSet, eq.d);
                    if (vt.x(xmlPullParser, "pathData")) {
                        String string2 = typedArrayE2.getString(0);
                        if (string2 != null) {
                            ao0Var.b = string2;
                        }
                        String string3 = typedArrayE2.getString(2);
                        if (string3 != null) {
                            ao0Var.a = vt.k(string3);
                        }
                        ao0Var.g = vt.t(typedArrayE2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = ao0Var.i;
                        if (vt.x(xmlPullParser, "fillAlpha")) {
                            f3 = typedArrayE2.getFloat(12, f3);
                        }
                        ao0Var.i = f3;
                        int i8 = !vt.x(xmlPullParser, "strokeLineCap") ? -1 : typedArrayE2.getInt(8, -1);
                        Paint.Cap cap3 = ao0Var.m;
                        if (i8 == 0) {
                            cap = cap2;
                        } else if (i8 != 1) {
                            cap = i8 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        ao0Var.m = cap;
                        int i9 = !vt.x(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayE2.getInt(9, -1);
                        Paint.Join join3 = ao0Var.n;
                        if (i9 == 0) {
                            join = join2;
                        } else if (i9 != 1) {
                            join = i9 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        ao0Var.n = join;
                        float f4 = ao0Var.o;
                        if (vt.x(xmlPullParser, "strokeMiterLimit")) {
                            f4 = typedArrayE2.getFloat(10, f4);
                        }
                        ao0Var.o = f4;
                        ao0Var.e = vt.t(typedArrayE2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = ao0Var.h;
                        if (vt.x(xmlPullParser, "strokeAlpha")) {
                            f5 = typedArrayE2.getFloat(11, f5);
                        }
                        ao0Var.h = f5;
                        float f6 = ao0Var.f;
                        if (vt.x(xmlPullParser, "strokeWidth")) {
                            f6 = typedArrayE2.getFloat(4, f6);
                        }
                        ao0Var.f = f6;
                        float f7 = ao0Var.k;
                        if (vt.x(xmlPullParser, "trimPathEnd")) {
                            f7 = typedArrayE2.getFloat(6, f7);
                        }
                        ao0Var.k = f7;
                        float f8 = ao0Var.l;
                        if (vt.x(xmlPullParser, "trimPathOffset")) {
                            f8 = typedArrayE2.getFloat(7, f8);
                        }
                        ao0Var.l = f8;
                        float f9 = ao0Var.j;
                        if (vt.x(xmlPullParser, "trimPathStart")) {
                            f9 = typedArrayE2.getFloat(5, f9);
                        }
                        ao0Var.j = f9;
                        int i10 = ao0Var.c;
                        if (vt.x(xmlPullParser, "fillType")) {
                            i10 = typedArrayE2.getInt(13, i10);
                        }
                        ao0Var.c = i10;
                    }
                    typedArrayE2.recycle();
                    bo0Var.b.add(ao0Var);
                    if (ao0Var.getPathName() != null) {
                        e7Var.put(ao0Var.getPathName(), ao0Var);
                    }
                    fo0Var3.a |= ao0Var.d;
                    z2 = false;
                    i2 = 1;
                    z5 = false;
                } else {
                    eo0Var = eo0Var3;
                    if ("clip-path".equals(name)) {
                        zn0 zn0Var = new zn0();
                        if (vt.x(xmlPullParser, "pathData")) {
                            TypedArray typedArrayE3 = vt.E(resources, theme, attributeSet, eq.e);
                            String string4 = typedArrayE3.getString(0);
                            if (string4 != null) {
                                zn0Var.b = string4;
                            }
                            String string5 = typedArrayE3.getString(1);
                            if (string5 != null) {
                                zn0Var.a = vt.k(string5);
                            }
                            zn0Var.c = !vt.x(xmlPullParser, "fillType") ? 0 : typedArrayE3.getInt(2, 0);
                            typedArrayE3.recycle();
                        }
                        bo0Var.b.add(zn0Var);
                        if (zn0Var.getPathName() != null) {
                            e7Var.put(zn0Var.getPathName(), zn0Var);
                        }
                        fo0Var3.a = zn0Var.d | fo0Var3.a;
                    } else if ("group".equals(name)) {
                        bo0 bo0Var2 = new bo0();
                        TypedArray typedArrayE4 = vt.E(resources, theme, attributeSet, eq.c);
                        float f10 = bo0Var2.c;
                        if (vt.x(xmlPullParser, "rotation")) {
                            f10 = typedArrayE4.getFloat(5, f10);
                        }
                        bo0Var2.c = f10;
                        i2 = 1;
                        bo0Var2.d = typedArrayE4.getFloat(1, bo0Var2.d);
                        bo0Var2.e = typedArrayE4.getFloat(2, bo0Var2.e);
                        float f11 = bo0Var2.f;
                        if (vt.x(xmlPullParser, "scaleX")) {
                            f11 = typedArrayE4.getFloat(3, f11);
                        }
                        bo0Var2.f = f11;
                        float f12 = bo0Var2.g;
                        if (vt.x(xmlPullParser, "scaleY")) {
                            f12 = typedArrayE4.getFloat(4, f12);
                        }
                        bo0Var2.g = f12;
                        float f13 = bo0Var2.h;
                        if (vt.x(xmlPullParser, "translateX")) {
                            f13 = typedArrayE4.getFloat(6, f13);
                        }
                        bo0Var2.h = f13;
                        float f14 = bo0Var2.i;
                        if (vt.x(xmlPullParser, "translateY")) {
                            f14 = typedArrayE4.getFloat(7, f14);
                        }
                        bo0Var2.i = f14;
                        z2 = false;
                        String string6 = typedArrayE4.getString(0);
                        if (string6 != null) {
                            bo0Var2.l = string6;
                        }
                        bo0Var2.c();
                        typedArrayE4.recycle();
                        bo0Var.b.add(bo0Var2);
                        arrayDeque.push(bo0Var2);
                        if (bo0Var2.getGroupName() != null) {
                            e7Var.put(bo0Var2.getGroupName(), bo0Var2);
                        }
                        fo0Var3.a = bo0Var2.k | fo0Var3.a;
                    }
                    z2 = false;
                    i2 = 1;
                }
                z = z2;
                i3 = 3;
            } else {
                eo0Var = eo0Var3;
                i = depth;
                i2 = i6;
                z = z3;
                i3 = 3;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i5 = i3;
            z3 = z;
            i6 = i2;
            depth = i;
            eo0Var3 = eo0Var;
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
        this.h = a(fo0Var.c, fo0Var.d);
    }
}
