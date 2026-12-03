package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc0 implements Function {
    public final /* synthetic */ int a;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                return new AtomicLong();
            default:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return ((JSONObject) obj).optString("eventId", "");
        }
    }
}
