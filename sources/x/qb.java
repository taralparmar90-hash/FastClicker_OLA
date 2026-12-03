package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qb implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ zj b;

    public /* synthetic */ qb(zj zjVar, int i) {
        this.a = i;
        this.b = zjVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        zj zjVar = this.b;
        switch (i) {
            case 0:
                sb sbVar = (sb) zjVar;
                sbVar.t(sbVar.u());
                break;
            default:
                fi fiVar = (fi) zjVar;
                fiVar.l = z;
                fiVar.q();
                if (!z) {
                    fiVar.t(false);
                    fiVar.m = false;
                }
                break;
        }
    }
}
