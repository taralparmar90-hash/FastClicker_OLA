package x;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class qg implements og {
    public final mr0 d;
    public int f;
    public int g;
    public mr0 a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public bh i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public qg(mr0 mr0Var) {
        this.d = mr0Var;
    }

    @Override // x.og
    public final void a(og ogVar) {
        ArrayList<qg> arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((qg) it.next()).j) {
                return;
            }
        }
        this.c = true;
        mr0 mr0Var = this.a;
        if (mr0Var != null) {
            mr0Var.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        qg qgVar = null;
        int i = 0;
        for (qg qgVar2 : arrayList) {
            if (!(qgVar2 instanceof bh)) {
                i++;
                qgVar = qgVar2;
            }
        }
        if (qgVar != null && i == 1 && qgVar.j) {
            bh bhVar = this.i;
            if (bhVar != null) {
                if (!bhVar.j) {
                    return;
                } else {
                    this.f = this.h * bhVar.g;
                }
            }
            d(qgVar.g + this.f);
        }
        mr0 mr0Var2 = this.a;
        if (mr0Var2 != null) {
            mr0Var2.a(this);
        }
    }

    public final void b(og ogVar) {
        this.k.add(ogVar);
        if (this.j) {
            ogVar.a(ogVar);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (og ogVar : this.k) {
            ogVar.a(ogVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        sb.append(th0.v(this.e));
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
