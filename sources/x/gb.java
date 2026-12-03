package x;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.R;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class gb extends lk {
    public final /* synthetic */ Chip q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(Chip chip, Chip chip2) {
        super(chip2);
        this.q = chip;
    }

    @Override // x.lk
    public final void l(ArrayList arrayList) {
        boolean z = false;
        arrayList.add(0);
        Rect rect = Chip.B;
        Chip chip = this.q;
        if (chip.c()) {
            ib ibVar = chip.j;
            if (ibVar != null && ibVar.P) {
                z = true;
            }
            if (!z || chip.m == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // x.lk
    public final void o(int i, g0 g0Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        if (i != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.B);
            return;
        }
        Chip chip = this.q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            Object[] objArr = new Object[1];
            objArr[0] = TextUtils.isEmpty(text) ? "" : text;
            accessibilityNodeInfo.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        g0Var.b(d0.e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
