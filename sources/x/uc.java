package x;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public class uc extends Dialog implements ht, z20, xf0 {
    public androidx.lifecycle.a f;
    public final wf0 g;
    public final androidx.activity.b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(Context context, int i) {
        super(context, i);
        yn0.m(context, "context");
        this.g = vf0.l(this);
        this.h = new androidx.activity.b(new kc(2, this));
    }

    public static void a(uc ucVar) {
        yn0.m(ucVar, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        yn0.m(view, "view");
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // x.xf0
    public final uf0 b() {
        return this.g.b;
    }

    public final androidx.lifecycle.a d() {
        androidx.lifecycle.a aVar = this.f;
        if (aVar != null) {
            return aVar;
        }
        androidx.lifecycle.a aVar2 = new androidx.lifecycle.a(this);
        this.f = aVar2;
        return aVar2;
    }

    public final void e() {
        Window window = getWindow();
        yn0.j(window);
        View decorView = window.getDecorView();
        yn0.l(decorView, "window!!.decorView");
        eq.M(decorView, this);
        Window window2 = getWindow();
        yn0.j(window2);
        View decorView2 = window2.getDecorView();
        yn0.l(decorView2, "window!!.decorView");
        eq.N(decorView2, this);
        Window window3 = getWindow();
        yn0.j(window3);
        View decorView3 = window3.getDecorView();
        yn0.l(decorView3, "window!!.decorView");
        eq.O(decorView3, this);
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.h.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            yn0.l(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            androidx.activity.b bVar = this.h;
            bVar.getClass();
            bVar.e = onBackInvokedDispatcher;
            bVar.c(bVar.g);
        }
        this.g.b(bundle);
        d().c0(bt.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        yn0.l(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.g.c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().c0(bt.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        d().c0(bt.ON_DESTROY);
        this.f = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        yn0.m(view, "view");
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        yn0.m(view, "view");
        e();
        super.setContentView(view, layoutParams);
    }
}
