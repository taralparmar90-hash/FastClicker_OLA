package x;

import android.view.KeyEvent;
import android.widget.TextView;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mv implements TextView.OnEditorActionListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ mv(int i, Runnable runnable) {
        this.a = i;
        this.b = runnable;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2 = this.a;
        Runnable runnable = this.b;
        switch (i2) {
            case 0:
                int i3 = MainActivity.Q3;
                runnable.run();
                break;
            case 1:
                int i4 = MainActivity.Q3;
                runnable.run();
                break;
            default:
                int i5 = MainActivity.Q3;
                runnable.run();
                break;
        }
        return true;
    }
}
