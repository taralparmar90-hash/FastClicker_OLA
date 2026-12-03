package x;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class v5 extends va0 {
    public final /* synthetic */ int A;
    public final /* synthetic */ WeakReference B;
    public final /* synthetic */ a6 C;
    public final /* synthetic */ int z;

    public v5(a6 a6Var, int i, int i2, WeakReference weakReference) {
        this.C = a6Var;
        this.z = i;
        this.A = i2;
        this.B = weakReference;
    }

    @Override // x.va0
    public final void Z(int i) {
    }

    @Override // x.va0
    public final void a0(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.z) != -1) {
            typeface = z5.a(typeface, i, (this.A & 2) != 0);
        }
        Typeface typeface2 = typeface;
        a6 a6Var = this.C;
        if (a6Var.m) {
            a6Var.l = typeface2;
            TextView textView = (TextView) this.B.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new w5(a6Var, textView, typeface2, a6Var.j, 0));
                } else {
                    textView.setTypeface(typeface2, a6Var.j);
                }
            }
        }
    }
}
