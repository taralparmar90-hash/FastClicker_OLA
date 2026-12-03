package x;

import android.widget.ScrollView;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ScrollView g;

    public /* synthetic */ jw(ScrollView scrollView, int i) {
        this.f = i;
        this.g = scrollView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        ScrollView scrollView = this.g;
        switch (i) {
            case 0:
                int i2 = MainActivity.Q3;
                scrollView.fullScroll(130);
                break;
            case 1:
                int i3 = MainActivity.Q3;
                scrollView.fullScroll(130);
                break;
            default:
                int i4 = MainActivity.Q3;
                scrollView.scrollTo(0, 0);
                break;
        }
    }
}
