package x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zp implements Iterable {
    public final String[] f;

    public zp(String[] strArr) {
        this.f = strArr;
    }

    public final String a(String str) {
        yn0.m(str, "name");
        String[] strArr = this.f;
        int length = strArr.length - 2;
        int iS = oo0.S(length, 0, -2);
        if (iS <= length) {
            while (!wi0.V(str, strArr[length])) {
                if (length != iS) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String b(int i) {
        return this.f[i * 2];
    }

    public final yp c() {
        yp ypVar = new yp();
        ArrayList arrayList = ypVar.a;
        yn0.m(arrayList, "<this>");
        String[] strArr = this.f;
        yn0.m(strArr, "elements");
        List listAsList = Arrays.asList(strArr);
        yn0.l(listAsList, "asList(this)");
        arrayList.addAll(listAsList);
        return ypVar;
    }

    public final String d(int i) {
        return this.f[(i * 2) + 1];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zp) {
            if (Arrays.equals(this.f, ((zp) obj).f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        u30[] u30VarArr = new u30[size];
        for (int i = 0; i < size; i++) {
            u30VarArr[i] = new u30(b(i), d(i));
        }
        return new i(u30VarArr);
    }

    public final int size() {
        return this.f.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strB = b(i);
            String strD = d(i);
            sb.append(strB);
            sb.append(": ");
            if (wn0.p(strB)) {
                strD = "██";
            }
            sb.append(strD);
            sb.append("\n");
        }
        String string = sb.toString();
        yn0.l(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
