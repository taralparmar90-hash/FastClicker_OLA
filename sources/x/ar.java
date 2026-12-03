package x;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends pj0 {
    public final /* synthetic */ er e;
    public final /* synthetic */ int f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(String str, er erVar, int i, List list, boolean z) {
        super(str, true);
        this.e = erVar;
        this.f = i;
        this.g = list;
    }

    @Override // x.pj0
    public final long a() {
        ek ekVar = this.e.q;
        List list = this.g;
        ekVar.getClass();
        yn0.m(list, "responseHeaders");
        try {
            this.e.D.E(this.f, bk.CANCEL);
            synchronized (this.e) {
                this.e.F.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
