package x;

import android.app.AlertDialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jg0 implements View.OnClickListener {
    public final /* synthetic */ int f;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                AlertDialog alertDialog = og0.c;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                break;
            default:
                ng0 ng0Var = og0.a;
                break;
        }
    }
}
