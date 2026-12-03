package x;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h20 implements Predicate {
    public final /* synthetic */ int a;

    public /* synthetic */ h20(int i) {
        this.a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.a) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isVisibleToUser()) {
                    CharSequence text = accessibilityNodeInfo.getText();
                    if (text != null && text.toString().contains("₹")) {
                        return true;
                    }
                    CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                    if (contentDescription != null && contentDescription.toString().contains("₹")) {
                        return true;
                    }
                }
                return false;
            case 1:
                return oo0.j0((CharSequence) obj);
            case 2:
                return o6.v((String) obj);
            case LinkWire.F_EXIT /* 3 */:
                return oo0.q0((String) obj);
            case LinkWire.F_ERROR /* 4 */:
                String str = (String) obj;
                return RideAutoAcceptService.G2(str) || b20.b(str);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return Objects.isNull((AccessibilityWindowInfo) obj);
            case LinkWire.F_DESTROY /* 6 */:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                return va0.T((String) obj, null);
            case 7:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                return va0.T((String) obj, null);
            case 8:
                return va0.T((String) obj, null);
            default:
                return en0.a((String) obj);
        }
    }
}
