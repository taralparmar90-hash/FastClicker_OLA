package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class zq extends pj0 {
    public final /* synthetic */ er e;
    public final /* synthetic */ int f;
    public final /* synthetic */ k9 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(String str, er erVar, int i, k9 k9Var, int i2, boolean z) {
        super(str, true);
        this.e = erVar;
        this.f = i;
        this.g = k9Var;
        this.h = i2;
    }

    @Override // x.pj0
    public final long a() {
        try {
            ek ekVar = this.e.q;
            k9 k9Var = this.g;
            int i = this.h;
            ekVar.getClass();
            yn0.m(k9Var, "source");
            k9Var.k(i);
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
