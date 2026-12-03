package x;

import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bi0 {
    public int a;
    public int b;
    public final rm c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final androidx.fragment.app.a h;

    public bi0(int i, int i2, androidx.fragment.app.a aVar, ea eaVar) {
        rm rmVar = aVar.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = rmVar;
        eaVar.a(new vs(25, this));
        this.h = aVar;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.e.isEmpty()) {
            b();
            return;
        }
        for (ea eaVar : new ArrayList(this.e)) {
            synchronized (eaVar) {
                try {
                    if (!eaVar.a) {
                        eaVar.a = true;
                        eaVar.c = true;
                        da daVar = eaVar.b;
                        if (daVar != null) {
                            try {
                                daVar.p();
                            } catch (Throwable th) {
                                synchronized (eaVar) {
                                    eaVar.c = false;
                                    eaVar.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (eaVar) {
                            eaVar.c = false;
                            eaVar.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            this.g = true;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        int i3 = i2 - 1;
        rm rmVar = this.c;
        if (i3 == 0) {
            if (this.a != 1) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(rmVar);
                }
                this.a = i;
                return;
            }
            return;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(rmVar);
            }
            this.a = 1;
            this.b = 3;
            return;
        }
        if (this.a == 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Objects.toString(rmVar);
            }
            this.a = 2;
            this.b = 2;
        }
    }

    public final void d() {
        int i = this.b;
        androidx.fragment.app.a aVar = this.h;
        if (i != 2) {
            if (i == 3) {
                rm rmVar = aVar.c;
                View viewC = rmVar.C();
                if (Log.isLoggable("FragmentManager", 2)) {
                    Objects.toString(viewC.findFocus());
                    viewC.toString();
                    rmVar.toString();
                }
                viewC.clearFocus();
                return;
            }
            return;
        }
        rm rmVar2 = aVar.c;
        View viewFindFocus = rmVar2.J.findFocus();
        if (viewFindFocus != null) {
            rmVar2.d().m = viewFindFocus;
            if (Log.isLoggable("FragmentManager", 2)) {
                viewFindFocus.toString();
                rmVar2.toString();
            }
        }
        View viewC2 = this.c.C();
        if (viewC2.getParent() == null) {
            aVar.b();
            viewC2.setAlpha(0.0f);
        }
        if (viewC2.getAlpha() == 0.0f && viewC2.getVisibility() == 0) {
            viewC2.setVisibility(4);
        }
        pm pmVar = rmVar2.M;
        viewC2.setAlpha(pmVar == null ? 1.0f : pmVar.l);
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + th0.B(this.a) + "} {mLifecycleImpact = " + th0.A(this.b) + "} {mFragment = " + this.c + "}";
    }
}
