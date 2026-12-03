package x;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class fx implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ com.google.android.material.datepicker.c g;
    public final /* synthetic */ lx h;

    public /* synthetic */ fx(lx lxVar, com.google.android.material.datepicker.c cVar, int i) {
        this.f = i;
        this.h = lxVar;
        this.g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        com.google.android.material.datepicker.c cVar = this.g;
        lx lxVar = this.h;
        switch (i) {
            case 0:
                int iK0 = ((LinearLayoutManager) lxVar.f0.getLayoutManager()).K0() - 1;
                if (iK0 >= 0) {
                    Calendar calendarB = un0.b(cVar.c.f.f);
                    calendarB.add(2, iK0);
                    lxVar.F(new dz(calendarB));
                }
                break;
            default:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) lxVar.f0.getLayoutManager();
                View viewM0 = linearLayoutManager.M0(0, linearLayoutManager.v(), false);
                int iH = (viewM0 == null ? -1 : x90.H(viewM0)) + 1;
                if (iH < lxVar.f0.getAdapter().a()) {
                    Calendar calendarB2 = un0.b(cVar.c.f.f);
                    calendarB2.add(2, iH);
                    lxVar.F(new dz(calendarB2));
                }
                break;
        }
    }
}
