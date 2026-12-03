package x;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class x60 implements ht {
    public static final x60 n = new x60();
    public int f;
    public int g;
    public Handler j;
    public boolean h = true;
    public boolean i = true;
    public final androidx.lifecycle.a k = new androidx.lifecycle.a(this);
    public final kc l = new kc(6, this);
    public final w60 m = new w60(this);

    public final void a() {
        int i = this.g + 1;
        this.g = i;
        if (i == 1) {
            if (this.h) {
                this.k.c0(bt.ON_RESUME);
                this.h = false;
            } else {
                Handler handler = this.j;
                yn0.j(handler);
                handler.removeCallbacks(this.l);
            }
        }
    }

    @Override // x.ht
    public final androidx.lifecycle.a h() {
        return this.k;
    }
}
