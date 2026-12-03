package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class dr extends pj0 {
    public final /* synthetic */ er e;
    public final /* synthetic */ int f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr(String str, er erVar, int i, long j) {
        super(str, true);
        this.e = erVar;
        this.f = i;
        this.g = j;
    }

    @Override // x.pj0
    public final long a() {
        er erVar = this.e;
        try {
            erVar.D.F(this.f, this.g);
            return -1L;
        } catch (IOException e) {
            erVar.n(e);
            return -1L;
        }
    }
}
