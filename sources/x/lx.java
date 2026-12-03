package x;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lx<S> extends y30 {
    public static final /* synthetic */ int k0 = 0;
    public int Z;
    public v9 a0;
    public dz b0;
    public int c0;
    public w9 d0;
    public RecyclerView e0;
    public RecyclerView f0;
    public View g0;
    public View h0;
    public View i0;
    public View j0;

    public final void F(dz dzVar) {
        RecyclerView recyclerView;
        gx gxVar;
        com.google.android.material.datepicker.c cVar = (com.google.android.material.datepicker.c) this.f0.getAdapter();
        int iD = cVar.c.f.d(dzVar);
        int iD2 = iD - cVar.c.f.d(this.b0);
        int i = 0;
        boolean z = Math.abs(iD2) > 3;
        boolean z2 = iD2 > 0;
        this.b0 = dzVar;
        if (z && z2) {
            this.f0.a0(iD - 3);
            recyclerView = this.f0;
            gxVar = new gx(iD, i, this);
        } else if (z) {
            this.f0.a0(iD + 3);
            recyclerView = this.f0;
            gxVar = new gx(iD, i, this);
        } else {
            recyclerView = this.f0;
            gxVar = new gx(iD, i, this);
        }
        recyclerView.post(gxVar);
    }

    public final void G(int i) {
        this.c0 = i;
        if (i == 2) {
            this.e0.getLayoutManager().n0(this.b0.h - ((at0) this.e0.getAdapter()).c.a0.f.h);
            this.i0.setVisibility(0);
            this.j0.setVisibility(8);
            this.g0.setVisibility(8);
            this.h0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.i0.setVisibility(8);
            this.j0.setVisibility(0);
            this.g0.setVisibility(0);
            this.h0.setVisibility(0);
            F(this.b0);
        }
    }

    @Override // x.rm
    public final void r(Bundle bundle) {
        super.r(bundle);
        if (bundle == null) {
            bundle = this.k;
        }
        this.Z = bundle.getInt("THEME_RES_ID_KEY");
        th0.l(bundle.getParcelable("GRID_SELECTOR_KEY"));
        this.a0 = (v9) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        th0.l(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.b0 = (dz) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // x.rm
    public final View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        s30 s30Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(g(), this.Z);
        this.d0 = new w9(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        dz dzVar = this.a0.f;
        int i3 = 1;
        int i4 = 0;
        if (rx.J(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.fastclicker.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.fastclicker.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = B().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.fastclicker.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.fastclicker.R.dimen.mtrl_calendar_days_of_week_height);
        int i5 = ez.d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_calendar_month_vertical_padding) * (i5 - 1)) + (resources.getDimensionPixelSize(com.fastclicker.R.dimen.mtrl_calendar_day_height) * i5) + resources.getDimensionPixelOffset(com.fastclicker.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.fastclicker.R.id.mtrl_calendar_days_of_week);
        lp0.l(gridView, new hx(i4, this));
        int i6 = this.a0.j;
        gridView.setAdapter((ListAdapter) (i6 > 0 ? new lf(i6) : new lf()));
        gridView.setNumColumns(dzVar.i);
        gridView.setEnabled(false);
        this.f0 = (RecyclerView) viewInflate.findViewById(com.fastclicker.R.id.mtrl_calendar_months);
        g();
        this.f0.setLayoutManager(new ix(this, i2, i2));
        this.f0.setTag("MONTHS_VIEW_GROUP_TAG");
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(contextThemeWrapper, this.a0, new f0(this));
        this.f0.setAdapter(cVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.fastclicker.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(com.fastclicker.R.id.mtrl_calendar_year_selector_frame);
        this.e0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.e0.setLayoutManager(new GridLayoutManager(integer));
            this.e0.setAdapter(new at0(this));
            this.e0.g(new jx(this));
        }
        if (viewInflate.findViewById(com.fastclicker.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.fastclicker.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            int i7 = 2;
            lp0.l(materialButton, new hx(i7, this));
            View viewFindViewById = viewInflate.findViewById(com.fastclicker.R.id.month_navigation_previous);
            this.g0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.fastclicker.R.id.month_navigation_next);
            this.h0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.i0 = viewInflate.findViewById(com.fastclicker.R.id.mtrl_calendar_year_selector_frame);
            this.j0 = viewInflate.findViewById(com.fastclicker.R.id.mtrl_calendar_day_selector_frame);
            G(1);
            materialButton.setText(this.b0.c());
            this.f0.h(new kx(this, cVar, materialButton));
            materialButton.setOnClickListener(new q2(i7, this));
            this.h0.setOnClickListener(new fx(this, cVar, i3));
            this.g0.setOnClickListener(new fx(this, cVar, i4));
        }
        if (!rx.J(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (s30Var = new s30()).a) != (recyclerView = this.f0)) {
            oh0 oh0Var = s30Var.b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.j0;
                if (arrayList != null) {
                    arrayList.remove(oh0Var);
                }
                s30Var.a.setOnFlingListener(null);
            }
            s30Var.a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                s30Var.a.h(oh0Var);
                s30Var.a.setOnFlingListener(s30Var);
                new Scroller(s30Var.a.getContext(), new DecelerateInterpolator());
                s30Var.f();
            }
        }
        this.f0.a0(cVar.c.f.d(this.b0));
        lp0.l(this.f0, new hx(i3, this));
        return viewInflate;
    }

    @Override // x.rm
    public final void w(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Z);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.a0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.b0);
    }
}
