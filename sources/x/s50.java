package x;

import android.content.Context;
import android.os.PowerManager;
import android.os.RemoteException;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class s50 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Context g;

    public /* synthetic */ s50(Context context, int i) {
        this.f = i;
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #2 {all -> 0x00b7, blocks: (B:30:0x006e, B:32:0x0074, B:34:0x007a, B:36:0x007e, B:39:0x0083, B:42:0x0088, B:43:0x0092, B:47:0x0098, B:48:0x009d, B:49:0x009e, B:51:0x00a4, B:53:0x00a8, B:56:0x00b1, B:57:0x00b6), top: B:105:0x006e, inners: #0, #8 }] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        boolean zIsHeld;
        switch (this.f) {
            case 0:
                Context context = this.g;
                try {
                    if (v50.p(context)) {
                        if (y10.j() || v50.f(context)) {
                            v50.a(context, 0L);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                try {
                    if (v50.p(this.g)) {
                        v50.a(this.g, 0L);
                        v50.Q(this.g);
                    }
                    if (!yn0.T()) {
                        try {
                            if (y40.n() && y40.g() != 0) {
                                if (hf.c || y40.d) {
                                    if (!hf.c) {
                                        y40.s(4107, 0);
                                    } else {
                                        try {
                                            y40.p().requestPermission(4107);
                                        } catch (RemoteException e) {
                                            throw new RuntimeException(e);
                                        }
                                    }
                                } else if (!y40.e) {
                                    try {
                                        y40.e = y40.p().shouldShowRequestPermissionRationale();
                                        if (!y40.e) {
                                            if (!hf.c) {
                                                y40.p().requestPermission(4107);
                                            } else {
                                                y40.s(4107, 0);
                                            }
                                        }
                                    } catch (RemoteException e2) {
                                        throw new RuntimeException(e2);
                                    }
                                }
                            }
                            break;
                        } catch (Throwable unused2) {
                        }
                        v50.B = 0L;
                        return;
                    }
                    if (!v50.f(this.g)) {
                        yn0.X("pm", "grant", this.g.getPackageName(), "android.permission.WRITE_SECURE_SETTINGS");
                    }
                    v50.o(this.g);
                    if (!this.g.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("persistPortTried", false)) {
                        w2 w2VarX = yn0.X("sh", "-c", "setprop persist.adb.tcp.port 5555 2>&1; echo now=$(getprop persist.adb.tcp.port)");
                        wt.a(this.g, "keep fast port after restart: " + ((String) w2VarX.h).trim());
                        this.g.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("persistPortTried", true).apply();
                    }
                    boolean zP = v50.p(this.g);
                    if (v50.f(this.g)) {
                        if (!zP) {
                            v50.A(1, this.g, "development_settings_enabled");
                            v50.A(1, this.g, "adb_enabled");
                        }
                        try {
                            Settings.Global.putLong(this.g.getContentResolver(), "adb_allowed_connection_time", 0L);
                            break;
                        } catch (Throwable unused3) {
                        }
                        v50.A(0, this.g, "adb_wifi_auth_timeout_millis");
                    }
                    if (zP) {
                        v50.a(this.g, 3000L);
                        v50.Q(this.g);
                    }
                    String packageName = this.g.getPackageName();
                    if (!this.g.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("essentialsDone", false)) {
                        y10.d(packageName);
                    }
                    y10.s(packageName, !this.g.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("essentialsDone", false));
                    this.g.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("essentialsDone", true).apply();
                    if (y10.j() && packageName != null && !packageName.trim().isEmpty()) {
                        try {
                            y10.f.execute(new j10(packageName, 2));
                            break;
                        } catch (Throwable unused4) {
                        }
                    }
                    v50.H(4, "");
                    return;
                } catch (Throwable unused5) {
                    return;
                }
            case 2:
                Context context2 = this.g;
                PowerManager.WakeLock wakeLockNewWakeLock = null;
                try {
                    PowerManager powerManager = (PowerManager) context2.getSystemService("power");
                    if (powerManager != null) {
                        wakeLockNewWakeLock = powerManager.newWakeLock(1, "FastClicker:PowerLinkQuiet");
                        wakeLockNewWakeLock.acquire(720000L);
                    }
                    break;
                } catch (Throwable unused6) {
                }
                try {
                    v50.C(context2);
                    if (wakeLockNewWakeLock != null) {
                        try {
                            if (zIsHeld) {
                            }
                            break;
                        } catch (Throwable unused7) {
                        }
                    }
                    return;
                } finally {
                    if (wakeLockNewWakeLock != null) {
                        try {
                            if (wakeLockNewWakeLock.isHeld()) {
                                wakeLockNewWakeLock.release();
                            }
                            break;
                        } catch (Throwable unused8) {
                        }
                    }
                    v50.l.set(false);
                }
            default:
                v50.C(this.g);
                return;
        }
    }
}
