package x;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends Animatable2.AnimationCallback {
    public final /* synthetic */ mx a;

    public i3(mx mxVar) {
        this.a = mxVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.a.b.t;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        ox oxVar = this.a.b;
        ColorStateList colorStateList = oxVar.t;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(oxVar.f35x, colorStateList.getDefaultColor()));
        }
    }
}
