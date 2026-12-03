package x;

import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lv implements wz, w10 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ lv(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    public final void a(boolean z) {
        int i = this.a;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 1:
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                mainActivity.runOnUiThread(new iv(mainActivity, z, 3));
                break;
            default:
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                mainActivity.runOnUiThread(new iv(mainActivity, z, 4));
                break;
        }
    }
}
