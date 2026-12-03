package x;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class we extends zj {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we(yj yjVar, int i) {
        super(yjVar);
        this.e = i;
    }

    @Override // x.zj
    public final void r() {
        switch (this.e) {
            case 0:
                yj yjVar = this.b;
                yjVar.t = null;
                CheckableImageButton checkableImageButton = yjVar.l;
                checkableImageButton.setOnLongClickListener(null);
                yn0.a0(checkableImageButton, null);
                break;
        }
    }
}
