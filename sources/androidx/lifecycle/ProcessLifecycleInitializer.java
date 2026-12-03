package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import x.bt;
import x.dt;
import x.et;
import x.n6;
import x.qj;
import x.v60;
import x.x60;
import x.xr;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements xr {
    @Override // x.xr
    public final List a() {
        return qj.f;
    }

    @Override // x.xr
    public final Object b(Context context) {
        yn0.m(context, "context");
        n6 n6VarC = n6.c(context);
        yn0.l(n6VarC, "getInstance(context)");
        if (!n6VarC.b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!et.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            yn0.k(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new dt());
        }
        x60 x60Var = x60.n;
        x60Var.getClass();
        x60Var.j = new Handler();
        x60Var.k.c0(bt.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        yn0.k(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new v60(x60Var));
        return x60Var;
    }
}
