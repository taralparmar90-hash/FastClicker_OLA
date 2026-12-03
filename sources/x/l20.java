package x;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class l20 implements AutoCloseable, y00 {
    public final HashMap f = new HashMap();
    public final HashMap g = new HashMap();
    public AccessibilityNodeInfo h;
    public String i;
    public boolean j;
    public boolean k;
    public String l;

    public final void C(AccessibilityNodeInfo accessibilityNodeInfo, int i, yc0 yc0Var) throws Throwable {
        String strA;
        int i2;
        if (this.j || yc0Var.getAsBoolean()) {
            return;
        }
        List<AccessibilityNodeInfo> list = null;
        list = null;
        try {
            try {
                List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByText = accessibilityNodeInfo.findAccessibilityNodeInfosByText("₹");
                try {
                    Rect rectB = m20.b(accessibilityNodeInfo);
                    boolean z = false;
                    if (listFindAccessibilityNodeInfosByText != null) {
                        Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByText.iterator();
                        strA = null;
                        i2 = 0;
                        boolean z2 = false;
                        while (true) {
                            if (!it.hasNext()) {
                                z = z2;
                                break;
                            }
                            AccessibilityNodeInfo next = it.next();
                            if (yc0Var.getAsBoolean()) {
                                for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByText) {
                                    if (accessibilityNodeInfo2 != null) {
                                        accessibilityNodeInfo2.recycle();
                                    }
                                }
                                return;
                            }
                            if (next != null && m20.k(next) && next.getWindowId() == i && next.isVisibleToUser()) {
                                Rect rectB2 = m20.b(next);
                                if (!rectB2.isEmpty() && rectB.contains(rectB2)) {
                                    CharSequence text = next.getText();
                                    CharSequence contentDescription = next.getContentDescription();
                                    if (text == null || !text.toString().contains("₹")) {
                                        if (contentDescription != null && contentDescription.toString().contains("₹")) {
                                        }
                                    }
                                    if (!z10.d(text, contentDescription)) {
                                        i2++;
                                        strA = i2 != 1 ? null : z10.a(text, contentDescription, false);
                                        if (i2 > 1) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        strA = null;
                        i2 = 0;
                    }
                    this.k = z;
                    this.l = i2 == 1 ? strA : null;
                    this.j = true;
                    if (listFindAccessibilityNodeInfosByText != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo3 : listFindAccessibilityNodeInfosByText) {
                            if (accessibilityNodeInfo3 != null) {
                                accessibilityNodeInfo3.recycle();
                            }
                        }
                    }
                } catch (RuntimeException unused) {
                    list = listFindAccessibilityNodeInfosByText;
                    this.j = true;
                    if (list != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo4 : list) {
                            if (accessibilityNodeInfo4 != null) {
                                accessibilityNodeInfo4.recycle();
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    list = listFindAccessibilityNodeInfosByText;
                    if (list != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo5 : list) {
                            if (accessibilityNodeInfo5 != null) {
                                accessibilityNodeInfo5.recycle();
                            }
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (RuntimeException unused2) {
        }
    }

    public final String D(AccessibilityNodeInfo accessibilityNodeInfo, String str, int i) throws Throwable {
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        List<AccessibilityNodeInfo> list = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        if (accessibilityNodeInfo.getWindowId() != i) {
            return null;
        }
        HashMap map = this.g;
        Map map2 = (Map) map.get(accessibilityNodeInfo);
        String str3 = map2 == null ? null : (String) map2.get(str);
        if (str3 != null) {
            return str3;
        }
        try {
            listFindAccessibilityNodeInfosByViewId = accessibilityNodeInfo.findAccessibilityNodeInfosByViewId("com.olacabs.oladriver:id/".concat(str));
            if (listFindAccessibilityNodeInfosByViewId != null) {
                try {
                    Iterator<AccessibilityNodeInfo> it = listFindAccessibilityNodeInfosByViewId.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            for (AccessibilityNodeInfo accessibilityNodeInfo2 : listFindAccessibilityNodeInfosByViewId) {
                                if (accessibilityNodeInfo2 != null) {
                                    try {
                                        accessibilityNodeInfo2.recycle();
                                    } catch (RuntimeException unused) {
                                    }
                                }
                            }
                            break;
                        }
                        AccessibilityNodeInfo next = it.next();
                        if (next != null && m20.k(next) && next.getWindowId() == i && next.isVisibleToUser()) {
                            CharSequence text = next.getText();
                            CharSequence contentDescription = next.getContentDescription();
                            Pattern pattern = b20.a;
                            String strTrim = ((text == null || text.toString().trim().isEmpty()) ? contentDescription == null ? "" : contentDescription.toString() : text.toString()).trim();
                            if (!strTrim.isEmpty()) {
                                for (AccessibilityNodeInfo accessibilityNodeInfo3 : listFindAccessibilityNodeInfosByViewId) {
                                    if (accessibilityNodeInfo3 != null) {
                                        try {
                                            accessibilityNodeInfo3.recycle();
                                        } catch (RuntimeException unused2) {
                                        }
                                    }
                                }
                                str2 = strTrim;
                                break;
                            }
                        }
                    }
                } catch (RuntimeException unused3) {
                    if (listFindAccessibilityNodeInfosByViewId != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo4 : listFindAccessibilityNodeInfosByViewId) {
                            if (accessibilityNodeInfo4 != null) {
                                try {
                                    accessibilityNodeInfo4.recycle();
                                } catch (RuntimeException unused4) {
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    list = listFindAccessibilityNodeInfosByViewId;
                    if (list != null) {
                        for (AccessibilityNodeInfo accessibilityNodeInfo5 : list) {
                            if (accessibilityNodeInfo5 != null) {
                                try {
                                    accessibilityNodeInfo5.recycle();
                                } catch (RuntimeException unused5) {
                                }
                            }
                        }
                    }
                    throw th;
                }
            } else if (listFindAccessibilityNodeInfosByViewId != null) {
                for (AccessibilityNodeInfo accessibilityNodeInfo6 : listFindAccessibilityNodeInfosByViewId) {
                    if (accessibilityNodeInfo6 != null) {
                        try {
                            accessibilityNodeInfo6.recycle();
                        } catch (RuntimeException unused6) {
                        }
                    }
                }
            }
        } catch (RuntimeException unused7) {
            listFindAccessibilityNodeInfosByViewId = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (str2 != null) {
            if (map2 == null) {
                map2 = new HashMap();
                map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), map2);
            }
            map2.put(str, str2);
        }
        return str2;
    }

    public final String E(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.h;
        if (accessibilityNodeInfo2 == null || !accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            AccessibilityNodeInfo accessibilityNodeInfo3 = this.h;
            if (accessibilityNodeInfo3 != null) {
                accessibilityNodeInfo3.recycle();
            }
            this.h = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
            this.k = false;
            this.j = false;
            this.l = null;
            this.i = D(accessibilityNodeInfo, "tv_compact_price", i);
        }
        return this.i;
    }

    @Override // x.y00
    public final void a(Object obj) {
        ((AccessibilityNodeInfo) obj).recycle();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        HashMap map = this.g;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            ((AccessibilityNodeInfo) it.next()).recycle();
        }
        map.clear();
        AccessibilityNodeInfo accessibilityNodeInfo = this.h;
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.recycle();
        }
        HashMap map2 = this.f;
        for (Map.Entry entry : map2.entrySet()) {
            Iterator it2 = ((Map) entry.getValue()).values().iterator();
            while (it2.hasNext()) {
                ((AccessibilityNodeInfo) it2.next()).recycle();
            }
            ((AccessibilityNodeInfo) entry.getKey()).recycle();
        }
        map2.clear();
    }

    @Override // x.y00
    public final AccessibilityNodeInfo n(int i, Object obj) {
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        HashMap map = this.f;
        Map map2 = (Map) map.get(accessibilityNodeInfo);
        AccessibilityNodeInfo accessibilityNodeInfo2 = map2 == null ? null : (AccessibilityNodeInfo) map2.get(Integer.valueOf(i));
        if (accessibilityNodeInfo2 != null) {
            return AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
        }
        AccessibilityNodeInfo child = Build.VERSION.SDK_INT >= 33 ? accessibilityNodeInfo.getChild(i, 8) : accessibilityNodeInfo.getChild(i);
        if (child != null) {
            if (map2 == null) {
                map2 = new HashMap();
                map.put(AccessibilityNodeInfo.obtain(accessibilityNodeInfo), map2);
            }
            map2.put(Integer.valueOf(i), AccessibilityNodeInfo.obtain(child));
        }
        return child;
    }

    @Override // x.y00
    public final int p(Object obj) {
        return ((AccessibilityNodeInfo) obj).getChildCount();
    }
}
