package x;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class p00 {
    public final NotificationManager a;

    static {
        new HashSet();
    }

    public p00(Context context) {
        this.a = (NotificationManager) context.getSystemService("notification");
    }
}
