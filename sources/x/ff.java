package x;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class ff extends OutputStream {
    public final /* synthetic */ gf f;

    public ff(gf gfVar) {
        this.f = gfVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f.b) {
            try {
                gf gfVar = this.f;
                if (gfVar.f) {
                    return;
                }
                gfVar.f = true;
                gfVar.b.writeByte(5);
                this.f.b.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        synchronized (this.f.b) {
            this.f.b.flush();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        synchronized (this.f.b) {
            yn0.q0(this.f.b, bArr, i, i2);
        }
    }
}
