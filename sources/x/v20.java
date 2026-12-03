package x;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: loaded from: classes.dex */
public final class v20 implements OnBackAnimationCallback {
    public final /* synthetic */ to a;
    public final /* synthetic */ to b;
    public final /* synthetic */ io c;
    public final /* synthetic */ io d;

    public v20(to toVar, to toVar2, io ioVar, io ioVar2) {
        this.a = toVar;
        this.b = toVar2;
        this.c = ioVar;
        this.d = ioVar2;
    }

    public final void onBackCancelled() {
        this.d.a();
    }

    public final void onBackInvoked() {
        this.c.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        this.b.b(new w7(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        this.a.b(new w7(backEvent));
    }
}
