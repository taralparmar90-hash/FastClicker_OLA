package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class t80 {
    public final Rect a;
    public final CharSequence b;
    public final CharSequence c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public int h = -1;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    public t80(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence, CharSequence charSequence2, int i) {
        this.b = charSequence;
        this.c = charSequence2;
        this.i = i;
        this.d = v80.H(charSequence, charSequence2);
        boolean zIsVisibleToUser = accessibilityNodeInfo.isVisibleToUser();
        this.e = zIsVisibleToUser;
        boolean zIsEnabled = accessibilityNodeInfo.isEnabled();
        this.f = zIsEnabled;
        this.g = zIsVisibleToUser && zIsEnabled && accessibilityNodeInfo.isClickable();
        Rect rect = new Rect();
        this.a = rect;
        accessibilityNodeInfo.getBoundsInScreen(rect);
    }

    public final boolean a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (!this.e || !this.f) {
            return false;
        }
        if (this.g) {
            return true;
        }
        if (this.m == 0) {
            try {
                this.m = accessibilityNodeInfo.getActionList().contains(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK) ? 1 : -1;
            } catch (RuntimeException unused) {
                this.m = -1;
            }
        }
        return this.m > 0;
    }

    public final boolean b() {
        if (this.j == 0) {
            String lowerCase = this.d.trim().toLowerCase(Locale.ROOT);
            this.j = ("-".equals(lowerCase) || "x".equals(lowerCase) || "×".equals(lowerCase) || "reject".equals(lowerCase) || "decline".equals(lowerCase) || "skip".equals(lowerCase)) ? 1 : -1;
        }
        return this.j > 0;
    }
}
