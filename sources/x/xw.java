package x;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class xw implements AdapterView.OnItemClickListener {
    public final /* synthetic */ zw f;

    public xw(zw zwVar) {
        this.f = zwVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        zw zwVar = this.f;
        if (i < 0) {
            lu luVar = zwVar.j;
            item = !luVar.E.isShowing() ? null : luVar.h.getSelectedItem();
        } else {
            item = zwVar.getAdapter().getItem(i);
        }
        zw.a(zwVar, item);
        AdapterView.OnItemClickListener onItemClickListener = zwVar.getOnItemClickListener();
        lu luVar2 = zwVar.j;
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                view = luVar2.E.isShowing() ? luVar2.h.getSelectedView() : null;
                i = !luVar2.E.isShowing() ? -1 : luVar2.h.getSelectedItemPosition();
                j = !luVar2.E.isShowing() ? Long.MIN_VALUE : luVar2.h.getSelectedItemId();
            }
            onItemClickListener.onItemClick(luVar2.h, view, i, j);
        }
        luVar2.dismiss();
    }
}
