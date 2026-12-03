package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.fastclicker.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import x.a30;
import x.ae;
import x.b2;
import x.b30;
import x.bt;
import x.cn;
import x.d30;
import x.dy;
import x.e30;
import x.ek;
import x.eq;
import x.ft;
import x.g30;
import x.he;
import x.ho;
import x.ht;
import x.io;
import x.jz;
import x.kc;
import x.kz;
import x.li;
import x.mc;
import x.nc;
import x.oc;
import x.oo0;
import x.pc;
import x.qc;
import x.rc;
import x.sc;
import x.tc;
import x.uf0;
import x.um;
import x.vf0;
import x.vp;
import x.wf0;
import x.wp0;
import x.xf0;
import x.xp0;
import x.yn0;
import x.z1;
import x.z20;
import x.z30;
import x.za0;
import x.zm;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends tc implements xp0, vp, xf0, z20, b2, a30, g30, d30, e30, dy {
    public final he g = new he();
    public final z1 h;
    public final androidx.lifecycle.a i;
    public final wf0 j;
    public wp0 k;
    public b l;
    public final sc m;
    public final ho n;
    public final oc o;
    public final CopyOnWriteArrayList p;
    public final CopyOnWriteArrayList q;
    public final CopyOnWriteArrayList r;
    public final CopyOnWriteArrayList s;
    public final CopyOnWriteArrayList t;
    public boolean u;
    public boolean v;

    /* JADX WARN: Type inference failed for: r6v0, types: [x.lc] */
    public a() {
        int i = 0;
        this.h = new z1(new kc(i, this));
        androidx.lifecycle.a aVar = new androidx.lifecycle.a(this);
        this.i = aVar;
        wf0 wf0VarL = vf0.l(this);
        this.j = wf0VarL;
        this.l = null;
        final um umVar = (um) this;
        sc scVar = new sc(umVar);
        this.m = scVar;
        this.n = new ho(scVar, new io() { // from class: x.lc
            @Override // x.io
            public final Object a() {
                umVar.reportFullyDrawn();
                return null;
            }
        });
        new AtomicInteger();
        this.o = new oc();
        this.p = new CopyOnWriteArrayList();
        this.q = new CopyOnWriteArrayList();
        this.r = new CopyOnWriteArrayList();
        this.s = new CopyOnWriteArrayList();
        this.t = new CopyOnWriteArrayList();
        this.u = false;
        this.v = false;
        aVar.b(new ft() { // from class: androidx.activity.ComponentActivity$2
            @Override // x.ft
            public final void b(ht htVar, bt btVar) {
                if (btVar == bt.ON_STOP) {
                    Window window = umVar.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        aVar.b(new ft() { // from class: androidx.activity.ComponentActivity$3
            @Override // x.ft
            public final void b(ht htVar, bt btVar) {
                if (btVar == bt.ON_DESTROY) {
                    umVar.g.b = null;
                    if (!umVar.isChangingConfigurations()) {
                        umVar.e().a();
                    }
                    sc scVar2 = umVar.m;
                    a aVar2 = scVar2.i;
                    aVar2.getWindow().getDecorView().removeCallbacks(scVar2);
                    aVar2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(scVar2);
                }
            }
        });
        aVar.b(new ft() { // from class: androidx.activity.ComponentActivity$4
            @Override // x.ft
            public final void b(ht htVar, bt btVar) {
                a aVar2 = umVar;
                if (aVar2.k == null) {
                    rc rcVar = (rc) aVar2.getLastNonConfigurationInstance();
                    if (rcVar != null) {
                        aVar2.k = rcVar.a;
                    }
                    if (aVar2.k == null) {
                        aVar2.k = new wp0();
                    }
                }
                aVar2.i.K(this);
            }
        });
        wf0VarL.a();
        oo0.A(this);
        wf0VarL.b.b("android:support:activity-result", new mc(i, this));
        l(new nc(umVar, i));
    }

    @Override // x.vp
    public final kz a() {
        kz kzVar = new kz();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = kzVar.a;
        if (application != null) {
            linkedHashMap.put(ek.h, getApplication());
        }
        linkedHashMap.put(oo0.m, this);
        linkedHashMap.put(oo0.n, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(oo0.o, getIntent().getExtras());
        }
        return kzVar;
    }

    @Override // x.xf0
    public final uf0 b() {
        return this.j.b;
    }

    @Override // x.xp0
    public final wp0 e() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        if (this.k == null) {
            rc rcVar = (rc) getLastNonConfigurationInstance();
            if (rcVar != null) {
                this.k = rcVar.a;
            }
            if (this.k == null) {
                this.k = new wp0();
            }
        }
        return this.k;
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        return this.i;
    }

    public final void j(cn cnVar) {
        z1 z1Var = this.h;
        ((CopyOnWriteArrayList) z1Var.h).add(cnVar);
        ((Runnable) z1Var.g).run();
    }

    public final void k(ae aeVar) {
        this.p.add(aeVar);
    }

    public final void l(b30 b30Var) {
        he heVar = this.g;
        heVar.getClass();
        if (heVar.b != null) {
            b30Var.a();
        }
        heVar.a.add(b30Var);
    }

    public final void m(zm zmVar) {
        this.s.add(zmVar);
    }

    public final void n(zm zmVar) {
        this.t.add(zmVar);
    }

    public final void o(zm zmVar) {
        this.q.add(zmVar);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.o.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        p().b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.p.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).accept(configuration);
        }
    }

    @Override // x.tc, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.j.b(bundle);
        he heVar = this.g;
        heVar.getClass();
        heVar.b = this;
        Iterator it = heVar.a.iterator();
        while (it.hasNext()) {
            ((b30) it.next()).a();
        }
        super.onCreate(bundle);
        int i = za0.g;
        li.n(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.h.h).iterator();
        while (it.hasNext()) {
            ((cn) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.h.y();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.u) {
            return;
        }
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).accept(new jz(z));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.r.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.h.h).iterator();
        while (it.hasNext()) {
            ((cn) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.v) {
            return;
        }
        Iterator it = this.t.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).accept(new z30(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.h.h).iterator();
        while (it.hasNext()) {
            ((cn) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (this.o.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        rc rcVar;
        wp0 wp0Var = this.k;
        if (wp0Var == null && (rcVar = (rc) getLastNonConfigurationInstance()) != null) {
            wp0Var = rcVar.a;
        }
        if (wp0Var == null) {
            return null;
        }
        rc rcVar2 = new rc();
        rcVar2.a = wp0Var;
        return rcVar2;
    }

    @Override // x.tc, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.a aVar = this.i;
        if (aVar instanceof androidx.lifecycle.a) {
            aVar.e0();
        }
        super.onSaveInstanceState(bundle);
        this.j.c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).accept(Integer.valueOf(i));
        }
    }

    public final b p() {
        if (this.l == null) {
            this.l = new b(new pc(0, this));
            this.i.b(new ft() { // from class: androidx.activity.ComponentActivity$6
                @Override // x.ft
                public final void b(ht htVar, bt btVar) {
                    if (btVar != bt.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    b bVar = this.a.l;
                    OnBackInvokedDispatcher onBackInvokedDispatcherA = qc.a((a) htVar);
                    bVar.getClass();
                    yn0.m(onBackInvokedDispatcherA, "invoker");
                    bVar.e = onBackInvokedDispatcherA;
                    bVar.c(bVar.g);
                }
            });
        }
        return this.l;
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (eq.y()) {
                eq.d("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.n.a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        eq.M(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        yn0.m(decorView, "<this>");
        decorView.setTag(R.id.view_tree_view_model_store_owner, this);
        eq.O(getWindow().getDecorView(), this);
        eq.N(getWindow().getDecorView(), this);
        View decorView2 = getWindow().getDecorView();
        yn0.m(decorView2, "<this>");
        decorView2.setTag(R.id.report_drawn, this);
        View decorView3 = getWindow().getDecorView();
        sc scVar = this.m;
        if (!scVar.h) {
            scVar.h = true;
            decorView3.getViewTreeObserver().addOnDrawListener(scVar);
        }
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        this.u = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.u = false;
            for (ae aeVar : this.s) {
                yn0.m(configuration, "newConfig");
                aeVar.accept(new jz(z));
            }
        } catch (Throwable th) {
            this.u = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        this.v = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.v = false;
            for (ae aeVar : this.t) {
                yn0.m(configuration, "newConfig");
                aeVar.accept(new z30(z));
            }
        } catch (Throwable th) {
            this.v = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
