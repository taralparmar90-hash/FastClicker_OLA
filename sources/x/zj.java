package x;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class zj {
    public final TextInputLayout a;
    public final yj b;
    public final Context c;
    public final CheckableImageButton d;

    public zj(yj yjVar) {
        this.a = yjVar.f;
        this.b = yjVar;
        this.c = yjVar.getContext();
        this.d = yjVar.l;
    }

    public void a() {
    }

    public void b() {
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public zr h() {
        return null;
    }

    public boolean i(int i) {
        return true;
    }

    public boolean j() {
        return false;
    }

    public boolean k() {
        return this instanceof fi;
    }

    public boolean l() {
        return false;
    }

    public void m(EditText editText) {
    }

    public void n(g0 g0Var) {
    }

    public void o(AccessibilityEvent accessibilityEvent) {
    }

    public void p(boolean z) {
    }

    public final void q() {
        this.b.f(false);
    }

    public abstract void r();

    public void s() {
    }
}
