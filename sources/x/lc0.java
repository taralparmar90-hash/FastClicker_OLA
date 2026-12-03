package x;

import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lc0 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ AccessibilityNodeInfo b;

    public /* synthetic */ lc0(int i, AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = i;
        this.b = accessibilityNodeInfo;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = this.b;
        switch (i) {
            case 0:
                return accessibilityNodeInfo.getText();
            case 1:
                return accessibilityNodeInfo.getContentDescription();
            case 2:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                if (Build.VERSION.SDK_INT >= 26) {
                    return accessibilityNodeInfo.getHintText();
                }
                return null;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (Build.VERSION.SDK_INT >= 30) {
                    return accessibilityNodeInfo.getStateDescription();
                }
                return null;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                if (Build.VERSION.SDK_INT >= 28) {
                    return accessibilityNodeInfo.getTooltipText();
                }
                return null;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return accessibilityNodeInfo.getText();
            case LinkWire.F_DESTROY /* 6 */:
                return accessibilityNodeInfo.getContentDescription();
            case 7:
                return accessibilityNodeInfo.getText();
            case 8:
                return accessibilityNodeInfo.getContentDescription();
            case 9:
                return accessibilityNodeInfo.getText();
            case LinkWire.IN_TAP /* 10 */:
                return accessibilityNodeInfo.getContentDescription();
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                return accessibilityNodeInfo.getText();
            case LinkWire.IN_SWIPE /* 12 */:
                return accessibilityNodeInfo.getContentDescription();
            case LinkWire.IN_PING /* 13 */:
            case 14:
            default:
                return accessibilityNodeInfo.getContentDescription();
            case 15:
                return accessibilityNodeInfo.getText();
            case 16:
                return accessibilityNodeInfo.getText();
            case 17:
                return accessibilityNodeInfo.getContentDescription();
            case 18:
                return accessibilityNodeInfo.getHintText();
            case 19:
                return accessibilityNodeInfo.getContentDescription();
            case 20:
                return accessibilityNodeInfo.getHintText();
            case 21:
                return accessibilityNodeInfo.getTooltipText();
            case 22:
                return accessibilityNodeInfo.getPaneTitle();
            case 23:
                return accessibilityNodeInfo.getStateDescription();
            case 24:
                return accessibilityNodeInfo.getText();
        }
    }
}
