package x;

import android.view.View;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r7 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Runnable g;

    public /* synthetic */ r7(int i, Runnable runnable) {
        this.f = i;
        this.g = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Runnable runnable = this.g;
        switch (i) {
            case 0:
                try {
                    runnable.run();
                } catch (Throwable unused) {
                    return;
                }
                break;
            case 1:
                int i2 = MainActivity.Q3;
                runnable.run();
                break;
            case 2:
                int i3 = MainActivity.Q3;
                runnable.run();
                break;
            case LinkWire.F_EXIT /* 3 */:
                int i4 = MainActivity.Q3;
                runnable.run();
                break;
            case LinkWire.F_ERROR /* 4 */:
                int i5 = MainActivity.Q3;
                runnable.run();
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                int i6 = MainActivity.Q3;
                runnable.run();
                break;
            default:
                int i7 = MainActivity.Q3;
                runnable.run();
                break;
        }
    }
}
