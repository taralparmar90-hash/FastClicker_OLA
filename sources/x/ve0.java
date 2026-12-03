package x;

import android.content.SharedPreferences;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class ve0 {
    public final Object a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final int k;

    public ve0(Object obj, SharedPreferences sharedPreferences, boolean z) {
        this.j = z;
        this.a = obj;
        SystemClock.uptimeMillis();
        this.c = sharedPreferences.getString("userId", "");
        this.d = sharedPreferences.getString("planId", "");
        this.e = sharedPreferences.getString("deviceId", "");
        this.f = sharedPreferences.getString("planCategory", "");
        this.g = sharedPreferences.getString("planPlatforms", "");
        this.b = sharedPreferences.getLong("planExpiry", 0L);
        this.i = sharedPreferences.getBoolean("isTrial", false);
        this.h = sharedPreferences.getString("trialMode", "");
        this.k = sharedPreferences.getInt("trialRidesLeft", 0);
    }
}
