package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import x.ez;
import x.f0;
import x.jf;
import x.lx;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {
    public final /* synthetic */ MaterialCalendarGridView f;
    public final /* synthetic */ c g;

    public a(c cVar, MaterialCalendarGridView materialCalendarGridView) {
        this.g = cVar;
        this.f = materialCalendarGridView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        MaterialCalendarGridView materialCalendarGridView = this.f;
        ez ezVarA = materialCalendarGridView.a();
        if (i < ezVarA.a() || i > ezVarA.c()) {
            return;
        }
        f0 f0Var = this.g.d;
        long jLongValue = materialCalendarGridView.a().getItem(i).longValue();
        Object obj = f0Var.f;
        if (jLongValue < ((jf) ((lx) obj).a0.h).f) {
            return;
        }
        ((lx) obj).getClass();
        throw null;
    }
}
