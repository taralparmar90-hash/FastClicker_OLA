package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class wq extends pj0 {
    public final /* synthetic */ er e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq(String str, er erVar, int i, int i2) {
        super(str, true);
        this.e = erVar;
        this.f = i;
        this.g = i2;
    }

    @Override // x.pj0
    public final long a() {
        int i = this.f;
        int i2 = this.g;
        er erVar = this.e;
        erVar.getClass();
        try {
            erVar.D.D(i, i2, true);
            return -1L;
        } catch (IOException e) {
            erVar.n(e);
            return -1L;
        }
    }
}
