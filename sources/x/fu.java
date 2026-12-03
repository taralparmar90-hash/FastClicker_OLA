package x;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class fu implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ lu f;

    public fu(lu luVar) {
        this.f = luVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        bi biVar;
        if (i == -1 || (biVar = this.f.h) == null) {
            return;
        }
        biVar.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
