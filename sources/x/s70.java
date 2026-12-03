package x;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s70 implements se0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ a80 g;
    public final /* synthetic */ long h;
    public final /* synthetic */ Rect i;
    public final /* synthetic */ we0 j;

    public /* synthetic */ s70(long j, Rect rect, a80 a80Var, we0 we0Var) {
        this.f = 0;
        this.g = a80Var;
        this.h = j;
        this.j = we0Var;
        this.i = rect;
    }

    @Override // x.se0
    public final boolean a() {
        switch (this.f) {
            case 0:
                a80 a80Var = this.g;
                long j = this.h;
                we0 we0Var = this.j;
                Rect rect = this.i;
                if (j == a80Var.n.get()) {
                    return (a80Var.c == null || a80Var.c == we0Var) && a80Var.y(rect, we0Var);
                }
                return false;
            case 1:
                a80 a80Var2 = this.g;
                long j2 = this.h;
                Rect rect2 = this.i;
                we0 we0Var2 = this.j;
                if (j2 != a80Var2.n.get()) {
                    return false;
                }
                if (a80Var2.c == null || a80Var2.c == we0Var2) {
                    return a80Var2.y(rect2, we0Var2);
                }
                return false;
            default:
                a80 a80Var3 = this.g;
                long j3 = this.h;
                Rect rect3 = this.i;
                we0 we0Var3 = this.j;
                if (j3 != a80Var3.n.get()) {
                    return false;
                }
                if (a80Var3.c == null || a80Var3.c == we0Var3) {
                    return a80Var3.y(rect3, we0Var3);
                }
                return false;
        }
    }

    public /* synthetic */ s70(a80 a80Var, long j, Rect rect, we0 we0Var, int i) {
        this.f = i;
        this.g = a80Var;
        this.h = j;
        this.i = rect;
        this.j = we0Var;
    }
}
