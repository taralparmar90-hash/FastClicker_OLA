package x;

/* JADX INFO: loaded from: classes.dex */
public final class lh0 extends zk0 {
    public final short c;
    public final short d;

    public lh0(zk0 zk0Var, int i, int i2) {
        super(zk0Var);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // x.zk0
    public final void a(s8 s8Var, byte[] bArr) {
        s8Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((1 << s) | (((1 << s) - 1) & this.c) | (1 << s)).substring(1) + '>';
    }
}
