package x;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class sr0 extends oo0 implements x0 {
    public static final AccelerateInterpolator T = new AccelerateInterpolator();
    public static final DecelerateInterpolator U = new DecelerateInterpolator();
    public ActionBarContextView A;
    public final View B;
    public boolean C;
    public rr0 D;
    public rr0 E;
    public o1 F;
    public boolean G;
    public final ArrayList H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public eq0 N;
    public boolean O;
    public boolean P;
    public final qr0 Q;
    public final qr0 R;
    public final vs S;
    public Context v;
    public Context w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ActionBarOverlayLayout f44x;
    public ActionBarContainer y;
    public nf z;

    public sr0(Activity activity, boolean z) {
        new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.J = true;
        this.M = true;
        this.Q = new qr0(this, 0);
        this.R = new qr0(this, 1);
        this.S = new vs(1, this);
        View decorView = activity.getWindow().getDecorView();
        y1(decorView);
        if (z) {
            return;
        }
        this.B = decorView.findViewById(R.id.content);
    }

    public final void A1(boolean z) {
        if (z) {
            this.y.setTabContainer(null);
            ((il0) this.z).getClass();
        } else {
            ((il0) this.z).getClass();
            this.y.setTabContainer(null);
        }
        this.z.getClass();
        ((il0) this.z).a.setCollapsible(false);
        this.f44x.setHasNonEmbeddedTabs(false);
    }

    public final void B1(CharSequence charSequence) {
        il0 il0Var = (il0) this.z;
        if (il0Var.g) {
            return;
        }
        il0Var.h = charSequence;
        if ((il0Var.b & 8) != 0) {
            Toolbar toolbar = il0Var.a;
            toolbar.setTitle(charSequence);
            if (il0Var.g) {
                lp0.m(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void C1(boolean z) {
        boolean z2 = this.L || !this.K;
        final vs vsVar = this.S;
        View view = this.B;
        if (!z2) {
            if (this.M) {
                this.M = false;
                eq0 eq0Var = this.N;
                if (eq0Var != null) {
                    eq0Var.a();
                }
                int i = this.I;
                qr0 qr0Var = this.Q;
                if (i != 0 || (!this.O && !z)) {
                    qr0Var.c();
                    return;
                }
                this.y.setAlpha(1.0f);
                this.y.setTransitioning(true);
                eq0 eq0Var2 = new eq0();
                float f = -this.y.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.y.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                cq0 cq0VarA = lp0.a(this.y);
                cq0VarA.e(f);
                final View view2 = (View) cq0VarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(vsVar != null ? new ValueAnimator.AnimatorUpdateListener(view2, vsVar) { // from class: x.aq0
                        public final /* synthetic */ vs a;

                        {
                            this.a = vsVar;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((sr0) this.a.g).y.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z3 = eq0Var2.e;
                ArrayList arrayList = eq0Var2.a;
                if (!z3) {
                    arrayList.add(cq0VarA);
                }
                if (this.J && view != null) {
                    cq0 cq0VarA2 = lp0.a(view);
                    cq0VarA2.e(f);
                    if (!eq0Var2.e) {
                        arrayList.add(cq0VarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = T;
                boolean z4 = eq0Var2.e;
                if (!z4) {
                    eq0Var2.c = accelerateInterpolator;
                }
                if (!z4) {
                    eq0Var2.b = 250L;
                }
                if (!z4) {
                    eq0Var2.d = qr0Var;
                }
                this.N = eq0Var2;
                eq0Var2.b();
                return;
            }
            return;
        }
        if (this.M) {
            return;
        }
        this.M = true;
        eq0 eq0Var3 = this.N;
        if (eq0Var3 != null) {
            eq0Var3.a();
        }
        this.y.setVisibility(0);
        int i2 = this.I;
        qr0 qr0Var2 = this.R;
        if (i2 == 0 && (this.O || z)) {
            this.y.setTranslationY(0.0f);
            float f2 = -this.y.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.y.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.y.setTranslationY(f2);
            eq0 eq0Var4 = new eq0();
            cq0 cq0VarA3 = lp0.a(this.y);
            cq0VarA3.e(0.0f);
            final View view3 = (View) cq0VarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(vsVar != null ? new ValueAnimator.AnimatorUpdateListener(view3, vsVar) { // from class: x.aq0
                    public final /* synthetic */ vs a;

                    {
                        this.a = vsVar;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((sr0) this.a.g).y.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z5 = eq0Var4.e;
            ArrayList arrayList2 = eq0Var4.a;
            if (!z5) {
                arrayList2.add(cq0VarA3);
            }
            if (this.J && view != null) {
                view.setTranslationY(f2);
                cq0 cq0VarA4 = lp0.a(view);
                cq0VarA4.e(0.0f);
                if (!eq0Var4.e) {
                    arrayList2.add(cq0VarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = U;
            boolean z6 = eq0Var4.e;
            if (!z6) {
                eq0Var4.c = decelerateInterpolator;
            }
            if (!z6) {
                eq0Var4.b = 250L;
            }
            if (!z6) {
                eq0Var4.d = qr0Var2;
            }
            this.N = eq0Var4;
            eq0Var4.b();
        } else {
            this.y.setAlpha(1.0f);
            this.y.setTranslationY(0.0f);
            if (this.J && view != null) {
                view.setTranslationY(0.0f);
            }
            qr0Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f44x;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = lp0.a;
            ap0.c(actionBarOverlayLayout);
        }
    }

    public final void w1(boolean z) {
        cq0 cq0VarL;
        cq0 cq0VarL2;
        if (z) {
            if (!this.L) {
                this.L = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f44x;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                C1(false);
            }
        } else if (this.L) {
            this.L = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f44x;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            C1(false);
        }
        if (!this.y.isLaidOut()) {
            if (z) {
                ((il0) this.z).a.setVisibility(4);
                this.A.setVisibility(0);
                return;
            } else {
                ((il0) this.z).a.setVisibility(0);
                this.A.setVisibility(8);
                return;
            }
        }
        if (z) {
            il0 il0Var = (il0) this.z;
            cq0VarL = lp0.a(il0Var.a);
            cq0VarL.a(0.0f);
            cq0VarL.c(100L);
            cq0VarL.d(new dq0(il0Var, 4));
            cq0VarL2 = this.A.l(0, 200L);
        } else {
            il0 il0Var2 = (il0) this.z;
            cq0 cq0VarA = lp0.a(il0Var2.a);
            cq0VarA.a(1.0f);
            cq0VarA.c(200L);
            cq0VarA.d(new dq0(il0Var2, 0));
            cq0VarL = this.A.l(8, 100L);
            cq0VarL2 = cq0VarA;
        }
        eq0 eq0Var = new eq0();
        ArrayList arrayList = eq0Var.a;
        arrayList.add(cq0VarL);
        View view = (View) cq0VarL.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) cq0VarL2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(cq0VarL2);
        eq0Var.b();
    }

    public final Context x1() {
        if (this.w == null) {
            TypedValue typedValue = new TypedValue();
            this.v.getTheme().resolveAttribute(com.fastclicker.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.w = new ContextThemeWrapper(this.v, i);
            } else {
                this.w = this.v;
            }
        }
        return this.w;
    }

    public final void y1(View view) {
        nf wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.fastclicker.R.id.decor_content_parent);
        this.f44x = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.fastclicker.R.id.action_bar);
        if (callbackFindViewById instanceof nf) {
            wrapper = (nf) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.z = wrapper;
        this.A = (ActionBarContextView) view.findViewById(com.fastclicker.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.fastclicker.R.id.action_bar_container);
        this.y = actionBarContainer;
        nf nfVar = this.z;
        if (nfVar == null || this.A == null || actionBarContainer == null) {
            throw new IllegalStateException(sr0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((il0) nfVar).a.getContext();
        this.v = context;
        if ((((il0) this.z).b & 4) != 0) {
            this.C = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.z.getClass();
        A1(context.getResources().getBoolean(com.fastclicker.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.v.obtainStyledAttributes(null, n70.a, com.fastclicker.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f44x;
            if (!actionBarOverlayLayout2.l) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.P = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.y;
            WeakHashMap weakHashMap = lp0.a;
            cp0.k(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void z1(boolean z) {
        if (this.C) {
            return;
        }
        int i = z ? 4 : 0;
        il0 il0Var = (il0) this.z;
        int i2 = il0Var.b;
        this.C = true;
        il0Var.a((i & 4) | (i2 & (-5)));
    }

    public sr0(Dialog dialog) {
        new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.J = true;
        this.M = true;
        this.Q = new qr0(this, 0);
        this.R = new qr0(this, 1);
        this.S = new vs(1, this);
        y1(dialog.getWindow().getDecorView());
    }
}
