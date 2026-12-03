package x;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class k00 {
    public final Context a;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public int h;
    public l00 j;
    public String k;
    public Bundle l;
    public final String o;
    public final boolean p;
    public final Notification q;
    public boolean r;
    public final ArrayList s;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final boolean i = true;
    public int m = 0;
    public int n = 0;

    public k00(Context context, String str) {
        Notification notification = new Notification();
        this.q = notification;
        this.a = context;
        this.o = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.h = 0;
        this.s = new ArrayList();
        this.p = true;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, String str, PendingIntent pendingIntent) {
        this.b.add(new h00(i == 0 ? null : IconCompat.b(i), str, pendingIntent, new Bundle(), null, null, true, 0, true, false, false));
    }

    public final Notification b() {
        Notification notificationBuild;
        Bundle bundle;
        o00 o00Var = new o00(this);
        k00 k00Var = o00Var.b;
        l00 l00Var = k00Var.j;
        Notification.Builder builder = o00Var.a;
        if (l00Var != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(((i00) l00Var).b);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            notificationBuild = builder.build();
        } else {
            Notification notificationBuild2 = builder.build();
            int i = o00Var.d;
            if (i != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && i == 2) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && i == 1) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
            }
            notificationBuild = notificationBuild2;
        }
        if (l00Var != null) {
            k00Var.j.getClass();
        }
        if (l00Var != null && (bundle = notificationBuild.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "x.i00");
        }
        return notificationBuild;
    }

    public final void d(int i, boolean z) {
        int i2;
        Notification notification = this.q;
        if (z) {
            i2 = i | notification.flags;
        } else {
            i2 = (~i) & notification.flags;
        }
        notification.flags = i2;
    }

    public final void e(i00 i00Var) {
        if (this.j != i00Var) {
            this.j = i00Var;
            if (i00Var.a != this) {
                i00Var.a = this;
                e(i00Var);
            }
        }
    }
}
