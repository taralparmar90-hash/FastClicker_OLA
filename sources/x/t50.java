package x;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class t50 implements u40 {
    public final /* synthetic */ Context a;

    public t50(Context context) {
        this.a = context;
    }

    @Override // x.u40
    public final void a() {
        new Thread(new fh(5, this), "fc-link-lost").start();
    }
}
