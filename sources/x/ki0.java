package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class ki0 extends ly implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context g;
    public final ay h;
    public final xx i;
    public final boolean j;
    public final int k;
    public final int l;
    public final int m;
    public final ry n;
    public final na o;
    public final oa p;
    public PopupWindow.OnDismissListener q;
    public View r;
    public View s;
    public sy t;
    public ViewTreeObserver u;
    public boolean v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f27x;
    public int y = 0;
    public boolean z;

    public ki0(int i, int i2, Context context, View view, ay ayVar, boolean z) {
        int i3 = 1;
        this.o = new na(i3, this);
        this.p = new oa(i3, this);
        this.g = context;
        this.h = ayVar;
        this.j = z;
        this.i = new xx(ayVar, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.l = i;
        this.m = i2;
        Resources resources = context.getResources();
        this.k = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.r = view;
        this.n = new ry(context, null, i, i2);
        ayVar.b(this, context);
    }

    @Override // x.gh0
    public final boolean a() {
        return !this.v && this.n.E.isShowing();
    }

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
        if (ayVar != this.h) {
            return;
        }
        dismiss();
        sy syVar = this.t;
        if (syVar != null) {
            syVar.b(ayVar, z);
        }
    }

    @Override // x.gh0
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override // x.ty
    public final boolean e() {
        return false;
    }

    @Override // x.ty
    public final Parcelable f() {
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // x.gh0
    public final void g() {
        View view;
        if (a()) {
            return;
        }
        if (this.v || (view = this.r) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.s = view;
        ry ryVar = this.n;
        ryVar.E.setOnDismissListener(this);
        ryVar.u = this;
        ryVar.D = true;
        ryVar.E.setFocusable(true);
        View view2 = this.s;
        boolean z = this.u == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.u = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.o);
        }
        view2.addOnAttachStateChangeListener(this.p);
        ryVar.t = view2;
        ryVar.q = this.y;
        boolean z2 = this.w;
        Context context = this.g;
        xx xxVar = this.i;
        if (!z2) {
            this.f27x = ly.p(xxVar, context, this.k);
            this.w = true;
        }
        ryVar.r(this.f27x);
        ryVar.E.setInputMethodMode(2);
        Rect rect = this.f;
        ryVar.C = rect != null ? new Rect(rect) : null;
        ryVar.g();
        bi biVar = ryVar.h;
        biVar.setOnKeyListener(this);
        if (this.z) {
            ay ayVar = this.h;
            if (ayVar.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) biVar, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(ayVar.m);
                }
                frameLayout.setEnabled(false);
                biVar.addHeaderView(frameLayout, null, false);
            }
        }
        ryVar.n(xxVar);
        ryVar.g();
    }

    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        if (yi0Var.hasVisibleItems()) {
            ny nyVar = new ny(this.l, this.m, this.g, this.s, yi0Var, this.j);
            sy syVar = this.t;
            nyVar.i = syVar;
            ly lyVar = nyVar.j;
            if (lyVar != null) {
                lyVar.k(syVar);
            }
            boolean zX = ly.x(yi0Var);
            nyVar.h = zX;
            ly lyVar2 = nyVar.j;
            if (lyVar2 != null) {
                lyVar2.r(zX);
            }
            nyVar.k = this.q;
            this.q = null;
            this.h.c(false);
            ry ryVar = this.n;
            int width = ryVar.k;
            int iF = ryVar.f();
            if ((Gravity.getAbsoluteGravity(this.y, this.r.getLayoutDirection()) & 7) == 5) {
                width += this.r.getWidth();
            }
            if (!nyVar.b()) {
                if (nyVar.f != null) {
                    nyVar.d(width, iF, true, true);
                }
            }
            sy syVar2 = this.t;
            if (syVar2 != null) {
                syVar2.s(yi0Var);
            }
            return true;
        }
        return false;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
    }

    @Override // x.ty
    public final void k(sy syVar) {
        this.t = syVar;
    }

    @Override // x.gh0
    public final bi l() {
        return this.n.h;
    }

    @Override // x.ty
    public final void m(boolean z) {
        this.w = false;
        xx xxVar = this.i;
        if (xxVar != null) {
            xxVar.notifyDataSetChanged();
        }
    }

    @Override // x.ly
    public final void o(ay ayVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.v = true;
        this.h.c(true);
        ViewTreeObserver viewTreeObserver = this.u;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.u = this.s.getViewTreeObserver();
            }
            this.u.removeGlobalOnLayoutListener(this.o);
            this.u = null;
        }
        this.s.removeOnAttachStateChangeListener(this.p);
        PopupWindow.OnDismissListener onDismissListener = this.q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // x.ly
    public final void q(View view) {
        this.r = view;
    }

    @Override // x.ly
    public final void r(boolean z) {
        this.i.c = z;
    }

    @Override // x.ly
    public final void s(int i) {
        this.y = i;
    }

    @Override // x.ly
    public final void t(int i) {
        this.n.k = i;
    }

    @Override // x.ly
    public final void u(PopupWindow.OnDismissListener onDismissListener) {
        this.q = onDismissListener;
    }

    @Override // x.ly
    public final void v(boolean z) {
        this.z = z;
    }

    @Override // x.ly
    public final void w(int i) {
        this.n.m(i);
    }
}
