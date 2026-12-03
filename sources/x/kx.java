package x;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class kx extends ba0 {
    public final /* synthetic */ com.google.android.material.datepicker.c a;
    public final /* synthetic */ MaterialButton b;
    public final /* synthetic */ lx c;

    public kx(lx lxVar, com.google.android.material.datepicker.c cVar, MaterialButton materialButton) {
        this.c = lxVar;
        this.a = cVar;
        this.b = materialButton;
    }

    @Override // x.ba0
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0) {
            recyclerView.announceForAccessibility(this.b.getText());
        }
    }

    @Override // x.ba0
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iK0;
        lx lxVar = this.c;
        if (i < 0) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) lxVar.f0.getLayoutManager();
            View viewM0 = linearLayoutManager.M0(0, linearLayoutManager.v(), false);
            iK0 = viewM0 == null ? -1 : x90.H(viewM0);
        } else {
            iK0 = ((LinearLayoutManager) lxVar.f0.getLayoutManager()).K0();
        }
        com.google.android.material.datepicker.c cVar = this.a;
        Calendar calendarB = un0.b(cVar.c.f.f);
        calendarB.add(2, iK0);
        lxVar.b0 = new dz(calendarB);
        Calendar calendarB2 = un0.b(cVar.c.f.f);
        calendarB2.add(2, iK0);
        calendarB2.set(5, 1);
        Calendar calendarB3 = un0.b(calendarB2);
        calendarB3.get(2);
        calendarB3.get(1);
        calendarB3.getMaximum(7);
        calendarB3.getActualMaximum(5);
        calendarB3.getTimeInMillis();
        this.b.setText(un0.a("yMMMM", Locale.getDefault()).format(new Date(calendarB3.getTimeInMillis())));
    }
}
