package x;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l40 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ int j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;

    public /* synthetic */ l40(zr zrVar, jd0 jd0Var, String str, int i, int i2, int i3) {
        this.f = 2;
        this.g = zrVar;
        this.i = jd0Var;
        this.h = str;
        this.j = i;
        this.k = i2;
        this.l = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                m40 m40Var = (m40) this.g;
                String str = this.h;
                we0 we0Var = (we0) this.i;
                int i = this.j;
                int i2 = this.k;
                int i3 = this.l;
                if (!str.equals(m40Var.i) || !m40Var.h.D0() || !m40Var.t(i, i2, i3, we0Var, str)) {
                    m40Var.p(str);
                }
                break;
            case 1:
                m40 m40Var2 = (m40) this.g;
                String str2 = this.h;
                we0 we0Var2 = (we0) this.i;
                int i4 = this.j;
                int i5 = this.k;
                int i6 = this.l;
                if (!m40Var2.m(i4, i5, i6, we0Var2, str2)) {
                    m40Var2.p(str2);
                } else {
                    m40Var2.g(i4, i5, i6, 300L, we0Var2, str2);
                }
                break;
            default:
                u10 u10Var = (u10) this.g;
                x10 x10Var = (x10) this.i;
                if (u10Var != null) {
                    String[] strArr = y10.a;
                    if (!u10Var.a()) {
                        if (x10Var != null) {
                            x10Var.b(true);
                        }
                    }
                }
                boolean zT = y10.T(this.h);
                if (!zT) {
                    int i7 = this.j;
                    int i8 = this.k;
                    int i9 = this.l;
                    zT = i7 <= 0 ? y10.y(new String[]{"input", "tap", String.valueOf(i8), String.valueOf(i9)}) : y10.y(new String[]{"input", "swipe", String.valueOf(i8), String.valueOf(i9), String.valueOf(i8), String.valueOf(i9), String.valueOf(i7)});
                }
                if (x10Var != null) {
                    try {
                        x10Var.b(zT);
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
        }
    }

    public /* synthetic */ l40(m40 m40Var, String str, we0 we0Var, int i, int i2, int i3, int i4) {
        this.f = i4;
        this.g = m40Var;
        this.h = str;
        this.i = we0Var;
        this.j = i;
        this.k = i2;
        this.l = i3;
    }
}
