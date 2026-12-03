package x;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r60 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Dialog g;

    public /* synthetic */ r60(Dialog dialog, int i) {
        this.f = i;
        this.g = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Dialog dialog = this.g;
        switch (i) {
            case 0:
                dialog.dismiss();
                break;
            case 1:
                dialog.dismiss();
                break;
            default:
                dialog.dismiss();
                break;
        }
    }
}
