package x;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a60 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Dialog g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ a60(Dialog dialog, pw pwVar, int i) {
        this.f = i;
        this.g = dialog;
        this.h = pwVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Runnable runnable = this.h;
        Dialog dialog = this.g;
        switch (i) {
            case 0:
                dialog.dismiss();
                if (runnable != null) {
                    runnable.run();
                }
                break;
            default:
                dialog.dismiss();
                if (runnable != null) {
                    runnable.run();
                }
                break;
        }
    }
}
