package x;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class ye extends tx {
    public final RectF v;

    public ye(ye yeVar) {
        super(yeVar);
        this.v = yeVar.v;
    }

    @Override // x.tx, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        ze zeVar = new ze(this);
        zeVar.invalidateSelf();
        return zeVar;
    }

    public ye(tg0 tg0Var, RectF rectF) {
        super(tg0Var);
        this.v = rectF;
    }
}
