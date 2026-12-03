package x;

import android.content.ContextWrapper;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tv implements Runnable {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ ContextWrapper j;
    public final /* synthetic */ Object k;

    public /* synthetic */ tv(MainActivity mainActivity, JSONObject jSONObject, boolean z, String str, String str2) {
        this.j = mainActivity;
        this.k = jSONObject;
        this.i = z;
        this.g = str;
        this.h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContextWrapper contextWrapper = this.j;
        int i = this.f;
        boolean z = this.i;
        String str = this.h;
        String str2 = this.g;
        Object obj = this.k;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) contextWrapper;
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                o6.J(mainActivity, (JSONObject) obj, z, new sv(2, mainActivity, str2, str));
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) contextWrapper;
                we0 we0Var = (we0) obj;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (str2.equals(rideAutoAcceptService.g1())) {
                    rideAutoAcceptService.z5(we0Var, str, z);
                }
                break;
        }
    }

    public /* synthetic */ tv(RideAutoAcceptService rideAutoAcceptService, String str, we0 we0Var, String str2, boolean z) {
        this.j = rideAutoAcceptService;
        this.g = str;
        this.k = we0Var;
        this.h = str2;
        this.i = z;
    }
}
