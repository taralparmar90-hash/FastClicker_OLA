package x;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ry extends lu implements ey {
    public static final Method I;
    public ey H;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                I = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // x.ey
    public final void d(ay ayVar, fy fyVar) {
        ey eyVar = this.H;
        if (eyVar != null) {
            eyVar.d(ayVar, fyVar);
        }
    }

    @Override // x.ey
    public final void o(ay ayVar, MenuItem menuItem) {
        ey eyVar = this.H;
        if (eyVar != null) {
            eyVar.o(ayVar, menuItem);
        }
    }

    @Override // x.lu
    public final bi q(Context context, boolean z) {
        qy qyVar = new qy(context, z);
        qyVar.setHoverListener(this);
        return qyVar;
    }
}
