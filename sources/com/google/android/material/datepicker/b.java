package com.google.android.material.datepicker;

import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.R;
import java.util.WeakHashMap;
import x.lp0;
import x.ma0;
import x.xo0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ma0 {
    public final TextView t;
    public final MaterialCalendarGridView u;

    public b(LinearLayout linearLayout, boolean z) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.t = textView;
        WeakHashMap weakHashMap = lp0.a;
        new xo0(R.id.tag_accessibility_heading, 3).b(textView, Boolean.TRUE);
        this.u = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (z) {
            return;
        }
        textView.setVisibility(8);
    }
}
