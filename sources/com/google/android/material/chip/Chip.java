package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import x.cp0;
import x.dk0;
import x.eh0;
import x.eq;
import x.fb;
import x.gb;
import x.gz;
import x.hb;
import x.ib;
import x.il;
import x.lp0;
import x.m70;
import x.px;
import x.q8;
import x.tg0;
import x.us0;
import x.va0;
import x.vs0;
import x.vt;
import x.w3;
import x.xj0;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends w3 implements hb, eh0, Checkable {
    public static final Rect B = new Rect();
    public static final int[] C = {R.attr.state_selected};
    public static final int[] D = {R.attr.state_checkable};
    public final fb A;
    public ib j;
    public InsetDrawable k;
    public RippleDrawable l;
    public View.OnClickListener m;
    public CompoundButton.OnCheckedChangeListener n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public int u;
    public CharSequence v;
    public final gb w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f13x;
    public final Rect y;
    public final RectF z;

    /* JADX WARN: Code duplicated, block: B:100:0x0283  */
    /* JADX WARN: Code duplicated, block: B:103:0x0297  */
    /* JADX WARN: Code duplicated, block: B:106:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:109:0x0350  */
    /* JADX WARN: Code duplicated, block: B:112:0x0370  */
    /* JADX WARN: Code duplicated, block: B:115:0x0383  */
    /* JADX WARN: Code duplicated, block: B:65:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x021e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0238  */
    /* JADX WARN: Code duplicated, block: B:94:0x024e  */
    /* JADX WARN: Code duplicated, block: B:97:0x025d  */
    public Chip(Context context, AttributeSet attributeSet) {
        TextUtils.TruncateAt truncateAt;
        gz gzVarA;
        gz gzVarA2;
        float dimension;
        float dimension2;
        float dimension3;
        float dimension4;
        boolean zHasValue;
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(yn0.p0(context, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.fastclicker.R.attr.chipStyle);
        this.y = new Rect();
        this.z = new RectF();
        this.A = new fb(0, this);
        Context context2 = getContext();
        int i = 1;
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        ib ibVar = new ib(context2, attributeSet);
        Context context3 = ibVar.j0;
        int[] iArr = m70.e;
        TypedArray typedArrayW = va0.W(context3, attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        ibVar.K0 = typedArrayW.hasValue(37);
        Context context4 = ibVar.j0;
        ColorStateList colorStateListY = yn0.y(context4, typedArrayW, 24);
        if (ibVar.C != colorStateListY) {
            ibVar.C = colorStateListY;
            ibVar.onStateChange(ibVar.getState());
        }
        ColorStateList colorStateListY2 = yn0.y(context4, typedArrayW, 11);
        if (ibVar.D != colorStateListY2) {
            ibVar.D = colorStateListY2;
            ibVar.onStateChange(ibVar.getState());
        }
        float dimension5 = typedArrayW.getDimension(19, 0.0f);
        if (ibVar.E != dimension5) {
            ibVar.E = dimension5;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        if (typedArrayW.hasValue(12)) {
            ibVar.C(typedArrayW.getDimension(12, 0.0f));
        }
        ibVar.H(yn0.y(context4, typedArrayW, 22));
        ibVar.I(typedArrayW.getDimension(23, 0.0f));
        ibVar.R(yn0.y(context4, typedArrayW, 36));
        String text = typedArrayW.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(ibVar.J, text);
        dk0 dk0Var = ibVar.p0;
        if (!zEquals) {
            ibVar.J = text;
            dk0Var.e = true;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        xj0 xj0Var = (!typedArrayW.hasValue(0) || (resourceId3 = typedArrayW.getResourceId(0, 0)) == 0) ? null : new xj0(context4, resourceId3);
        xj0Var.k = typedArrayW.getDimension(1, xj0Var.k);
        dk0Var.b(xj0Var, context4);
        int i2 = typedArrayW.getInt(3, 0);
        if (i2 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                ibVar.G(typedArrayW.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    ibVar.G(typedArrayW.getBoolean(15, false));
                }
                ibVar.D(yn0.A(context4, typedArrayW, 14));
                if (typedArrayW.hasValue(17)) {
                    ibVar.F(yn0.y(context4, typedArrayW, 17));
                }
                ibVar.E(typedArrayW.getDimension(16, -1.0f));
                ibVar.O(typedArrayW.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    ibVar.O(typedArrayW.getBoolean(26, false));
                }
                ibVar.J(yn0.A(context4, typedArrayW, 25));
                ibVar.N(yn0.y(context4, typedArrayW, 30));
                ibVar.L(typedArrayW.getDimension(28, 0.0f));
                ibVar.y(typedArrayW.getBoolean(6, false));
                ibVar.B(typedArrayW.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    ibVar.B(typedArrayW.getBoolean(8, false));
                }
                ibVar.z(yn0.A(context4, typedArrayW, 7));
                if (typedArrayW.hasValue(9)) {
                    ibVar.A(yn0.y(context4, typedArrayW, 9));
                }
                if (typedArrayW.hasValue(39) || (resourceId2 = typedArrayW.getResourceId(39, 0)) == 0) {
                    gzVarA = null;
                } else {
                    gzVarA = gz.a(context4, resourceId2);
                }
                ibVar.Z = gzVarA;
                if (typedArrayW.hasValue(33) || (resourceId = typedArrayW.getResourceId(33, 0)) == 0) {
                    gzVarA2 = null;
                } else {
                    gzVarA2 = gz.a(context4, resourceId);
                }
                ibVar.a0 = gzVarA2;
                dimension = typedArrayW.getDimension(21, 0.0f);
                if (ibVar.b0 != dimension) {
                    ibVar.b0 = dimension;
                    ibVar.invalidateSelf();
                    ibVar.w();
                }
                ibVar.Q(typedArrayW.getDimension(35, 0.0f));
                ibVar.P(typedArrayW.getDimension(34, 0.0f));
                dimension2 = typedArrayW.getDimension(41, 0.0f);
                if (ibVar.e0 != dimension2) {
                    ibVar.e0 = dimension2;
                    ibVar.invalidateSelf();
                    ibVar.w();
                }
                dimension3 = typedArrayW.getDimension(40, 0.0f);
                if (ibVar.f0 != dimension3) {
                    ibVar.f0 = dimension3;
                    ibVar.invalidateSelf();
                    ibVar.w();
                }
                ibVar.M(typedArrayW.getDimension(29, 0.0f));
                ibVar.K(typedArrayW.getDimension(27, 0.0f));
                dimension4 = typedArrayW.getDimension(13, 0.0f);
                if (ibVar.i0 != dimension4) {
                    ibVar.i0 = dimension4;
                    ibVar.invalidateSelf();
                    ibVar.w();
                }
                ibVar.J0 = typedArrayW.getDimensionPixelSize(4, Integer.MAX_VALUE);
                typedArrayW.recycle();
                va0.t(context2, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
                va0.v(context2, attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
                this.s = typedArrayObtainStyledAttributes.getBoolean(32, false);
                this.u = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
                typedArrayObtainStyledAttributes.recycle();
                setChipDrawable(ibVar);
                ibVar.k(cp0.e(this));
                va0.t(context2, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
                va0.v(context2, attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
                zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
                typedArrayObtainStyledAttributes2.recycle();
                this.w = new gb(this, this);
                e();
                if (!zHasValue) {
                    setOutlineProvider(new il(i, this));
                }
                setChecked(this.o);
                setText(ibVar.J);
                setEllipsize(ibVar.H0);
                h();
                if (!this.j.I0) {
                    setLines(1);
                    setHorizontallyScrolling(true);
                }
                setGravity(8388627);
                g();
                if (this.s) {
                    setMinHeight(this.u);
                }
                this.t = getLayoutDirection();
                super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: x.eb
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.a.n;
                        if (onCheckedChangeListener != null) {
                            onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                        }
                    }
                });
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        ibVar.H0 = truncateAt;
        ibVar.G(typedArrayW.getBoolean(18, false));
        if (attributeSet != null) {
            ibVar.G(typedArrayW.getBoolean(15, false));
        }
        ibVar.D(yn0.A(context4, typedArrayW, 14));
        if (typedArrayW.hasValue(17)) {
            ibVar.F(yn0.y(context4, typedArrayW, 17));
        }
        ibVar.E(typedArrayW.getDimension(16, -1.0f));
        ibVar.O(typedArrayW.getBoolean(31, false));
        if (attributeSet != null) {
            ibVar.O(typedArrayW.getBoolean(26, false));
        }
        ibVar.J(yn0.A(context4, typedArrayW, 25));
        ibVar.N(yn0.y(context4, typedArrayW, 30));
        ibVar.L(typedArrayW.getDimension(28, 0.0f));
        ibVar.y(typedArrayW.getBoolean(6, false));
        ibVar.B(typedArrayW.getBoolean(10, false));
        if (attributeSet != null) {
            ibVar.B(typedArrayW.getBoolean(8, false));
        }
        ibVar.z(yn0.A(context4, typedArrayW, 7));
        if (typedArrayW.hasValue(9)) {
            ibVar.A(yn0.y(context4, typedArrayW, 9));
        }
        if (typedArrayW.hasValue(39)) {
            gzVarA = null;
        } else {
            gzVarA = null;
        }
        ibVar.Z = gzVarA;
        if (typedArrayW.hasValue(33)) {
            gzVarA2 = null;
        } else {
            gzVarA2 = null;
        }
        ibVar.a0 = gzVarA2;
        dimension = typedArrayW.getDimension(21, 0.0f);
        if (ibVar.b0 != dimension) {
            ibVar.b0 = dimension;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        ibVar.Q(typedArrayW.getDimension(35, 0.0f));
        ibVar.P(typedArrayW.getDimension(34, 0.0f));
        dimension2 = typedArrayW.getDimension(41, 0.0f);
        if (ibVar.e0 != dimension2) {
            ibVar.e0 = dimension2;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        dimension3 = typedArrayW.getDimension(40, 0.0f);
        if (ibVar.f0 != dimension3) {
            ibVar.f0 = dimension3;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        ibVar.M(typedArrayW.getDimension(29, 0.0f));
        ibVar.K(typedArrayW.getDimension(27, 0.0f));
        dimension4 = typedArrayW.getDimension(13, 0.0f);
        if (ibVar.i0 != dimension4) {
            ibVar.i0 = dimension4;
            ibVar.invalidateSelf();
            ibVar.w();
        }
        ibVar.J0 = typedArrayW.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayW.recycle();
        va0.t(context2, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
        va0.v(context2, attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
        this.s = typedArrayObtainStyledAttributes3.getBoolean(32, false);
        this.u = (int) Math.ceil(typedArrayObtainStyledAttributes3.getDimension(20, (float) Math.ceil(TypedValue.applyDimension(1, 48, getContext().getResources().getDisplayMetrics()))));
        typedArrayObtainStyledAttributes3.recycle();
        setChipDrawable(ibVar);
        ibVar.k(cp0.e(this));
        va0.t(context2, attributeSet, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
        va0.v(context2, attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, iArr, com.fastclicker.R.attr.chipStyle, com.fastclicker.R.style.Widget_MaterialComponents_Chip_Action);
        zHasValue = typedArrayObtainStyledAttributes4.hasValue(37);
        typedArrayObtainStyledAttributes4.recycle();
        this.w = new gb(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new il(i, this));
        }
        setChecked(this.o);
        setText(ibVar.J);
        setEllipsize(ibVar.H0);
        h();
        if (!this.j.I0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.s) {
            setMinHeight(this.u);
        }
        this.t = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: x.eb
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = this.a.n;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z);
                }
            }
        });
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.z;
        rectF.setEmpty();
        if (c() && this.m != null) {
            ib ibVar = this.j;
            Rect bounds = ibVar.getBounds();
            rectF.setEmpty();
            if (ibVar.U()) {
                float f = ibVar.i0 + ibVar.h0 + ibVar.T + ibVar.g0 + ibVar.f0;
                if (ibVar.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.y;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private xj0 getTextAppearance() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.p0.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.q != z) {
            this.q = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.p != z) {
            this.p = z;
            refreshDrawableState();
        }
    }

    public final void b(int i) {
        this.u = i;
        if (!this.s) {
            InsetDrawable insetDrawable = this.k;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.j.E));
        int iMax2 = Math.max(0, i - this.j.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.k;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.k = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.k = new InsetDrawable((Drawable) this.j, i2, i3, i2, i3);
        f();
    }

    public final boolean c() {
        ib ibVar = this.j;
        if (ibVar != null) {
            Object obj = ibVar.Q;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof us0) {
                ((vs0) ((us0) obj)).getClass();
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        ib ibVar = this.j;
        return ibVar != null && ibVar.V;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.f13x) {
            return super.dispatchHoverEvent(motionEvent);
        }
        gb gbVar = this.w;
        AccessibilityManager accessibilityManager = gbVar.h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x2 = motionEvent.getX();
                float y = motionEvent.getY();
                Chip chip = gbVar.q;
                int i2 = (chip.c() && chip.getCloseIconTouchBounds().contains(x2, y)) ? 1 : 0;
                int i3 = gbVar.m;
                if (i3 != i2) {
                    gbVar.m = i2;
                    gbVar.q(i2, 128);
                    gbVar.q(i3, 256);
                }
                if (i2 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i = gbVar.m) != Integer.MIN_VALUE) {
                if (i == Integer.MIN_VALUE) {
                    return true;
                }
                gbVar.m = Integer.MIN_VALUE;
                gbVar.q(Integer.MIN_VALUE, 128);
                gbVar.q(i, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zM;
        int i;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.f13x) {
            return super.dispatchKeyEvent(keyEvent);
        }
        gb gbVar = this.w;
        gbVar.getClass();
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i2 = 0;
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                zM = false;
                                while (i2 < repeatCount && gbVar.m(i3, null)) {
                                    i2++;
                                    zM = true;
                                }
                                if (zM) {
                                    if (gbVar.l != Integer.MIN_VALUE) {
                                        return true;
                                    }
                                }
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = gbVar.l;
                                if (i != Integer.MIN_VALUE) {
                                    chip = gbVar.q;
                                    if (i == 0) {
                                        chip.performClick();
                                    } else if (i == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.m;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                            i2 = 1;
                                        }
                                        if (chip.f13x) {
                                            chip.w.q(1, 1);
                                        }
                                    }
                                }
                                if (gbVar.l != Integer.MIN_VALUE) {
                                    return true;
                                }
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = gbVar.l;
                    if (i != Integer.MIN_VALUE) {
                        chip = gbVar.q;
                        if (i == 0) {
                            chip.performClick();
                        } else if (i == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.m;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                                i2 = 1;
                            }
                            if (chip.f13x) {
                                chip.w.q(1, 1);
                            }
                        }
                    }
                    if (gbVar.l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    zM = gbVar.m(2, null);
                } else if (keyEvent.hasModifiers(1)) {
                    zM = gbVar.m(1, null);
                }
                if (zM) {
                    if (gbVar.l != Integer.MIN_VALUE) {
                        return true;
                    }
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // x.w3, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ib ibVar = this.j;
        if (ibVar == null || !ib.v(ibVar.Q)) {
            return;
        }
        ib ibVar2 = this.j;
        ?? IsEnabled = isEnabled();
        int i = IsEnabled;
        if (this.r) {
            i = IsEnabled + 1;
        }
        int i2 = i;
        if (this.q) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.p) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.r) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.q) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.p) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        if (Arrays.equals(ibVar2.D0, iArr)) {
            return;
        }
        ibVar2.D0 = iArr;
        if (ibVar2.U() && ibVar2.x(ibVar2.getState(), iArr)) {
            invalidate();
        }
    }

    public final void e() {
        boolean z;
        ib ibVar;
        if (!c() || (ibVar = this.j) == null || !ibVar.P || this.m == null) {
            lp0.l(this, null);
            z = false;
        } else {
            lp0.l(this, this.w);
            z = true;
        }
        this.f13x = z;
    }

    public final void f() {
        this.l = new RippleDrawable(yn0.Y(this.j.I), getBackgroundDrawable(), null);
        ib ibVar = this.j;
        if (ibVar.E0) {
            ibVar.E0 = false;
            ibVar.F0 = null;
            ibVar.onStateChange(ibVar.getState());
        }
        RippleDrawable rippleDrawable = this.l;
        WeakHashMap weakHashMap = lp0.a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        ib ibVar;
        if (TextUtils.isEmpty(getText()) || (ibVar = this.j) == null) {
            return;
        }
        int iS = (int) (ibVar.s() + ibVar.i0 + ibVar.f0);
        ib ibVar2 = this.j;
        int iR = (int) (ibVar2.r() + ibVar2.b0 + ibVar2.e0);
        if (this.k != null) {
            Rect rect = new Rect();
            this.k.getPadding(rect);
            iR += rect.left;
            iS += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = lp0.a;
        setPaddingRelative(iR, paddingTop, iS, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.v)) {
            return this.v;
        }
        if (!d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.k;
        return insetDrawable == null ? this.j : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.X;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.Y;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.D;
        }
        return null;
    }

    public float getChipCornerRadius() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return Math.max(0.0f, ibVar.t());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.j;
    }

    public float getChipEndPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.i0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        ib ibVar = this.j;
        if (ibVar == null || (drawable = ibVar.L) == 0) {
            return null;
        }
        if (!(drawable instanceof us0)) {
            return drawable;
        }
        ((vs0) ((us0) drawable)).getClass();
        return null;
    }

    public float getChipIconSize() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.N;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.M;
        }
        return null;
    }

    public float getChipMinHeight() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.E;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.b0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.G;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.H;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        ib ibVar = this.j;
        if (ibVar == null || (drawable = ibVar.Q) == 0) {
            return null;
        }
        if (!(drawable instanceof us0)) {
            return drawable;
        }
        ((vs0) ((us0) drawable)).getClass();
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.U;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.h0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.T;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.g0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.S;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.H0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f13x) {
            gb gbVar = this.w;
            if (gbVar.l == 1 || gbVar.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public gz getHideMotionSpec() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.a0;
        }
        return null;
    }

    public float getIconEndPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.d0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.c0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.I;
        }
        return null;
    }

    public tg0 getShapeAppearanceModel() {
        return this.j.f.a;
    }

    public gz getShowMotionSpec() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.Z;
        }
        return null;
    }

    public float getTextEndPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.f0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        ib ibVar = this.j;
        if (ibVar != null) {
            return ibVar.e0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        ib ibVar = this.j;
        if (ibVar != null) {
            paint.drawableState = ibVar.getState();
        }
        xj0 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.A);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yn0.b0(this, this.j);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        if (d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.f13x) {
            gb gbVar = this.w;
            int i2 = gbVar.l;
            if (i2 != Integer.MIN_VALUE) {
                gbVar.j(i2);
            }
            if (z) {
                gbVar.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        boolean zContains;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10) {
                zContains = false;
            }
            return super.onHoverEvent(motionEvent);
        }
        zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        setCloseIconHovered(zContains);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.t != i) {
            this.t = i;
            g();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.p) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                }
                if (!super.onTouchEvent(motionEvent)) {
                    return false;
                }
            } else {
                if (this.p) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.m;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f13x) {
                        this.w.q(1, 1);
                    }
                    z = true;
                }
                setCloseIconPressed(false);
                if (!z) {
                    if (!super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                }
            }
            z = false;
            setCloseIconPressed(false);
            if (!z) {
                if (!super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        } else if (zContains) {
            setCloseIconPressed(true);
        } else if (!super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.v = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // x.w3, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.l) {
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // x.w3, android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }

    public void setCheckable(boolean z) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.y(z);
        }
    }

    public void setCheckableResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.y(ibVar.j0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        ib ibVar = this.j;
        if (ibVar == null) {
            this.o = z;
        } else if (ibVar.V) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.z(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.z(eq.t(ibVar.j0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.A(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.A(vt.r(ibVar.j0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.B(ibVar.j0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.D == colorStateList) {
            return;
        }
        ibVar.D = colorStateList;
        ibVar.onStateChange(ibVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListR;
        ib ibVar = this.j;
        if (ibVar == null || ibVar.D == (colorStateListR = vt.r(ibVar.j0, i))) {
            return;
        }
        ibVar.D = colorStateListR;
        ibVar.onStateChange(ibVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.C(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.C(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(ib ibVar) {
        ib ibVar2 = this.j;
        if (ibVar2 != ibVar) {
            if (ibVar2 != null) {
                ibVar2.G0 = new WeakReference(null);
            }
            this.j = ibVar;
            ibVar.I0 = false;
            ibVar.G0 = new WeakReference(this);
            b(this.u);
        }
    }

    public void setChipEndPadding(float f) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.i0 == f) {
            return;
        }
        ibVar.i0 = f;
        ibVar.invalidateSelf();
        ibVar.w();
    }

    public void setChipEndPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            float dimension = ibVar.j0.getResources().getDimension(i);
            if (ibVar.i0 != dimension) {
                ibVar.i0 = dimension;
                ibVar.invalidateSelf();
                ibVar.w();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.D(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.D(eq.t(ibVar.j0, i));
        }
    }

    public void setChipIconSize(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.E(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.E(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.F(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.F(vt.r(ibVar.j0, i));
        }
    }

    public void setChipIconVisible(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.G(ibVar.j0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.E == f) {
            return;
        }
        ibVar.E = f;
        ibVar.invalidateSelf();
        ibVar.w();
    }

    public void setChipMinHeightResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            float dimension = ibVar.j0.getResources().getDimension(i);
            if (ibVar.E != dimension) {
                ibVar.E = dimension;
                ibVar.invalidateSelf();
                ibVar.w();
            }
        }
    }

    public void setChipStartPadding(float f) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.b0 == f) {
            return;
        }
        ibVar.b0 = f;
        ibVar.invalidateSelf();
        ibVar.w();
    }

    public void setChipStartPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            float dimension = ibVar.j0.getResources().getDimension(i);
            if (ibVar.b0 != dimension) {
                ibVar.b0 = dimension;
                ibVar.invalidateSelf();
                ibVar.w();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.H(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.H(vt.r(ibVar.j0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.I(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.I(ibVar.j0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.J(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.U == charSequence) {
            return;
        }
        String str = q8.d;
        q8 q8Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? q8.g : q8.f;
        ibVar.U = q8Var.c(charSequence, q8Var.c);
        ibVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.K(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.K(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.J(eq.t(ibVar.j0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.L(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.L(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.M(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.M(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.N(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.N(vt.r(ibVar.j0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // x.w3, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // x.w3, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.k(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.j == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.H0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.s = z;
        b(this.u);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super.setGravity(i);
    }

    public void setHideMotionSpec(gz gzVar) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.a0 = gzVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.a0 = gz.a(ibVar.j0, i);
        }
    }

    public void setIconEndPadding(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.P(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.P(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.Q(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.Q(ibVar.j0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(px pxVar) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.j == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.J0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.n = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.m = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.R(colorStateList);
        }
        if (this.j.E0) {
            return;
        }
        f();
    }

    public void setRippleColorResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.R(vt.r(ibVar.j0, i));
            if (this.j.E0) {
                return;
            }
            f();
        }
    }

    @Override // x.eh0
    public void setShapeAppearanceModel(tg0 tg0Var) {
        this.j.setShapeAppearanceModel(tg0Var);
    }

    public void setShowMotionSpec(gz gzVar) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.Z = gzVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.Z = gz.a(ibVar.j0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        ib ibVar = this.j;
        if (ibVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(ibVar.I0 ? null : charSequence, bufferType);
        ib ibVar2 = this.j;
        if (ibVar2 == null || TextUtils.equals(ibVar2.J, charSequence)) {
            return;
        }
        ibVar2.J = charSequence;
        ibVar2.p0.e = true;
        ibVar2.invalidateSelf();
        ibVar2.w();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        ib ibVar = this.j;
        if (ibVar != null) {
            Context context = ibVar.j0;
            ibVar.p0.b(new xj0(context, i), context);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.f0 == f) {
            return;
        }
        ibVar.f0 = f;
        ibVar.invalidateSelf();
        ibVar.w();
    }

    public void setTextEndPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            float dimension = ibVar.j0.getResources().getDimension(i);
            if (ibVar.f0 != dimension) {
                ibVar.f0 = dimension;
                ibVar.invalidateSelf();
                ibVar.w();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        ib ibVar = this.j;
        if (ibVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            dk0 dk0Var = ibVar.p0;
            xj0 xj0Var = dk0Var.g;
            if (xj0Var != null) {
                xj0Var.k = fApplyDimension;
                dk0Var.a.setTextSize(fApplyDimension);
                ibVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        ib ibVar = this.j;
        if (ibVar == null || ibVar.e0 == f) {
            return;
        }
        ibVar.e0 = f;
        ibVar.invalidateSelf();
        ibVar.w();
    }

    public void setTextStartPaddingResource(int i) {
        ib ibVar = this.j;
        if (ibVar != null) {
            float dimension = ibVar.j0.getResources().getDimension(i);
            if (ibVar.e0 != dimension) {
                ibVar.e0 = dimension;
                ibVar.invalidateSelf();
                ibVar.w();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.O(z);
        }
        e();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public void setCheckedIconVisible(boolean z) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.B(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.G(z);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ib ibVar = this.j;
        if (ibVar != null) {
            Context context2 = ibVar.j0;
            ibVar.p0.b(new xj0(context2, i), context2);
        }
        h();
    }

    public void setTextAppearance(xj0 xj0Var) {
        ib ibVar = this.j;
        if (ibVar != null) {
            ibVar.p0.b(xj0Var, ibVar.j0);
        }
        h();
    }
}
