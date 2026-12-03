package x;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class vg implements DialogInterface.OnCancelListener {
    public final /* synthetic */ yg f;

    public vg(yg ygVar) {
        this.f = ygVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        yg ygVar = this.f;
        Dialog dialog = ygVar.j0;
        if (dialog != null) {
            ygVar.onCancel(dialog);
        }
    }
}
