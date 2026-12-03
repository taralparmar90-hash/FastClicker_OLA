package x;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class r2 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ r2(Object obj, int i, Object obj2) {
        this.f = i;
        this.h = obj;
        this.g = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.f;
        Object obj = this.h;
        switch (i2) {
            case 0:
                s2 s2Var = (s2) obj;
                DialogInterface.OnClickListener onClickListener = s2Var.k;
                v2 v2Var = (v2) this.g;
                onClickListener.onClick(v2Var.b, i);
                if (!s2Var.m) {
                    v2Var.b.dismiss();
                }
                break;
            default:
                q5 q5Var = (q5) obj;
                q5Var.L.setSelection(i);
                t5 t5Var = q5Var.L;
                if (t5Var.getOnItemClickListener() != null) {
                    t5Var.performItemClick(view, i, q5Var.I.getItemId(i));
                }
                q5Var.dismiss();
                break;
        }
    }
}
