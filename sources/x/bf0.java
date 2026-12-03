package x;

/* JADX INFO: loaded from: classes.dex */
public final class bf0 extends va0 {
    @Override // x.va0
    public final void J(float f, float f2, dh0 dh0Var) {
        dh0Var.d(f2 * f, 180.0f, 90.0f);
        float f3 = f2 * 2.0f * f;
        zg0 zg0Var = new zg0(0.0f, 0.0f, f3, f3);
        zg0Var.f = 180.0f;
        zg0Var.g = 90.0f;
        dh0Var.g.add(zg0Var);
        xg0 xg0Var = new xg0(zg0Var);
        dh0Var.a(180.0f);
        dh0Var.h.add(xg0Var);
        dh0Var.e = 270.0f;
        float f4 = (0.0f + f3) * 0.5f;
        float f5 = (f3 - 0.0f) / 2.0f;
        double d = 270.0f;
        dh0Var.c = (((float) Math.cos(Math.toRadians(d))) * f5) + f4;
        dh0Var.d = (f5 * ((float) Math.sin(Math.toRadians(d)))) + f4;
    }
}
