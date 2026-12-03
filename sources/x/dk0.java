package x;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class dk0 {
    public float c;
    public float d;
    public final WeakReference f;
    public xj0 g;
    public final TextPaint a = new TextPaint(1);
    public final fb b = new fb(1, this);
    public boolean e = true;

    public dk0(ck0 ck0Var) {
        this.f = new WeakReference(null);
        this.f = new WeakReference(ck0Var);
    }

    public final void a(String str) {
        TextPaint textPaint = this.a;
        this.c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.e = false;
    }

    public final void b(xj0 xj0Var, Context context) {
        if (this.g != xj0Var) {
            this.g = xj0Var;
            if (xj0Var != null) {
                TextPaint textPaint = this.a;
                fb fbVar = this.b;
                xj0Var.f(context, textPaint, fbVar);
                ck0 ck0Var = (ck0) this.f.get();
                if (ck0Var != null) {
                    textPaint.drawableState = ck0Var.getState();
                }
                xj0Var.e(context, textPaint, fbVar);
                this.e = true;
            }
            ck0 ck0Var2 = (ck0) this.f.get();
            if (ck0Var2 != null) {
                ck0Var2.a();
                ck0Var2.onStateChange(ck0Var2.getState());
            }
        }
    }
}
