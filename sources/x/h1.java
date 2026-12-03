package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends lm {
    public final /* synthetic */ int o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ View q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h1(View view, View view2, Object obj, int i) {
        super(view2);
        this.o = i;
        this.q = view;
        this.p = obj;
    }

    @Override // x.lm
    public final gh0 b() {
        switch (this.o) {
            case 0:
                e1 e1Var = ((i1) this.q).i.y;
                if (e1Var == null) {
                    return null;
                }
                return e1Var.a();
            default:
                return (q5) this.p;
        }
    }

    @Override // x.lm
    public final boolean c() {
        int i = this.o;
        View view = this.q;
        switch (i) {
            case 0:
                ((i1) view).i.o();
                break;
            default:
                t5 t5Var = (t5) view;
                if (!t5Var.getInternalPopup().a()) {
                    t5Var.k.e(t5Var.getTextDirection(), t5Var.getTextAlignment());
                }
                break;
        }
        return true;
    }

    @Override // x.lm
    public final boolean d() {
        switch (this.o) {
            case 0:
                k1 k1Var = ((i1) this.q).i;
                if (k1Var.A != null) {
                    return false;
                }
                k1Var.g();
                return true;
            default:
                super.d();
                return true;
        }
    }
}
