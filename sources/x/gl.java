package x;

import android.widget.CompoundButton;
import android.widget.TextView;
import com.fastclicker.IFastInput;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gl implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gl(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                pc pcVar = (pc) obj;
                pcVar.getClass();
                try {
                    Object obj2 = pcVar.g;
                    oo0.q1(((ml) obj2).a, ((ml) obj2).b, true);
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                int i2 = MainActivity.Q3;
                ((CompoundButton) obj).setChecked(false);
                break;
            case 2:
                ((p20) obj).b();
                break;
            case LinkWire.F_EXIT /* 3 */:
                try {
                    ((IFastInput) obj).ping();
                } catch (Throwable unused2) {
                    return;
                }
                break;
            case LinkWire.F_ERROR /* 4 */:
            default:
                ((TextView) obj).animate().rotation(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                ((m40) obj).s();
                break;
            case LinkWire.F_DESTROY /* 6 */:
                RideAutoAcceptService rideAutoAcceptService = ((be0) obj).g;
                o6.C(rideAutoAcceptService, rideAutoAcceptService.g);
                break;
        }
    }
}
