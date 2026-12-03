package x;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class kk extends vs {
    public final /* synthetic */ lk h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(lk lkVar) {
        super(15);
        this.h = lkVar;
    }

    @Override // x.vs
    public final g0 B(int i) {
        lk lkVar = this.h;
        int i2 = i == 2 ? lkVar.k : lkVar.l;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return t(i2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    @Override // x.vs
    public final boolean D(int i, int i2, Bundle bundle) {
        int i3;
        lk lkVar = this.h;
        View view = lkVar.i;
        if (i == -1) {
            WeakHashMap weakHashMap = lp0.a;
            return view.performAccessibilityAction(i2, bundle);
        }
        boolean z = true;
        if (i2 == 1) {
            return lkVar.p(i);
        }
        if (i2 == 2) {
            return lkVar.j(i);
        }
        boolean z2 = false;
        if (i2 == 64) {
            AccessibilityManager accessibilityManager = lkVar.h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i3 = lkVar.k) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    lkVar.k = Integer.MIN_VALUE;
                    lkVar.i.invalidate();
                    lkVar.q(i3, 65536);
                }
                lkVar.k = i;
                view.invalidate();
                lkVar.q(i, 32768);
            } else {
                z = false;
            }
        } else {
            if (i2 != 128) {
                gb gbVar = (gb) lkVar;
                if (i2 != 16) {
                    return false;
                }
                Chip chip = gbVar.q;
                if (i == 0) {
                    return chip.performClick();
                }
                if (i != 1) {
                    return false;
                }
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.m;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z2 = true;
                }
                if (!chip.f13x) {
                    return z2;
                }
                chip.w.q(1, 1);
                return z2;
            }
            if (lkVar.k == i) {
                lkVar.k = Integer.MIN_VALUE;
                view.invalidate();
                lkVar.q(i, 65536);
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // x.vs
    public final g0 t(int i) {
        return new g0(AccessibilityNodeInfo.obtain(this.h.n(i).a));
    }
}
