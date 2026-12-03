package x;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class k3 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public k3(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        l3 l3Var = new l3(null);
        Drawable drawableNewDrawable = this.a.newDrawable();
        l3Var.f = drawableNewDrawable;
        drawableNewDrawable.setCallback(l3Var.k);
        return l3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        l3 l3Var = new l3(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources);
        l3Var.f = drawableNewDrawable;
        drawableNewDrawable.setCallback(l3Var.k);
        return l3Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        l3 l3Var = new l3(null);
        Drawable drawableNewDrawable = this.a.newDrawable(resources, theme);
        l3Var.f = drawableNewDrawable;
        drawableNewDrawable.setCallback(l3Var.k);
        return l3Var;
    }
}
