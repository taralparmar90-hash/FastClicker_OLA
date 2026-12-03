package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class d5 extends ImageView {
    public final t3 f;
    public final c5 g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        uk0.a(context);
        this.h = false;
        ok0.a(this, getContext());
        t3 t3Var = new t3(this);
        this.f = t3Var;
        t3Var.e(attributeSet, i);
        c5 c5Var = new c5(this);
        this.g = c5Var;
        c5Var.b(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        t3 t3Var = this.f;
        if (t3Var != null) {
            t3Var.a();
        }
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        t3 t3Var = this.f;
        if (t3Var != null) {
            return t3Var.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        t3 t3Var = this.f;
        if (t3Var != null) {
            return t3Var.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        vk0 vk0Var;
        c5 c5Var = this.g;
        if (c5Var == null || (vk0Var = (vk0) c5Var.e) == null) {
            return null;
        }
        return (ColorStateList) vk0Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        vk0 vk0Var;
        c5 c5Var = this.g;
        if (c5Var == null || (vk0Var = (vk0) c5Var.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) vk0Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.g.c).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        t3 t3Var = this.f;
        if (t3Var != null) {
            t3Var.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        t3 t3Var = this.f;
        if (t3Var != null) {
            t3Var.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        c5 c5Var = this.g;
        if (c5Var != null && drawable != null && !this.h) {
            c5Var.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c5Var != null) {
            c5Var.a();
            if (this.h || ((ImageView) c5Var.c).getDrawable() == null) {
                return;
            }
            ((ImageView) c5Var.c).getDrawable().setLevel(c5Var.b);
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.h = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.c(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        t3 t3Var = this.f;
        if (t3Var != null) {
            t3Var.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        t3 t3Var = this.f;
        if (t3Var != null) {
            t3Var.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.d(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        c5 c5Var = this.g;
        if (c5Var != null) {
            c5Var.e(mode);
        }
    }
}
