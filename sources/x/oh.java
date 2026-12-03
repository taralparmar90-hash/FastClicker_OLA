package x;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class oh implements Drawable.Callback {
    public final /* synthetic */ int f = 1;
    public final Object g;

    public oh(l3 l3Var) {
        this.g = l3Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f) {
            case 0:
                break;
            default:
                ((l3) this.g).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        switch (this.f) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.g;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j);
                }
                break;
            default:
                ((l3) this.g).scheduleSelf(runnable, j);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.g;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                }
                break;
            default:
                ((l3) this.g).unscheduleSelf(runnable);
                break;
        }
    }
}
