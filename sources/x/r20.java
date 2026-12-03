package x;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class r20 extends us implements to {
    public final /* synthetic */ int f;
    public final /* synthetic */ androidx.activity.b g;

    public r20(androidx.activity.b bVar, int i) {
        this.f = i;
        this.g = bVar;
    }

    @Override // x.to
    public final /* bridge */ /* synthetic */ Object b(Object obj) {
        rn0 rn0Var = rn0.a;
        switch (this.f) {
            case 0:
                c((w7) obj);
                break;
            default:
                c((w7) obj);
                break;
        }
        return rn0Var;
    }

    public final void c(w7 w7Var) {
        int i = this.f;
        Object obj = null;
        androidx.activity.b bVar = this.g;
        switch (i) {
            case 0:
                yn0.m(w7Var, "backEvent");
                x6 x6Var = bVar.b;
                x6Var.getClass();
                ListIterator listIterator = x6Var.listIterator(x6Var.h);
                while (listIterator.hasPrevious()) {
                    Object objPrevious = listIterator.previous();
                    if (((bn) objPrevious).a) {
                        obj = objPrevious;
                        bVar.c = (bn) obj;
                        break;
                    }
                }
                bVar.c = (bn) obj;
                break;
            default:
                yn0.m(w7Var, "backEvent");
                x6 x6Var2 = bVar.b;
                x6Var2.getClass();
                ListIterator listIterator2 = x6Var2.listIterator(x6Var2.h);
                while (listIterator2.hasPrevious()) {
                    Object objPrevious2 = listIterator2.previous();
                    if (((bn) objPrevious2).a) {
                        obj = objPrevious2;
                        break;
                    }
                }
                break;
        }
    }
}
