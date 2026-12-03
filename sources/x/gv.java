package x;

import com.fastclicker.MainActivity;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gv implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ gv(MainActivity mainActivity, String str, int i) {
        this.a = i;
        this.b = mainActivity;
        this.c = str;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        int i = this.a;
        String str = this.c;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                return mainActivity.J.getBoolean("loggedIn", false) && str.equals(mainActivity.J.getString("userId", ""));
            default:
                return mainActivity.J.getBoolean("loggedIn", false) && str.equals(mainActivity.J.getString("userId", "")) && !mainActivity.t0();
        }
    }
}
