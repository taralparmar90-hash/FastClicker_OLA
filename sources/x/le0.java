package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final class le0 {
    public boolean a;
    public final /* synthetic */ AccessibilityNodeInfo b;
    public final /* synthetic */ RideAutoAcceptService c;

    public le0(RideAutoAcceptService rideAutoAcceptService, AccessibilityNodeInfo accessibilityNodeInfo) {
        this.c = rideAutoAcceptService;
        this.b = accessibilityNodeInfo;
    }

    public final boolean a() {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        this.c.getClass();
        AccessibilityNodeInfo accessibilityNodeInfo = this.b;
        Rect rectA2 = RideAutoAcceptService.a2(accessibilityNodeInfo);
        CharSequence className = accessibilityNodeInfo.getClassName();
        String string = className == null ? "" : className.toString();
        return (accessibilityNodeInfo.getChildCount() > 0 || (string.endsWith("ViewGroup") || string.endsWith("Layout") || string.endsWith("ComposeView") || string.endsWith("AndroidComposeView"))) && rectA2.width() >= 240 && rectA2.height() >= 160 && oo0.B(accessibilityNodeInfo.getWindowId(), accessibilityNodeInfo.getWindowId(), accessibilityNodeInfo.getPackageName());
    }
}
