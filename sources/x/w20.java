package x;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final class w20 {
    public static final w20 a = new w20();

    public final OnBackInvokedCallback a(to toVar, to toVar2, io ioVar, io ioVar2) {
        yn0.m(toVar, "onBackStarted");
        yn0.m(toVar2, "onBackProgressed");
        yn0.m(ioVar, "onBackInvoked");
        yn0.m(ioVar2, "onBackCancelled");
        return new v20(toVar, toVar2, ioVar, ioVar2);
    }
}
