package x;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class lk extends v {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final li o = new li(8);
    public static final li p = new li(9);
    public final AccessibilityManager h;
    public final View i;
    public kk j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public lk(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = lp0.a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // x.v
    public final vs b(View view) {
        if (this.j == null) {
            this.j = new kk(this);
        }
        return this.j;
    }

    @Override // x.v
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // x.v
    public final void d(View view, g0 g0Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((gb) this).q;
        accessibilityNodeInfo.setCheckable(chip.d());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        accessibilityNodeInfo.setClassName(chip.getAccessibilityClassName());
        g0Var.k(chip.getText());
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        gb gbVar = (gb) this;
        if (i == 1) {
            Chip chip = gbVar.q;
            chip.r = false;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final g0 k(int i) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        g0 g0Var = new g0(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        accessibilityNodeInfoObtain.setClassName("android.view.View");
        Rect rect = n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        g0Var.b = -1;
        View view = this.i;
        accessibilityNodeInfoObtain.setParent(view);
        o(i, g0Var);
        if (g0Var.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.e;
        g0Var.f(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        g0Var.c = i;
        accessibilityNodeInfoObtain.setSource(view, i);
        if (this.k == i) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            g0Var.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            g0Var.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            g0Var.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            g0Var.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            g0Var.f(rect3);
            if (g0Var.b != -1) {
                g0 g0Var2 = new g0(AccessibilityNodeInfo.obtain());
                for (int i2 = g0Var.b; i2 != -1; i2 = g0Var2.b) {
                    g0Var2.b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = g0Var2.a;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i2, g0Var2);
                    g0Var2.f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                g0Var.a.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfoObtain.setVisibleToUser(true);
                    }
                }
            }
        }
        return g0Var;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:116:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x014c  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a2  */
    public final boolean m(int i, Rect rect) {
        int i2;
        int i3;
        Object obj;
        g0 g0Var;
        int i4;
        Rect rect2;
        int iWidth;
        int i5;
        Rect rect3;
        int i6;
        g0 g0Var2;
        int i7;
        int I;
        int iL;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        yh0 yh0Var = new yh0();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            yh0Var.d(((Integer) arrayList.get(i8)).intValue(), k(((Integer) arrayList.get(i8)).intValue()));
        }
        int i9 = this.l;
        int i10 = Integer.MIN_VALUE;
        g0 g0Var3 = i9 == Integer.MIN_VALUE ? null : (g0) yh0Var.c(i9);
        li liVar = o;
        li liVar2 = p;
        View view = this.i;
        if (i == 1 || i == 2) {
            i2 = 0;
            i3 = -1;
            WeakHashMap weakHashMap = lp0.a;
            boolean z = view.getLayoutDirection() == 1;
            liVar2.getClass();
            int i11 = yh0Var.h;
            ArrayList arrayList2 = new ArrayList(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                arrayList2.add((g0) yh0Var.g[i12]);
            }
            Collections.sort(arrayList2, new pl(z, liVar));
            if (i == 1) {
                int size = arrayList2.size();
                if (g0Var3 != null) {
                    size = arrayList2.indexOf(g0Var3);
                }
                int i13 = size - 1;
                if (i13 >= 0) {
                    obj = arrayList2.get(i13);
                } else {
                    obj = null;
                }
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (g0Var3 == null ? -1 : arrayList2.lastIndexOf(g0Var3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            g0Var = (g0) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i14 = this.l;
            if (i14 != Integer.MIN_VALUE) {
                n(i14).f(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i == 17) {
                        i3 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i == 33) {
                        i3 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i == 66) {
                        rect4.set(-1, 0, -1, height);
                        i3 = -1;
                    } else {
                        if (i != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        rect4.set(0, -1, width, -1);
                        i3 = -1;
                    }
                }
                rect2 = new Rect(rect4);
                if (i != 17) {
                    if (i != 33) {
                        i2 = 0;
                        iHeight = rect4.height() + 1;
                    } else if (i != 66) {
                        i2 = 0;
                        iWidth = -(rect4.width() + 1);
                    } else {
                        if (i == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        iHeight = -(rect4.height() + 1);
                        i2 = 0;
                    }
                    rect2.offset(i2, iHeight);
                    liVar2.getClass();
                    i5 = yh0Var.h;
                    rect3 = new Rect();
                    g0Var = null;
                    for (i6 = i2; i6 < i5; i6++) {
                        g0Var2 = (g0) yh0Var.g[i6];
                        if (g0Var2 == g0Var3) {
                            liVar.getClass();
                            g0Var2.f(rect3);
                            if (yn0.E(i, rect4, rect3)) {
                                if (yn0.E(i, rect4, rect2) || yn0.f(i, rect4, rect3, rect2)) {
                                    rect2.set(rect3);
                                    g0Var = g0Var2;
                                } else if (yn0.f(i, rect4, rect2, rect3)) {
                                    int I2 = yn0.I(i, rect4, rect3);
                                    int iL2 = yn0.L(i, rect4, rect3);
                                    i7 = (iL2 * iL2) + (I2 * 13 * I2);
                                    I = yn0.I(i, rect4, rect2);
                                    iL = yn0.L(i, rect4, rect2);
                                    if (i7 < (iL * iL) + (I * 13 * I)) {
                                        rect2.set(rect3);
                                        g0Var = g0Var2;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i2 = 0;
                    iWidth = rect4.width() + 1;
                }
                rect2.offset(iWidth, i2);
                liVar2.getClass();
                i5 = yh0Var.h;
                rect3 = new Rect();
                g0Var = null;
                while (i6 < i5) {
                    g0Var2 = (g0) yh0Var.g[i6];
                    if (g0Var2 == g0Var3) {
                        liVar.getClass();
                        g0Var2.f(rect3);
                        if (yn0.E(i, rect4, rect3)) {
                            if (yn0.E(i, rect4, rect2)) {
                                rect2.set(rect3);
                                g0Var = g0Var2;
                            } else if (yn0.f(i, rect4, rect2, rect3)) {
                                int I3 = yn0.I(i, rect4, rect3);
                                int iL3 = yn0.L(i, rect4, rect3);
                                i7 = (iL3 * iL3) + (I3 * 13 * I3);
                                I = yn0.I(i, rect4, rect2);
                                iL = yn0.L(i, rect4, rect2);
                                if (i7 < (iL * iL) + (I * 13 * I)) {
                                    rect2.set(rect3);
                                    g0Var = g0Var2;
                                }
                            }
                        }
                    }
                }
            }
            i3 = -1;
            rect2 = new Rect(rect4);
            if (i != 17) {
                if (i != 33) {
                    i2 = 0;
                    iHeight = rect4.height() + 1;
                } else if (i != 66) {
                    i2 = 0;
                    iWidth = -(rect4.width() + 1);
                } else {
                    if (i == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect4.height() + 1);
                    i2 = 0;
                }
                rect2.offset(i2, iHeight);
                liVar2.getClass();
                i5 = yh0Var.h;
                rect3 = new Rect();
                g0Var = null;
                while (i6 < i5) {
                    g0Var2 = (g0) yh0Var.g[i6];
                    if (g0Var2 == g0Var3) {
                        liVar.getClass();
                        g0Var2.f(rect3);
                        if (yn0.E(i, rect4, rect3)) {
                            if (yn0.E(i, rect4, rect2)) {
                                rect2.set(rect3);
                                g0Var = g0Var2;
                            } else if (yn0.f(i, rect4, rect2, rect3)) {
                                int I4 = yn0.I(i, rect4, rect3);
                                int iL4 = yn0.L(i, rect4, rect3);
                                i7 = (iL4 * iL4) + (I4 * 13 * I4);
                                I = yn0.I(i, rect4, rect2);
                                iL = yn0.L(i, rect4, rect2);
                                if (i7 < (iL * iL) + (I * 13 * I)) {
                                    rect2.set(rect3);
                                    g0Var = g0Var2;
                                }
                            }
                        }
                    }
                }
            } else {
                i2 = 0;
                iWidth = rect4.width() + 1;
            }
            rect2.offset(iWidth, i2);
            liVar2.getClass();
            i5 = yh0Var.h;
            rect3 = new Rect();
            g0Var = null;
            while (i6 < i5) {
                g0Var2 = (g0) yh0Var.g[i6];
                if (g0Var2 == g0Var3) {
                    liVar.getClass();
                    g0Var2.f(rect3);
                    if (yn0.E(i, rect4, rect3)) {
                        if (yn0.E(i, rect4, rect2)) {
                            rect2.set(rect3);
                            g0Var = g0Var2;
                        } else if (yn0.f(i, rect4, rect2, rect3)) {
                            int I5 = yn0.I(i, rect4, rect3);
                            int iL5 = yn0.L(i, rect4, rect3);
                            i7 = (iL5 * iL5) + (I5 * 13 * I5);
                            I = yn0.I(i, rect4, rect2);
                            iL = yn0.L(i, rect4, rect2);
                            if (i7 < (iL * iL) + (I * 13 * I)) {
                                rect2.set(rect3);
                                g0Var = g0Var2;
                            }
                        }
                    }
                }
            }
        }
        g0 g0Var4 = g0Var;
        if (g0Var4 != null) {
            int i15 = yh0Var.h;
            int i16 = i2;
            while (true) {
                if (i16 >= i15) {
                    i4 = i3;
                    break;
                }
                if (yh0Var.g[i16] == g0Var4) {
                    i4 = i16;
                    break;
                }
                i16++;
            }
            i10 = yh0Var.f[i4];
        }
        return p(i10);
    }

    public final g0 n(int i) {
        if (i != -1) {
            return k(i);
        }
        View view = this.i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        g0 g0Var = new g0(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = lp0.a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            g0Var.a.addChild(view, ((Integer) arrayList.get(i2)).intValue());
        }
        return g0Var;
    }

    public abstract void o(int i, g0 g0Var);

    public final boolean p(int i) {
        int i2;
        View view = this.i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        gb gbVar = (gb) this;
        if (i == 1) {
            Chip chip = gbVar.q;
            chip.r = true;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final void q(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            g0 g0VarN = n(i);
            accessibilityEventObtain.getText().add(g0VarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = g0VarN.a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            accessibilityEventObtain.setSource(view, i);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
