package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import x.ax;
import x.bx;
import x.cx;
import x.eh0;
import x.eq;
import x.f;
import x.f0;
import x.lp0;
import x.m70;
import x.sg0;
import x.tg0;
import x.th0;
import x.u3;
import x.va0;
import x.vt;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends u3 implements Checkable, eh0 {
    public static final int[] w = {R.attr.state_checkable};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f12x = {R.attr.state_checked};
    public final cx i;
    public final LinkedHashSet j;
    public ax k;
    public PorterDuff.Mode l;
    public ColorStateList m;
    public Drawable n;
    public String o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public int v;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(yn0.p0(context, attributeSet, com.fastclicker.R.attr.materialButtonStyle, com.fastclicker.R.style.Widget_MaterialComponents_Button), attributeSet, com.fastclicker.R.attr.materialButtonStyle);
        this.j = new LinkedHashSet();
        this.t = false;
        this.u = false;
        Context context2 = getContext();
        TypedArray typedArrayW = va0.W(context2, attributeSet, m70.l, com.fastclicker.R.attr.materialButtonStyle, com.fastclicker.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.s = typedArrayW.getDimensionPixelSize(12, 0);
        int i = typedArrayW.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.l = yn0.O(i, mode);
        this.m = yn0.y(getContext(), typedArrayW, 14);
        this.n = yn0.A(getContext(), typedArrayW, 10);
        this.v = typedArrayW.getInteger(11, 1);
        this.p = typedArrayW.getDimensionPixelSize(13, 0);
        cx cxVar = new cx(this, tg0.b(context2, attributeSet, com.fastclicker.R.attr.materialButtonStyle, com.fastclicker.R.style.Widget_MaterialComponents_Button).a());
        this.i = cxVar;
        cxVar.c = typedArrayW.getDimensionPixelOffset(1, 0);
        cxVar.d = typedArrayW.getDimensionPixelOffset(2, 0);
        cxVar.e = typedArrayW.getDimensionPixelOffset(3, 0);
        cxVar.f = typedArrayW.getDimensionPixelOffset(4, 0);
        if (typedArrayW.hasValue(8)) {
            int dimensionPixelSize = typedArrayW.getDimensionPixelSize(8, -1);
            cxVar.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            sg0 sg0VarE = cxVar.b.e();
            sg0VarE.e = new f(f);
            sg0VarE.f = new f(f);
            sg0VarE.g = new f(f);
            sg0VarE.h = new f(f);
            cxVar.c(sg0VarE.a());
            cxVar.p = true;
        }
        cxVar.h = typedArrayW.getDimensionPixelSize(20, 0);
        cxVar.i = yn0.O(typedArrayW.getInt(7, -1), mode);
        cxVar.j = yn0.y(getContext(), typedArrayW, 6);
        cxVar.k = yn0.y(getContext(), typedArrayW, 19);
        cxVar.l = yn0.y(getContext(), typedArrayW, 16);
        cxVar.q = typedArrayW.getBoolean(5, false);
        cxVar.t = typedArrayW.getDimensionPixelSize(9, 0);
        cxVar.r = typedArrayW.getBoolean(21, true);
        WeakHashMap weakHashMap = lp0.a;
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayW.hasValue(0)) {
            cxVar.o = true;
            setSupportBackgroundTintList(cxVar.j);
            setSupportBackgroundTintMode(cxVar.i);
        } else {
            cxVar.e();
        }
        setPaddingRelative(paddingStart + cxVar.c, paddingTop + cxVar.e, paddingEnd + cxVar.d, paddingBottom + cxVar.f);
        typedArrayW.recycle();
        setCompoundDrawablePadding(this.s);
        d(this.n != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    public final boolean a() {
        cx cxVar = this.i;
        return cxVar != null && cxVar.q;
    }

    public final boolean b() {
        cx cxVar = this.i;
        return (cxVar == null || cxVar.o) ? false : true;
    }

    public final void c() {
        int i = this.v;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z) {
            setCompoundDrawablesRelative(this.n, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            setCompoundDrawablesRelative(null, null, this.n, null);
        } else if (i == 16 || i == 32) {
            setCompoundDrawablesRelative(null, this.n, null, null);
        }
    }

    public final void d(boolean z) {
        Drawable drawable = this.n;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.n = drawableMutate;
            drawableMutate.setTintList(this.m);
            PorterDuff.Mode mode = this.l;
            if (mode != null) {
                this.n.setTintMode(mode);
            }
            int intrinsicWidth = this.p;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.n.getIntrinsicWidth();
            }
            int intrinsicHeight = this.p;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.n.getIntrinsicHeight();
            }
            Drawable drawable2 = this.n;
            int i = this.q;
            int i2 = this.r;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.n.setVisible(true, z);
        }
        if (z) {
            c();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        int i3 = this.v;
        if (((i3 == 1 || i3 == 2) && drawable3 != this.n) || (((i3 == 3 || i3 == 4) && drawable5 != this.n) || ((i3 == 16 || i3 == 32) && drawable4 != this.n))) {
            c();
        }
    }

    public final void e(int i, int i2) {
        if (this.n == null || getLayout() == null) {
            return;
        }
        int i3 = this.v;
        if (!(i3 == 1 || i3 == 2) && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.q = 0;
                if (i3 == 16) {
                    this.r = 0;
                    d(false);
                    return;
                }
                int intrinsicHeight = this.p;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.n.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.s) - getPaddingBottom()) / 2);
                if (this.r != iMax) {
                    this.r = iMax;
                    d(false);
                }
                return;
            }
            return;
        }
        this.r = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i4 = this.v;
        if (i4 == 1 || i4 == 3 || ((i4 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i4 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.q = 0;
            d(false);
            return;
        }
        int intrinsicWidth = this.p;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.n.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = lp0.a;
        int paddingEnd = (((textLayoutWidth - getPaddingEnd()) - intrinsicWidth) - this.s) - getPaddingStart();
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            paddingEnd /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.v == 4)) {
            paddingEnd = -paddingEnd;
        }
        if (this.q != paddingEnd) {
            this.q = paddingEnd;
            d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.o)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.o;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.i.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.n;
    }

    public int getIconGravity() {
        return this.v;
    }

    public int getIconPadding() {
        return this.s;
    }

    public int getIconSize() {
        return this.p;
    }

    public ColorStateList getIconTint() {
        return this.m;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.l;
    }

    public int getInsetBottom() {
        return this.i.f;
    }

    public int getInsetTop() {
        return this.i.e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.i.l;
        }
        return null;
    }

    public tg0 getShapeAppearanceModel() {
        if (b()) {
            return this.i.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.i.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.i.h;
        }
        return 0;
    }

    @Override // x.u3
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.i.j : super.getSupportBackgroundTintList();
    }

    @Override // x.u3
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.i.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.t;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            yn0.b0(this, this.i.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, w);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f12x);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // x.u3, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // x.u3, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // x.u3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof bx)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bx bxVar = (bx) parcelable;
        super.onRestoreInstanceState(bxVar.f);
        setChecked(bxVar.h);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        bx bxVar = new bx(super.onSaveInstanceState());
        bxVar.h = this.t;
        return bxVar;
    }

    @Override // x.u3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.i.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.n != null) {
            if (this.n.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.o = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!b()) {
            super.setBackgroundColor(i);
            return;
        }
        cx cxVar = this.i;
        if (cxVar.b(false) != null) {
            cxVar.b(false).setTint(i);
        }
    }

    @Override // x.u3, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (b()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            cx cxVar = this.i;
            cxVar.o = true;
            ColorStateList colorStateList = cxVar.j;
            MaterialButton materialButton = cxVar.a;
            materialButton.setSupportBackgroundTintList(colorStateList);
            materialButton.setSupportBackgroundTintMode(cxVar.i);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // x.u3, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? eq.t(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.i.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.t != z) {
            this.t = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z2 = this.t;
                if (!materialButtonToggleGroup.k) {
                    materialButtonToggleGroup.b(getId(), z2);
                }
            }
            if (this.u) {
                return;
            }
            this.u = true;
            Iterator it = this.j.iterator();
            if (it.hasNext()) {
                th0.n(it.next());
                throw null;
            }
            this.u = false;
        }
    }

    public void setCornerRadius(int i) {
        if (b()) {
            cx cxVar = this.i;
            if (cxVar.p && cxVar.g == i) {
                return;
            }
            cxVar.g = i;
            cxVar.p = true;
            float f = i;
            sg0 sg0VarE = cxVar.b.e();
            sg0VarE.e = new f(f);
            sg0VarE.f = new f(f);
            sg0VarE.g = new f(f);
            sg0VarE.h = new f(f);
            cxVar.c(sg0VarE.a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (b()) {
            this.i.b(false).k(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.n != drawable) {
            this.n = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.v != i) {
            this.v = i;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.s != i) {
            this.s = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? eq.t(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.p != i) {
            this.p = i;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(vt.r(getContext(), i));
    }

    public void setInsetBottom(int i) {
        cx cxVar = this.i;
        cxVar.d(cxVar.e, i);
    }

    public void setInsetTop(int i) {
        cx cxVar = this.i;
        cxVar.d(i, cxVar.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(ax axVar) {
        this.k = axVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ax axVar = this.k;
        if (axVar != null) {
            ((MaterialButtonToggleGroup) ((f0) axVar).f).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            cx cxVar = this.i;
            if (cxVar.l != colorStateList) {
                cxVar.l = colorStateList;
                MaterialButton materialButton = cxVar.a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(yn0.Y(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (b()) {
            setRippleColor(vt.r(getContext(), i));
        }
    }

    @Override // x.eh0
    public void setShapeAppearanceModel(tg0 tg0Var) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.i.c(tg0Var);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            cx cxVar = this.i;
            cxVar.n = z;
            cxVar.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            cx cxVar = this.i;
            if (cxVar.k != colorStateList) {
                cxVar.k = colorStateList;
                cxVar.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (b()) {
            setStrokeColor(vt.r(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (b()) {
            cx cxVar = this.i;
            if (cxVar.h != i) {
                cxVar.h = i;
                cxVar.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // x.u3
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        cx cxVar = this.i;
        if (cxVar.j != colorStateList) {
            cxVar.j = colorStateList;
            if (cxVar.b(false) != null) {
                cxVar.b(false).setTintList(cxVar.j);
            }
        }
    }

    @Override // x.u3
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        cx cxVar = this.i;
        if (cxVar.i != mode) {
            cxVar.i = mode;
            if (cxVar.b(false) == null || cxVar.i == null) {
                return;
            }
            cxVar.b(false).setTintMode(cxVar.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.i.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.t);
    }
}
