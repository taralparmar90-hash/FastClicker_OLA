package x;

import android.accessibilityservice.AccessibilityService;
import android.content.res.Configuration;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class hl extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public final /* synthetic */ ml f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl(ml mlVar, AccessibilityService accessibilityService) {
        super(accessibilityService);
        this.f = mlVar;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ml.A.post(new bl(this.f, 3));
    }
}
