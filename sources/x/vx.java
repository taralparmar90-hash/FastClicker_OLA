package x;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class vx<S> extends y30 {
    public int Z;
    public v9 a0;

    @Override // x.rm
    public final void r(Bundle bundle) {
        super.r(bundle);
        if (bundle == null) {
            bundle = this.k;
        }
        this.Z = bundle.getInt("THEME_RES_ID_KEY");
        th0.l(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.a0 = (v9) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // x.rm
    public final View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(g(), this.Z));
        throw null;
    }

    @Override // x.rm
    public final void w(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Z);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.a0);
    }
}
