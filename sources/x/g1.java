package x;

import android.accessibilityservice.AccessibilityService;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.core.LinkWire;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements Runnable {
    public final /* synthetic */ int f;
    public final Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ g1(Object obj, int i, Object obj2) {
        this.f = i;
        this.h = obj;
        this.g = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yx yxVar;
        int i;
        df dfVar;
        Context context = null;
        switch (this.f) {
            case 0:
                k1 k1Var = (k1) this.h;
                ay ayVar = k1Var.h;
                if (ayVar != null && (yxVar = ayVar.e) != null) {
                    yxVar.j(ayVar);
                }
                View view = (View) k1Var.m;
                if (view != null && view.getWindowToken() != null) {
                    e1 e1Var = (e1) this.g;
                    if (e1Var.b()) {
                        k1Var.y = e1Var;
                    } else if (e1Var.f != null) {
                        e1Var.d(0, 0, false, false);
                        k1Var.y = e1Var;
                    }
                }
                k1Var.A = null;
                return;
            case 1:
                ((s1) this.g).a = this.h;
                return;
            case 2:
                ((Application) this.g).unregisterActivityLifecycleCallbacks((s1) this.h);
                return;
            case LinkWire.F_EXIT /* 3 */:
                try {
                    Method method = t1.d;
                    Object obj = this.h;
                    Object obj2 = this.g;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        t1.e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e) {
                    if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                        throw e;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case LinkWire.F_ERROR /* 4 */:
                tn.a((ArrayList) this.g, 4);
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                ((ci0) this.g).c();
                return;
            case LinkWire.F_DESTROY /* 6 */:
                String str = (String) this.g;
                Object obj3 = this.h;
                if (str != null && !str.isEmpty()) {
                    Toast.makeText((PowerLinkActivity) ((f60) obj3).g, str, 1).show();
                }
                PowerLinkActivity powerLinkActivity = (PowerLinkActivity) ((f60) obj3).g;
                int i2 = PowerLinkActivity.v;
                powerLinkActivity.f();
                return;
            case 7:
                try {
                    Toast.makeText((Context) this.g, (String) this.h, 1).show();
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 8:
                Object obj4 = this.g;
                try {
                    Process.setThreadPriority(10);
                    break;
                } catch (Throwable unused3) {
                }
                try {
                    wt.a((Context) obj4, "doctor starts: " + Build.MANUFACTURER + " " + Build.MODEL + " Android " + Build.VERSION.SDK_INT);
                    if (n50.q()) {
                        v50.r((Context) obj4, 900000L);
                    }
                    n50.a((Context) obj4);
                    break;
                } catch (Throwable th) {
                    wt.b((Context) obj4, "doctor failed", th);
                }
                n50.a.post(new fh(3, this));
                return;
            case 9:
                if (r50.i) {
                    return;
                }
                try {
                    Context context2 = (Context) this.g;
                    RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                    if (rideAutoAcceptService != null) {
                        context = rideAutoAcceptService;
                    } else {
                        try {
                            if (Settings.canDrawOverlays(context2)) {
                                context = context2;
                            }
                        } catch (Throwable unused4) {
                        }
                    }
                    if (context == null) {
                        return;
                    }
                    r50.d = (WindowManager) context.getSystemService("window");
                    if (context instanceof AccessibilityService) {
                        i = 2032;
                    } else {
                        i = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
                    }
                    r50.h = new q50(context);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, i, 792, -3);
                    if (!(context instanceof AccessibilityService)) {
                        layoutParams.alpha = 0.8f;
                    }
                    r50.d.addView(r50.h, layoutParams);
                    r50.e = r50.a(context, (Runnable) this.h);
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-2, -2, i, 264, -3);
                    layoutParams2.gravity = 49;
                    layoutParams2.y = r50.d(context, 44.0f);
                    r50.d.addView(r50.e, layoutParams2);
                    r50.i = true;
                    r50.b();
                    return;
                } catch (Throwable th2) {
                    wt.b((Context) this.g, "doctor bar could not be shown", th2);
                    r50.c();
                    return;
                }
            case LinkWire.IN_TAP /* 10 */:
                ((ServiceConnection) this.g).onServiceConnected((ComponentName) this.h, hf.h);
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                Object obj5 = this.g;
                Object obj6 = this.h;
                while (true) {
                    try {
                        byte b = ((DataInputStream) obj5).readByte();
                        int i3 = ((DataInputStream) obj5).readInt();
                        byte[] bArr = new byte[i3];
                        if (i3 > 0) {
                            ((DataInputStream) obj5).readFully(bArr);
                        }
                        if (b == 1) {
                            dfVar = ((gf) obj6).c;
                        } else if (b == 2) {
                            dfVar = ((gf) obj6).d;
                        } else if (b == 3) {
                            int i4 = ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                            byte[] bArr2 = gf.g;
                            ((gf) obj6).a(i4);
                            return;
                        } else if (b == 4) {
                            byte[] bArr3 = gf.g;
                            ((gf) obj6).a(127);
                            return;
                        }
                        dfVar.n(bArr);
                    } catch (IOException unused5) {
                        byte[] bArr4 = gf.g;
                        ((gf) obj6).a(-1);
                        return;
                    }
                }
                break;
            default:
                Object obj7 = this.h;
                Object obj8 = this.g;
                try {
                    OutputStream outputStream = ((Process) obj8).getOutputStream();
                    while (true) {
                        byte b2 = ((DataInputStream) obj7).readByte();
                        if (b2 == 0) {
                            byte[] bArr5 = new byte[((DataInputStream) obj7).readInt()];
                            ((DataInputStream) obj7).readFully(bArr5);
                            outputStream.write(bArr5);
                            outputStream.flush();
                        } else if (b2 == 5) {
                            try {
                                outputStream.close();
                            } catch (IOException unused6) {
                            }
                        } else if (b2 == 6) {
                            ((Process) obj8).destroy();
                            return;
                        }
                    }
                } catch (Throwable unused7) {
                    ((Process) obj8).destroy();
                    return;
                }
                break;
        }
    }

    public /* synthetic */ g1(Object obj, Object obj2, int i) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }
}
