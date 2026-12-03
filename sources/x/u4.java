package x;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class u4 extends uc implements v3 {
    public s4 i;
    public final t4 j;

    /* JADX WARN: Type inference failed for: r2v2, types: [x.t4] */
    public u4(Context context, int i) {
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        super(context, i2);
        final x2 x2Var = (x2) this;
        this.j = new ss() { // from class: x.t4
            @Override // x.ss
            public final boolean d(KeyEvent keyEvent) {
                return x2Var.k(keyEvent);
            }
        };
        f4 f4VarI = i();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((s4) f4VarI).Y = i;
        f4VarI.b();
    }

    @Override // x.uc, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s4 s4Var = (s4) i();
        s4Var.v();
        ((ViewGroup) s4Var.F.findViewById(android.R.id.content)).addView(view, layoutParams);
        s4Var.r.a(s4Var.q.getCallback());
    }

    @Override // x.v3
    public final void c() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        i().c();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return o6.o(this.j, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // x.v3
    public final void f() {
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        s4 s4Var = (s4) i();
        s4Var.v();
        return s4Var.q.findViewById(i);
    }

    @Override // x.v3
    public final void g() {
    }

    public final f4 i() {
        if (this.i == null) {
            d4 d4Var = f4.f;
            this.i = new s4(getContext(), getWindow(), this, this);
        }
        return this.i;
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        s4 s4Var = (s4) i();
        if (s4Var.t != null) {
            s4Var.z();
            s4Var.t.getClass();
            s4Var.A(0);
        }
    }

    public final void j() {
        eq.M(getWindow().getDecorView(), this);
        eq.O(getWindow().getDecorView(), this);
        eq.N(getWindow().getDecorView(), this);
    }

    public final boolean k(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // x.uc, android.app.Dialog
    public void onCreate(Bundle bundle) {
        s4 s4Var = (s4) i();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(s4Var.p);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(s4Var);
        } else {
            boolean z = layoutInflaterFrom.getFactory2() instanceof s4;
        }
        super.onCreate(bundle);
        i().b();
    }

    @Override // x.uc, android.app.Dialog
    public final void onStop() {
        super.onStop();
        s4 s4Var = (s4) i();
        s4Var.z();
        sr0 sr0Var = s4Var.t;
        if (sr0Var != null) {
            sr0Var.O = false;
            eq0 eq0Var = sr0Var.N;
            if (eq0Var != null) {
                eq0Var.a();
            }
        }
    }

    @Override // x.uc, android.app.Dialog
    public final void setContentView(int i) {
        j();
        i().f(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        i().k(getContext().getString(i));
    }

    @Override // x.uc, android.app.Dialog
    public final void setContentView(View view) {
        j();
        i().g(view);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        i().k(charSequence);
    }

    @Override // x.uc, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        j();
        i().h(view, layoutParams);
    }
}
