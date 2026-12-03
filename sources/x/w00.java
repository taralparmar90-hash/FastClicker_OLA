package x;

import android.app.Notification;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.accessibility.AccessibilityEvent;
import com.fastclicker.RideAutoAcceptService;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class w00 {
    public static final Pattern h;
    public final RideAutoAcceptService a;
    public volatile we0 d;
    public volatile int f;
    public volatile jb0 g;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicInteger c = new AtomicInteger(0);
    public volatile String e = "";

    static {
        Pattern.compile("(\\d+(?:\\.\\d+)?)");
        h = Pattern.compile("(?:₹|rs\\.?|cash)\\s*([\\d,]+(?:\\.\\d+)?)", 2);
    }

    public w00(RideAutoAcceptService rideAutoAcceptService) {
        this.a = rideAutoAcceptService;
    }

    public static void a(Object obj, StringBuilder sb) {
        if (!(obj instanceof CharSequence[])) {
            if (obj != null) {
                sb.append(obj);
                sb.append(' ');
                return;
            }
            return;
        }
        for (CharSequence charSequence : (CharSequence[]) obj) {
            if (charSequence != null) {
                sb.append(charSequence);
                sb.append(' ');
            }
        }
    }

    public final synchronized void b() {
        try {
            jb0 jb0Var = this.g;
            this.g = null;
            if (jb0Var != null) {
                this.a.f.removeCallbacks(jb0Var);
            }
            this.d = null;
            this.e = "";
            this.f++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(String str, int i) {
        if (i != 0) {
            if (i == this.f && this.d != null) {
                we0 we0Var = this.d;
                this.d = null;
                this.e = "";
                this.g = null;
                RideAutoAcceptService rideAutoAcceptService = this.a;
                if (we0Var == null) {
                    rideAutoAcceptService.getClass();
                } else if (rideAutoAcceptService.N6() && rideAutoAcceptService.x4()) {
                    rideAutoAcceptService.D2.set(null);
                    rideAutoAcceptService.j1(we0Var, str);
                }
            }
        }
    }

    public final void d(AccessibilityEvent accessibilityEvent) {
        int i;
        if (accessibilityEvent == null || accessibilityEvent.getEventType() != 64) {
            return;
        }
        Parcelable parcelableData = accessibilityEvent.getParcelableData();
        if (parcelableData instanceof Notification) {
            Notification notification = (Notification) parcelableData;
            StringBuilder sb = new StringBuilder();
            if (accessibilityEvent.getText() != null) {
                for (CharSequence charSequence : accessibilityEvent.getText()) {
                    if (charSequence != null) {
                        sb.append(charSequence);
                        sb.append(' ');
                    }
                }
            }
            Bundle bundle = notification.extras;
            if (bundle != null) {
                a(bundle.get("android.title"), sb);
                a(bundle.get("android.text"), sb);
                a(bundle.get("android.bigText"), sb);
                a(bundle.get("android.textLines"), sb);
            }
            String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
            we0 we0Var = new we0();
            Matcher matcher = h.matcher(lowerCase);
            float f = -1.0f;
            float f2 = -1.0f;
            while (true) {
                i = 1;
                if (!matcher.find()) {
                    break;
                }
                try {
                    float f3 = Float.parseFloat(matcher.group(1).replace(",", ""));
                    if (f2 < 0.0f) {
                        f2 = f3;
                    }
                    if (!lowerCase.substring(matcher.end(), Math.min(lowerCase.length(), matcher.end() + 10)).matches("^\\s*/\\s*k(?:m|ms).*")) {
                        f = f3;
                        break;
                    }
                } catch (RuntimeException unused) {
                }
            }
            if (f < 0.0f) {
                f = f2;
            }
            we0Var.f = f;
            Matcher matcher2 = Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*k(?:m|ms)?", 2).matcher(lowerCase);
            try {
                if (matcher2.find()) {
                    we0Var.g = Float.parseFloat(matcher2.group(1));
                }
                if (matcher2.find()) {
                    we0Var.h = Float.parseFloat(matcher2.group(1));
                }
            } catch (RuntimeException unused2) {
            }
            we0Var.m = true;
            if (this.a.z1(we0Var) && this.a.t4(we0Var)) {
                String str = we0Var.f + "|" + we0Var.g + "|" + we0Var.h;
                boolean z = this.d != null && str.equals(this.e);
                b();
                this.d = we0Var;
                this.e = str;
                int i2 = this.f + 1;
                this.f = i2;
                if (!z) {
                    this.a.N0(we0Var);
                }
                this.g = new jb0(i2, i, this);
                this.a.S0(this.g, 12000L);
            }
        }
    }

    public final void e() {
        b();
        this.c.incrementAndGet();
        this.b.set(false);
        RideAutoAcceptService rideAutoAcceptService = this.a;
        if ("ola".equals(rideAutoAcceptService.y1)) {
            rideAutoAcceptService.M();
        }
    }
}
