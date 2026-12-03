package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class vq extends pj0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ er f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vq(String str, er erVar, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = erVar;
        this.g = obj;
    }

    @Override // x.pj0
    public final long a() {
        switch (this.e) {
            case 0:
                er erVar = this.f;
                erVar.g.a(erVar, ((pa0) this.g).f);
                break;
            default:
                try {
                    this.f.g.b((lr) this.g);
                } catch (IOException e) {
                    a40 a40Var = a40.a;
                    a40 a40Var2 = a40.a;
                    String str = "Http2Connection.Listener failure for " + this.f.i;
                    a40Var2.getClass();
                    a40.i(str, 4, e);
                    try {
                        ((lr) this.g).c(bk.PROTOCOL_ERROR, e);
                    } catch (IOException unused) {
                    }
                }
                break;
        }
        return -1L;
    }
}
