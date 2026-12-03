package x;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.R;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class rx<S> extends yg {
    public static final /* synthetic */ int L0 = 0;
    public CharSequence A0;
    public int B0;
    public CharSequence C0;
    public int D0;
    public CharSequence E0;
    public TextView F0;
    public CheckableImageButton G0;
    public ux H0;
    public boolean I0;
    public CharSequence J0;
    public CharSequence K0;
    public final LinkedHashSet n0;
    public final LinkedHashSet o0;
    public int p0;
    public y30 q0;
    public v9 r0;
    public lx s0;
    public int t0;
    public CharSequence u0;
    public boolean v0;
    public int w0;
    public int x0;
    public CharSequence y0;
    public int z0;

    public rx() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.n0 = new LinkedHashSet();
        this.o0 = new LinkedHashSet();
    }

    public static int I(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarC = un0.c();
        calendarC.set(5, 1);
        Calendar calendarB = un0.b(calendarC);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean J(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(oo0.b1(R.attr.materialCalendarStyle, context, lx.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // x.yg
    public final Dialog G() {
        Context contextB = B();
        B();
        int i = this.p0;
        if (i == 0) {
            H();
            throw null;
        }
        Dialog dialog = new Dialog(contextB, i);
        Context context = dialog.getContext();
        this.v0 = J(context, android.R.attr.windowFullscreen);
        this.H0 = new ux(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, m70.n, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.H0.j(context);
        this.H0.l(ColorStateList.valueOf(color));
        ux uxVar = this.H0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = lp0.a;
        uxVar.k(cp0.e(decorView));
        return dialog;
    }

    public final void H() {
        th0.l(this.k.getParcelable("DATE_SELECTOR_KEY"));
    }

    @Override // x.yg, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.n0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // x.yg, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.o0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.J;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // x.yg, x.rm
    public final void r(Bundle bundle) {
        super.r(bundle);
        if (bundle == null) {
            bundle = this.k;
        }
        this.p0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        th0.l(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.r0 = (v9) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        th0.l(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.t0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.u0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.w0 = bundle.getInt("INPUT_MODE_KEY");
        this.x0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.y0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.z0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.A0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.B0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.C0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.D0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.E0 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.u0;
        if (text == null) {
            text = B().getResources().getText(this.t0);
        }
        this.J0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.K0 = text;
    }

    @Override // x.rm
    public final View s(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindViewById;
        LinearLayout.LayoutParams layoutParams;
        View viewInflate = layoutInflater.inflate(this.v0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.v0) {
            viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_frame);
            layoutParams = new LinearLayout.LayoutParams(I(context), -2);
        } else {
            viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_main_pane);
            layoutParams = new LinearLayout.LayoutParams(I(context), -1);
        }
        viewFindViewById.setLayoutParams(layoutParams);
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        WeakHashMap weakHashMap = lp0.a;
        textView.setAccessibilityLiveRegion(1);
        this.G0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.F0 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.G0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.G0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, eq.t(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], eq.t(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.G0.setChecked(this.w0 != 0);
        lp0.l(this.G0, null);
        this.G0.setContentDescription(this.G0.getContext().getString(this.w0 == 1 ? R.string.mtrl_picker_toggle_to_calendar_input_mode : R.string.mtrl_picker_toggle_to_text_input_mode));
        this.G0.setOnClickListener(new qx(0, this));
        H();
        throw null;
    }

    @Override // x.yg, x.rm
    public final void w(Bundle bundle) {
        super.w(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.p0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        v9 v9Var = this.r0;
        t9 t9Var = new t9();
        int i = t9.b;
        int i2 = t9.b;
        long j = v9Var.f.k;
        long j2 = v9Var.g.k;
        t9Var.a = Long.valueOf(v9Var.i.k);
        int i3 = v9Var.j;
        lx lxVar = this.s0;
        dz dzVar = lxVar == null ? null : lxVar.b0;
        if (dzVar != null) {
            t9Var.a = Long.valueOf(dzVar.k);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", v9Var.h);
        dz dzVarB = dz.b(j);
        dz dzVarB2 = dz.b(j2);
        u9 u9Var = (u9) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = t9Var.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new v9(dzVarB, dzVarB2, u9Var, l == null ? null : dz.b(l.longValue()), i3));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.t0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.u0);
        bundle.putInt("INPUT_MODE_KEY", this.w0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.x0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.y0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.z0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.A0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.B0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.C0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.D0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.E0);
    }

    @Override // x.yg, x.rm
    public final void x() {
        li qs0Var;
        li qs0Var2;
        super.x();
        Dialog dialog = this.j0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.v0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.H0);
            if (!this.I0) {
                View viewFindViewById = C().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListO = oo0.O(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListO != null ? Integer.valueOf(colorStateListO.getDefaultColor()) : null;
                int i = Build.VERSION.SDK_INT;
                boolean z = false;
                boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                int iM = oo0.M(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    numValueOf = Integer.valueOf(iM);
                }
                Integer numValueOf2 = Integer.valueOf(iM);
                if (i >= 35) {
                    window.setDecorFitsSystemWindows(false);
                } else if (i >= 30) {
                    n9.d(window, false);
                } else {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1792);
                }
                window.getContext();
                int iD = i < 27 ? hc.d(oo0.M(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iD);
                boolean z3 = oo0.e0(0) || oo0.e0(numValueOf.intValue());
                vs vsVar = new vs(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    ss0 ss0Var = new ss0(window.getInsetsController(), vsVar);
                    ss0Var.j = window;
                    qs0Var = ss0Var;
                } else if (i2 >= 30) {
                    rs0 rs0Var = new rs0(window.getInsetsController(), vsVar);
                    rs0Var.j = window;
                    qs0Var = rs0Var;
                } else {
                    qs0Var = i2 >= 26 ? new qs0(window, vsVar) : new ps0(window, vsVar);
                }
                qs0Var.v(z3);
                boolean zE0 = oo0.e0(numValueOf2.intValue());
                if (oo0.e0(iD) || (iD == 0 && zE0)) {
                    z = true;
                }
                vs vsVar2 = new vs(window.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    ss0 ss0Var2 = new ss0(window.getInsetsController(), vsVar2);
                    ss0Var2.j = window;
                    qs0Var2 = ss0Var2;
                } else if (i3 >= 30) {
                    rs0 rs0Var2 = new rs0(window.getInsetsController(), vsVar2);
                    rs0Var2.j = window;
                    qs0Var2 = rs0Var2;
                } else {
                    qs0Var2 = i3 >= 26 ? new qs0(window, vsVar2) : new ps0(window, vsVar2);
                }
                qs0Var2.u(z);
                int paddingTop = viewFindViewById.getPaddingTop();
                int i4 = viewFindViewById.getLayoutParams().height;
                nd ndVar = new nd();
                ndVar.i = this;
                ndVar.f = i4;
                ndVar.h = viewFindViewById;
                ndVar.g = paddingTop;
                WeakHashMap weakHashMap = lp0.a;
                cp0.l(viewFindViewById, ndVar);
                this.I0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = B().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.H0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView2 = window.getDecorView();
            Dialog dialog2 = this.j0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView2.setOnTouchListener(new es(dialog2, rect));
        }
        B();
        int i5 = this.p0;
        if (i5 == 0) {
            H();
            throw null;
        }
        H();
        v9 v9Var = this.r0;
        lx lxVar = new lx();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i5);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", v9Var);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", v9Var.i);
        lxVar.E(bundle);
        this.s0 = lxVar;
        y30 y30Var = lxVar;
        if (this.w0 == 1) {
            H();
            v9 v9Var2 = this.r0;
            vx vxVar = new vx();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", i5);
            bundle2.putParcelable("DATE_SELECTOR_KEY", null);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", v9Var2);
            vxVar.E(bundle2);
            y30Var = vxVar;
        }
        this.q0 = y30Var;
        this.F0.setText((this.w0 == 1 && B().getResources().getConfiguration().orientation == 2) ? this.K0 : this.J0);
        H();
        g();
        throw null;
    }

    @Override // x.yg, x.rm
    public final void y() {
        this.q0.Y.clear();
        super.y();
    }
}
