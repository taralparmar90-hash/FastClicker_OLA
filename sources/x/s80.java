package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class s80 {
    public final AccessibilityNodeInfo a;
    public final int b;
    public final Rect c;
    public final String d;
    public final boolean e;
    public final t80 f;
    public int g;

    public s80(AccessibilityNodeInfo accessibilityNodeInfo, int i, t80 t80Var) {
        this.a = accessibilityNodeInfo;
        this.b = i;
        this.f = t80Var;
        this.c = t80Var.a;
        this.d = t80Var.d;
        this.e = t80Var.g;
    }

    public final boolean a() {
        t80 t80Var = this.f;
        if (t80Var.k == 0) {
            String str = t80Var.d;
            t80Var.k = (str.isEmpty() || !v80.H.matcher(str).find()) ? -1 : 1;
        }
        return t80Var.k > 0;
    }

    public final boolean b() {
        t80 t80Var = this.f;
        if (t80Var.l == 0) {
            String str = t80Var.d;
            t80Var.l = (str.isEmpty() || !v80.I.matcher(str).find()) ? -1 : 1;
        }
        return t80Var.l > 0;
    }
}
