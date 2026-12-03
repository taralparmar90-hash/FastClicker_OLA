package x;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class lr0 {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                lr0 lr0Var = (lr0) arrayList.get(i);
                if (this.e == lr0Var.b) {
                    c(this.c, lr0Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(st stVar, int i) {
        int iN;
        hd hdVar;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        yd ydVar = (yd) ((xd) arrayList.get(0)).T;
        stVar.t();
        ydVar.c(stVar, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((xd) arrayList.get(i2)).c(stVar, false);
        }
        if (i == 0 && ydVar.z0 > 0) {
            vt.d(ydVar, stVar, arrayList, 0);
        }
        if (i == 1 && ydVar.A0 > 0) {
            vt.d(ydVar, stVar, arrayList, 1);
        }
        try {
            stVar.p();
        } catch (Exception e) {
            System.err.println(e.toString() + "\n" + Arrays.toString(e.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            xd xdVar = (xd) arrayList.get(i3);
            hp hpVar = new hp();
            hpVar.d = new WeakReference(xdVar);
            hpVar.a = st.n(xdVar.I);
            hpVar.b = st.n(xdVar.J);
            st.n(xdVar.K);
            hpVar.c = st.n(xdVar.L);
            st.n(xdVar.M);
            this.d.add(hpVar);
        }
        if (i == 0) {
            iN = st.n(ydVar.I);
            hdVar = ydVar.K;
        } else {
            iN = st.n(ydVar.J);
            hdVar = ydVar.L;
        }
        int iN2 = st.n(hdVar);
        stVar.t();
        return iN2 - iN;
    }

    public final void c(int i, lr0 lr0Var) {
        for (xd xdVar : this.a) {
            ArrayList arrayList = lr0Var.a;
            if (!arrayList.contains(xdVar)) {
                arrayList.add(xdVar);
            }
            int i2 = lr0Var.b;
            if (i == 0) {
                xdVar.n0 = i2;
            } else {
                xdVar.o0 = i2;
            }
        }
        this.e = lr0Var.b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        if (i == 0) {
            str = "Horizontal";
        } else if (i == 1) {
            str = "Vertical";
        } else {
            str = i == 2 ? "Both" : "Unknown";
        }
        sb.append(str);
        sb.append(" [");
        sb.append(this.b);
        sb.append("] <");
        String string = sb.toString();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            string = string + " " + ((xd) it.next()).h0;
        }
        return th0.h(string, " >");
    }
}
