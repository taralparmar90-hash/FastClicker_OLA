package x;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class uk0 extends ContextWrapper {
    public static final Object a = new Object();

    public static void a(Context context) {
        if (context.getResources() instanceof wk0) {
            return;
        }
        context.getResources();
        int i = io0.a;
    }
}
