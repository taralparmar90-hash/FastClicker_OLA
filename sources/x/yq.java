package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class yq implements io {
    public final hr f;
    public final /* synthetic */ er g;

    public yq(er erVar, hr hrVar) {
        this.g = erVar;
        this.f = hrVar;
    }

    @Override // x.io
    public final Object a() throws Throwable {
        bk bkVar;
        er erVar = this.g;
        hr hrVar = this.f;
        bk bkVar2 = bk.INTERNAL_ERROR;
        IOException e = null;
        try {
            try {
                hrVar.n(this);
                while (hrVar.a(false, this)) {
                }
                bkVar = bk.NO_ERROR;
                try {
                    bkVar2 = bk.CANCEL;
                    erVar.a(bkVar, bkVar2, null);
                } catch (IOException e2) {
                    e = e2;
                    bkVar2 = bk.PROTOCOL_ERROR;
                    erVar.a(bkVar2, bkVar2, e);
                }
            } catch (IOException e3) {
                e = e3;
                bkVar = bkVar2;
            } catch (Throwable th) {
                th = th;
                bkVar = bkVar2;
                erVar.a(bkVar, bkVar2, e);
                wn0.b(hrVar);
                throw th;
            }
            wn0.b(hrVar);
            return rn0.a;
        } catch (Throwable th2) {
            th = th2;
            erVar.a(bkVar, bkVar2, e);
            wn0.b(hrVar);
            throw th;
        }
    }
}
