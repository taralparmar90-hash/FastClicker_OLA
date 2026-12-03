package x;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class oq0 extends oo0 {
    public static boolean v = true;
    public static boolean w = true;

    public void w1(View view, Matrix matrix) {
        if (v) {
            try {
                nq0.b(view, matrix);
            } catch (NoSuchMethodError unused) {
                v = false;
            }
        }
    }

    public void x1(View view, Matrix matrix) {
        if (w) {
            try {
                nq0.c(view, matrix);
            } catch (NoSuchMethodError unused) {
                w = false;
            }
        }
    }
}
