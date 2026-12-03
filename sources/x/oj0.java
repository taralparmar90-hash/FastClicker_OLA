package x;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class oj0 {
    public int a;
    public int b;
    public int c;
    public Object d;

    public oj0() {
        if (li.g == null) {
            li.g = new li();
        }
    }

    public final int a(int i) {
        if (i < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i);
        }
        return 0;
    }

    public final void b(int i, ByteBuffer byteBuffer) {
        short s;
        this.d = byteBuffer;
        if (byteBuffer != null) {
            this.a = i;
            int i2 = i - byteBuffer.getInt(i);
            this.b = i2;
            s = ((ByteBuffer) this.d).getShort(i2);
        } else {
            s = 0;
            this.a = 0;
            this.b = 0;
        }
        this.c = s;
    }
}
