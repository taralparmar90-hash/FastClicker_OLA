package x;

import android.content.Context;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class u50 implements v40 {
    public final /* synthetic */ Context a;

    public u50(Context context) {
        this.a = context;
    }

    @Override // x.v40
    public final void a() {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Context context = this.a;
        StringBuilder sb = new StringBuilder("power link connected");
        if (v50.h > 0) {
            str = " again, " + ((jElapsedRealtime - v50.h) / 1000) + " s after it dropped";
        } else {
            str = "";
        }
        sb.append(str);
        wt.a(context, sb.toString());
        v50.g = jElapsedRealtime;
        v50.h = 0L;
        v50.B = 0L;
        v50.F(this.a, false);
    }
}
