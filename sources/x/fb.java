package x;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes.dex */
public final class fb extends oo0 {
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;

    public /* synthetic */ fb(int i, Object obj) {
        this.v = i;
        this.w = obj;
    }

    @Override // x.oo0
    public final void H0(int i) {
        switch (this.v) {
            case 0:
                break;
            default:
                dk0 dk0Var = (dk0) this.w;
                dk0Var.e = true;
                ck0 ck0Var = (ck0) dk0Var.f.get();
                if (ck0Var != null) {
                    ck0Var.a();
                }
                break;
        }
    }

    @Override // x.oo0
    public final void I0(Typeface typeface, boolean z) {
        int i = this.v;
        Object obj = this.w;
        switch (i) {
            case 0:
                Chip chip = (Chip) obj;
                ib ibVar = chip.j;
                chip.setText(ibVar.I0 ? ibVar.J : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    dk0 dk0Var = (dk0) obj;
                    dk0Var.e = true;
                    ck0 ck0Var = (ck0) dk0Var.f.get();
                    if (ck0Var != null) {
                        ck0Var.a();
                    }
                    break;
                }
                break;
        }
    }
}
