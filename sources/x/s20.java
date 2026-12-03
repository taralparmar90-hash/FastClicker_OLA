package x;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class s20 extends us implements io {
    public final /* synthetic */ int f;
    public final /* synthetic */ androidx.activity.b g;

    public s20(androidx.activity.b bVar, int i) {
        this.f = i;
        this.g = bVar;
    }

    @Override // x.io
    public final /* bridge */ /* synthetic */ Object a() {
        rn0 rn0Var = rn0.a;
        switch (this.f) {
            case 0:
                c();
                break;
            case 1:
                c();
                break;
            default:
                c();
                break;
        }
        return rn0Var;
    }

    public final void c() {
        Object objPrevious;
        int i = this.f;
        androidx.activity.b bVar = this.g;
        switch (i) {
            case 0:
                bVar.b();
                break;
            case 1:
                x6 x6Var = bVar.b;
                x6Var.getClass();
                ListIterator listIterator = x6Var.listIterator(x6Var.h);
                while (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((bn) objPrevious).a) {
                        bVar.c = null;
                        break;
                    }
                }
                objPrevious = null;
                bVar.c = null;
                break;
            default:
                bVar.b();
                break;
        }
    }
}
