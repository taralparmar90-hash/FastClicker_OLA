package x;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.fastclicker.link.core.LinkWire;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends f4 implements yx, LayoutInflater.Factory2 {
    public static final kh0 m0 = new kh0(0);
    public static final int[] n0 = {R.attr.windowBackground};
    public static final boolean o0 = !"robolectric".equals(Build.FINGERPRINT);
    public ActionBarContextView A;
    public PopupWindow B;
    public g4 C;
    public boolean E;
    public ViewGroup F;
    public TextView G;
    public View H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public r4[] Q;
    public r4 R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public Configuration W;
    public final int X;
    public int Y;
    public int Z;
    public boolean a0;
    public o4 b0;
    public o4 c0;
    public boolean d0;
    public int e0;
    public boolean g0;
    public Rect h0;
    public Rect i0;
    public m6 j0;
    public OnBackInvokedDispatcher k0;
    public OnBackInvokedCallback l0;
    public final Object o;
    public final Context p;
    public Window q;
    public n4 r;
    public final v3 s;
    public sr0 t;
    public fj0 u;
    public CharSequence v;
    public mf w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public h4 f42x;
    public h4 y;
    public p1 z;
    public cq0 D = null;
    public final g4 f0 = new g4(this, 0);

    public s4(Context context, Window window, v3 v3Var, Object obj) {
        r3 r3Var = null;
        this.X = -100;
        this.p = context;
        this.s = v3Var;
        this.o = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof r3)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    r3Var = (r3) context;
                    break;
                }
            }
            if (r3Var != null) {
                this.X = ((s4) r3Var.r()).X;
            }
        }
        if (this.X == -100) {
            kh0 kh0Var = m0;
            Integer num = (Integer) kh0Var.get(this.o.getClass().getName());
            if (num != null) {
                this.X = num.intValue();
                kh0Var.remove(this.o.getClass().getName());
            }
        }
        if (window != null) {
            m(window);
        }
        w4.c();
    }

    public static su o(Context context) {
        su suVar;
        su suVar2;
        if (Build.VERSION.SDK_INT >= 33 || (suVar = f4.h) == null) {
            return null;
        }
        su suVarB = l4.b(context.getApplicationContext().getResources().getConfiguration());
        tu tuVar = suVar.a;
        if (((uu) tuVar).a.isEmpty()) {
            suVar2 = su.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < ((uu) suVarB.a).a.size() + ((uu) tuVar).a.size()) {
                Locale locale = i < ((uu) tuVar).a.size() ? ((uu) tuVar).a.get(i) : ((uu) suVarB.a).a.get(i - ((uu) tuVar).a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            suVar2 = new su(new uu(new LocaleList((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return ((uu) suVar2.a).a.isEmpty() ? suVarB : suVar2;
    }

    public static Configuration s(Context context, int i, su suVar, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (suVar != null) {
            l4.d(configuration2, suVar);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.e0 = (1 << i) | this.e0;
        if (this.d0) {
            return;
        }
        View decorView = this.q.getDecorView();
        WeakHashMap weakHashMap = lp0.a;
        decorView.postOnAnimation(this.f0);
        this.d0 = true;
    }

    public final int B(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return x(context).d();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.c0 == null) {
                    this.c0 = new o4(this, context);
                }
                return this.c0.d();
            }
        }
        return i;
    }

    public final boolean C() {
        nf nfVar;
        dl0 dl0Var;
        boolean z = this.S;
        this.S = false;
        r4 r4VarY = y(0);
        if (r4VarY.m) {
            if (!z) {
                r(r4VarY, true);
            }
            return true;
        }
        p1 p1Var = this.z;
        if (p1Var != null) {
            p1Var.a();
            return true;
        }
        z();
        sr0 sr0Var = this.t;
        if (sr0Var == null || (nfVar = sr0Var.z) == null || (dl0Var = ((il0) nfVar).a.Q) == null || dl0Var.g == null) {
            return false;
        }
        dl0 dl0Var2 = ((il0) nfVar).a.Q;
        fy fyVar = dl0Var2 == null ? null : dl0Var2.g;
        if (fyVar != null) {
            fyVar.collapseActionView();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0170, code lost:
    
        if (r3.k.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(x.r4 r19, android.view.KeyEvent r20) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.s4.D(x.r4, android.view.KeyEvent):void");
    }

    public final boolean E(r4 r4Var, int i, KeyEvent keyEvent) {
        ay ayVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((r4Var.k || F(r4Var, keyEvent)) && (ayVar = r4Var.h) != null) {
            return ayVar.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    public final boolean F(r4 r4Var, KeyEvent keyEvent) {
        mf mfVar;
        mf mfVar2;
        Resources.Theme themeNewTheme;
        mf mfVar3;
        mf mfVar4;
        if (this.V) {
            return false;
        }
        if (r4Var.k) {
            return true;
        }
        r4 r4Var2 = this.R;
        if (r4Var2 != null && r4Var2 != r4Var) {
            r(r4Var2, false);
        }
        Window.Callback callback = this.q.getCallback();
        int i = r4Var.a;
        if (callback != null) {
            r4Var.g = callback.onCreatePanelView(i);
        }
        boolean z = i == 0 || i == 108;
        if (z && (mfVar4 = this.w) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) mfVar4;
            actionBarOverlayLayout.k();
            ((il0) actionBarOverlayLayout.j).l = true;
        }
        if (r4Var.g == null) {
            ay ayVar = r4Var.h;
            if (ayVar == null || r4Var.o) {
                if (ayVar == null) {
                    Context context = this.p;
                    if ((i == 0 || i == 108) && this.w != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.fastclicker.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.fastclicker.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.fastclicker.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            ie ieVar = new ie(context, 0);
                            ieVar.getTheme().setTo(themeNewTheme);
                            context = ieVar;
                        }
                    }
                    ay ayVar2 = new ay(context);
                    ayVar2.e = this;
                    ay ayVar3 = r4Var.h;
                    if (ayVar2 != ayVar3) {
                        if (ayVar3 != null) {
                            ayVar3.r(r4Var.i);
                        }
                        r4Var.h = ayVar2;
                        du duVar = r4Var.i;
                        if (duVar != null) {
                            ayVar2.b(duVar, ayVar2.a);
                        }
                    }
                    if (r4Var.h == null) {
                        return false;
                    }
                }
                if (z && (mfVar2 = this.w) != null) {
                    if (this.f42x == null) {
                        this.f42x = new h4(this, 3);
                    }
                    ((ActionBarOverlayLayout) mfVar2).l(r4Var.h, this.f42x);
                }
                r4Var.h.w();
                if (!callback.onCreatePanelMenu(i, r4Var.h)) {
                    ay ayVar4 = r4Var.h;
                    if (ayVar4 != null) {
                        if (ayVar4 != null) {
                            ayVar4.r(r4Var.i);
                        }
                        r4Var.h = null;
                    }
                    if (z && (mfVar = this.w) != null) {
                        ((ActionBarOverlayLayout) mfVar).l(null, this.f42x);
                    }
                    return false;
                }
                r4Var.o = false;
            }
            r4Var.h.w();
            Bundle bundle = r4Var.p;
            if (bundle != null) {
                r4Var.h.s(bundle);
                r4Var.p = null;
            }
            if (!callback.onPreparePanel(0, r4Var.g, r4Var.h)) {
                if (z && (mfVar3 = this.w) != null) {
                    ((ActionBarOverlayLayout) mfVar3).l(null, this.f42x);
                }
                r4Var.h.v();
                return false;
            }
            r4Var.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            r4Var.h.v();
        }
        r4Var.k = true;
        r4Var.l = false;
        this.R = r4Var;
        return true;
    }

    public final void G() {
        if (this.E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedCallback onBackInvokedCallbackB;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.k0 != null && (y(0).m || this.z != null)) {
                z = true;
            }
            if (z && this.l0 == null) {
                onBackInvokedCallbackB = m4.b(this.k0, this);
            } else {
                if (z || (onBackInvokedCallback = this.l0) == null) {
                    return;
                }
                m4.c(this.k0, onBackInvokedCallback);
                onBackInvokedCallbackB = null;
            }
            this.l0 = onBackInvokedCallbackB;
        }
    }

    public final int I(ns0 ns0Var, Rect rect) {
        int iD;
        boolean z;
        boolean z2;
        if (ns0Var != null) {
            iD = ns0Var.d();
        } else {
            iD = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.A;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.A.getLayoutParams();
            boolean z3 = true;
            if (this.A.isShown()) {
                if (this.h0 == null) {
                    this.h0 = new Rect();
                    this.i0 = new Rect();
                }
                Rect rect2 = this.h0;
                Rect rect3 = this.i0;
                if (ns0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(ns0Var.b(), ns0Var.d(), ns0Var.c(), ns0Var.a());
                }
                ViewGroup viewGroup = this.F;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = lq0.a;
                    iq0.a(viewGroup, rect2, rect3);
                } else {
                    if (!lq0.a) {
                        lq0.a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            lq0.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                lq0.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                    Method method = lq0.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect2, rect3);
                        } catch (Exception unused2) {
                        }
                    }
                }
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                ViewGroup viewGroup2 = this.F;
                WeakHashMap weakHashMap = lp0.a;
                ns0 ns0VarA = dp0.a(viewGroup2);
                int iB = ns0VarA == null ? 0 : ns0VarA.b();
                int iC = ns0VarA == null ? 0 : ns0VarA.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                Context context = this.p;
                if (i <= 0 || this.H != null) {
                    View view = this.H;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.H.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.H = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.F.addView(this.H, -1, layoutParams);
                }
                View view3 = this.H;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    View view4 = this.H;
                    view4.setBackgroundColor(context.getColor((view4.getWindowSystemUiVisibility() & 8192) != 0 ? com.fastclicker.R.color.abc_decor_view_status_guard_light : com.fastclicker.R.color.abc_decor_view_status_guard));
                }
                if (!this.M && z3) {
                    iD = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.A.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.H;
        if (view5 != null) {
            view5.setVisibility(z ? 0 : 8);
        }
        return iD;
    }

    @Override // x.f4
    public final void b() {
        String strW;
        this.T = true;
        l(false, true);
        w();
        Object obj = this.o;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strW = vt.w(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strW = null;
            }
            if (strW != null) {
                sr0 sr0Var = this.t;
                if (sr0Var == null) {
                    this.g0 = true;
                } else {
                    sr0Var.z1(true);
                }
            }
            synchronized (f4.m) {
                f4.d(this);
                f4.l.add(new WeakReference(this));
            }
        }
        this.W = new Configuration(this.p.getResources().getConfiguration());
        this.U = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // x.f4
    public final void c() {
        if (this.o instanceof Activity) {
            synchronized (f4.m) {
                f4.d(this);
            }
        }
        if (this.d0) {
            this.q.getDecorView().removeCallbacks(this.f0);
        }
        this.V = true;
        if (this.X != -100) {
            Object obj = this.o;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                m0.put(this.o.getClass().getName(), Integer.valueOf(this.X));
            } else {
                m0.remove(this.o.getClass().getName());
            }
        } else {
            m0.remove(this.o.getClass().getName());
        }
        o4 o4Var = this.b0;
        if (o4Var != null) {
            o4Var.a();
        }
        o4 o4Var2 = this.c0;
        if (o4Var2 != null) {
            o4Var2.a();
        }
    }

    @Override // x.f4
    public final boolean e(int i) {
        if (i == 8) {
            i = 108;
        } else if (i == 9) {
            i = 109;
        }
        if (this.O && i == 108) {
            return false;
        }
        if (this.K && i == 1) {
            this.K = false;
        }
        if (i == 1) {
            G();
            this.O = true;
            return true;
        }
        if (i == 2) {
            G();
            this.I = true;
            return true;
        }
        if (i == 5) {
            G();
            this.J = true;
            return true;
        }
        if (i == 10) {
            G();
            this.M = true;
            return true;
        }
        if (i == 108) {
            G();
            this.K = true;
            return true;
        }
        if (i != 109) {
            return this.q.requestFeature(i);
        }
        G();
        this.L = true;
        return true;
    }

    @Override // x.f4
    public final void f(int i) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.p).inflate(i, viewGroup);
        this.r.a(this.q.getCallback());
    }

    @Override // x.f4
    public final void g(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.r.a(this.q.getCallback());
    }

    @Override // x.f4
    public final void h(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.r.a(this.q.getCallback());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.l() != false) goto L20;
     */
    @Override // x.yx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(x.ay r6) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.s4.j(x.ay):void");
    }

    @Override // x.f4
    public final void k(CharSequence charSequence) {
        this.v = charSequence;
        mf mfVar = this.w;
        if (mfVar != null) {
            mfVar.setWindowTitle(charSequence);
            return;
        }
        sr0 sr0Var = this.t;
        if (sr0Var != null) {
            sr0Var.B1(charSequence);
            return;
        }
        TextView textView = this.G;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l(boolean z, boolean z2) {
        int i;
        boolean z3;
        Object obj;
        Object obj2;
        if (this.V) {
            return false;
        }
        int i2 = this.X;
        if (i2 == -100) {
            i2 = f4.g;
        }
        Context context = this.p;
        int iB = B(context, i2);
        int i3 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        su suVarO = i3 < 33 ? o(context) : null;
        if (!z2 && suVarO != null) {
            suVarO = l4.b(context.getResources().getConfiguration());
        }
        Configuration configurationS = s(context, iB, suVarO, null, false);
        boolean z4 = this.a0;
        boolean z5 = true;
        Object obj3 = this.o;
        if (z4 || !(obj3 instanceof Activity)) {
            this.a0 = true;
            i = this.Z;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.Z = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.Z = 0;
                }
                this.a0 = true;
                i = this.Z;
            }
        }
        Configuration configuration = this.W;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationS.uiMode & 48;
        su suVarB = l4.b(configuration);
        su suVarB2 = suVarO == null ? null : l4.b(configurationS);
        int i6 = i4 != i5 ? 512 : 0;
        if (suVarB2 != null && !suVarB.equals(suVarB2)) {
            i6 |= 8196;
        }
        int i7 = 4;
        if (((~i) & i6) != 0 && z && this.T && ((o0 || this.U) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z3 = false;
            } else {
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationS.getLayoutDirection());
                }
                if (i8 >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new kc(i7, activity));
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i6 & i) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i5;
            if (suVarB2 != null) {
                l4.d(configuration2, suVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 < 26 && i9 < 28) {
                if (!vt.h) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        vt.g = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused2) {
                    }
                    vt.h = true;
                }
                Field field = vt.g;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException unused3) {
                        obj = null;
                    }
                    if (obj != null) {
                        if (!vt.b) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                vt.a = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException unused4) {
                            }
                            vt.b = true;
                        }
                        Field field2 = vt.a;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException unused5) {
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!vt.d) {
                                try {
                                    vt.c = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException unused6) {
                                }
                                vt.d = true;
                            }
                            Class cls = vt.c;
                            if (cls != null) {
                                if (!vt.f) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        vt.e = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException unused7) {
                                    }
                                    vt.f = true;
                                }
                                Field field3 = vt.e;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException unused8) {
                                    }
                                    if (longSparseArray != null) {
                                        longSparseArray.clear();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i10 = this.Y;
            if (i10 != 0) {
                context.setTheme(i10);
                context.getTheme().applyStyle(this.Y, true);
            }
            if (z6 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (!(activity2 instanceof ht) ? !(!this.U || this.V) : ((ht) activity2).h().q.compareTo(ct.h) >= 0) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z5 && (obj3 instanceof r3)) {
            if ((i6 & 512) != 0) {
                ((r3) obj3).getClass();
            }
            if ((i6 & 4) != 0) {
                ((r3) obj3).getClass();
            }
        }
        if (suVarB2 != null) {
            l4.c(l4.b(context.getResources().getConfiguration()));
        }
        if (i2 == 0) {
            x(context).g();
        } else {
            o4 o4Var = this.b0;
            if (o4Var != null) {
                o4Var.a();
            }
        }
        if (i2 == 3) {
            if (this.c0 == null) {
                this.c0 = new o4(this, context);
            }
            this.c0.g();
        } else {
            o4 o4Var2 = this.c0;
            if (o4Var2 != null) {
                o4Var2.a();
            }
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    public final void m(Window window) {
        Drawable drawableF;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.q != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n4) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n4 n4Var = new n4(this, callback);
        this.r = n4Var;
        window.setCallback(n4Var);
        int[] iArr = n0;
        Context context = this.p;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableF = null;
        } else {
            w4 w4VarA = w4.a();
            synchronized (w4VarA) {
                drawableF = w4VarA.a.f(context, resourceId, true);
            }
        }
        if (drawableF != null) {
            window.setBackgroundDrawable(drawableF);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.q = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.k0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.l0) != null) {
            m4.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.l0 = null;
        }
        Object obj = this.o;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.k0 = m4.a(activity);
            } else {
                this.k0 = null;
            }
        } else {
            this.k0 = null;
        }
        H();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // x.yx
    public final boolean n(ay ayVar, MenuItem menuItem) {
        r4 r4Var;
        Window.Callback callback = this.q.getCallback();
        if (callback != null && !this.V) {
            ay ayVarK = ayVar.k();
            r4[] r4VarArr = this.Q;
            int length = r4VarArr != null ? r4VarArr.length : 0;
            for (int i = 0; i < length; i++) {
                r4Var = r4VarArr[i];
                if (r4Var != null && r4Var.h == ayVarK) {
                    if (r4Var != null) {
                        return callback.onMenuItemSelected(r4Var.a, menuItem);
                    }
                }
            }
            r4Var = null;
            if (r4Var != null) {
                return callback.onMenuItemSelected(r4Var.a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        TextView textViewE;
        View i5Var;
        m6 m6Var;
        if (this.j0 == null) {
            int[] iArr = n70.j;
            Context context2 = this.p;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                m6Var = new m6();
            } else {
                try {
                    this.j0 = (m6) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable unused) {
                    m6Var = new m6();
                    this.j0 = m6Var;
                }
            }
            this.j0 = m6Var;
        }
        m6 m6Var2 = this.j0;
        int i = io0.a;
        m6Var2.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, n70.y, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        typedArrayObtainStyledAttributes2.recycle();
        Context ieVar = (resourceId == 0 || ((context instanceof ie) && ((ie) context).a == resourceId)) ? context : new ie(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        View view2 = null;
        switch (b) {
            case 0:
                i5Var = new i5(ieVar, attributeSet);
                break;
            case 1:
                i5Var = new x3(ieVar, attributeSet);
                break;
            case 2:
                i5Var = new e5(ieVar, attributeSet);
                break;
            case LinkWire.F_EXIT /* 3 */:
                textViewE = m6Var2.e(ieVar, attributeSet);
                m6Var2.g(textViewE, str);
                i5Var = textViewE;
                break;
            case LinkWire.F_ERROR /* 4 */:
                i5Var = new b5(ieVar, attributeSet, com.fastclicker.R.attr.imageButtonStyle);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                i5Var = new k5(ieVar, attributeSet);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                i5Var = new t5(ieVar, attributeSet);
                break;
            case 7:
                textViewE = m6Var2.d(ieVar, attributeSet);
                m6Var2.g(textViewE, str);
                i5Var = textViewE;
                break;
            case 8:
                i5Var = new k6(ieVar, attributeSet);
                break;
            case 9:
                i5Var = new d5(ieVar, attributeSet, 0);
                break;
            case LinkWire.IN_TAP /* 10 */:
                textViewE = m6Var2.a(ieVar, attributeSet);
                m6Var2.g(textViewE, str);
                i5Var = textViewE;
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                textViewE = m6Var2.c(ieVar, attributeSet);
                m6Var2.g(textViewE, str);
                i5Var = textViewE;
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                i5Var = new y4(ieVar, attributeSet);
                break;
            case LinkWire.IN_PING /* 13 */:
                textViewE = m6Var2.b(ieVar, attributeSet);
                m6Var2.g(textViewE, str);
                i5Var = textViewE;
                break;
            default:
                i5Var = null;
                break;
        }
        if (i5Var == null && context != ieVar) {
            Object[] objArr = m6Var2.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = ieVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = m6.g;
                        if (i2 < 3) {
                            View viewF = m6Var2.f(ieVar, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = m6Var2.f(ieVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused2) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th) {
                objArr[0] = null;
                objArr[1] = null;
                throw th;
            }
            i5Var = view2;
        }
        if (i5Var != null) {
            Context context3 = i5Var.getContext();
            if ((context3 instanceof ContextWrapper) && i5Var.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, m6.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    i5Var.setOnClickListener(new l6(i5Var, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = ieVar.obtainStyledAttributes(attributeSet, m6.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = lp0.a;
                    new xo0(com.fastclicker.R.id.tag_accessibility_heading, 3).b(i5Var, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = ieVar.obtainStyledAttributes(attributeSet, m6.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    lp0.m(i5Var, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = ieVar.obtainStyledAttributes(attributeSet, m6.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = lp0.a;
                    new xo0(com.fastclicker.R.id.tag_screen_reader_focusable, 0).b(i5Var, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return i5Var;
    }

    public final void p(int i, r4 r4Var, ay ayVar) {
        if (ayVar == null) {
            if (r4Var == null && i >= 0) {
                r4[] r4VarArr = this.Q;
                if (i < r4VarArr.length) {
                    r4Var = r4VarArr[i];
                }
            }
            if (r4Var != null) {
                ayVar = r4Var.h;
            }
        }
        if ((r4Var == null || r4Var.m) && !this.V) {
            n4 n4Var = this.r;
            Window.Callback callback = this.q.getCallback();
            n4Var.getClass();
            try {
                n4Var.i = true;
                callback.onPanelClosed(i, ayVar);
            } finally {
                n4Var.i = false;
            }
        }
    }

    public final void q(ay ayVar) {
        k1 k1Var;
        if (this.P) {
            return;
        }
        this.P = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.w;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((il0) actionBarOverlayLayout.j).a.f;
        if (actionMenuView != null && (k1Var = actionMenuView.y) != null) {
            k1Var.g();
            e1 e1Var = k1Var.z;
            if (e1Var != null && e1Var.b()) {
                e1Var.j.dismiss();
            }
        }
        Window.Callback callback = this.q.getCallback();
        if (callback != null && !this.V) {
            callback.onPanelClosed(108, ayVar);
        }
        this.P = false;
    }

    public final void r(r4 r4Var, boolean z) {
        q4 q4Var;
        mf mfVar;
        k1 k1Var;
        if (z && r4Var.a == 0 && (mfVar = this.w) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) mfVar;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((il0) actionBarOverlayLayout.j).a.f;
            if (actionMenuView != null && (k1Var = actionMenuView.y) != null && k1Var.l()) {
                q(r4Var.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.p.getSystemService("window");
        if (windowManager != null && r4Var.m && (q4Var = r4Var.e) != null) {
            windowManager.removeView(q4Var);
            if (z) {
                p(r4Var.a, r4Var, null);
            }
        }
        r4Var.k = false;
        r4Var.l = false;
        r4Var.m = false;
        r4Var.f = null;
        r4Var.n = true;
        if (this.R == r4Var) {
            this.R = null;
        }
        if (r4Var.a == 0) {
            H();
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    public final boolean t(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        ActionMenuView actionMenuView;
        k1 k1Var;
        k1 k1Var2;
        k1 k1Var3;
        Object obj = this.o;
        if (((obj instanceof ss) || (obj instanceof u4)) && (decorView = this.q.getDecorView()) != null && o6.n(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            n4 n4Var = this.r;
            Window.Callback callback = this.q.getCallback();
            n4Var.getClass();
            try {
                n4Var.h = true;
                boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                n4Var.h = false;
                if (zDispatchKeyEvent) {
                    return true;
                }
            } catch (Throwable th) {
                n4Var.h = false;
                throw th;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.S = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                r4 r4VarY = y(0);
                if (r4VarY.m) {
                    return true;
                }
                F(r4VarY, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.z != null) {
                    return true;
                }
                r4 r4VarY2 = y(0);
                mf mfVar = this.w;
                Context context = this.p;
                if (mfVar != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) mfVar;
                    actionBarOverlayLayout.k();
                    Toolbar toolbar = ((il0) actionBarOverlayLayout.j).a;
                    if (toolbar.getVisibility() != 0 || (actionMenuView = toolbar.f) == null || !actionMenuView.f2x || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        z = r4VarY2.m;
                        if (!z || r4VarY2.l) {
                            r(r4VarY2, true);
                            if (!z) {
                                return true;
                            }
                        } else {
                            if (!r4VarY2.k) {
                                return true;
                            }
                            if (r4VarY2.o) {
                                r4VarY2.k = false;
                                if (!F(r4VarY2, keyEvent)) {
                                    return true;
                                }
                            }
                            D(r4VarY2, keyEvent);
                        }
                    } else {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.w;
                        actionBarOverlayLayout2.k();
                        ActionMenuView actionMenuView2 = ((il0) actionBarOverlayLayout2.j).a.f;
                        if (actionMenuView2 != null && (k1Var2 = actionMenuView2.y) != null && k1Var2.l()) {
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.w;
                            actionBarOverlayLayout3.k();
                            ActionMenuView actionMenuView3 = ((il0) actionBarOverlayLayout3.j).a.f;
                            if (actionMenuView3 == null || (k1Var3 = actionMenuView3.y) == null || !k1Var3.g()) {
                                return true;
                            }
                        } else {
                            if (this.V || !F(r4VarY2, keyEvent)) {
                                return true;
                            }
                            ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.w;
                            actionBarOverlayLayout4.k();
                            ActionMenuView actionMenuView4 = ((il0) actionBarOverlayLayout4.j).a.f;
                            if (actionMenuView4 == null || (k1Var = actionMenuView4.y) == null || !k1Var.o()) {
                                return true;
                            }
                        }
                    }
                } else {
                    z = r4VarY2.m;
                    if (z) {
                        r(r4VarY2, true);
                        if (!z) {
                            return true;
                        }
                    } else {
                        r(r4VarY2, true);
                        if (!z) {
                            return true;
                        }
                    }
                }
                AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                if (audioManager == null) {
                    return true;
                }
                audioManager.playSoundEffect(0);
                return true;
            }
        } else if (C()) {
            return true;
        }
        return false;
    }

    public final void u(int i) {
        r4 r4VarY = y(i);
        if (r4VarY.h != null) {
            Bundle bundle = new Bundle();
            r4VarY.h.t(bundle);
            if (bundle.size() > 0) {
                r4VarY.p = bundle;
            }
            r4VarY.h.w();
            r4VarY.h.clear();
        }
        r4VarY.o = true;
        r4VarY.n = true;
        if ((i == 108 || i == 0) && this.w != null) {
            r4 r4VarY2 = y(0);
            r4VarY2.k = false;
            F(r4VarY2, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        if (this.E) {
            return;
        }
        int[] iArr = n70.j;
        Context context = this.p;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i = 0;
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            e(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            e(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            e(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            e(10);
        }
        this.N = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.q.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = 2;
        if (this.O) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.M ? com.fastclicker.R.layout.abc_screen_simple_overlay_action_mode : com.fastclicker.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.N) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.fastclicker.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.L = false;
            this.K = false;
        } else if (this.K) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.fastclicker.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ie(context, typedValue.resourceId) : context).inflate(com.fastclicker.R.layout.abc_screen_toolbar, (ViewGroup) null);
            mf mfVar = (mf) viewGroup.findViewById(com.fastclicker.R.id.decor_content_parent);
            this.w = mfVar;
            mfVar.setWindowCallback(this.q.getCallback());
            if (this.L) {
                ((ActionBarOverlayLayout) this.w).j(109);
            }
            if (this.I) {
                ((ActionBarOverlayLayout) this.w).j(2);
            }
            if (this.J) {
                ((ActionBarOverlayLayout) this.w).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.K + ", windowActionBarOverlay: " + this.L + ", android:windowIsFloating: " + this.N + ", windowActionModeOverlay: " + this.M + ", windowNoTitle: " + this.O + " }");
        }
        h4 h4Var = new h4(this, i);
        WeakHashMap weakHashMap = lp0.a;
        cp0.l(viewGroup, h4Var);
        if (this.w == null) {
            this.G = (TextView) viewGroup.findViewById(com.fastclicker.R.id.title);
        }
        boolean z = lq0.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.fastclicker.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.q.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.q.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new h4(this, i2));
        this.F = viewGroup;
        Object obj = this.o;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.v;
        if (!TextUtils.isEmpty(title)) {
            mf mfVar2 = this.w;
            if (mfVar2 != null) {
                mfVar2.setWindowTitle(title);
            } else {
                sr0 sr0Var = this.t;
                if (sr0Var != null) {
                    sr0Var.B1(title);
                } else {
                    TextView textView = this.G;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.F.findViewById(R.id.content);
        View decorView = this.q.getDecorView();
        contentFrameLayout2.l.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.E = true;
        r4 r4VarY = y(0);
        if (this.V || r4VarY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.q == null) {
            Object obj = this.o;
            if (obj instanceof Activity) {
                m(((Activity) obj).getWindow());
            }
        }
        if (this.q == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final p4 x(Context context) {
        if (this.b0 == null) {
            if (z1.j == null) {
                Context applicationContext = context.getApplicationContext();
                z1.j = new z1(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.b0 = new o4(this, z1.j);
        }
        return this.b0;
    }

    public final r4 y(int i) {
        r4[] r4VarArr = this.Q;
        if (r4VarArr == null || r4VarArr.length <= i) {
            r4[] r4VarArr2 = new r4[i + 1];
            if (r4VarArr != null) {
                System.arraycopy(r4VarArr, 0, r4VarArr2, 0, r4VarArr.length);
            }
            this.Q = r4VarArr2;
            r4VarArr = r4VarArr2;
        }
        r4 r4Var = r4VarArr[i];
        if (r4Var != null) {
            return r4Var;
        }
        r4 r4Var2 = new r4();
        r4Var2.a = i;
        r4Var2.n = false;
        r4VarArr[i] = r4Var2;
        return r4Var2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void z() {
        sr0 sr0Var;
        sr0 sr0Var2;
        v();
        if (this.K && this.t == null) {
            Object obj = this.o;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    sr0Var = new sr0((Dialog) obj);
                }
                sr0Var2 = this.t;
                if (sr0Var2 != null) {
                    sr0Var2.z1(this.g0);
                }
            }
            sr0Var = new sr0((Activity) obj, this.L);
            this.t = sr0Var;
            sr0Var2 = this.t;
            if (sr0Var2 != null) {
                sr0Var2.z1(this.g0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
