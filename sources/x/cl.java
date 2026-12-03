package x;

import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cl implements Runnable {
    public final /* synthetic */ int f;

    public /* synthetic */ cl(int i) {
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0162 A[Catch: Exception -> 0x017c, TryCatch #1 {Exception -> 0x017c, blocks: (B:49:0x0121, B:51:0x013b, B:63:0x0178, B:59:0x0156, B:61:0x0162, B:54:0x0144, B:55:0x014b, B:58:0x0153, B:62:0x0172), top: B:82:0x0121, inners: #5 }] */
    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArr;
        int i;
        Process processExec = null;
        int i2 = 8;
        switch (this.f) {
            case 0:
                ml mlVar = ml.B;
                ml.B = null;
                if (mlVar == null) {
                    return;
                }
                mlVar.b.unregisterOnSharedPreferenceChangeListener(mlVar.f32x);
                mlVar.l();
                return;
            case 1:
                if (mz.a.getAndSet(true)) {
                    return;
                }
                try {
                    processExec = Runtime.getRuntime().exec(new String[]{"su", "-c", "echo ok"});
                    if (Build.VERSION.SDK_INT < 26) {
                        long jUptimeMillis = SystemClock.uptimeMillis() + 250;
                        while (true) {
                            if (SystemClock.uptimeMillis() < jUptimeMillis) {
                                try {
                                    processExec.exitValue();
                                    bArr = new byte[8];
                                    i = processExec.getInputStream().read(bArr);
                                    if (i > 0) {
                                        new String(bArr, 0, i).trim().equals("ok");
                                    }
                                } catch (IllegalThreadStateException unused) {
                                    SystemClock.sleep(10L);
                                }
                            } else {
                                processExec.destroy();
                            }
                        }
                    } else if (processExec.waitFor(250L, TimeUnit.MILLISECONDS)) {
                        bArr = new byte[8];
                        i = processExec.getInputStream().read(bArr);
                        if (i > 0) {
                            new String(bArr, 0, i).trim().equals("ok");
                        }
                    } else {
                        processExec.destroy();
                    }
                } catch (Exception unused2) {
                    if (processExec != null) {
                        try {
                            processExec.destroy();
                            break;
                        } catch (Exception unused3) {
                        }
                    }
                }
                AtomicBoolean atomicBoolean = mz.a;
                return;
            case 2:
                y10.w.b();
                y10.f61x.b();
                y10.y.b();
                return;
            case LinkWire.F_EXIT /* 3 */:
                y10.z.b();
                y10.A.b();
                y10.B.b();
                return;
            case LinkWire.F_ERROR /* 4 */:
                try {
                    y10.y(new String[]{"cmd", "thermalservice", "reset"});
                    return;
                } catch (Throwable unused4) {
                    return;
                }
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                String[] strArr = y10.a;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    if (y10.j()) {
                        y10.u.prestartAllCoreThreads();
                        y10.Q();
                        y10.e();
                        y10.P(false);
                        return;
                    }
                    return;
                }
                if (y10.j()) {
                    y10.Q();
                    AtomicBoolean atomicBoolean2 = y10.Q;
                    if (atomicBoolean2.compareAndSet(false, true)) {
                        try {
                            y10.e.execute(new cl(i2));
                            return;
                        } catch (Throwable unused5) {
                            atomicBoolean2.set(false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case LinkWire.F_DESTROY /* 6 */:
                try {
                    y10.y(new String[]{"sh", "-c", "p=$(cat /data/local/tmp/fc_revive_wd.pid 2>/dev/null); if [ -n \"$p\" ] && grep -q FC_REVIVE_WD /proc/$p/cmdline 2>/dev/null; then kill $p 2>/dev/null; fi; rm -f /data/local/tmp/fc_revive_wd.pid 2>/dev/null"});
                    return;
                } catch (Throwable unused6) {
                    return;
                }
            case 7:
                y10.e();
                return;
            case 8:
                AtomicBoolean atomicBoolean3 = y10.Q;
                try {
                    y10.u.prestartAllCoreThreads();
                    y10.e();
                    y10.P(true);
                    return;
                } finally {
                    atomicBoolean3.set(false);
                }
            case 9:
                y10.e();
                return;
            case LinkWire.IN_TAP /* 10 */:
                try {
                    y10.y(new String[]{"input", "keyevent", "224"});
                    y10.y(new String[]{"wm", "dismiss-keyguard"});
                    return;
                } catch (Throwable unused7) {
                    return;
                }
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                try {
                    y10.y(new String[]{"sh", "-c", "mx=$(dumpsys display 2>/dev/null | grep -o 'fps=[0-9.]*' | cut -d= -f2 | sort -n | tail -1); [ -z \"$mx\" ] && mx=120; settings put system min_refresh_rate $mx; settings put system peak_refresh_rate $mx"});
                    return;
                } catch (Throwable unused8) {
                    return;
                }
            default:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                try {
                    new v80(new q80());
                    oo0.j0("Accept");
                    oo0.d0(300, 90, true, true, true, false);
                    Path path = new Path();
                    path.moveTo(1.0f, 1.0f);
                    new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 1L)).build();
                    return;
                } catch (RuntimeException unused9) {
                    return;
                }
        }
    }
}
