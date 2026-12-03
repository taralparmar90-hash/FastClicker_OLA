package x;

import android.view.accessibility.AccessibilityEvent;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hc0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((AccessibilityEvent) obj).recycle();
    }
}
