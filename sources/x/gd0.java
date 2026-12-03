package x;

import android.content.ContextWrapper;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd0 implements Runnable {
    public final /* synthetic */ int f = 2;
    public final /* synthetic */ ContextWrapper g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ int j;

    public /* synthetic */ gd0(int i, MainActivity mainActivity, String str, String str2) {
        this.g = mainActivity;
        this.j = i;
        this.h = str;
        this.i = str2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x06ca */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 1776
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.gd0.run():void");
    }

    public /* synthetic */ gd0(RideAutoAcceptService rideAutoAcceptService, String str, we0 we0Var, int i) {
        this.g = rideAutoAcceptService;
        this.h = str;
        this.i = we0Var;
        this.j = i;
    }

    public /* synthetic */ gd0(RideAutoAcceptService rideAutoAcceptService, we0 we0Var, String str, int i) {
        this.g = rideAutoAcceptService;
        this.i = we0Var;
        this.h = str;
        this.j = i;
    }
}
