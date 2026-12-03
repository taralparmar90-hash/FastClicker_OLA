package com.google.android.material.datepicker;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fastclicker.R;
import java.util.Calendar;
import x.dz;
import x.ez;
import x.f0;
import x.lx;
import x.ma0;
import x.p90;
import x.rx;
import x.un0;
import x.v9;
import x.y90;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p90 {
    public final v9 c;
    public final f0 d;
    public final int e;

    public c(ContextThemeWrapper contextThemeWrapper, v9 v9Var, f0 f0Var) {
        dz dzVar = v9Var.f;
        dz dzVar2 = v9Var.i;
        if (dzVar.f.compareTo(dzVar2.f) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (dzVar2.f.compareTo(v9Var.g.f) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        int i = ez.d;
        int i2 = lx.k0;
        this.e = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i) + (rx.J(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.c = v9Var;
        this.d = f0Var;
        if (this.a.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.b = true;
    }

    @Override // x.p90
    public final int a() {
        return this.c.l;
    }

    @Override // x.p90
    public final long b(int i) {
        Calendar calendarB = un0.b(this.c.f.f);
        calendarB.add(2, i);
        return new dz(calendarB).f.getTimeInMillis();
    }

    @Override // x.p90
    public final void c(ma0 ma0Var, int i) {
        b bVar = (b) ma0Var;
        v9 v9Var = this.c;
        Calendar calendarB = un0.b(v9Var.f.f);
        calendarB.add(2, i);
        dz dzVar = new dz(calendarB);
        bVar.t.setText(dzVar.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.u.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !dzVar.equals(materialCalendarGridView.a().a)) {
            new ez(dzVar, v9Var);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    @Override // x.p90
    public final ma0 d(RecyclerView recyclerView) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, (ViewGroup) recyclerView, false);
        if (!rx.J(recyclerView.getContext(), android.R.attr.windowFullscreen)) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new y90(-1, this.e));
        return new b(linearLayout, true);
    }
}
