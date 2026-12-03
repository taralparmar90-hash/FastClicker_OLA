package x;

import android.R;
import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes.dex */
public final class sx extends h5 {
    public static final int[][] l = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList j;
    public boolean k;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.j == null) {
            int iN = oo0.N(this, com.fastclicker.R.attr.colorControlActivated);
            int iN2 = oo0.N(this, com.fastclicker.R.attr.colorOnSurface);
            int iN3 = oo0.N(this, com.fastclicker.R.attr.colorSurface);
            this.j = new ColorStateList(l, new int[]{oo0.u0(1.0f, iN3, iN), oo0.u0(0.54f, iN3, iN2), oo0.u0(0.38f, iN3, iN2), oo0.u0(0.38f, iN3, iN2)});
        }
        return this.j;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.k && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.k = z;
        setButtonTintList(z ? getMaterialThemeColorsTintList() : null);
    }
}
