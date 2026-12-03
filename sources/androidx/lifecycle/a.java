package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import x.bt;
import x.ct;
import x.eq;
import x.ft;
import x.gt;
import x.hf0;
import x.ht;
import x.if0;
import x.jf0;
import x.jt;
import x.kp;
import x.kt;
import x.sk;
import x.th0;
import x.v6;
import x.yf;
import x.yn0;
import x.zs;

/* JADX INFO: loaded from: classes.dex */
public final class a extends eq {
    public final boolean o;
    public sk p;
    public ct q;
    public final WeakReference r;
    public int s;
    public boolean t;
    public boolean u;
    public final ArrayList v;

    public a(ht htVar) {
        yn0.m(htVar, "provider");
        new AtomicReference();
        this.o = true;
        this.p = new sk();
        this.q = ct.g;
        this.v = new ArrayList();
        this.r = new WeakReference(htVar);
    }

    @Override // x.eq
    public final void K(gt gtVar) {
        yn0.m(gtVar, "observer");
        b0("removeObserver");
        this.p.b(gtVar);
    }

    public final ct a0(gt gtVar) {
        jt jtVar;
        HashMap map = this.p.j;
        if0 if0Var = map.containsKey(gtVar) ? ((if0) map.get(gtVar)).d : null;
        ct ctVar = (if0Var == null || (jtVar = (jt) if0Var.b) == null) ? null : jtVar.a;
        ArrayList arrayList = this.v;
        ct ctVar2 = arrayList.isEmpty() ^ true ? (ct) arrayList.get(arrayList.size() - 1) : null;
        ct ctVar3 = this.q;
        yn0.m(ctVar3, "state1");
        if (ctVar == null || ctVar.compareTo(ctVar3) >= 0) {
            ctVar = ctVar3;
        }
        return (ctVar2 == null || ctVar2.compareTo(ctVar) >= 0) ? ctVar : ctVar2;
    }

