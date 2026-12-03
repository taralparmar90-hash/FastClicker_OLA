package x;

import android.os.Handler;
import android.widget.AbsListView;

/* JADX INFO: loaded from: classes.dex */
public final class ju implements AbsListView.OnScrollListener {
    public final /* synthetic */ lu a;

    public ju(lu luVar) {
        this.a = luVar;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            lu luVar = this.a;
            if (luVar.E.getInputMethodMode() == 2 || luVar.E.getContentView() == null) {
                return;
            }
            Handler handler = luVar.A;
            eu euVar = luVar.w;
            handler.removeCallbacks(euVar);
            euVar.run();
        }
    }
}
