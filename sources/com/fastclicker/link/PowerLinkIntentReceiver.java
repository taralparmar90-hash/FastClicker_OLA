package com.fastclicker.link;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import x.hf;
import x.v50;
import x.wt;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkIntentReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String stringExtra = intent.getStringExtra("auth");
        String strC = v50.c(applicationContext);
        if (stringExtra != null) {
            Charset charset = StandardCharsets.UTF_8;
            if (MessageDigest.isEqual(stringExtra.getBytes(charset), strC.getBytes(charset))) {
                String action = intent.getAction();
                if ("com.fastclicker.link.START".equals(action)) {
                    applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("manualStop", false).apply();
                    wt.a(applicationContext, "start requested by an automation intent");
                    v50.F(applicationContext, true);
                    return;
                } else {
                    if ("com.fastclicker.link.STOP".equals(action)) {
                        applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("manualStop", true).apply();
                        wt.a(applicationContext, "stop requested by an automation intent");
                        try {
                            hf.f(applicationContext.getApplicationContext());
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
            }
        }
        wt.a(applicationContext, "an automation intent was refused: ".concat((stringExtra == null || stringExtra.isEmpty()) ? "no token" : "wrong token"));
    }
}
