package x;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.PowerLinkPairingService;
import com.fastclicker.link.PowerLinkWatchdogService;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class f60 implements h2, k50, vo0 {
    public final /* synthetic */ int f;
    public final Object g;

    public /* synthetic */ f60() {
        this.f = 5;
        this.g = new HashMap();
    }

    public synchronized boolean a(final long j) {
        ((Map) this.g).entrySet().removeIf(new Predicate() { // from class: x.qg0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return j >= ((Long) ((Map.Entry) obj).getValue()).longValue();
            }
        });
        return !((Map) this.g).isEmpty();
    }

    @Override // x.h2
    public void b(String str, int i) {
        switch (this.f) {
            case 0:
                if (i <= 0) {
                    if (!((PowerLinkPairingService) this.g).f.isEmpty()) {
                        PowerLinkPairingService powerLinkPairingService = (PowerLinkPairingService) this.g;
                        powerLinkPairingService.f = "";
                        if (powerLinkPairingService.g) {
                            powerLinkPairingService.g = false;
                            powerLinkPairingService.k(powerLinkPairingService.j());
                        }
                    }
                    break;
                } else {
                    String str2 = str + ":" + i;
                    String str3 = PowerLinkPairingService.o;
                    if (!str3.isEmpty() && SystemClock.elapsedRealtime() - PowerLinkPairingService.p < 90000) {
                        PowerLinkPairingService.o = "";
                        PowerLinkPairingService powerLinkPairingService2 = (PowerLinkPairingService) this.g;
                        powerLinkPairingService2.f = str2;
                        powerLinkPairingService2.g = false;
                        wt.a(powerLinkPairingService2, "pairing with the code read from the screen and the port " + i);
                        ((PowerLinkPairingService) this.g).j.post(new fh(9, this));
                        ((PowerLinkPairingService) this.g).h(i, str, str3);
                        break;
                    } else if (!str2.equals(((PowerLinkPairingService) this.g).f)) {
                        PowerLinkPairingService powerLinkPairingService3 = (PowerLinkPairingService) this.g;
                        powerLinkPairingService3.f = str2;
                        powerLinkPairingService3.g = true;
                        wt.a(powerLinkPairingService3, "pairing screen found ".concat(str2));
                        PowerLinkPairingService powerLinkPairingService4 = (PowerLinkPairingService) this.g;
                        powerLinkPairingService4.k(powerLinkPairingService4.g(str, i));
                        f60 f60Var = PowerLinkPairingService.n;
                        if (f60Var != null) {
                            f60Var.e("Type your code in the notification");
                        }
                        break;
                    }
                }
                break;
            default:
                if (i > 0) {
                    PowerLinkWatchdogService powerLinkWatchdogService = (PowerLinkWatchdogService) this.g;
                    boolean z = PowerLinkPairingService.m;
                    Context applicationContext = powerLinkWatchdogService.getApplicationContext();
                    try {
                        Intent intentPutExtra = new Intent(applicationContext, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.FOUND").putExtra("host", str).putExtra("port", i);
                        if (Build.VERSION.SDK_INT >= 26) {
                            applicationContext.startForegroundService(intentPutExtra);
                        } else {
                            applicationContext.startService(intentPutExtra);
                        }
                    } catch (Throwable th) {
                        wt.b(applicationContext, "code box could not start", th);
                        return;
                    }
                    break;
                } else {
                    PowerLinkWatchdogService powerLinkWatchdogService2 = (PowerLinkWatchdogService) this.g;
                    if (PowerLinkPairingService.m) {
                        try {
                            Context applicationContext2 = powerLinkWatchdogService2.getApplicationContext();
                            applicationContext2.startService(new Intent(applicationContext2, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.LOST"));
                        } catch (Throwable unused) {
                            return;
                        }
                        break;
                    }
                }
                break;
        }
    }

    public int c(View view) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                ((x90) obj).getClass();
                return view.getRight() + ((y90) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) y90Var).rightMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                ((x90) obj).getClass();
                return view.getBottom() + ((y90) view.getLayoutParams()).b.bottom + ((ViewGroup.MarginLayoutParams) y90Var2).bottomMargin;
        }
    }

    public int d(View view) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                y90 y90Var = (y90) view.getLayoutParams();
                ((x90) obj).getClass();
                return (view.getLeft() - ((y90) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) y90Var).leftMargin;
            default:
                y90 y90Var2 = (y90) view.getLayoutParams();
                ((x90) obj).getClass();
                return (view.getTop() - ((y90) view.getLayoutParams()).b.top) - ((ViewGroup.MarginLayoutParams) y90Var2).topMargin;
        }
    }

    public void e(String str) {
        ((PowerLinkActivity) this.g).runOnUiThread(new g1(this, 6, str));
    }

    public /* synthetic */ f60(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }
}
