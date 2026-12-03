package x;

import android.animation.Animator;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements b00, ds, da {
    public static z1 j;
    public final /* synthetic */ int f;
    public Object g;
    public final Object h;
    public Object i;

    public z1(Context context, TypedArray typedArray) {
        this.f = 4;
        this.g = context;
        this.h = typedArray;
    }

    public static z1 v(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new z1(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final void A(yd ydVar, int i, int i2, int i3) {
        ydVar.getClass();
        int i4 = ydVar.b0;
        int i5 = ydVar.c0;
        ydVar.b0 = 0;
        ydVar.c0 = 0;
        ydVar.P(i2);
        ydVar.M(i3);
        if (i4 < 0) {
            ydVar.b0 = 0;
        } else {
            ydVar.b0 = i4;
        }
        if (i5 < 0) {
            ydVar.c0 = 0;
        } else {
            ydVar.c0 = i5;
        }
        yd ydVar2 = (yd) this.i;
        ydVar2.t0 = i;
        ydVar2.S();
    }

    public final void B(yd ydVar) {
        ((ArrayList) this.g).clear();
        int size = ydVar.q0.size();
        for (int i = 0; i < size; i++) {
            xd xdVar = (xd) ydVar.q0.get(i);
            int[] iArr = xdVar.p0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                ((ArrayList) this.g).add(xdVar);
            }
        }
        ydVar.s0.b = true;
    }

    @Override // x.ds
    public final void a() {
    }

    @Override // x.ds
    public final Uri b() {
        return (Uri) this.i;
    }

    @Override // x.ds
    public final ClipDescription c() {
        return (ClipDescription) this.h;
    }

    @Override // x.ds
    public final Object d() {
        return null;
    }

    @Override // x.ds
    public final Uri e() {
        return (Uri) this.g;
    }

    public final tp0 f(Class cls, String str) {
        tp0 tp0VarA;
        yn0.m(str, "key");
        wp0 wp0Var = (wp0) this.g;
        wp0Var.getClass();
        tp0 tp0Var = (tp0) wp0Var.a.get(str);
        if (cls.isInstance(tp0Var)) {
            yn0.k(tp0Var, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return tp0Var;
        }
        kz kzVar = new kz((ve) this.i);
        kzVar.a.put(ek.i, str);
        try {
            tp0VarA = ((vp0) this.h).b(cls, kzVar);
        } catch (AbstractMethodError unused) {
            tp0VarA = ((vp0) this.h).a(cls);
        }
        wp0 wp0Var2 = (wp0) this.g;
        wp0Var2.getClass();
        yn0.m(tp0VarA, "viewModel");
        tp0 tp0Var2 = (tp0) wp0Var2.a.put(str, tp0VarA);
        if (tp0Var2 != null) {
            tp0Var2.a();
        }
        return tp0VarA;
    }

    public final boolean g(int i, boolean z) {
        return ((TypedArray) this.h).getBoolean(i, z);
    }

    public final ColorStateList h(int i) {
        int resourceId;
        ColorStateList colorStateListR;
        return (!((TypedArray) this.h).hasValue(i) || (resourceId = ((TypedArray) this.h).getResourceId(i, 0)) == 0 || (colorStateListR = vt.r((Context) this.g, resourceId)) == null) ? ((TypedArray) this.h).getColorStateList(i) : colorStateListR;
    }

    public final int i(int i, int i2) {
        return ((TypedArray) this.h).getDimensionPixelOffset(i, i2);
    }

    public final int j(int i, int i2) {
        return ((TypedArray) this.h).getDimensionPixelSize(i, i2);
    }

    public final Drawable k(int i) {
        int resourceId;
        return (!((TypedArray) this.h).hasValue(i) || (resourceId = ((TypedArray) this.h).getResourceId(i, 0)) == 0) ? ((TypedArray) this.h).getDrawable(i) : eq.t((Context) this.g, resourceId);
    }

    public final Drawable l(int i) {
        int resourceId;
        Drawable drawableF;
        if (!((TypedArray) this.h).hasValue(i) || (resourceId = ((TypedArray) this.h).getResourceId(i, 0)) == 0) {
            return null;
        }
        w4 w4VarA = w4.a();
        Context context = (Context) this.g;
        synchronized (w4VarA) {
            drawableF = w4VarA.a.f(context, resourceId, true);
        }
        return drawableF;
    }

    public final Typeface m(int i, int i2, v5 v5Var) {
        int resourceId = ((TypedArray) this.h).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.i) == null) {
            this.i = new TypedValue();
        }
        Context context = (Context) this.g;
        TypedValue typedValue = (TypedValue) this.i;
        ThreadLocal threadLocal = lb0.a;
        if (context.isRestricted()) {
            return null;
        }
        return lb0.b(context, resourceId, typedValue, i2, v5Var, true, false);
    }

    public final int n(int i, int i2) {
        return ((TypedArray) this.h).getInt(i, i2);
    }

    public final Location o(String str) {
        try {
            if (((LocationManager) this.h).isProviderEnabled(str)) {
                return ((LocationManager) this.h).getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // x.da
    public final void p() {
        ((Animator) this.g).end();
        if (Log.isLoggable("FragmentManager", 2)) {
            Objects.toString((bi0) this.h);
        }
    }

    public final int q(int i, int i2) {
        return ((TypedArray) this.h).getResourceId(i, i2);
    }

    public final String r(int i) {
        return ((TypedArray) this.h).getString(i);
    }

    public final CharSequence s(int i) {
        return ((TypedArray) this.h).getText(i);
    }

    public final boolean t(int i) {
        return ((TypedArray) this.h).hasValue(i);
    }

    public final String toString() {
        switch (this.f) {
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                String str = "[ ";
                if (((uh0) this.g) != null) {
                    for (int i = 0; i < 9; i++) {
                        str = str + ((uh0) this.g).m[i] + " ";
                    }
                }
                return str + "] " + ((uh0) this.g);
            case LinkWire.IN_SWIPE /* 12 */:
                StringBuilder sb = new StringBuilder();
                Iterator it = ((List) this.g).iterator();
                while (it.hasNext()) {
                    sb.append(((bz) it.next()).toString());
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(int i, xd xdVar, md mdVar) {
        n8 n8Var = (n8) this.h;
        int[] iArr = xdVar.p0;
        n8Var.a = iArr[0];
        n8Var.b = iArr[1];
        n8Var.c = xdVar.r();
        ((n8) this.h).d = xdVar.l();
        n8 n8Var2 = (n8) this.h;
        n8Var2.i = false;
        n8Var2.j = i;
        boolean z = n8Var2.a == 3;
        boolean z2 = n8Var2.b == 3;
        boolean z3 = z && xdVar.W > 0.0f;
        boolean z4 = z2 && xdVar.W > 0.0f;
        int[] iArr2 = xdVar.t;
        if (z3 && iArr2[0] == 4) {
            n8Var2.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            n8Var2.b = 1;
        }
        mdVar.b(xdVar, n8Var2);
        xdVar.P(((n8) this.h).e);
        xdVar.M(((n8) this.h).f);
        n8 n8Var3 = (n8) this.h;
        xdVar.E = n8Var3.h;
        xdVar.J(n8Var3.g);
        n8 n8Var4 = (n8) this.h;
        n8Var4.j = 0;
        return n8Var4.i;
    }

    public final void w(m90 m90Var) {
        if (((RideAutoAcceptService) this.i).Z0 != m90Var) {
            return;
        }
        ((RideAutoAcceptService) this.i).Z0 = null;
        ((RideAutoAcceptService) this.i).W0.set(false);
        RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.i;
        rideAutoAcceptService.H6(rideAutoAcceptService.b1, true);
    }

    public final void x(br0 br0Var, Throwable th, ob0 ob0Var) {
        if (ob0Var != null && ob0Var.i == 428) {
            RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.i;
            Object obj = lz.a;
            rideAutoAcceptService.getSharedPreferences("fc_prefs", 0).edit().putBoolean("autoAcceptAllowed", false).putLong("nativeAppBindingExpiryV2", 0L).apply();
        }
        if (((RideAutoAcceptService) this.i).Z0 != br0Var) {
            return;
        }
        ((RideAutoAcceptService) this.i).Z0 = null;
        ((RideAutoAcceptService) this.i).W0.set(false);
        th.getMessage();
        RideAutoAcceptService rideAutoAcceptService2 = (RideAutoAcceptService) this.i;
        rideAutoAcceptService2.H6(rideAutoAcceptService2.b1, true);
    }

    public final boolean y() {
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        while (it.hasNext()) {
            if (((cn) it.next()).a.o()) {
                return true;
            }
        }
        return false;
    }

    public final void z() {
        ((TypedArray) this.h).recycle();
    }

    public z1(Context context, LocationManager locationManager) {
        this.f = 2;
        this.i = new lm0();
        this.g = context;
        this.h = locationManager;
    }

    public z1(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f = 8;
        this.g = uri;
        this.h = clipDescription;
        this.i = uri2;
    }

    public z1(RideAutoAcceptService rideAutoAcceptService, String str, String str2) {
        this.f = 11;
        this.i = rideAutoAcceptService;
        this.g = str;
        this.h = str2;
    }

    public /* synthetic */ z1(Object obj, Animator animator, bi0 bi0Var) {
        this.f = 9;
        this.i = obj;
        this.g = animator;
        this.h = bi0Var;
    }

    public z1(Runnable runnable) {
        this.f = 7;
        this.h = new CopyOnWriteArrayList();
        this.i = new HashMap();
        this.g = runnable;
    }

    public z1(oc ocVar, String str, va0 va0Var) {
        this.f = 0;
        this.i = ocVar;
        this.g = str;
        this.h = va0Var;
    }

    public z1(yd ydVar) {
        this.f = 6;
        this.g = new ArrayList();
        this.h = new n8();
        this.i = ydVar;
    }

    public z1(q60 q60Var, q60 q60Var2) {
        this.f = 5;
        this.i = q60Var;
        this.h = q60Var2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1(wp0 wp0Var, d70 d70Var) {
        this(wp0Var, d70Var, ue.b);
        this.f = 10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z1(wp0 wp0Var, d70 d70Var, int i) {
        this(wp0Var, d70Var);
        this.f = 10;
        yn0.m(wp0Var, "store");
        yn0.m(d70Var, "factory");
    }

    public z1(wp0 wp0Var, vp0 vp0Var, ve veVar) {
        this.f = 10;
        yn0.m(wp0Var, "store");
        yn0.m(vp0Var, "factory");
        yn0.m(veVar, "defaultCreationExtras");
        this.g = wp0Var;
        this.h = vp0Var;
        this.i = veVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z1(xp0 xp0Var, yr yrVar) {
        this(xp0Var.e(), yrVar, xp0Var instanceof vp ? ((vp) xp0Var).a() : ue.b);
        this.f = 10;
    }
}
