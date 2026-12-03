package x;

import android.app.Dialog;
import android.content.DialogInterface;
import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class wg implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ wg(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                yg ygVar = (yg) obj;
                Dialog dialog = ygVar.j0;
                if (dialog != null) {
                    ygVar.onDismiss(dialog);
                }
                break;
            default:
                try {
                    if (((MediaPlayer[]) obj)[0] != null) {
                        ((MediaPlayer[]) obj)[0].release();
                        ((MediaPlayer[]) obj)[0] = null;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }
}
