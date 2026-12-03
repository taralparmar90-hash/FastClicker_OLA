package x;

import android.content.Context;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Context g;

    public /* synthetic */ sw(Context context, int i) {
        this.f = i;
        this.g = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Context context = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                try {
                    Thread.sleep(4000L);
                    j0.b(context, 0L);
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                int i3 = MainActivity.Q3;
                try {
                    Thread.sleep(1500L);
                    j0.b(context, 0L);
                } catch (Throwable unused2) {
                    return;
                }
                break;
        }
    }
}
