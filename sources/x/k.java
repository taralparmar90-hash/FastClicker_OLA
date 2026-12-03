package x;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends AbstractList implements List {
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        x6 x6Var = (x6) this;
        vf0.h(i, x6Var.h);
        if (i == oo0.Q(x6Var)) {
            return x6Var.removeLast();
        }
        if (i == 0) {
            return x6Var.removeFirst();
        }
        int iD = x6Var.d(x6Var.f + i);
        Object[] objArr = x6Var.g;
        Object obj = objArr[iD];
        if (i < (x6Var.h >> 1)) {
            int i2 = x6Var.f;
            if (iD >= i2) {
                i7.z1(objArr, objArr, i2 + 1, i2, iD);
            } else {
                i7.z1(objArr, objArr, 1, 0, iD);
                Object[] objArr2 = x6Var.g;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = x6Var.f;
                i7.z1(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = x6Var.g;
            int i4 = x6Var.f;
            objArr3[i4] = null;
            x6Var.f = x6Var.c(i4);
        } else {
            int iD2 = x6Var.d(oo0.Q(x6Var) + x6Var.f);
            Object[] objArr4 = x6Var.g;
            int i5 = iD + 1;
            if (iD <= iD2) {
                i7.z1(objArr4, objArr4, iD, i5, iD2 + 1);
            } else {
                i7.z1(objArr4, objArr4, iD, i5, objArr4.length);
                Object[] objArr5 = x6Var.g;
                objArr5[objArr5.length - 1] = objArr5[0];
                i7.z1(objArr5, objArr5, 0, 1, iD2 + 1);
            }
            x6Var.g[iD2] = null;
        }
        x6Var.h--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((x6) this).h;
    }
}
