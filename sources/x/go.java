package x;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class go implements vp, xf0, xp0 {
    public final rm f;
    public final wp0 g;
    public androidx.lifecycle.a h = null;
    public wf0 i = null;

    public go(rm rmVar, wp0 wp0Var) {
        this.f = rmVar;
        this.g = wp0Var;
    }

    @Override // x.vp
    public final kz a() {
        Application application;
        rm rmVar = this.f;
        Context applicationContext = rmVar.B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        kz kzVar = new kz();
        LinkedHashMap linkedHashMap = kzVar.a;
        if (application != null) {
            linkedHashMap.put(ek.h, application);
        }
        linkedHashMap.put(oo0.m, this);
        linkedHashMap.put(oo0.n, this);
        Bundle bundle = rmVar.k;
        if (bundle != null) {
            linkedHashMap.put(oo0.o, bundle);
        }
        return kzVar;
    }

    @Override // x.xf0
    public final uf0 b() {
        d();
        return this.i.b;
    }

    public final void c(bt btVar) {
        this.h.c0(btVar);
    }

    public final void d() {
        if (this.h == null) {
            this.h = new androidx.lifecycle.a(this);
            wf0 wf0VarL = vf0.l(this);
            this.i = wf0VarL;
            wf0VarL.a();
            oo0.A(this);
        }
    }

    @Override // x.xp0
    public final wp0 e() {
        d();
        return this.g;
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        d();
        return this.h;
    }
}
