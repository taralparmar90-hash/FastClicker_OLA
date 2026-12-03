package x;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w50 {
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public w50 n;
    public AccessibilityNodeInfo o;
    public String a = "";
    public String b = "";
    public String c = "";
    public String d = "";
    public String e = "";
    public boolean m = true;
    public final ArrayList p = new ArrayList();

    public final int a() {
        return (this.f + this.h) / 2;
    }

    public final int b() {
        return (this.g + this.i) / 2;
    }

    public final int c() {
        return this.i - this.g;
    }

    public final boolean d() {
        return this.j || this.d.endsWith("Switch") || this.d.endsWith("CheckBox") || this.d.endsWith("ToggleButton") || this.d.endsWith("RadioButton");
    }

    public final String e() {
        return !this.a.isEmpty() ? this.a : this.b;
    }

    public final int f() {
        int i = this.i - this.g;
        if (d() && i > 0) {
            int i2 = this.h;
            float f = i;
            if (i2 - this.f > 3.2f * f) {
                return i2 - Math.round(f * 0.9f);
            }
        }
        return a();
    }
}
