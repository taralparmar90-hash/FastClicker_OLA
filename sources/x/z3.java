package x;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z3 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Context g;

    public /* synthetic */ z3(Context context, int i) {
        this.f = i;
        this.g = context;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        su suVar;
        Object systemService;
        Context context;
        int i = this.f;
        Context context2 = this.g;
        switch (i) {
            case 0:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "x.q6");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i2 >= 33) {
                            h7 h7Var = f4.l;
                            h7Var.getClass();
                            a7 a7Var = new a7(h7Var);
                            while (true) {
                                if (a7Var.hasNext()) {
                                    f4 f4Var = (f4) ((WeakReference) a7Var.next()).get();
                                    if (f4Var != null && (context = ((s4) f4Var).p) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                suVar = new su(new uu(b4.a(systemService)));
                            } else {
                                suVar = su.b;
                            }
                        } else {
                            suVar = f4.h;
                            if (suVar == null) {
                                suVar = su.b;
                            }
                        }
                        if (((uu) suVar.a).a.isEmpty()) {
                            String strB = r6.b(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                b4.b(systemService2, a4.a(strB));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                f4.k = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new z3(context2, 2));
                break;
            default:
                o6.P(context2, new u6(5), o6.g, false);
                break;
        }
    }
}
