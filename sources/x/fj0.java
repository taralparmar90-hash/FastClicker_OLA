package x;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class fj0 extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public fj0(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        ej0 ej0Var = new ej0(this, menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z2 && name2.equals(str)) {
                        z2 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        ej0Var.b = 0;
                        ej0Var.c = 0;
                        ej0Var.d = 0;
                        ej0Var.e = 0;
                        ej0Var.f = true;
                        ej0Var.g = true;
                    } else if (name2.equals("item")) {
                        if (!ej0Var.h) {
                            gy gyVar = ej0Var.z;
                            if (gyVar == null || !gyVar.b.hasSubMenu()) {
                                ej0Var.h = true;
                                ej0Var.b(ej0Var.a.add(ej0Var.b, ej0Var.i, ej0Var.j, ej0Var.k));
                            } else {
                                ej0Var.h = true;
                                ej0Var.b(ej0Var.a.addSubMenu(ej0Var.b, ej0Var.i, ej0Var.j, ej0Var.k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                fj0 fj0Var = ej0Var.E;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = fj0Var.c.obtainStyledAttributes(attributeSet, n70.p);
                    ej0Var.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    ej0Var.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    ej0Var.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    ej0Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    ej0Var.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    ej0Var.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = fj0Var.c;
                    z1 z1Var = new z1(context, context.obtainStyledAttributes(attributeSet, n70.q));
                    ej0Var.i = z1Var.q(2, 0);
                    ej0Var.j = (z1Var.n(5, ej0Var.c) & (-65536)) | (z1Var.n(6, ej0Var.d) & 65535);
                    ej0Var.k = z1Var.s(7);
                    ej0Var.l = z1Var.s(8);
                    ej0Var.m = z1Var.q(0, 0);
                    String strR = z1Var.r(9);
                    ej0Var.n = strR == null ? (char) 0 : strR.charAt(0);
                    ej0Var.o = z1Var.n(16, 4096);
                    String strR2 = z1Var.r(10);
                    ej0Var.p = strR2 == null ? (char) 0 : strR2.charAt(0);
                    ej0Var.q = z1Var.n(20, 4096);
                    ej0Var.r = z1Var.t(11) ? z1Var.g(11, false) : ej0Var.e;
                    ej0Var.s = z1Var.g(3, false);
                    ej0Var.t = z1Var.g(4, ej0Var.f);
                    ej0Var.u = z1Var.g(1, ej0Var.g);
                    ej0Var.v = z1Var.n(21, -1);
                    ej0Var.y = z1Var.r(12);
                    ej0Var.w = z1Var.q(13, 0);
                    ej0Var.f19x = z1Var.r(15);
                    String strR3 = z1Var.r(14);
                    ej0Var.z = (strR3 != null && ej0Var.w == 0 && ej0Var.f19x == null) ? (gy) ej0Var.a(strR3, f, fj0Var.b) : null;
                    ej0Var.A = z1Var.s(17);
                    ej0Var.B = z1Var.s(22);
                    if (z1Var.t(19)) {
                        ej0Var.D = uh.c(z1Var.n(19, -1), ej0Var.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        ej0Var.D = null;
                    }
                    if (z1Var.t(18)) {
                        ej0Var.C = z1Var.h(18);
                    } else {
                        ej0Var.C = colorStateList;
                    }
                    z1Var.z();
                    ej0Var.h = false;
                } else if (name3.equals("menu")) {
                    ej0Var.h = true;
                    SubMenu subMenuAddSubMenu = ej0Var.a.addSubMenu(ej0Var.b, ej0Var.i, ej0Var.j, ej0Var.k);
                    ej0Var.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof cj0)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof ay) {
                    ay ayVar = (ay) menu;
                    if (!ayVar.p) {
                        ayVar.w();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((ay) menu).v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((ay) menu).v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
