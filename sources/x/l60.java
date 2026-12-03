package x;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: loaded from: classes.dex */
public final class l60 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ l60(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                Context context = this.b;
                wt.a(context, "Wi-Fi available");
                v50.F(context, true);
                break;
            default:
                String[] strArr = v50.a;
                if (!hf.c) {
                    wt.a(this.b, "network changed: trying Power Link again");
                    v50.F(this.b, true);
                    break;
                }
                break;
        }
    }
}
