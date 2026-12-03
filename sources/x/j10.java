package x;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j10 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;

    public /* synthetic */ j10(String str, int i) {
        this.f = i;
        this.g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        String str = this.g;
        switch (i) {
            case 0:
                AtomicBoolean atomicBoolean = y10.q;
                if (str != null) {
                    try {
                        if (!str.trim().isEmpty()) {
                            y10.y(new String[]{"sh", "-c", y10.a(str.trim())});
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (y10.j()) {
                    y10.y(new String[]{"sh", "-c", "s=$(settings list global 2>/dev/null); for k in window_animation_scale transition_animation_scale animator_duration_scale; do l=$(echo \"$s\" | grep \"^$k=\"); if [ \"$l\" != \"$k=0\" ] && [ \"$l\" != \"$k=0.0\" ]; then settings put global $k 0; fi; done; failed=0; for k in window_animation_scale transition_animation_scale animator_duration_scale; do v=$(settings get global $k 2>/dev/null); case \"$v\" in 0|0.0) ;; *) failed=1 ;; esac; done; exit $failed"});
                }
                y10.b();
                y10.c(str);
                atomicBoolean.set(false);
                break;
            case 1:
                AtomicBoolean atomicBoolean2 = y10.g;
                if (atomicBoolean2.compareAndSet(false, true)) {
                    boolean zR = y10.r("global");
                    int i2 = (y10.r("secure") ? 1 : 0) + (y10.r("system") ? 1 : 0) + (zR ? 1 : 0);
                    if (str != null && !str.trim().isEmpty()) {
                        y10.y(new String[]{"sh", "-c", y10.a(str.trim())});
                    }
                    y10.b();
                    y10.c(str);
                    y10.c("com.rapido.rider");
                    y10.c("com.rapido.captain");
                    y10.c("com.olacabs.oladriver");
                    y10.c("com.theporter.android.driverapp");
                    y10.c("com.ubercab.driver");
                    if (i2 == 0) {
                        atomicBoolean2.set(false);
                    }
                    break;
                }
                break;
            default:
                try {
                    String strZ = y10.z(new String[]{"sh", "-c", "p=$(cat /data/local/tmp/fc_revive_wd.pid 2>/dev/null); if [ -n \"$p\" ] && grep -q FC_REVIVE_WD /proc/$p/cmdline 2>/dev/null; then echo alive; fi"}, 4000L);
                    if (strZ == null || !strZ.contains("alive")) {
                        y10.D(str);
                    }
                } catch (Throwable unused2) {
                    return;
                }
                break;
        }
    }
}
