package x;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class o9 {
    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            n9.b(30);
        }
        if (i >= 30) {
            n9.b(31);
        }
        if (i >= 30) {
            n9.b(33);
        }
        if (i >= 30) {
            n9.b(1000000);
        }
    }

    public static final boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 35) {
            if (i >= 34) {
                String str = Build.VERSION.CODENAME;
                yn0.l(str, "CODENAME");
                if (!yn0.d("REL", str)) {
                    Locale locale = Locale.ROOT;
                    String upperCase = str.toUpperCase(locale);
                    yn0.l(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    String upperCase2 = "VanillaIceCream".toUpperCase(locale);
                    yn0.l(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (upperCase.compareTo(upperCase2) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
