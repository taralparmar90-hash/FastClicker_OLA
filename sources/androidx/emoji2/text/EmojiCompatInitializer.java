package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import x.a1;
import x.ht;
import x.n6;
import x.ui;
import x.wc;
import x.xi;
import x.xl;
import x.xr;
import x.yf;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements xr {
    @Override // x.xr
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // x.xr
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Boolean b(Context context) {
        Object objB;
        xl xlVar = new xl(new a1(context, 1));
        xlVar.b = 1;
        if (ui.k == null) {
            synchronized (ui.j) {
                try {
                    if (ui.k == null) {
                        ui.k = new ui(xlVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        n6 n6VarC = n6.c(context);
        n6VarC.getClass();
        synchronized (n6.e) {
            try {
                objB = n6VarC.a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = n6VarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final a aVarH = ((ht) objB).h();
        aVarH.b(new yf() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // x.yf
            public final void a() {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? wc.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new xi(0), 500L);
                aVarH.K(this);
            }
        });
        return Boolean.TRUE;
    }
}
