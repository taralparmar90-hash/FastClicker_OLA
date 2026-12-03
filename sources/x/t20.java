package x;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t20 implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t20(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        switch (this.a) {
            case 0:
                io ioVar = (io) this.b;
                yn0.m(ioVar, "$onBackInvoked");
                ioVar.a();
                break;
            case 1:
                ((s4) this.b).C();
                break;
            default:
                ((Runnable) this.b).run();
                break;
        }
    }
}
