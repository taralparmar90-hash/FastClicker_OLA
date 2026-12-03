package x;

/* JADX INFO: loaded from: classes.dex */
public final class r8 extends zk0 {
    public final int c;
    public final int d;

    public r8(zk0 zk0Var, int i, int i2) {
        super(zk0Var);
        this.c = i;
        this.d = i2;
    }

    @Override // x.zk0
    public final void a(s8 s8Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                s8Var.b(31, 5);
                if (i2 > 62) {
                    s8Var.b(i2 - 31, 16);
                } else {
                    s8Var.b(i == 0 ? Math.min(i2, 31) : i2 - 31, 5);
                }
            }
            s8Var.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        int i = this.c;
        sb.append(i);
        sb.append("::");
        sb.append((i + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
