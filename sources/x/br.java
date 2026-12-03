package x;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class br extends pj0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ er f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ br(String str, er erVar, int i, Object obj, int i2) {
        super(str, true);
        this.e = i2;
        this.f = erVar;
        this.g = i;
        this.h = obj;
    }

    @Override // x.pj0
    public final long a() {
        switch (this.e) {
            case 0:
                ek ekVar = this.f.q;
                bk bkVar = (bk) this.h;
                ekVar.getClass();
                yn0.m(bkVar, "errorCode");
                synchronized (this.f) {
                    this.f.F.remove(Integer.valueOf(this.g));
                }
                return -1L;
            case 1:
                er erVar = this.f;
                try {
                    int i = this.g;
                    bk bkVar2 = (bk) this.h;
                    erVar.getClass();
                    yn0.m(bkVar2, "statusCode");
                    erVar.D.E(i, bkVar2);
                    break;
                } catch (IOException e) {
                    erVar.n(e);
                }
                return -1L;
            default:
                ek ekVar2 = this.f.q;
                List list = (List) this.h;
                ekVar2.getClass();
                yn0.m(list, "requestHeaders");
                try {
                    this.f.D.E(this.g, bk.CANCEL);
                    synchronized (this.f) {
                        this.f.F.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
        }
    }
}
