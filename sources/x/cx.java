package x;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.fastclicker.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class cx {
    public final MaterialButton a;
    public tg0 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public ux m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public cx(MaterialButton materialButton, tg0 tg0Var) {
        this.a = materialButton;
        this.b = tg0Var;
    }

    public final eh0 a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (eh0) (this.s.getNumberOfLayers() > 2 ? this.s.getDrawable(2) : this.s.getDrawable(1));
    }

    public final ux b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (ux) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(tg0 tg0Var) {
        this.b = tg0Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(tg0Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(tg0Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(tg0Var);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = lp0.a;
        MaterialButton materialButton = this.a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        ux uxVar = new ux(this.b);
        MaterialButton materialButton = this.a;
        uxVar.j(materialButton.getContext());
        uxVar.setTintList(this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            uxVar.setTintMode(mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        uxVar.f.k = f;
        uxVar.invalidateSelf();
        tx txVar = uxVar.f;
        if (txVar.d != colorStateList) {
            txVar.d = colorStateList;
            uxVar.onStateChange(uxVar.getState());
        }
        ux uxVar2 = new ux(this.b);
        uxVar2.setTint(0);
        float f2 = this.h;
        int iN = this.n ? oo0.N(materialButton, R.attr.colorSurface) : 0;
        uxVar2.f.k = f2;
        uxVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iN);
        tx txVar2 = uxVar2.f;
        if (txVar2.d != colorStateListValueOf) {
            txVar2.d = colorStateListValueOf;
            uxVar2.onStateChange(uxVar2.getState());
        }
        ux uxVar3 = new ux(this.b);
        this.m = uxVar3;
        uxVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(yn0.Y(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{uxVar2, uxVar}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        ux uxVarB = b(false);
        if (uxVarB != null) {
            uxVarB.k(this.t);
            uxVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        ux uxVarB = b(false);
        ux uxVarB2 = b(true);
        if (uxVarB != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            uxVarB.f.k = f;
            uxVarB.invalidateSelf();
            tx txVar = uxVarB.f;
            if (txVar.d != colorStateList) {
                txVar.d = colorStateList;
                uxVarB.onStateChange(uxVarB.getState());
            }
            if (uxVarB2 != null) {
                float f2 = this.h;
                int iN = this.n ? oo0.N(this.a, R.attr.colorSurface) : 0;
                uxVarB2.f.k = f2;
                uxVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iN);
                tx txVar2 = uxVarB2.f;
                if (txVar2.d != colorStateListValueOf) {
                    txVar2.d = colorStateListValueOf;
                    uxVarB2.onStateChange(uxVarB2.getState());
                }
            }
        }
    }
}
