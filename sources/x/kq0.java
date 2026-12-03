package x;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class kq0 {
    public static final tq0 a;
    public static final ij0 b;

    static {
        a = Build.VERSION.SDK_INT >= 29 ? new uq0() : new tq0();
        b = new ij0(Float.class, "translationAlpha", 6);
        new ij0(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        a.y1(view, i, i2, i3, i4);
    }

    public static void b(View view, int i) {
        a.h1(view, i);
    }
}
