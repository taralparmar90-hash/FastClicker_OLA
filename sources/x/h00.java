package x;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h00 {
    public final Bundle a;
    public IconCompat b;
    public final wa0[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final int h;
    public final CharSequence i;
    public final PendingIntent j;
    public final boolean k;

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    public h00(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, wa0[] wa0VarArr, wa0[] wa0VarArr2, boolean z, int i, boolean z2, boolean z3, boolean z4) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int iIntValue = iconCompat.a;
            if (iIntValue == -1) {
                int i2 = Build.VERSION.SDK_INT;
                Object obj = iconCompat.b;
                if (i2 >= 28) {
                    iIntValue = ig.j(obj);
                } else {
                    try {
                        iIntValue = ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                        Objects.toString(obj);
                    }
                }
                if (iIntValue == 2) {
                    this.h = iconCompat.c();
                }
            } else if (iIntValue == 2) {
                this.h = iconCompat.c();
            }
        }
        this.i = k00.c(charSequence);
        this.j = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = wa0VarArr;
        this.d = z;
        this.f = i;
        this.e = z2;
        this.g = z3;
        this.k = z4;
    }
}
