package x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class fc extends dc {
    public static boolean E1(Iterable iterable, Object obj) {
        int iIndexOf;
        yn0.m(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            int i = 0;
            for (Object obj2 : iterable) {
                if (i < 0) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                if (yn0.d(obj, obj2)) {
                    iIndexOf = i;
                } else {
                    i++;
                }
            }
            return false;
        }
        iIndexOf = ((List) iterable).indexOf(obj);
        return iIndexOf >= 0;
    }

    public static final void F1(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, to toVar) {
        yn0.m(iterable, "<this>");
        yn0.m(charSequence, "separator");
        yn0.m(charSequence2, "prefix");
        yn0.m(charSequence3, "postfix");
        yn0.m(charSequence4, "truncated");
        sb.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                sb.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            } else {
                vt.c(sb, obj, toVar);
            }
        }
        if (i >= 0 && i2 > i) {
            sb.append(charSequence4);
        }
        sb.append(charSequence3);
    }

    public static List G1(List list) {
        yn0.m(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new ArrayList(list) : oo0.w0(list.get(0));
        }
        return qj.f;
    }
}
