package x;

import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class t10 implements o20 {
    public int f;

    @Override // x.o20
    public final boolean a() {
        return y40.k(this.f);
    }

    @Override // x.o20
    public final Process b() {
        return y40.l(this.f, new String[]{"sh"});
    }

    @Override // x.o20
    public final long c() {
        if (this.f != 1) {
            return y40.i;
        }
        IBinder iBinder = y40.a;
        return hf.i;
    }
}
