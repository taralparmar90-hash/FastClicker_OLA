package x;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class zo0 {
    public final int a;
    public final Class b;
    public final int c;
    public final int d;

    public zo0(int i, Class cls, int i2, int i3) {
        this.a = i;
        this.b = cls;
        this.d = i2;
        this.c = i3;
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.c) {
            Object tag = view.getTag(this.a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        int i = ((xo0) this).e;
        switch (i) {
            case 0:
                switch (i) {
                    case 0:
                        return Boolean.valueOf(gp0.c(view));
                    default:
                        return Boolean.valueOf(gp0.b(view));
                }
            case 1:
                switch (i) {
                    case 1:
                        return gp0.a(view);
                    default:
                        return ip0.a(view);
                }
            case 2:
                switch (i) {
                    case 1:
                        return gp0.a(view);
                    default:
                        return ip0.a(view);
                }
            default:
                switch (i) {
                    case 0:
                        return Boolean.valueOf(gp0.c(view));
                    default:
                        return Boolean.valueOf(gp0.b(view));
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0065. Please report as an issue. */
    public final void b(View view, Object obj) {
        boolean zEquals;
        boolean z;
        if (Build.VERSION.SDK_INT >= this.c) {
            int i = ((xo0) this).e;
            switch (i) {
                case 0:
                    Boolean bool = (Boolean) obj;
                    switch (i) {
                        case 0:
                            gp0.f(view, bool.booleanValue());
                            break;
                        default:
                            gp0.d(view, bool.booleanValue());
                            break;
                    }
                    break;
                case 1:
                    CharSequence charSequence = (CharSequence) obj;
                    switch (i) {
                        case 1:
                            gp0.e(view, charSequence);
                            break;
                        default:
                            ip0.c(view, charSequence);
                            break;
                    }
                    break;
                case 2:
                    CharSequence charSequence2 = (CharSequence) obj;
                    switch (i) {
                        case 1:
                            gp0.e(view, charSequence2);
                            break;
                        default:
                            ip0.c(view, charSequence2);
                            break;
                    }
                    break;
                default:
                    Boolean bool2 = (Boolean) obj;
                    switch (i) {
                        case 0:
                            gp0.f(view, bool2.booleanValue());
                            break;
                        default:
                            gp0.d(view, bool2.booleanValue());
                            break;
                    }
                    break;
            }
        }
        Object objA = a(view);
        boolean z2 = false;
        int i2 = ((xo0) this).e;
        switch (i2) {
            case 0:
                Boolean bool3 = (Boolean) objA;
                Boolean bool4 = (Boolean) obj;
                switch (i2) {
                    case 0:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z2 = true;
                        }
                        break;
                    default:
                        if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                            z2 = true;
                        }
                        break;
                }
                z = !z2;
                break;
            case 1:
                CharSequence charSequence3 = (CharSequence) objA;
                CharSequence charSequence4 = (CharSequence) obj;
                switch (i2) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                }
                z = !zEquals;
                break;
            case 2:
                CharSequence charSequence5 = (CharSequence) objA;
                CharSequence charSequence6 = (CharSequence) obj;
                switch (i2) {
                    case 1:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                    default:
                        zEquals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                }
                z = !zEquals;
                break;
            default:
                Boolean bool5 = (Boolean) objA;
                Boolean bool6 = (Boolean) obj;
                switch (i2) {
                    case 0:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z2 = true;
                        }
                        break;
                    default:
                        if ((bool5 != null && bool5.booleanValue()) == (bool6 != null && bool6.booleanValue())) {
                            z2 = true;
                        }
                        break;
                }
                z = !z2;
                break;
        }
        if (z) {
            View.AccessibilityDelegate accessibilityDelegateC = lp0.c(view);
            v vVar = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof u ? ((u) accessibilityDelegateC).a : new v(accessibilityDelegateC);
            if (vVar == null) {
                vVar = new v();
            }
            lp0.l(view, vVar);
            view.setTag(this.a, obj);
            lp0.g(view, this.d);
        }
    }
}
