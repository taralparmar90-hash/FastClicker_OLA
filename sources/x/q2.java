package x;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes.dex */
public final class q2 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q2(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message messageObtain = null;
        messageObtain = null;
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                v2 v2Var = (v2) obj;
                if (view != v2Var.j || (message = v2Var.l) == null) {
                    if (view == v2Var.n) {
                        v2Var.getClass();
                    }
                    if (view == v2Var.o) {
                        v2Var.getClass();
                    }
                } else {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                v2Var.D.obtainMessage(1, v2Var.b).sendToTarget();
                break;
            case 1:
                dl0 dl0Var = ((Toolbar) obj).Q;
                fy fyVar = dl0Var != null ? dl0Var.g : null;
                if (fyVar != null) {
                    fyVar.collapseActionView();
                }
                break;
            case 2:
                lx lxVar = (lx) obj;
                int i2 = lxVar.c0;
                if (i2 == 2) {
                    lxVar.G(1);
                } else if (i2 == 1) {
                    lxVar.G(2);
                }
                break;
            default:
                fy itemData = ((qz) view).getItemData();
                sz szVar = (sz) obj;
                if (!szVar.J.q(itemData, szVar.I, 0)) {
                    itemData.setChecked(true);
                }
                break;
        }
    }
}
