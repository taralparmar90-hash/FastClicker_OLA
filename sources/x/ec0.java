package x;

import com.fastclicker.RideAutoAcceptService;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec0 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ RideAutoAcceptService b;

    public /* synthetic */ ec0(RideAutoAcceptService rideAutoAcceptService, int i) {
        this.a = i;
        this.b = rideAutoAcceptService;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.a;
        RideAutoAcceptService rideAutoAcceptService = this.b;
        switch (i) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if (charSequence == null) {
                    return false;
                }
                String strTrim = charSequence.toString().trim();
                if (strTrim.isEmpty()) {
                    return false;
                }
                return RideAutoAcceptService.Q4.matcher(strTrim).find() || RideAutoAcceptService.R4.matcher(strTrim).find() || RideAutoAcceptService.S4.matcher(strTrim).find();
            default:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                return RideAutoAcceptService.W4((String) obj);
        }
    }
}
