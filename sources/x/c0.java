package x;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c0 {
    public static /* bridge */ /* synthetic */ AccessibilityNodeInfo d(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getSource(0);
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback h(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher j(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }
}
