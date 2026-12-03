package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public class h5 extends RadioButton implements xk0 {
    public final y3 f;
    public final t3 g;
    public final a6 h;
    public a5 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        uk0.a(context);
        ok0.a(this, getContext());
        y3 y3Var = new y3(this, 1);
        this.f = y3Var;
        y3Var.c(attributeSet, R.attr.radioButtonStyle);
        t3 t3Var = new t3(this);
        this.g = t3Var;
        t3Var.e(attributeSet, R.attr.radioButtonStyle);
        a6 a6Var = new a6(this);
        this.h = a6Var;
        a6Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private a5 getEmojiTextViewHelper() {
        if (this.i == null) {
            this.i = new a5(this);
        }
        return this.i;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t3 t3Var = this.g;
        if (t3Var != null) {
            t3Var.a();
        }
        a6 a6Var = this.h;
        if (a6Var != null) {
            a6Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        t3 t3Var = this.g;
        if (t3Var != null) {
            return t3Var.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t3 t3Var = this.g;
        if (t3Var != null) {
            return t3Var.d();
        }
        return null;
    }

    @Override // x.xk0
    public ColorStateList getSupportButtonTintList() {
        y3 y3Var = this.f;
        if (y3Var != null) {
            return y3Var.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        y3 y3Var = this.f;
        if (y3Var != null) {
            return y3Var.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.h.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.h.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        t3 t3Var = this.g;
        if (t3Var != null) {
            t3Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t3 t3Var = this.g;
        if (t3Var != null) {
            t3Var.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(eq.t(getContext(), i));
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        a6 a6Var = this.h;
        if (a6Var != null) {
            a6Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        a6 a6Var = this.h;
        if (a6Var != null) {
            a6Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t3 t3Var = this.g;
        if (t3Var != null) {
            t3Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t3 t3Var = this.g;
        if (t3Var != null) {
            t3Var.j(mode);
        }
    }

    @Override // x.xk0
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        y3 y3Var = this.f;
        if (y3Var != null) {
            y3Var.b = colorStateList;
            y3Var.d = true;
            y3Var.a();
        }
    }

    @Override // x.xk0
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        y3 y3Var = this.f;
        if (y3Var != null) {
            y3Var.c = mode;
            y3Var.e = true;
            y3Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        a6 a6Var = this.h;
        a6Var.l(colorStateList);
        a6Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        a6 a6Var = this.h;
        a6Var.m(mode);
        a6Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        y3 y3Var = this.f;
        if (y3Var != null) {
            if (y3Var.f) {
                y3Var.f = false;
            } else {
                y3Var.f = true;
                y3Var.a();
            }
        }
    }
}
