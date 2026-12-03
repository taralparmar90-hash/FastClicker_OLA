package x;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class af extends ux {
    public static final /* synthetic */ int D = 0;
    public ye C;

    public af(ye yeVar) {
        super(yeVar);
        this.C = yeVar;
    }

    @Override // x.ux, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.C = new ye(this.C);
        return this;
    }

    public final void p(float f, float f2, float f3, float f4) {
        RectF rectF = this.C.v;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
