package x;

/* JADX INFO: loaded from: classes.dex */
public final class e40 extends d40 {
    public final Object d;

    public e40(int i) {
        super(i, 1);
        this.d = new Object();
    }

    @Override // x.d40
    public final Object a() {
        Object objA;
        synchronized (this.d) {
            objA = super.a();
        }
        return objA;
    }

    @Override // x.d40
    public final boolean b(Object obj) {
        boolean zB;
        synchronized (this.d) {
            zB = super.b(obj);
        }
        return zB;
    }
}
