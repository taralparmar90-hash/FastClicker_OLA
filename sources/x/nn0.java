package x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class nn0 extends ArrayList {
    public final HashSet f = new HashSet();

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        fn0 fn0Var = (fn0) obj;
        if (fn0Var == null) {
            return false;
        }
        String str = fn0Var.a;
        if (str.isEmpty() || (i2 = fn0Var.d) <= (i = fn0Var.b) || (i4 = fn0Var.e) <= (i3 = fn0Var.c)) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.toLowerCase(Locale.ROOT));
        sb.append("|");
        sb.append(i);
        sb.append("|");
        sb.append(i3);
        sb.append("|");
        sb.append(i2);
        sb.append("|");
        sb.append(i4);
        return this.f.add(sb.toString()) && super.add(fn0Var);
    }
}
