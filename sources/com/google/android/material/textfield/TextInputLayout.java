package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import x.af;
import x.b9;
import x.ba;
import x.bc;
import x.bf0;
import x.e6;
import x.eq;
import x.f;
import x.f0;
import x.fi;
import x.fk0;
import x.fp0;
import x.gb0;
import x.gk0;
import x.hc;
import x.hk0;
import x.ik0;
import x.kc;
import x.li;
import x.li0;
import x.lp0;
import x.m3;
import x.m70;
import x.nk;
import x.oo0;
import x.pc;
import x.q8;
import x.rg;
import x.se;
import x.sg0;
import x.tg0;
import x.tx;
import x.uh;
import x.ur;
import x.ux;
import x.va0;
import x.vr;
import x.vt;
import x.w4;
import x.xj;
import x.xj0;
import x.xl0;
import x.ye;
import x.yj;
import x.yn0;
import x.z1;
import x.ze;
import x.zg;
import x.zw;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] H0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public int A;
    public final bc A0;
    public nk B;
    public boolean B0;
    public nk C;
    public boolean C0;
    public ColorStateList D;
    public ValueAnimator D0;
    public ColorStateList E;
    public boolean E0;
    public ColorStateList F;
    public boolean F0;
    public ColorStateList G;
    public boolean G0;
    public boolean H;
    public CharSequence I;
    public boolean J;
    public ux K;
    public ux L;
    public StateListDrawable M;
    public boolean N;
    public ux O;
    public ux P;
    public tg0 Q;
    public boolean R;
    public final int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public int b0;
    public int c0;
    public final Rect d0;
    public final Rect e0;
    public final FrameLayout f;
    public final RectF f0;
    public final li0 g;
    public Typeface g0;
    public final yj h;
    public ColorDrawable h0;
    public EditText i;
    public int i0;
    public CharSequence j;
    public final LinkedHashSet j0;
    public int k;
    public ColorDrawable k0;
    public int l;
    public int l0;
    public int m;
    public Drawable m0;
    public int n;
    public ColorStateList n0;
    public final vr o;
    public ColorStateList o0;
    public boolean p;
    public int p0;
    public int q;
    public int q0;
    public boolean r;
    public int r0;
    public hk0 s;
    public ColorStateList s0;
    public e6 t;
    public int t0;
    public int u;
    public int u0;
    public int v;
    public int v0;
    public CharSequence w;
    public int w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f14x;
    public int x0;
    public e6 y;
    public int y0;
    public ColorStateList z;
    public boolean z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        int colorForState;
        super(yn0.p0(context, attributeSet, com.fastclicker.R.attr.textInputStyle, com.fastclicker.R.style.Widget_Design_TextInputLayout), attributeSet, com.fastclicker.R.attr.textInputStyle);
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.o = new vr(this);
        this.s = new zg(9);
        this.d0 = new Rect();
        this.e0 = new Rect();
        this.f0 = new RectF();
        this.j0 = new LinkedHashSet();
        bc bcVar = new bc(this);
        this.A0 = bcVar;
        this.G0 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = m3.a;
        bcVar.Q = linearInterpolator;
        bcVar.h(false);
        bcVar.P = linearInterpolator;
        bcVar.h(false);
        if (bcVar.g != 8388659) {
            bcVar.g = 8388659;
            bcVar.h(false);
        }
        z1 z1VarX = va0.X(context2, attributeSet, m70.F, com.fastclicker.R.attr.textInputStyle, com.fastclicker.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        li0 li0Var = new li0(this, z1VarX);
        this.g = li0Var;
        this.H = z1VarX.g(48, true);
        setHint(z1VarX.s(4));
        this.C0 = z1VarX.g(47, true);
        this.B0 = z1VarX.g(42, true);
        if (z1VarX.t(6)) {
            setMinEms(z1VarX.n(6, -1));
        } else if (z1VarX.t(3)) {
            setMinWidth(z1VarX.j(3, -1));
        }
        if (z1VarX.t(5)) {
            setMaxEms(z1VarX.n(5, -1));
        } else if (z1VarX.t(2)) {
            setMaxWidth(z1VarX.j(2, -1));
        }
        this.Q = tg0.b(context2, attributeSet, com.fastclicker.R.attr.textInputStyle, com.fastclicker.R.style.Widget_Design_TextInputLayout).a();
        this.S = context2.getResources().getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.U = z1VarX.i(9, 0);
        this.W = z1VarX.j(16, context2.getResources().getDimensionPixelSize(com.fastclicker.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.a0 = z1VarX.j(17, context2.getResources().getDimensionPixelSize(com.fastclicker.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.V = this.W;
        float dimension = ((TypedArray) z1VarX.h).getDimension(13, -1.0f);
        float dimension2 = ((TypedArray) z1VarX.h).getDimension(12, -1.0f);
        float dimension3 = ((TypedArray) z1VarX.h).getDimension(10, -1.0f);
        float dimension4 = ((TypedArray) z1VarX.h).getDimension(11, -1.0f);
        sg0 sg0VarE = this.Q.e();
        if (dimension >= 0.0f) {
            sg0VarE.e = new f(dimension);
        }
        if (dimension2 >= 0.0f) {
            sg0VarE.f = new f(dimension2);
        }
        if (dimension3 >= 0.0f) {
            sg0VarE.g = new f(dimension3);
        }
        if (dimension4 >= 0.0f) {
            sg0VarE.h = new f(dimension4);
        }
        this.Q = sg0VarE.a();
        ColorStateList colorStateListZ = yn0.z(context2, z1VarX, 7);
        if (colorStateListZ != null) {
            int defaultColor = colorStateListZ.getDefaultColor();
            this.t0 = defaultColor;
            this.c0 = defaultColor;
            if (colorStateListZ.isStateful()) {
                this.u0 = colorStateListZ.getColorForState(new int[]{-16842910}, -1);
                this.v0 = colorStateListZ.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                colorForState = colorStateListZ.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.v0 = this.t0;
                ColorStateList colorStateListR = vt.r(context2, com.fastclicker.R.color.mtrl_filled_background_color);
                this.u0 = colorStateListR.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListR.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            this.w0 = colorForState;
        } else {
            this.c0 = 0;
            this.t0 = 0;
            this.u0 = 0;
            this.v0 = 0;
            this.w0 = 0;
        }
        if (z1VarX.t(1)) {
            ColorStateList colorStateListH = z1VarX.h(1);
            this.o0 = colorStateListH;
            this.n0 = colorStateListH;
        }
        ColorStateList colorStateListZ2 = yn0.z(context2, z1VarX, 14);
        this.r0 = ((TypedArray) z1VarX.h).getColor(14, 0);
        this.p0 = context2.getColor(com.fastclicker.R.color.mtrl_textinput_default_box_stroke_color);
        this.x0 = context2.getColor(com.fastclicker.R.color.mtrl_textinput_disabled_color);
        this.q0 = context2.getColor(com.fastclicker.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListZ2 != null) {
            setBoxStrokeColorStateList(colorStateListZ2);
        }
        if (z1VarX.t(15)) {
            setBoxStrokeErrorColor(yn0.z(context2, z1VarX, 15));
        }
        if (z1VarX.q(49, -1) != -1) {
            setHintTextAppearance(z1VarX.q(49, 0));
        }
        this.F = z1VarX.h(24);
        this.G = z1VarX.h(25);
        int iQ = z1VarX.q(40, 0);
        CharSequence charSequenceS = z1VarX.s(35);
        int iN = z1VarX.n(34, 1);
        boolean zG = z1VarX.g(36, false);
        int iQ2 = z1VarX.q(45, 0);
        boolean zG2 = z1VarX.g(44, false);
        CharSequence charSequenceS2 = z1VarX.s(43);
        int iQ3 = z1VarX.q(57, 0);
        CharSequence charSequenceS3 = z1VarX.s(56);
        boolean zG3 = z1VarX.g(18, false);
        setCounterMaxLength(z1VarX.n(19, -1));
        this.v = z1VarX.q(22, 0);
        this.u = z1VarX.q(20, 0);
        setBoxBackgroundMode(z1VarX.n(8, 0));
        setErrorContentDescription(charSequenceS);
        setErrorAccessibilityLiveRegion(iN);
        setCounterOverflowTextAppearance(this.u);
        setHelperTextTextAppearance(iQ2);
        setErrorTextAppearance(iQ);
        setCounterTextAppearance(this.v);
        setPlaceholderText(charSequenceS3);
        setPlaceholderTextAppearance(iQ3);
        if (z1VarX.t(41)) {
            setErrorTextColor(z1VarX.h(41));
        }
        if (z1VarX.t(46)) {
            setHelperTextColor(z1VarX.h(46));
        }
        if (z1VarX.t(50)) {
            setHintTextColor(z1VarX.h(50));
        }
        if (z1VarX.t(23)) {
            setCounterTextColor(z1VarX.h(23));
        }
        if (z1VarX.t(21)) {
            setCounterOverflowTextColor(z1VarX.h(21));
        }
        if (z1VarX.t(58)) {
            setPlaceholderTextColor(z1VarX.h(58));
        }
        yj yjVar = new yj(this, z1VarX);
        this.h = yjVar;
        boolean zG4 = z1VarX.g(0, true);
        z1VarX.z();
        setImportantForAccessibility(2);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26 && i >= 26) {
            fp0.b(this, 1);
        }
        frameLayout.addView(li0Var);
        frameLayout.addView(yjVar);
        addView(frameLayout);
        setEnabled(zG4);
        setHelperTextEnabled(zG2);
        setErrorEnabled(zG);
        setCounterEnabled(zG3);
        setHelperText(charSequenceS2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.i;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.K;
        }
        int iN = oo0.N(this.i, com.fastclicker.R.attr.colorControlHighlight);
        int i = this.T;
        int[][] iArr = H0;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            ux uxVar = this.K;
            int i2 = this.c0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{oo0.u0(0.1f, iN, i2), i2}), uxVar, uxVar);
        }
        Context context = getContext();
        ux uxVar2 = this.K;
        TypedValue typedValueB1 = oo0.b1(com.fastclicker.R.attr.colorSurface, context, "TextInputLayout");
        int i3 = typedValueB1.resourceId;
        int color = i3 != 0 ? context.getColor(i3) : typedValueB1.data;
        ux uxVar3 = new ux(uxVar2.f.a);
        int iU0 = oo0.u0(0.1f, iN, color);
        uxVar3.l(new ColorStateList(iArr, new int[]{iU0, 0}));
        uxVar3.setTint(color);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iU0, color});
        ux uxVar4 = new ux(uxVar2.f.a);
        uxVar4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, uxVar3, uxVar4), uxVar2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.M == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.M = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.M.addState(new int[0], f(false));
        }
        return this.M;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.L == null) {
            this.L = f(true);
        }
        return this.L;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.i != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z = editText instanceof TextInputEditText;
        }
        this.i = editText;
        int i = this.k;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.m);
        }
        int i2 = this.l;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.n);
        }
        this.N = false;
        i();
        setTextInputAccessibilityDelegate(new gk0(this));
        Typeface typeface = this.i.getTypeface();
        bc bcVar = this.A0;
        bcVar.m(typeface);
        float textSize = this.i.getTextSize();
        if (bcVar.h != textSize) {
            bcVar.h = textSize;
            bcVar.h(false);
        }
        int i3 = Build.VERSION.SDK_INT;
        float letterSpacing = this.i.getLetterSpacing();
        if (bcVar.W != letterSpacing) {
            bcVar.W = letterSpacing;
            bcVar.h(false);
        }
        int gravity = this.i.getGravity();
        int i4 = (gravity & (-113)) | 48;
        if (bcVar.g != i4) {
            bcVar.g = i4;
            bcVar.h(false);
        }
        if (bcVar.f != gravity) {
            bcVar.f = gravity;
            bcVar.h(false);
        }
        WeakHashMap weakHashMap = lp0.a;
        this.y0 = editText.getMinimumHeight();
        this.i.addTextChangedListener(new fk0(this, editText));
        if (this.n0 == null) {
            this.n0 = this.i.getHintTextColors();
        }
        if (this.H) {
            if (TextUtils.isEmpty(this.I)) {
                CharSequence hint = this.i.getHint();
                this.j = hint;
                setHint(hint);
                this.i.setHint((CharSequence) null);
            }
            this.J = true;
        }
        if (i3 >= 29) {
            p();
        }
        if (this.t != null) {
            n(this.i.getText());
        }
        r();
        this.o.b();
        this.g.bringToFront();
        yj yjVar = this.h;
        yjVar.bringToFront();
        Iterator it = this.j0.iterator();
        while (it.hasNext()) {
            ((xj) it.next()).a(this);
        }
        yjVar.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.I)) {
            return;
        }
        this.I = charSequence;
        bc bcVar = this.A0;
        if (charSequence == null || !TextUtils.equals(bcVar.A, charSequence)) {
            bcVar.A = charSequence;
            bcVar.B = null;
            Bitmap bitmap = bcVar.E;
            if (bitmap != null) {
                bitmap.recycle();
                bcVar.E = null;
            }
            bcVar.h(false);
        }
        if (this.z0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.f14x == z) {
            return;
        }
        if (z) {
            e6 e6Var = this.y;
            if (e6Var != null) {
                this.f.addView(e6Var);
                this.y.setVisibility(0);
            }
        } else {
            e6 e6Var2 = this.y;
            if (e6Var2 != null) {
                e6Var2.setVisibility(8);
            }
            this.y = null;
        }
        this.f14x = z;
    }

    public final void a(float f) {
        bc bcVar = this.A0;
        if (bcVar.b == f) {
            return;
        }
        int i = 1;
        if (this.D0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.D0 = valueAnimator;
            valueAnimator.setInterpolator(yn0.W(getContext(), com.fastclicker.R.attr.motionEasingEmphasizedInterpolator, m3.b));
            this.D0.setDuration(yn0.V(getContext(), com.fastclicker.R.attr.motionDurationMedium4, 167));
            this.D0.addUpdateListener(new b9(i, this));
        }
        this.D0.setFloatValues(bcVar.b, f);
        this.D0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.f;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        ux uxVar = this.K;
        if (uxVar == null) {
            return;
        }
        tg0 tg0Var = uxVar.f.a;
        tg0 tg0Var2 = this.Q;
        if (tg0Var != tg0Var2) {
            uxVar.setShapeAppearanceModel(tg0Var2);
        }
        if (this.T == 2 && (i = this.V) > -1 && (i2 = this.b0) != 0) {
            ux uxVar2 = this.K;
            uxVar2.f.k = i;
            uxVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            tx txVar = uxVar2.f;
            if (txVar.d != colorStateListValueOf) {
                txVar.d = colorStateListValueOf;
                uxVar2.onStateChange(uxVar2.getState());
            }
        }
        int iB = this.c0;
        if (this.T == 1) {
            iB = hc.b(this.c0, oo0.M(getContext(), com.fastclicker.R.attr.colorSurface, 0));
        }
        this.c0 = iB;
        this.K.l(ColorStateList.valueOf(iB));
        ux uxVar3 = this.O;
        if (uxVar3 != null && this.P != null) {
            if (this.V > -1 && this.b0 != 0) {
                uxVar3.l(ColorStateList.valueOf(this.i.isFocused() ? this.p0 : this.b0));
                this.P.l(ColorStateList.valueOf(this.b0));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.H) {
            return 0;
        }
        int i = this.T;
        bc bcVar = this.A0;
        if (i == 0) {
            fD = bcVar.d();
        } else {
            if (i != 2) {
                return 0;
            }
            fD = bcVar.d() / 2.0f;
        }
        return (int) fD;
    }

    public final nk d() {
        nk nkVar = new nk();
        nkVar.G = 3;
        nkVar.h = yn0.V(getContext(), com.fastclicker.R.attr.motionDurationShort2, 87);
        nkVar.i = yn0.W(getContext(), com.fastclicker.R.attr.motionEasingLinearInterpolator, m3.a);
        return nkVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.i;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.j != null) {
            boolean z = this.J;
            this.J = false;
            CharSequence hint = editText.getHint();
            this.i.setHint(this.j);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.i.setHint(hint);
                this.J = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.f;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.i) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.F0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.F0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        ux uxVar;
        int i;
        super.draw(canvas);
        boolean z = this.H;
        bc bcVar = this.A0;
        if (z) {
            bcVar.getClass();
            int iSave = canvas.save();
            if (bcVar.B != null) {
                RectF rectF = bcVar.e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = bcVar.N;
                    textPaint.setTextSize(bcVar.G);
                    float f = bcVar.p;
                    float f2 = bcVar.q;
                    float f3 = bcVar.F;
                    if (f3 != 1.0f) {
                        canvas.scale(f3, f3, f, f2);
                    }
                    if (bcVar.d0 <= 1 || bcVar.C) {
                        canvas.translate(f, f2);
                        bcVar.Y.draw(canvas);
                    } else {
                        float lineStart = bcVar.p - bcVar.Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f2);
                        float f4 = alpha;
                        textPaint.setAlpha((int) (bcVar.b0 * f4));
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 31) {
                            float f5 = bcVar.H;
                            float f6 = bcVar.I;
                            float f7 = bcVar.J;
                            int i3 = bcVar.K;
                            textPaint.setShadowLayer(f5, f6, f7, hc.d(i3, (textPaint.getAlpha() * Color.alpha(i3)) / 255));
                        }
                        bcVar.Y.draw(canvas);
                        textPaint.setAlpha((int) (bcVar.a0 * f4));
                        if (i2 >= 31) {
                            float f8 = bcVar.H;
                            float f9 = bcVar.I;
                            float f10 = bcVar.J;
                            int i4 = bcVar.K;
                            textPaint.setShadowLayer(f8, f9, f10, hc.d(i4, (Color.alpha(i4) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = bcVar.Y.getLineBaseline(0);
                        CharSequence charSequence = bcVar.c0;
                        float f11 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, textPaint);
                        if (i2 >= 31) {
                            textPaint.setShadowLayer(bcVar.H, bcVar.I, bcVar.J, bcVar.K);
                        }
                        String strTrim = bcVar.c0.toString().trim();
                        if (strTrim.endsWith("…")) {
                            i = 0;
                            strTrim = strTrim.substring(0, strTrim.length() - 1);
                        } else {
                            i = 0;
                        }
                        String str = strTrim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(bcVar.Y.getLineEnd(i), str.length()), 0.0f, f11, (Paint) textPaint);
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.P == null || (uxVar = this.O) == null) {
            return;
        }
        uxVar.draw(canvas);
        if (this.i.isFocused()) {
            Rect bounds = this.P.getBounds();
            Rect bounds2 = this.O.getBounds();
            float f12 = bcVar.b;
            int iCenterX = bounds2.centerX();
            bounds.left = m3.c(f12, iCenterX, bounds2.left);
            bounds.right = m3.c(f12, iCenterX, bounds2.right);
            this.P.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.E0) {
            return;
        }
        this.E0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        bc bcVar = this.A0;
        if (bcVar != null) {
            bcVar.L = drawableState;
            ColorStateList colorStateList2 = bcVar.k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = bcVar.j) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                bcVar.h(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.i != null) {
            WeakHashMap weakHashMap = lp0.a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z) {
            invalidate();
        }
        this.E0 = false;
    }

    public final boolean e() {
        return this.H && !TextUtils.isEmpty(this.I) && (this.K instanceof af);
    }

    public final ux f(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.i;
        float popupElevation = editText instanceof zw ? ((zw) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.fastclicker.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        bf0 bf0Var = new bf0();
        bf0 bf0Var2 = new bf0();
        bf0 bf0Var3 = new bf0();
        bf0 bf0Var4 = new bf0();
        li liVarT = yn0.t();
        li liVarT2 = yn0.t();
        li liVarT3 = yn0.t();
        li liVarT4 = yn0.t();
        f fVar = new f(f);
        f fVar2 = new f(f);
        f fVar3 = new f(dimensionPixelOffset);
        f fVar4 = new f(dimensionPixelOffset);
        tg0 tg0Var = new tg0();
        tg0Var.a = bf0Var;
        tg0Var.b = bf0Var2;
        tg0Var.c = bf0Var3;
        tg0Var.d = bf0Var4;
        tg0Var.e = fVar;
        tg0Var.f = fVar2;
        tg0Var.g = fVar4;
        tg0Var.h = fVar3;
        tg0Var.i = liVarT;
        tg0Var.j = liVarT2;
        tg0Var.k = liVarT3;
        tg0Var.l = liVarT4;
        EditText editText2 = this.i;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof zw ? ((zw) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = ux.B;
            TypedValue typedValueB1 = oo0.b1(com.fastclicker.R.attr.colorSurface, context, ux.class.getSimpleName());
            int i = typedValueB1.resourceId;
            dropDownBackgroundTintList = ColorStateList.valueOf(i != 0 ? context.getColor(i) : typedValueB1.data);
        }
        ux uxVar = new ux();
        uxVar.j(context);
        uxVar.l(dropDownBackgroundTintList);
        uxVar.k(popupElevation);
        uxVar.setShapeAppearanceModel(tg0Var);
        tx txVar = uxVar.f;
        if (txVar.h == null) {
            txVar.h = new Rect();
        }
        uxVar.f.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        uxVar.invalidateSelf();
        return uxVar;
    }

    public final int g(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.i.getCompoundPaddingLeft() : this.h.c();
        } else {
            compoundPaddingLeft = this.g.a();
        }
        return compoundPaddingLeft + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.i;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public ux getBoxBackground() {
        int i = this.T;
        if (i == 1 || i == 2) {
            return this.K;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.c0;
    }

    public int getBoxBackgroundMode() {
        return this.T;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.U;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zG = yn0.G(this);
        return (zG ? this.Q.h : this.Q.g).a(this.f0);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zG = yn0.G(this);
        return (zG ? this.Q.g : this.Q.h).a(this.f0);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zG = yn0.G(this);
        return (zG ? this.Q.e : this.Q.f).a(this.f0);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zG = yn0.G(this);
        return (zG ? this.Q.f : this.Q.e).a(this.f0);
    }

    public int getBoxStrokeColor() {
        return this.r0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.s0;
    }

    public int getBoxStrokeWidth() {
        return this.W;
    }

    public int getBoxStrokeWidthFocused() {
        return this.a0;
    }

    public int getCounterMaxLength() {
        return this.q;
    }

    public CharSequence getCounterOverflowDescription() {
        e6 e6Var;
        if (this.p && this.r && (e6Var = this.t) != null) {
            return e6Var.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.E;
    }

    public ColorStateList getCounterTextColor() {
        return this.D;
    }

    public ColorStateList getCursorColor() {
        return this.F;
    }

    public ColorStateList getCursorErrorColor() {
        return this.G;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.n0;
    }

    public EditText getEditText() {
        return this.i;
    }

    public CharSequence getEndIconContentDescription() {
        return this.h.l.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.h.l.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.h.r;
    }

    public int getEndIconMode() {
        return this.h.n;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.h.s;
    }

    public CheckableImageButton getEndIconView() {
        return this.h.l;
    }

    public CharSequence getError() {
        vr vrVar = this.o;
        if (vrVar.q) {
            return vrVar.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.o.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.o.s;
    }

    public int getErrorCurrentTextColors() {
        e6 e6Var = this.o.r;
        if (e6Var != null) {
            return e6Var.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.h.h.getDrawable();
    }

    public CharSequence getHelperText() {
        vr vrVar = this.o;
        if (vrVar.f55x) {
            return vrVar.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        e6 e6Var = this.o.y;
        if (e6Var != null) {
            return e6Var.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.H) {
            return this.I;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.A0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        bc bcVar = this.A0;
        return bcVar.e(bcVar.k);
    }

    public ColorStateList getHintTextColor() {
        return this.o0;
    }

    public hk0 getLengthCounter() {
        return this.s;
    }

    public int getMaxEms() {
        return this.l;
    }

    public int getMaxWidth() {
        return this.n;
    }

    public int getMinEms() {
        return this.k;
    }

    public int getMinWidth() {
        return this.m;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.h.l.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.h.l.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f14x) {
            return this.w;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.A;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.z;
    }

    public CharSequence getPrefixText() {
        return this.g.h;
    }

    public ColorStateList getPrefixTextColor() {
        return this.g.g.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.g.g;
    }

    public tg0 getShapeAppearanceModel() {
        return this.Q;
    }

    public CharSequence getStartIconContentDescription() {
        return this.g.i.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.g.i.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.g.l;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.g.m;
    }

    public CharSequence getSuffixText() {
        return this.h.u;
    }

    public ColorStateList getSuffixTextColor() {
        return this.h.v.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.h.v;
    }

    public Typeface getTypeface() {
        return this.g0;
    }

    public final int h(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.i.getCompoundPaddingRight() : this.g.a();
        } else {
            compoundPaddingRight = this.h.c();
        }
        return i - compoundPaddingRight;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:0x0124  */
    /* JADX WARN: Code duplicated, block: B:49:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0136  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public final void i() {
        EditText editText;
        AutoCompleteTextView autoCompleteTextView;
        int i;
        Drawable orCreateFilledDropDownMenuBackground;
        EditText editText2;
        int paddingStart;
        int dimensionPixelSize;
        int paddingEnd;
        Resources resources;
        int i2;
        Resources resources2;
        int i3;
        ux uxVar;
        int i4 = this.T;
        if (i4 != 0) {
            if (i4 == 1) {
                this.K = new ux(this.Q);
                this.O = new ux();
                this.P = new ux();
            } else {
                if (i4 != 2) {
                    throw new IllegalArgumentException(this.T + " is illegal; only @BoxBackgroundMode constants are supported.");
                }
                if (!this.H || (this.K instanceof af)) {
                    uxVar = new ux(this.Q);
                } else {
                    tg0 tg0Var = this.Q;
                    int i5 = af.D;
                    if (tg0Var == null) {
                        tg0Var = new tg0();
                    }
                    uxVar = new ze(new ye(tg0Var, new RectF()));
                }
                this.K = uxVar;
            }
            s();
            x();
            if (this.T == 1) {
                if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                    resources2 = getResources();
                    i3 = com.fastclicker.R.dimen.material_font_2_0_box_collapsed_padding_top;
                } else if (yn0.F(getContext())) {
                    resources2 = getResources();
                    i3 = com.fastclicker.R.dimen.material_font_1_3_box_collapsed_padding_top;
                }
                this.U = resources2.getDimensionPixelSize(i3);
            }
            if (this.i != null && this.T == 1) {
                if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                    editText2 = this.i;
                    WeakHashMap weakHashMap = lp0.a;
                    paddingStart = editText2.getPaddingStart();
                    dimensionPixelSize = getResources().getDimensionPixelSize(com.fastclicker.R.dimen.material_filled_edittext_font_2_0_padding_top);
                    paddingEnd = this.i.getPaddingEnd();
                    resources = getResources();
                    i2 = com.fastclicker.R.dimen.material_filled_edittext_font_2_0_padding_bottom;
                } else if (yn0.F(getContext())) {
                    editText2 = this.i;
                    WeakHashMap weakHashMap2 = lp0.a;
                    paddingStart = editText2.getPaddingStart();
                    dimensionPixelSize = getResources().getDimensionPixelSize(com.fastclicker.R.dimen.material_filled_edittext_font_1_3_padding_top);
                    paddingEnd = this.i.getPaddingEnd();
                    resources = getResources();
                    i2 = com.fastclicker.R.dimen.material_filled_edittext_font_1_3_padding_bottom;
                }
                editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i2));
            }
            if (this.T != 0) {
                t();
            }
            editText = this.i;
            if (editText instanceof AutoCompleteTextView) {
                autoCompleteTextView = (AutoCompleteTextView) editText;
                if (autoCompleteTextView.getDropDownBackground() == null) {
                    i = this.T;
                    if (i == 2) {
                        orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
                    } else if (i == 1) {
                        return;
                    } else {
                        orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
                    }
                    autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
                }
            }
            return;
        }
        this.K = null;
        this.O = null;
        this.P = null;
        s();
        x();
        if (this.T == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                resources2 = getResources();
                i3 = com.fastclicker.R.dimen.material_font_2_0_box_collapsed_padding_top;
            } else if (yn0.F(getContext())) {
                resources2 = getResources();
                i3 = com.fastclicker.R.dimen.material_font_1_3_box_collapsed_padding_top;
            }
            this.U = resources2.getDimensionPixelSize(i3);
        }
        if (this.i != null) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                editText2 = this.i;
                WeakHashMap weakHashMap3 = lp0.a;
                paddingStart = editText2.getPaddingStart();
                dimensionPixelSize = getResources().getDimensionPixelSize(com.fastclicker.R.dimen.material_filled_edittext_font_2_0_padding_top);
                paddingEnd = this.i.getPaddingEnd();
                resources = getResources();
                i2 = com.fastclicker.R.dimen.material_filled_edittext_font_2_0_padding_bottom;
            } else if (yn0.F(getContext())) {
                editText2 = this.i;
                WeakHashMap weakHashMap4 = lp0.a;
                paddingStart = editText2.getPaddingStart();
                dimensionPixelSize = getResources().getDimensionPixelSize(com.fastclicker.R.dimen.material_filled_edittext_font_1_3_padding_top);
                paddingEnd = this.i.getPaddingEnd();
                resources = getResources();
                i2 = com.fastclicker.R.dimen.material_filled_edittext_font_1_3_padding_bottom;
            }
            editText2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i2));
        }
        if (this.T != 0) {
            t();
        }
        editText = this.i;
        if (editText instanceof AutoCompleteTextView) {
            return;
        }
        autoCompleteTextView = (AutoCompleteTextView) editText;
        if (autoCompleteTextView.getDropDownBackground() == null) {
            i = this.T;
            if (i == 2) {
                orCreateFilledDropDownMenuBackground = getOrCreateOutlinedDropDownMenuBackground();
            } else if (i == 1) {
                return;
            } else {
                orCreateFilledDropDownMenuBackground = getOrCreateFilledDropDownMenuBackground();
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(orCreateFilledDropDownMenuBackground);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    public final void j() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        if (e()) {
            int width = this.i.getWidth();
            int gravity = this.i.getGravity();
            bc bcVar = this.A0;
            boolean zB = bcVar.b(bcVar.A);
            bcVar.C = zB;
            Rect rect = bcVar.d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !zB : zB) {
                    f = rect.right;
                    f2 = bcVar.Z;
                } else {
                    f3 = rect.left;
                }
                float fMax = Math.max(f3, rect.left);
                rectF = this.f0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (bcVar.Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (bcVar.C) {
                        f4 = fMax + bcVar.Z;
                    } else {
                        f4 = rect.right;
                    }
                } else if (bcVar.C) {
                    f4 = rect.right;
                } else {
                    f4 = bcVar.Z + fMax;
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = bcVar.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f5 = rectF.left;
                float f6 = this.S;
                rectF.left = f5 - f6;
                rectF.right += f6;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.V);
                af afVar = (af) this.K;
                afVar.getClass();
                afVar.p(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f2 = bcVar.Z / 2.0f;
            f3 = f - f2;
            float fMax2 = Math.max(f3, rect.left);
            rectF = this.f0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f4 = (width / 2.0f) + (bcVar.Z / 2.0f);
            } else {
                f4 = (width / 2.0f) + (bcVar.Z / 2.0f);
            }
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = bcVar.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(TextView textView, int i) {
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(com.fastclicker.R.style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(getContext().getColor(com.fastclicker.R.color.design_error));
    }

    public final boolean m() {
        vr vrVar = this.o;
        return (vrVar.o != 1 || vrVar.r == null || TextUtils.isEmpty(vrVar.p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((zg) this.s).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.r;
        int i = this.q;
        String string = null;
        if (i == -1) {
            this.t.setText(String.valueOf(length));
            this.t.setContentDescription(null);
            this.r = false;
        } else {
            this.r = length > i;
            Context context = getContext();
            this.t.setContentDescription(context.getString(this.r ? com.fastclicker.R.string.character_counter_overflowed_content_description : com.fastclicker.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.q)));
            if (z != this.r) {
                o();
            }
            String str = q8.d;
            q8 q8Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? q8.g : q8.f;
            e6 e6Var = this.t;
            String string2 = getContext().getString(com.fastclicker.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.q));
            if (string2 == null) {
                q8Var.getClass();
            } else {
                string = q8Var.c(string2, q8Var.c).toString();
            }
            e6Var.setText(string);
        }
        if (this.i == null || z == this.r) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        e6 e6Var = this.t;
        if (e6Var != null) {
            l(e6Var, this.r ? this.u : this.v);
            if (!this.r && (colorStateList2 = this.D) != null) {
                this.t.setTextColor(colorStateList2);
            }
            if (!this.r || (colorStateList = this.E) == null) {
                return;
            }
            this.t.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A0.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        yj yjVar = this.h;
        yjVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.G0 = false;
        if (this.i != null && this.i.getMeasuredHeight() < (iMax = Math.max(yjVar.getMeasuredHeight(), this.g.getMeasuredHeight()))) {
            this.i.setMinimumHeight(iMax);
            z = true;
        }
        boolean zQ = q();
        if (z || zQ) {
            this.i.post(new kc(13, this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x0190  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ca  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop;
        int iH;
        int i5;
        int i6;
        int i7;
        int i8;
        Rect rect;
        int compoundPaddingTop;
        int compoundPaddingBottom;
        int i9;
        int i10;
        int i11;
        Rect rect2;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.i;
        if (editText != null) {
            ThreadLocal threadLocal = rg.a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect3 = this.d0;
            rect3.set(0, 0, width, height);
            ThreadLocal threadLocal2 = rg.a;
            Matrix matrix = (Matrix) threadLocal2.get();
            if (matrix == null) {
                matrix = new Matrix();
                threadLocal2.set(matrix);
            } else {
                matrix.reset();
            }
            rg.a(this, editText, matrix);
            ThreadLocal threadLocal3 = rg.b;
            RectF rectF = (RectF) threadLocal3.get();
            if (rectF == null) {
                rectF = new RectF();
                threadLocal3.set(rectF);
            }
            rectF.set(rect3);
            matrix.mapRect(rectF);
            rect3.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
            ux uxVar = this.O;
            if (uxVar != null) {
                int i12 = rect3.bottom;
                uxVar.setBounds(rect3.left, i12 - this.W, rect3.right, i12);
            }
            ux uxVar2 = this.P;
            if (uxVar2 != null) {
                int i13 = rect3.bottom;
                uxVar2.setBounds(rect3.left, i13 - this.a0, rect3.right, i13);
            }
            if (this.H) {
                float textSize = this.i.getTextSize();
                bc bcVar = this.A0;
                if (bcVar.h != textSize) {
                    bcVar.h = textSize;
                    bcVar.h(false);
                }
                int gravity = this.i.getGravity();
                int i14 = (gravity & (-113)) | 48;
                if (bcVar.g != i14) {
                    bcVar.g = i14;
                    bcVar.h(false);
                }
                if (bcVar.f != gravity) {
                    bcVar.f = gravity;
                    bcVar.h(false);
                }
                if (this.i == null) {
                    throw new IllegalStateException();
                }
                boolean zG = yn0.G(this);
                int i15 = rect3.bottom;
                Rect rect4 = this.e0;
                rect4.bottom = i15;
                int i16 = this.T;
                if (i16 != 1) {
                    if (i16 != 2) {
                        rect4.left = g(rect3.left, zG);
                        paddingTop = getPaddingTop();
                    } else {
                        rect4.left = this.i.getPaddingLeft() + rect3.left;
                        rect4.top = rect3.top - c();
                        iH = rect3.right - this.i.getPaddingRight();
                    }
                    rect4.right = iH;
                    i5 = rect4.left;
                    i6 = rect4.top;
                    i7 = rect4.right;
                    i8 = rect4.bottom;
                    rect = bcVar.d;
                    if (rect.left == i5 || rect.top != i6 || rect.right != i7 || rect.bottom != i8) {
                        rect.set(i5, i6, i7, i8);
                        bcVar.M = true;
                    }
                    if (this.i != null) {
                        throw new IllegalStateException();
                    }
                    TextPaint textPaint = bcVar.O;
                    textPaint.setTextSize(bcVar.h);
                    textPaint.setTypeface(bcVar.u);
                    textPaint.setLetterSpacing(bcVar.W);
                    float f = -textPaint.ascent();
                    rect4.left = this.i.getCompoundPaddingLeft() + rect3.left;
                    if (this.T == 1 || this.i.getMinLines() > 1) {
                        compoundPaddingTop = rect3.top + this.i.getCompoundPaddingTop();
                    } else {
                        compoundPaddingTop = (int) (rect3.centerY() - (f / 2.0f));
                    }
                    rect4.top = compoundPaddingTop;
                    rect4.right = rect3.right - this.i.getCompoundPaddingRight();
                    if (this.T == 1 || this.i.getMinLines() > 1) {
                        compoundPaddingBottom = rect3.bottom - this.i.getCompoundPaddingBottom();
                    } else {
                        compoundPaddingBottom = (int) (rect4.top + f);
                    }
                    rect4.bottom = compoundPaddingBottom;
                    i9 = rect4.left;
                    i10 = rect4.top;
                    i11 = rect4.right;
                    rect2 = bcVar.c;
                    if (rect2.left == i9 || rect2.top != i10 || rect2.right != i11 || rect2.bottom != compoundPaddingBottom) {
                        rect2.set(i9, i10, i11, compoundPaddingBottom);
                        bcVar.M = true;
                    }
                    bcVar.h(false);
                    if (e() || this.z0) {
                    }
                    j();
                    return;
                }
                rect4.left = g(rect3.left, zG);
                paddingTop = rect3.top + this.U;
                rect4.top = paddingTop;
                iH = h(rect3.right, zG);
                rect4.right = iH;
                i5 = rect4.left;
                i6 = rect4.top;
                i7 = rect4.right;
                i8 = rect4.bottom;
                rect = bcVar.d;
                if (rect.left == i5) {
                    rect.set(i5, i6, i7, i8);
                    bcVar.M = true;
                } else {
                    rect.set(i5, i6, i7, i8);
                    bcVar.M = true;
                }
                if (this.i != null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint2 = bcVar.O;
                textPaint2.setTextSize(bcVar.h);
                textPaint2.setTypeface(bcVar.u);
                textPaint2.setLetterSpacing(bcVar.W);
                float f2 = -textPaint2.ascent();
                rect4.left = this.i.getCompoundPaddingLeft() + rect3.left;
                if (this.T == 1) {
                    compoundPaddingTop = rect3.top + this.i.getCompoundPaddingTop();
                } else {
                    compoundPaddingTop = rect3.top + this.i.getCompoundPaddingTop();
                }
                rect4.top = compoundPaddingTop;
                rect4.right = rect3.right - this.i.getCompoundPaddingRight();
                if (this.T == 1) {
                    compoundPaddingBottom = rect3.bottom - this.i.getCompoundPaddingBottom();
                } else {
                    compoundPaddingBottom = rect3.bottom - this.i.getCompoundPaddingBottom();
                }
                rect4.bottom = compoundPaddingBottom;
                i9 = rect4.left;
                i10 = rect4.top;
                i11 = rect4.right;
                rect2 = bcVar.c;
                if (rect2.left == i9) {
                    rect2.set(i9, i10, i11, compoundPaddingBottom);
                    bcVar.M = true;
                } else {
                    rect2.set(i9, i10, i11, compoundPaddingBottom);
                    bcVar.M = true;
                }
                bcVar.h(false);
                if (e()) {
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.G0;
        yj yjVar = this.h;
        if (!z) {
            yjVar.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.G0 = true;
        }
        if (this.y != null && (editText = this.i) != null) {
            this.y.setGravity(editText.getGravity());
            this.y.setPadding(this.i.getCompoundPaddingLeft(), this.i.getCompoundPaddingTop(), this.i.getCompoundPaddingRight(), this.i.getCompoundPaddingBottom());
        }
        yjVar.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ik0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ik0 ik0Var = (ik0) parcelable;
        super.onRestoreInstanceState(ik0Var.f);
        setError(ik0Var.h);
        if (ik0Var.i) {
            post(new pc(17, this));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.R) {
            se seVar = this.Q.e;
            RectF rectF = this.f0;
            float fA = seVar.a(rectF);
            float fA2 = this.Q.f.a(rectF);
            float fA3 = this.Q.h.a(rectF);
            float fA4 = this.Q.g.a(rectF);
            tg0 tg0Var = this.Q;
            va0 va0Var = tg0Var.a;
            va0 va0Var2 = tg0Var.b;
            va0 va0Var3 = tg0Var.d;
            va0 va0Var4 = tg0Var.c;
            li liVarT = yn0.t();
            li liVarT2 = yn0.t();
            li liVarT3 = yn0.t();
            li liVarT4 = yn0.t();
            sg0.b(va0Var2);
            sg0.b(va0Var);
            sg0.b(va0Var4);
            sg0.b(va0Var3);
            f fVar = new f(fA2);
            f fVar2 = new f(fA);
            f fVar3 = new f(fA4);
            f fVar4 = new f(fA3);
            tg0 tg0Var2 = new tg0();
            tg0Var2.a = va0Var2;
            tg0Var2.b = va0Var;
            tg0Var2.c = va0Var3;
            tg0Var2.d = va0Var4;
            tg0Var2.e = fVar;
            tg0Var2.f = fVar2;
            tg0Var2.g = fVar4;
            tg0Var2.h = fVar3;
            tg0Var2.i = liVarT;
            tg0Var2.j = liVarT2;
            tg0Var2.k = liVarT3;
            tg0Var2.l = liVarT4;
            this.R = z;
            setShapeAppearanceModel(tg0Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ik0 ik0Var = new ik0(super.onSaveInstanceState());
        if (m()) {
            ik0Var.h = getError();
        }
        yj yjVar = this.h;
        ik0Var.i = yjVar.n != 0 && yjVar.l.isChecked();
        return ik0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.F;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueZ0 = oo0.Z0(context, com.fastclicker.R.attr.colorControlActivated);
            if (typedValueZ0 != null) {
                int i = typedValueZ0.resourceId;
                if (i != 0) {
                    colorStateListValueOf = vt.r(context, i);
                } else {
                    int i2 = typedValueZ0.data;
                    if (i2 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i2);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.i;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.i.getTextCursorDrawable().mutate();
        if ((m() || (this.t != null && this.r)) && (colorStateList = this.G) != null) {
            colorStateListValueOf = colorStateList;
        }
        drawableMutate.setTintList(colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z;
        ColorDrawable colorDrawable;
        EditText editText;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (this.i == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            li0 li0Var = this.g;
            if (li0Var.getMeasuredWidth() > 0) {
                int measuredWidth = li0Var.getMeasuredWidth() - this.i.getPaddingLeft();
                if (this.h0 == null || this.i0 != measuredWidth) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.h0 = colorDrawable2;
                    this.i0 = measuredWidth;
                    colorDrawable2.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.i.getCompoundDrawablesRelative();
                Drawable drawable4 = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable3 = this.h0;
                if (drawable4 != colorDrawable3) {
                    this.i.setCompoundDrawablesRelative(colorDrawable3, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.h0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.i.getCompoundDrawablesRelative();
                this.i.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.h0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.h0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.i.getCompoundDrawablesRelative();
            this.i.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.h0 = null;
            z = true;
        } else {
            z = false;
        }
        yj yjVar = this.h;
        if ((yjVar.e() || ((yjVar.n != 0 && yjVar.d()) || yjVar.u != null)) && yjVar.getMeasuredWidth() > 0) {
            int measuredWidth2 = yjVar.v.getMeasuredWidth() - this.i.getPaddingRight();
            if (yjVar.e()) {
                checkableImageButton = yjVar.h;
            } else if (yjVar.n != 0 && yjVar.d()) {
                checkableImageButton = yjVar.l;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.i.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable4 = this.k0;
            if (colorDrawable4 == null || this.l0 == measuredWidth2) {
                if (colorDrawable4 == null) {
                    ColorDrawable colorDrawable5 = new ColorDrawable();
                    this.k0 = colorDrawable5;
                    this.l0 = measuredWidth2;
                    colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable5 = compoundDrawablesRelative4[2];
                colorDrawable = this.k0;
                if (drawable5 != colorDrawable) {
                    this.m0 = drawable5;
                    editText = this.i;
                    drawable = compoundDrawablesRelative4[0];
                    drawable2 = compoundDrawablesRelative4[1];
                    drawable3 = compoundDrawablesRelative4[3];
                } else {
                    z2 = z;
                }
            } else {
                this.l0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
                editText = this.i;
                drawable = compoundDrawablesRelative4[0];
                drawable2 = compoundDrawablesRelative4[1];
                colorDrawable = this.k0;
                drawable3 = compoundDrawablesRelative4[3];
            }
            editText.setCompoundDrawablesRelative(drawable, drawable2, colorDrawable, drawable3);
        } else {
            if (this.k0 == null) {
                return z;
            }
            Drawable[] compoundDrawablesRelative5 = this.i.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.k0) {
                this.i.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.m0, compoundDrawablesRelative5[3]);
            } else {
                z2 = z;
            }
            this.k0 = null;
        }
        return z2;
    }

    public final void r() {
        Drawable background;
        e6 e6Var;
        Class<w4> cls;
        PorterDuffColorFilter porterDuffColorFilterG;
        EditText editText = this.i;
        if (editText == null || this.T != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = uh.a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            int errorCurrentTextColors = getErrorCurrentTextColors();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            PorterDuff.Mode mode2 = w4.b;
            cls = w4.class;
            synchronized (cls) {
                porterDuffColorFilterG = gb0.g(errorCurrentTextColors, mode);
            }
        } else {
            if (!this.r || (e6Var = this.t) == null) {
                drawableMutate.clearColorFilter();
                this.i.refreshDrawableState();
                return;
            }
            int currentTextColor = e6Var.getCurrentTextColor();
            PorterDuff.Mode mode3 = PorterDuff.Mode.SRC_IN;
            PorterDuff.Mode mode4 = w4.b;
            cls = w4.class;
            synchronized (cls) {
                porterDuffColorFilterG = gb0.g(currentTextColor, mode3);
            }
        }
        drawableMutate.setColorFilter(porterDuffColorFilterG);
    }

    public final void s() {
        EditText editText = this.i;
        if (editText == null || this.K == null) {
            return;
        }
        if ((this.N || editText.getBackground() == null) && this.T != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.i;
            WeakHashMap weakHashMap = lp0.a;
            editText2.setBackground(editTextBoxBackground);
            this.N = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.c0 != i) {
            this.c0 = i;
            this.t0 = i;
            this.v0 = i;
            this.w0 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.t0 = defaultColor;
        this.c0 = defaultColor;
        this.u0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.v0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.w0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.T) {
            return;
        }
        this.T = i;
        if (this.i != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.U = i;
    }

    public void setBoxCornerFamily(int i) {
        sg0 sg0VarE = this.Q.e();
        se seVar = this.Q.e;
        va0 va0VarS = yn0.s(i);
        sg0VarE.a = va0VarS;
        sg0.b(va0VarS);
        sg0VarE.e = seVar;
        se seVar2 = this.Q.f;
        va0 va0VarS2 = yn0.s(i);
        sg0VarE.b = va0VarS2;
        sg0.b(va0VarS2);
        sg0VarE.f = seVar2;
        se seVar3 = this.Q.h;
        va0 va0VarS3 = yn0.s(i);
        sg0VarE.d = va0VarS3;
        sg0.b(va0VarS3);
        sg0VarE.h = seVar3;
        se seVar4 = this.Q.g;
        va0 va0VarS4 = yn0.s(i);
        sg0VarE.c = va0VarS4;
        sg0.b(va0VarS4);
        sg0VarE.g = seVar4;
        this.Q = sg0VarE.a();
        b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.r0 != i) {
            this.r0 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.r0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            x();
        } else {
            this.p0 = colorStateList.getDefaultColor();
            this.x0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.q0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.r0 = defaultColor;
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.s0 != colorStateList) {
            this.s0 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.W = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.a0 = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.p != z) {
            vr vrVar = this.o;
            if (z) {
                e6 e6Var = new e6(getContext(), null);
                this.t = e6Var;
                e6Var.setId(com.fastclicker.R.id.textinput_counter);
                Typeface typeface = this.g0;
                if (typeface != null) {
                    this.t.setTypeface(typeface);
                }
                this.t.setMaxLines(1);
                vrVar.a(this.t, 2);
                ((ViewGroup.MarginLayoutParams) this.t.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.t != null) {
                    EditText editText = this.i;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                vrVar.g(this.t, 2);
                this.t = null;
            }
            this.p = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.q != i) {
            if (i <= 0) {
                i = -1;
            }
            this.q = i;
            if (!this.p || this.t == null) {
                return;
            }
            EditText editText = this.i;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.u != i) {
            this.u = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.v != i) {
            this.v = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.G != colorStateList) {
            this.G = colorStateList;
            if (m() || (this.t != null && this.r)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.n0 = colorStateList;
        this.o0 = colorStateList;
        if (this.i != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.h.l.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.h.l.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        yj yjVar = this.h;
        CharSequence text = i != 0 ? yjVar.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = yjVar.l;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        yj yjVar = this.h;
        Drawable drawableT = i != 0 ? eq.t(yjVar.getContext(), i) : null;
        CheckableImageButton checkableImageButton = yjVar.l;
        checkableImageButton.setImageDrawable(drawableT);
        if (drawableT != null) {
            ColorStateList colorStateList = yjVar.p;
            PorterDuff.Mode mode = yjVar.q;
            TextInputLayout textInputLayout = yjVar.f;
            yn0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            yn0.U(textInputLayout, checkableImageButton, yjVar.p);
        }
    }

    public void setEndIconMinSize(int i) {
        yj yjVar = this.h;
        if (i < 0) {
            yjVar.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != yjVar.r) {
            yjVar.r = i;
            CheckableImageButton checkableImageButton = yjVar.l;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = yjVar.h;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.h.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        yj yjVar = this.h;
        View.OnLongClickListener onLongClickListener = yjVar.t;
        CheckableImageButton checkableImageButton = yjVar.l;
        checkableImageButton.setOnClickListener(onClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        yj yjVar = this.h;
        yjVar.t = onLongClickListener;
        CheckableImageButton checkableImageButton = yjVar.l;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        yj yjVar = this.h;
        yjVar.s = scaleType;
        yjVar.l.setScaleType(scaleType);
        yjVar.h.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        yj yjVar = this.h;
        if (yjVar.p != colorStateList) {
            yjVar.p = colorStateList;
            yn0.c(yjVar.f, yjVar.l, colorStateList, yjVar.q);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        yj yjVar = this.h;
        if (yjVar.q != mode) {
            yjVar.q = mode;
            yn0.c(yjVar.f, yjVar.l, yjVar.p, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.h.h(z);
    }

    public void setError(CharSequence charSequence) {
        vr vrVar = this.o;
        if (!vrVar.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            vrVar.f();
            return;
        }
        vrVar.c();
        vrVar.p = charSequence;
        vrVar.r.setText(charSequence);
        int i = vrVar.n;
        if (i != 1) {
            vrVar.o = 1;
        }
        vrVar.i(i, vrVar.o, vrVar.h(vrVar.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        vr vrVar = this.o;
        vrVar.t = i;
        e6 e6Var = vrVar.r;
        if (e6Var != null) {
            WeakHashMap weakHashMap = lp0.a;
            e6Var.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        vr vrVar = this.o;
        vrVar.s = charSequence;
        e6 e6Var = vrVar.r;
        if (e6Var != null) {
            e6Var.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        vr vrVar = this.o;
        if (vrVar.q == z) {
            return;
        }
        vrVar.c();
        TextInputLayout textInputLayout = vrVar.h;
        if (z) {
            e6 e6Var = new e6(vrVar.g, null);
            vrVar.r = e6Var;
            e6Var.setId(com.fastclicker.R.id.textinput_error);
            vrVar.r.setTextAlignment(5);
            Typeface typeface = vrVar.B;
            if (typeface != null) {
                vrVar.r.setTypeface(typeface);
            }
            int i = vrVar.u;
            vrVar.u = i;
            e6 e6Var2 = vrVar.r;
            if (e6Var2 != null) {
                textInputLayout.l(e6Var2, i);
            }
            ColorStateList colorStateList = vrVar.v;
            vrVar.v = colorStateList;
            e6 e6Var3 = vrVar.r;
            if (e6Var3 != null && colorStateList != null) {
                e6Var3.setTextColor(colorStateList);
            }
            CharSequence charSequence = vrVar.s;
            vrVar.s = charSequence;
            e6 e6Var4 = vrVar.r;
            if (e6Var4 != null) {
                e6Var4.setContentDescription(charSequence);
            }
            int i2 = vrVar.t;
            vrVar.t = i2;
            e6 e6Var5 = vrVar.r;
            if (e6Var5 != null) {
                WeakHashMap weakHashMap = lp0.a;
                e6Var5.setAccessibilityLiveRegion(i2);
            }
            vrVar.r.setVisibility(4);
            vrVar.a(vrVar.r, 0);
        } else {
            vrVar.f();
            vrVar.g(vrVar.r, 0);
            vrVar.r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        vrVar.q = z;
    }

    public void setErrorIconDrawable(int i) {
        yj yjVar = this.h;
        yjVar.i(i != 0 ? eq.t(yjVar.getContext(), i) : null);
        yn0.U(yjVar.f, yjVar.h, yjVar.i);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        yj yjVar = this.h;
        CheckableImageButton checkableImageButton = yjVar.h;
        View.OnLongClickListener onLongClickListener = yjVar.k;
        checkableImageButton.setOnClickListener(onClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        yj yjVar = this.h;
        yjVar.k = onLongClickListener;
        CheckableImageButton checkableImageButton = yjVar.h;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        yj yjVar = this.h;
        if (yjVar.i != colorStateList) {
            yjVar.i = colorStateList;
            yn0.c(yjVar.f, yjVar.h, colorStateList, yjVar.j);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        yj yjVar = this.h;
        if (yjVar.j != mode) {
            yjVar.j = mode;
            yn0.c(yjVar.f, yjVar.h, yjVar.i, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        vr vrVar = this.o;
        vrVar.u = i;
        e6 e6Var = vrVar.r;
        if (e6Var != null) {
            vrVar.h.l(e6Var, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        vr vrVar = this.o;
        vrVar.v = colorStateList;
        e6 e6Var = vrVar.r;
        if (e6Var == null || colorStateList == null) {
            return;
        }
        e6Var.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.B0 != z) {
            this.B0 = z;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        vr vrVar = this.o;
        if (zIsEmpty) {
            if (vrVar.f55x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!vrVar.f55x) {
            setHelperTextEnabled(true);
        }
        vrVar.c();
        vrVar.w = charSequence;
        vrVar.y.setText(charSequence);
        int i = vrVar.n;
        if (i != 2) {
            vrVar.o = 2;
        }
        vrVar.i(i, vrVar.o, vrVar.h(vrVar.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        vr vrVar = this.o;
        vrVar.A = colorStateList;
        e6 e6Var = vrVar.y;
        if (e6Var == null || colorStateList == null) {
            return;
        }
        e6Var.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        vr vrVar = this.o;
        if (vrVar.f55x == z) {
            return;
        }
        vrVar.c();
        if (z) {
            e6 e6Var = new e6(vrVar.g, null);
            vrVar.y = e6Var;
            e6Var.setId(com.fastclicker.R.id.textinput_helper_text);
            vrVar.y.setTextAlignment(5);
            Typeface typeface = vrVar.B;
            if (typeface != null) {
                vrVar.y.setTypeface(typeface);
            }
            vrVar.y.setVisibility(4);
            vrVar.y.setAccessibilityLiveRegion(1);
            int i = vrVar.z;
            vrVar.z = i;
            e6 e6Var2 = vrVar.y;
            if (e6Var2 != null) {
                e6Var2.setTextAppearance(i);
            }
            ColorStateList colorStateList = vrVar.A;
            vrVar.A = colorStateList;
            e6 e6Var3 = vrVar.y;
            if (e6Var3 != null && colorStateList != null) {
                e6Var3.setTextColor(colorStateList);
            }
            vrVar.a(vrVar.y, 1);
            vrVar.y.setAccessibilityDelegate(new ur(vrVar));
        } else {
            vrVar.c();
            int i2 = vrVar.n;
            if (i2 == 2) {
                vrVar.o = 0;
            }
            vrVar.i(i2, vrVar.o, vrVar.h(vrVar.y, ""));
            vrVar.g(vrVar.y, 1);
            vrVar.y = null;
            TextInputLayout textInputLayout = vrVar.h;
            textInputLayout.r();
            textInputLayout.x();
        }
        vrVar.f55x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        vr vrVar = this.o;
        vrVar.z = i;
        e6 e6Var = vrVar.y;
        if (e6Var != null) {
            e6Var.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.C0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.H) {
            this.H = z;
            if (z) {
                CharSequence hint = this.i.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.I)) {
                        setHint(hint);
                    }
                    this.i.setHint((CharSequence) null);
                }
                this.J = true;
            } else {
                this.J = false;
                if (!TextUtils.isEmpty(this.I) && TextUtils.isEmpty(this.i.getHint())) {
                    this.i.setHint(this.I);
                }
                setHintInternal(null);
            }
            if (this.i != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        bc bcVar = this.A0;
        View view = bcVar.a;
        xj0 xj0Var = new xj0(view.getContext(), i);
        ColorStateList colorStateList = xj0Var.j;
        if (colorStateList != null) {
            bcVar.k = colorStateList;
        }
        float f = xj0Var.k;
        if (f != 0.0f) {
            bcVar.i = f;
        }
        ColorStateList colorStateList2 = xj0Var.a;
        if (colorStateList2 != null) {
            bcVar.U = colorStateList2;
        }
        bcVar.S = xj0Var.e;
        bcVar.T = xj0Var.f;
        bcVar.R = xj0Var.g;
        bcVar.V = xj0Var.i;
        ba baVar = bcVar.y;
        if (baVar != null) {
            baVar.f17x = true;
        }
        f0 f0Var = new f0(bcVar);
        xj0Var.a();
        bcVar.y = new ba(f0Var, xj0Var.n);
        xj0Var.c(view.getContext(), bcVar.y);
        bcVar.h(false);
        this.o0 = bcVar.k;
        if (this.i != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.o0 != colorStateList) {
            if (this.n0 == null) {
                bc bcVar = this.A0;
                if (bcVar.k != colorStateList) {
                    bcVar.k = colorStateList;
                    bcVar.h(false);
                }
            }
            this.o0 = colorStateList;
            if (this.i != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(hk0 hk0Var) {
        this.s = hk0Var;
    }

    public void setMaxEms(int i) {
        this.l = i;
        EditText editText = this.i;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.n = i;
        EditText editText = this.i;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.k = i;
        EditText editText = this.i;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.m = i;
        EditText editText = this.i;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        yj yjVar = this.h;
        yjVar.l.setContentDescription(i != 0 ? yjVar.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        yj yjVar = this.h;
        yjVar.l.setImageDrawable(i != 0 ? eq.t(yjVar.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        yj yjVar = this.h;
        if (z && yjVar.n != 1) {
            yjVar.g(1);
        } else if (z) {
            yjVar.getClass();
        } else {
            yjVar.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        yj yjVar = this.h;
        yjVar.p = colorStateList;
        yn0.c(yjVar.f, yjVar.l, colorStateList, yjVar.q);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        yj yjVar = this.h;
        yjVar.q = mode;
        yn0.c(yjVar.f, yjVar.l, yjVar.p, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.y == null) {
            e6 e6Var = new e6(getContext(), null);
            this.y = e6Var;
            e6Var.setId(com.fastclicker.R.id.textinput_placeholder);
            this.y.setImportantForAccessibility(2);
            nk nkVarD = d();
            this.B = nkVarD;
            nkVarD.g = 67L;
            this.C = d();
            setPlaceholderTextAppearance(this.A);
            setPlaceholderTextColor(this.z);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f14x) {
                setPlaceholderTextEnabled(true);
            }
            this.w = charSequence;
        }
        EditText editText = this.i;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.A = i;
        e6 e6Var = this.y;
        if (e6Var != null) {
            e6Var.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            e6 e6Var = this.y;
            if (e6Var == null || colorStateList == null) {
                return;
            }
            e6Var.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        li0 li0Var = this.g;
        li0Var.getClass();
        li0Var.h = TextUtils.isEmpty(charSequence) ? null : charSequence;
        li0Var.g.setText(charSequence);
        li0Var.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.g.g.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.g.g.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(tg0 tg0Var) {
        ux uxVar = this.K;
        if (uxVar == null || uxVar.f.a == tg0Var) {
            return;
        }
        this.Q = tg0Var;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.g.i.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? eq.t(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        li0 li0Var = this.g;
        if (i < 0) {
            li0Var.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != li0Var.l) {
            li0Var.l = i;
            CheckableImageButton checkableImageButton = li0Var.i;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        li0 li0Var = this.g;
        View.OnLongClickListener onLongClickListener = li0Var.n;
        CheckableImageButton checkableImageButton = li0Var.i;
        checkableImageButton.setOnClickListener(onClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        li0 li0Var = this.g;
        li0Var.n = onLongClickListener;
        CheckableImageButton checkableImageButton = li0Var.i;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        yn0.a0(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        li0 li0Var = this.g;
        li0Var.m = scaleType;
        li0Var.i.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        li0 li0Var = this.g;
        if (li0Var.j != colorStateList) {
            li0Var.j = colorStateList;
            yn0.c(li0Var.f, li0Var.i, colorStateList, li0Var.k);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        li0 li0Var = this.g;
        if (li0Var.k != mode) {
            li0Var.k = mode;
            yn0.c(li0Var.f, li0Var.i, li0Var.j, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.g.c(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        yj yjVar = this.h;
        yjVar.getClass();
        yjVar.u = TextUtils.isEmpty(charSequence) ? null : charSequence;
        yjVar.v.setText(charSequence);
        yjVar.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.h.v.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.h.v.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(gk0 gk0Var) {
        EditText editText = this.i;
        if (editText != null) {
            lp0.l(editText, gk0Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.g0) {
            this.g0 = typeface;
            this.A0.m(typeface);
            vr vrVar = this.o;
            if (typeface != vrVar.B) {
                vrVar.B = typeface;
                e6 e6Var = vrVar.r;
                if (e6Var != null) {
                    e6Var.setTypeface(typeface);
                }
                e6 e6Var2 = vrVar.y;
                if (e6Var2 != null) {
                    e6Var2.setTypeface(typeface);
                }
            }
            e6 e6Var3 = this.t;
            if (e6Var3 != null) {
                e6Var3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.T != 1) {
            FrameLayout frameLayout = this.f;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        ColorStateList colorStateList;
        e6 e6Var;
        ColorStateList textColors;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.i;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.i;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.n0;
        bc bcVar = this.A0;
        if (colorStateList2 != null) {
            bcVar.i(colorStateList2);
        }
        if (zIsEnabled) {
            if (m()) {
                e6 e6Var2 = this.o.r;
                textColors = e6Var2 != null ? e6Var2.getTextColors() : null;
            } else if (this.r && (e6Var = this.t) != null) {
                textColors = e6Var.getTextColors();
            } else if (z4 && (colorStateList = this.o0) != null && bcVar.k != colorStateList) {
                bcVar.k = colorStateList;
                bcVar.h(false);
            }
            bcVar.i(textColors);
        } else {
            ColorStateList colorStateList3 = this.n0;
            bcVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.x0) : this.x0));
        }
        yj yjVar = this.h;
        li0 li0Var = this.g;
        if (z3 || !this.B0 || (isEnabled() && z4)) {
            if (z2 || this.z0) {
                ValueAnimator valueAnimator = this.D0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.D0.cancel();
                }
                if (z && this.C0) {
                    a(1.0f);
                } else {
                    bcVar.k(1.0f);
                }
                this.z0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.i;
                v(editText3 != null ? editText3.getText() : null);
                li0Var.o = false;
                li0Var.e();
                yjVar.w = false;
                yjVar.n();
                return;
            }
            return;
        }
        if (z2 || !this.z0) {
            ValueAnimator valueAnimator2 = this.D0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.D0.cancel();
            }
            if (z && this.C0) {
                a(0.0f);
            } else {
                bcVar.k(0.0f);
            }
            if (e() && (!((af) this.K).C.v.isEmpty()) && e()) {
                ((af) this.K).p(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.z0 = true;
            e6 e6Var3 = this.y;
            if (e6Var3 != null && this.f14x) {
                e6Var3.setText((CharSequence) null);
                xl0.a(this.f, this.C);
                this.y.setVisibility(4);
            }
            li0Var.o = true;
            li0Var.e();
            yjVar.w = true;
            yjVar.n();
        }
    }

    public final void v(Editable editable) {
        ((zg) this.s).getClass();
        FrameLayout frameLayout = this.f;
        if ((editable != null && editable.length() != 0) || this.z0) {
            e6 e6Var = this.y;
            if (e6Var == null || !this.f14x) {
                return;
            }
            e6Var.setText((CharSequence) null);
            xl0.a(frameLayout, this.C);
            this.y.setVisibility(4);
            return;
        }
        if (this.y == null || !this.f14x || TextUtils.isEmpty(this.w)) {
            return;
        }
        this.y.setText(this.w);
        xl0.a(frameLayout, this.B);
        this.y.setVisibility(0);
        this.y.bringToFront();
        announceForAccessibility(this.w);
    }

    public final void w(boolean z, boolean z2) {
        int defaultColor = this.s0.getDefaultColor();
        int colorForState = this.s0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.s0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.b0 = colorForState2;
        } else if (z2) {
            this.b0 = colorForState;
        } else {
            this.b0 = defaultColor;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0046  */
    /* JADX WARN: Code duplicated, block: B:48:0x0074  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0116  */
    public final void x() {
        int currentTextColor;
        e6 e6Var;
        yj yjVar;
        TextInputLayout textInputLayout;
        CheckableImageButton checkableImageButton;
        int i;
        int i2;
        int i3;
        EditText editText;
        EditText editText2;
        if (this.K == null || this.T == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.i) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.i) != null && editText.isHovered())) {
            z = true;
        }
        if (isEnabled()) {
            if (m()) {
                if (this.s0 != null) {
                    w(z2, z);
                } else {
                    currentTextColor = getErrorCurrentTextColors();
                }
            } else if (!this.r || (e6Var = this.t) == null) {
                if (z2) {
                    currentTextColor = this.r0;
                } else {
                    currentTextColor = z ? this.q0 : this.p0;
                }
            } else if (this.s0 != null) {
                w(z2, z);
            } else {
                currentTextColor = e6Var.getCurrentTextColor();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                p();
            }
            yjVar = this.h;
            yjVar.l();
            CheckableImageButton checkableImageButton2 = yjVar.h;
            ColorStateList colorStateList = yjVar.i;
            textInputLayout = yjVar.f;
            yn0.U(textInputLayout, checkableImageButton2, colorStateList);
            ColorStateList colorStateList2 = yjVar.p;
            checkableImageButton = yjVar.l;
            yn0.U(textInputLayout, checkableImageButton, colorStateList2);
            if (yjVar.b() instanceof fi) {
                if (textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                    yn0.c(textInputLayout, checkableImageButton, yjVar.p, yjVar.q);
                } else {
                    Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                    drawableMutate.setTint(textInputLayout.getErrorCurrentTextColors());
                    checkableImageButton.setImageDrawable(drawableMutate);
                }
            }
            li0 li0Var = this.g;
            yn0.U(li0Var.f, li0Var.i, li0Var.j);
            if (this.T == 2) {
                i2 = this.V;
                if (z2 || !isEnabled()) {
                    i3 = this.W;
                } else {
                    i3 = this.a0;
                }
                this.V = i3;
                if (this.V != i2 && e() && !this.z0) {
                    if (e()) {
                        ((af) this.K).p(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    j();
                }
            }
            if (this.T == 1) {
                if (!isEnabled()) {
                    i = this.u0;
                } else if (!z && !z2) {
                    i = this.w0;
                } else if (z2) {
                    i = this.v0;
                } else {
                    i = this.t0;
                }
                this.c0 = i;
            }
            b();
        }
        currentTextColor = this.x0;
        this.b0 = currentTextColor;
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        yjVar = this.h;
        yjVar.l();
        CheckableImageButton checkableImageButton3 = yjVar.h;
        ColorStateList colorStateList3 = yjVar.i;
        textInputLayout = yjVar.f;
        yn0.U(textInputLayout, checkableImageButton3, colorStateList3);
        ColorStateList colorStateList4 = yjVar.p;
        checkableImageButton = yjVar.l;
        yn0.U(textInputLayout, checkableImageButton, colorStateList4);
        if (yjVar.b() instanceof fi) {
            if (textInputLayout.m()) {
                yn0.c(textInputLayout, checkableImageButton, yjVar.p, yjVar.q);
            } else {
                yn0.c(textInputLayout, checkableImageButton, yjVar.p, yjVar.q);
            }
        }
        li0 li0Var2 = this.g;
        yn0.U(li0Var2.f, li0Var2.i, li0Var2.j);
        if (this.T == 2) {
            i2 = this.V;
            if (z2) {
                i3 = this.W;
            } else {
                i3 = this.W;
            }
            this.V = i3;
            if (this.V != i2) {
                if (e()) {
                    ((af) this.K).p(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.T == 1) {
            if (!isEnabled()) {
                i = this.u0;
            } else if (!z) {
                if (z2) {
                    i = this.v0;
                } else {
                    i = this.t0;
                }
            } else if (z2) {
                i = this.v0;
            } else {
                i = this.t0;
            }
            this.c0 = i;
        }
        b();
    }

    public void setHint(CharSequence charSequence) {
        if (this.H) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.g.i;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.g.b(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.h.l.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.h.l.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.h.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.h.l;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        yj yjVar = this.h;
        CheckableImageButton checkableImageButton = yjVar.l;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = yjVar.p;
            PorterDuff.Mode mode = yjVar.q;
            TextInputLayout textInputLayout = yjVar.f;
            yn0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            yn0.U(textInputLayout, checkableImageButton, yjVar.p);
        }
    }
}
