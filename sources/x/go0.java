package x;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class go0 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public go0(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        ho0 ho0Var = new ho0();
        ho0Var.f = (VectorDrawable) this.a.newDrawable();
        return ho0Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        ho0 ho0Var = new ho0();
        ho0Var.f = (VectorDrawable) this.a.newDrawable(resources);
        return ho0Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        ho0 ho0Var = new ho0();
        ho0Var.f = (VectorDrawable) this.a.newDrawable(resources, theme);
        return ho0Var;
    }
}
