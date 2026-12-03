package x;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.RideAutoAcceptService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final Object a = new Object();

    public static boolean a(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            if (KeepaliveReceiver.a(applicationContext)) {
                return true;
            }
            if (applicationContext.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                return false;
            }
            String strFlattenToString = new ComponentName(applicationContext, (Class<?>) RideAutoAcceptService.class).flattenToString();
            String string = Settings.Secure.getString(applicationContext.getContentResolver(), "enabled_accessibility_services");
            if (!TextUtils.isEmpty(string) && !"null".equals(string)) {
                strFlattenToString = string + ":" + strFlattenToString;
            }
            Settings.Secure.putString(applicationContext.getContentResolver(), "enabled_accessibility_services", strFlattenToString);
            Settings.Secure.putInt(applicationContext.getContentResolver(), "accessibility_enabled", 1);
            return true;
        } catch (SecurityException e) {
            e.getMessage();
            return false;
        } catch (RuntimeException e2) {
            e2.getMessage();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0146 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #0 {all -> 0x0151, blocks: (B:70:0x0140, B:72:0x0146), top: B:80:0x0140 }] */
    public static boolean b(Context context, long j) {
        ComponentName componentNameUnflattenFromString;
        Context applicationContext = context.getApplicationContext();
        if (RideAutoAcceptService.O4 != null) {
            applicationContext.getSharedPreferences("fc_prefs", 0).edit().remove("a11yDeadSinceElapsed").apply();
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("fc_prefs", 0);
        long j2 = sharedPreferences.getLong("a11yDeadSinceElapsed", 0L);
        if (j2 <= 0 || j2 > jElapsedRealtime) {
            sharedPreferences.edit().putLong("a11yDeadSinceElapsed", jElapsedRealtime).apply();
            if (j > 0) {
                return true;
            }
            j2 = jElapsedRealtime;
        }
        if (jElapsedRealtime - j2 < j) {
            return true;
        }
        synchronized (a) {
            try {
                long j3 = sharedPreferences.getLong("a11yLastRebindElapsed", 0L);
                if (j3 > 0 && j3 <= jElapsedRealtime && jElapsedRealtime - j3 < 60000) {
                    return true;
                }
                sharedPreferences.edit().putLong("a11yLastRebindElapsed", jElapsedRealtime).apply();
                KeepaliveReceiver.a(applicationContext);
                if (applicationContext.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0) {
                    try {
                        String strFlattenToString = new ComponentName(applicationContext, (Class<?>) RideAutoAcceptService.class).flattenToString();
                        String string = Settings.Secure.getString(applicationContext.getContentResolver(), "enabled_accessibility_services");
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(string)) {
                            for (String str : string.split(":")) {
                                String strTrim = str.trim();
                                if (!strTrim.isEmpty() && ((componentNameUnflattenFromString = ComponentName.unflattenFromString(strTrim)) == null || !applicationContext.getPackageName().equals(componentNameUnflattenFromString.getPackageName()) || !RideAutoAcceptService.class.getName().equals(componentNameUnflattenFromString.getClassName()))) {
                                    arrayList.add(strTrim);
                                }
                            }
                        }
                        Settings.Secure.putString(applicationContext.getContentResolver(), "enabled_accessibility_services", TextUtils.join(":", arrayList));
                        try {
                            Thread.sleep(900L);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                        String string2 = Settings.Secure.getString(applicationContext.getContentResolver(), "enabled_accessibility_services");
                        if (!TextUtils.isEmpty(string2)) {
                            strFlattenToString = string2 + ":" + strFlattenToString;
                        }
                        Settings.Secure.putString(applicationContext.getContentResolver(), "enabled_accessibility_services", strFlattenToString);
                        Settings.Secure.putInt(applicationContext.getContentResolver(), "accessibility_enabled", 1);
                        return true;
                    } catch (SecurityException e) {
                        e = e;
                        e.getMessage();
                        if (y10.j()) {
                        }
                    } catch (Throwable th) {
                        e = th;
                        e.getMessage();
                        if (y10.j()) {
                        }
                    }
                }
                try {
                    return !y10.j() && y10.t(applicationContext.getPackageName());
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
