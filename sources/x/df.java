package x;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class df extends InputStream {
    public static final byte[] j = new byte[0];
    public final LinkedBlockingQueue f = new LinkedBlockingQueue();
    public byte[] g;
    public int h;
    public boolean i;

    public final boolean a() throws IOException {
        if (this.i) {
            return false;
        }
        while (true) {
            byte[] bArr = this.g;
            if (bArr != null && this.h < bArr.length) {
                return true;
            }
            LinkedBlockingQueue linkedBlockingQueue = this.f;
            try {
                byte[] bArr2 = (byte[]) linkedBlockingQueue.take();
                byte[] bArr3 = j;
                if (bArr2 == bArr3) {
                    this.i = true;
                    linkedBlockingQueue.add(bArr3);
                    return false;
                }
                this.g = bArr2;
                this.h = 0;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new IOException("interrupted");
            }
        }
    }

    @Override // java.io.InputStream
    public final int available() {
        byte[] bArr;
        if (this.i) {
            return 0;
        }
        byte[] bArr2 = this.g;
        long jMax = bArr2 == null ? 0L : Math.max(0, bArr2.length - this.h);
        Iterator it = this.f.iterator();
        while (it.hasNext() && (bArr = (byte[]) it.next()) != j) {
            jMax += (long) bArr.length;
            if (jMax >= 2147483647L) {
                return Integer.MAX_VALUE;
            }
        }
        return (int) jMax;
    }

    public final void n(byte[] bArr) {
        LinkedBlockingQueue linkedBlockingQueue = this.f;
        if (bArr.length == 0) {
            bArr = j;
        }
        linkedBlockingQueue.add(bArr);
    }

    @Override // java.io.InputStream
    public final int read() {
        if (!a()) {
            return -1;
        }
        byte[] bArr = this.g;
        int i = this.h;
        this.h = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (!a()) {
            return -1;
        }
        int iMin = Math.min(i2, this.g.length - this.h);
        System.arraycopy(this.g, this.h, bArr, i, iMin);
        this.h += iMin;
        return iMin;
    }
}
