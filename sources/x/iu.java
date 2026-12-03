package x;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class iu extends DataSetObserver {
    public final /* synthetic */ lu a;

    public iu(lu luVar) {
        this.a = luVar;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        lu luVar = this.a;
        if (luVar.E.isShowing()) {
            luVar.g();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
