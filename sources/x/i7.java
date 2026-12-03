package x;

import java.util.ArrayList;
import java.util.Collection;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class i7 extends oo0 {
    public static /* synthetic */ void A1(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        z1(objArr, objArr2, 0, i, i2);
    }

    public static ArrayList B1(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static char C1(char[] cArr) {
        yn0.m(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static int w1(Iterable iterable) {
        yn0.m(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }

    public static void x1(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        yn0.m(bArr, "<this>");
        yn0.m(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void y1(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        yn0.m(iArr, "<this>");
        yn0.m(iArr2, "destination");
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
    }

    public static void z1(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        yn0.m(objArr, "<this>");
        yn0.m(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }
}
