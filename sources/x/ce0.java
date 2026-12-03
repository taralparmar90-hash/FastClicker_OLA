package x;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class ce0 extends AccessibilityService.GestureResultCallback {
    public final /* synthetic */ Consumer a;

    public ce0(vd0 vd0Var) {
        this.a = vd0Var;
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCancelled(GestureDescription gestureDescription) {
        this.a.accept(Boolean.FALSE);
    }

    @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
    public final void onCompleted(GestureDescription gestureDescription) {
        this.a.accept(Boolean.TRUE);
    }
}