    @Override // x.eq
    public final void b(gt gtVar) {
        ft reflectiveGenericLifecycleObserver;
        ht htVar;
        yn0.m(gtVar, "observer");
        b0("addObserver");
        ct ctVar = this.q;
        ct ctVar2 = ct.f;
        if (ctVar != ctVar2) {
            ctVar2 = ct.g;
        }
        jt jtVar = new jt();
        HashMap map = kt.a;
        boolean z = gtVar instanceof ft;
        boolean z2 = gtVar instanceof yf;
        if (z && z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((yf) gtVar, (ft) gtVar);
        } else if (z2) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((yf) gtVar, null);
        } else if (z) {
            reflectiveGenericLifecycleObserver = (ft) gtVar;
        } else {
            Class<?> cls = gtVar.getClass();
            if (kt.b(cls) == 2) {
                Object obj = kt.b.get(cls);
                yn0.j(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    kt.a((Constructor) list.get(0), gtVar);
                    throw null;
                }
                int size = list.size();
                kp[] kpVarArr = new kp[size];
                if (size > 0) {
                    kt.a((Constructor) list.get(0), gtVar);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(kpVarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(gtVar);
            }
        }
        jtVar.b = reflectiveGenericLifecycleObserver;
        jtVar.a = ctVar2;
        if (((jt) this.p.c(gtVar, jtVar)) == null && (htVar = (ht) this.r.get()) != null) {
            boolean z3 = this.s != 0 || this.t;
            ct ctVarA0 = a0(gtVar);
            this.s++;
            while (jtVar.a.compareTo(ctVarA0) < 0 && this.p.j.containsKey(gtVar)) {
                this.v.add(jtVar.a);
                zs zsVar = bt.Companion;
                ct ctVar3 = jtVar.a;
                zsVar.getClass();
                bt btVarA = zs.a(ctVar3);
                if (btVarA == null) {
                    throw new IllegalStateException("no event up from " + jtVar.a);
                }
                jtVar.a(htVar, btVarA);
                ArrayList arrayList = this.v;
                arrayList.remove(arrayList.size() - 1);
                ctVarA0 = a0(gtVar);
            }
            if (!z3) {
                f0();
            }
            this.s--;
        }
    }

    public final void b0(String str) {
        if (this.o && !v6.w1().v.w1()) {
            throw new IllegalStateException(th0.i("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void c0(bt btVar) {
        yn0.m(btVar, "event");
        b0("handleLifecycleEvent");
        d0(btVar.a());
    }

    public final void d0(ct ctVar) {
        ct ctVar2 = this.q;
        if (ctVar2 == ctVar) {
            return;
        }
        ct ctVar3 = ct.g;
        ct ctVar4 = ct.f;
        if (ctVar2 == ctVar3 && ctVar == ctVar4) {
            throw new IllegalStateException(("no event down from " + this.q + " in component " + this.r.get()).toString());
        }
        this.q = ctVar;
        if (this.t || this.s != 0) {
            this.u = true;
            return;
        }
        this.t = true;
        f0();
        this.t = false;
        if (this.q == ctVar4) {
            this.p = new sk();
        }
    }

    public final void e0() {
        ct ctVar = ct.h;
        b0("setCurrentState");
        d0(ctVar);
    }

    public final void f0() {
        bt btVar;
        ht htVar = (ht) this.r.get();
        if (htVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            sk skVar = this.p;
            if (skVar.i != 0) {
                if0 if0Var = skVar.f;
                yn0.j(if0Var);
                ct ctVar = ((jt) if0Var.b).a;
                if0 if0Var2 = this.p.g;
                yn0.j(if0Var2);
                ct ctVar2 = ((jt) if0Var2.b).a;
                if (ctVar == ctVar2 && this.q == ctVar2) {
                    break;
                }
                this.u = false;
                ct ctVar3 = this.q;
                if0 if0Var3 = this.p.f;
                yn0.j(if0Var3);
                if (ctVar3.compareTo(((jt) if0Var3.b).a) < 0) {
                    sk skVar2 = this.p;
                    hf0 hf0Var = new hf0(skVar2.g, skVar2.f, 1);
                    skVar2.h.put(hf0Var, Boolean.FALSE);
                    while (hf0Var.hasNext() && !this.u) {
                        Map.Entry entry = (Map.Entry) hf0Var.next();
                        yn0.l(entry, "next()");
                        gt gtVar = (gt) entry.getKey();
                        jt jtVar = (jt) entry.getValue();
                        while (jtVar.a.compareTo(this.q) > 0 && !this.u && this.p.j.containsKey(gtVar)) {
                            zs zsVar = bt.Companion;
                            ct ctVar4 = jtVar.a;
                            zsVar.getClass();
                            yn0.m(ctVar4, "state");
                            int iOrdinal = ctVar4.ordinal();
                            if (iOrdinal == 2) {
                                btVar = bt.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                btVar = iOrdinal != 4 ? null : bt.ON_PAUSE;
                            } else {
                                btVar = bt.ON_STOP;
                            }
                            if (btVar == null) {
                                throw new IllegalStateException("no event down from " + jtVar.a);
                            }
                            this.v.add(btVar.a());
                            jtVar.a(htVar, btVar);
                            ArrayList arrayList = this.v;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                if0 if0Var4 = this.p.g;
                if (!this.u && if0Var4 != null && this.q.compareTo(((jt) if0Var4.b).a) > 0) {
                    sk skVar3 = this.p;
                    skVar3.getClass();
                    jf0 jf0Var = new jf0(skVar3);
                    skVar3.h.put(jf0Var, Boolean.FALSE);
                    while (jf0Var.hasNext() && !this.u) {
                        Map.Entry entry2 = (Map.Entry) jf0Var.next();
                        gt gtVar2 = (gt) entry2.getKey();
                        jt jtVar2 = (jt) entry2.getValue();
                        while (jtVar2.a.compareTo(this.q) < 0 && !this.u && this.p.j.containsKey(gtVar2)) {
                            this.v.add(jtVar2.a);
                            zs zsVar2 = bt.Companion;
                            ct ctVar5 = jtVar2.a;
                            zsVar2.getClass();
                            bt btVarA = zs.a(ctVar5);
                            if (btVarA == null) {
                                throw new IllegalStateException("no event up from " + jtVar2.a);
                            }
                            jtVar2.a(htVar, btVarA);
                            ArrayList arrayList2 = this.v;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.u = false;
    }
}
