package x;

import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class hx extends v {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hx(int i, Object obj) {
        this.d = i;
        this.e = obj;
    }

    @Override // x.v
    public final void d(View view, g0 g0Var) {
        Resources resources;
        int i;
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        int i2 = this.d;
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        switch (i2) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
            case 1:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setScrollable(false);
                break;
            case 2:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                lx lxVar = (lx) this.e;
                if (lxVar.j0.getVisibility() == 0) {
                    resources = lxVar.B().getResources();
                    i = R.string.mtrl_picker_toggle_to_year_selection;
                } else {
                    resources = lxVar.B().getResources();
                    i = R.string.mtrl_picker_toggle_to_day_selection;
                }
                g0Var.j(resources.getString(i));
                break;
            default:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
        }
    }
}
