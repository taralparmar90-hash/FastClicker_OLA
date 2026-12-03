package x;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class tm extends va0 implements a30, g30, d30, e30, xp0, z20, b2, xf0, mn, dy {
    public final Context A;
    public final Handler B;
    public final jn C;
    public final /* synthetic */ um D;
    public final Activity z;

    public tm(r3 r3Var) {
        this.D = r3Var;
        Handler handler = new Handler();
        this.C = new jn();
        this.z = r3Var;
        this.A = r3Var;
        this.B = handler;
    }

    @Override // x.va0
    public final View Y(int i) {
        return this.D.findViewById(i);
    }

    @Override // x.xf0
    public final uf0 b() {
        return this.D.j.b;
    }

    @Override // x.va0
    public final boolean b0() {
        Window window = this.D.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // x.mn
    public final void d() {
        this.D.getClass();
    }

    @Override // x.xp0
    public final wp0 e() {
        return this.D.e();
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        return this.D.f49x;
    }

    public final void p0(cn cnVar) {
        this.D.j(cnVar);
    }

    public final void q0(ae aeVar) {
        this.D.k(aeVar);
    }

    public final void r0(zm zmVar) {
        this.D.m(zmVar);
    }

    public final void s0(zm zmVar) {
        this.D.n(zmVar);
    }

    public final void t0(zm zmVar) {
        this.D.o(zmVar);
    }

    public final void u0(cn cnVar) {
        z1 z1Var = this.D.h;
        ((CopyOnWriteArrayList) z1Var.h).remove(cnVar);
        th0.n(((Map) z1Var.i).remove(cnVar));
        ((Runnable) z1Var.g).run();
    }

    public final void v0(zm zmVar) {
        this.D.p.remove(zmVar);
    }

    public final void w0(zm zmVar) {
        this.D.s.remove(zmVar);
    }

    public final void x0(zm zmVar) {
        this.D.t.remove(zmVar);
    }

    public final void y0(zm zmVar) {
        this.D.q.remove(zmVar);
    }
}
