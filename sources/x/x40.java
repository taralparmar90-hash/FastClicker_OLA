package x;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x40 {
    public final ComponentName a;
    public String c;
    public int b = 1;
    public boolean d = false;
    public boolean e = true;

    public x40(ComponentName componentName) {
        this.a = componentName;
    }

    public static Bundle a(x40 x40Var) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("shizuku:user-service-arg-component", x40Var.a);
        bundle.putBoolean("shizuku:user-service-arg-debuggable", x40Var.d);
        bundle.putInt("shizuku:user-service-arg-version-code", x40Var.b);
        bundle.putBoolean("shizuku:user-service-arg-daemon", x40Var.e);
        bundle.putBoolean("shizuku:user-service-arg-use-32-bit-app-process", false);
        String str = x40Var.c;
        Objects.requireNonNull(str, "process name suffix must not be null");
        bundle.putString("shizuku:user-service-arg-process-name", str);
        return bundle;
    }
}
