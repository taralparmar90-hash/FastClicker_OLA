package x;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a1 implements ti {
    public final Context a;

    public a1(Context context, int i) {
        if (i != 1) {
            this.a = context;
        } else {
            this.a = context.getApplicationContext();
        }
    }

    @Override // x.ti
    public final void a(af0 af0Var) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new vc("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new vi(this, af0Var, threadPoolExecutor, 0));
    }
}
