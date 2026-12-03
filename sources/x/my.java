package x;

import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public final class my implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ny f;

    public my(ny nyVar) {
        this.f = nyVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f.c();
    }
}
