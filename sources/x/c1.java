package x;

import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends lm {
    public final /* synthetic */ ActionMenuItemView o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.o = actionMenuItemView;
    }

    @Override // x.lm
    public final gh0 b() {
        e1 e1Var;
        d1 d1Var = this.o.r;
        if (d1Var == null || (e1Var = ((f1) d1Var).a.z) == null) {
            return null;
        }
        return e1Var.a();
    }

    @Override // x.lm
    public final boolean c() {
        gh0 gh0VarB;
        ActionMenuItemView actionMenuItemView = this.o;
        zx zxVar = actionMenuItemView.p;
        return zxVar != null && zxVar.b(actionMenuItemView.m) && (gh0VarB = b()) != null && gh0VarB.a();
    }
}
