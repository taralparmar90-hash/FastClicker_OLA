package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class yp {
    public final ArrayList a = new ArrayList(20);

    public final void a(String str, String str2) {
        yn0.m(str, "name");
        yn0.m(str2, "value");
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(wi0.o0(str2).toString());
    }

    public final zp b() {
        return new zp((String[]) this.a.toArray(new String[0]));
    }

    public final void c(String str) {
        yn0.m(str, "name");
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            if (wi0.V(str, (String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }
}
