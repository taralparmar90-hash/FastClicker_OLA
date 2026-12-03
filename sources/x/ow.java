package x;

import android.content.DialogInterface;
import android.os.Handler;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ow implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ow(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                ((MainActivity) obj).h2();
                break;
            default:
                ng0 ng0Var = og0.a;
                ((Handler) obj).removeCallbacksAndMessages(null);
                og0.c = null;
                break;
        }
    }
}
