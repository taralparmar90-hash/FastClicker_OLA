package x;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class gf extends Process {
    public static final byte[] g = new byte[0];
    public final Socket a;
    public final DataOutputStream b;
    public final df c = new df();
    public final df d = new df();
    public volatile Integer e;
    public boolean f;

    public gf(Socket socket, DataInputStream dataInputStream, DataOutputStream dataOutputStream) {
        this.a = socket;
        this.b = dataOutputStream;
        Thread thread = new Thread(new g1(this, 11, dataInputStream), "fc-link-proc");
        thread.setDaemon(true);
        thread.start();
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.e = Integer.valueOf(i);
                }
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        df dfVar = this.c;
        byte[] bArr = g;
        dfVar.n(bArr);
        this.d.n(bArr);
        try {
            this.a.close();
        } catch (IOException unused) {
        }
    }

    @Override // java.lang.Process
    public final void destroy() {
        try {
            synchronized (this.b) {
                this.b.writeByte(6);
                this.b.flush();
            }
        } catch (IOException unused) {
        }
        a(-1);
    }

    @Override // java.lang.Process
    public final int exitValue() {
        Integer num = this.e;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalThreadStateException("process has not exited");
    }

    @Override // java.lang.Process
    public final InputStream getErrorStream() {
        return this.d;
    }

    @Override // java.lang.Process
    public final InputStream getInputStream() {
        return this.c;
    }

    @Override // java.lang.Process
    public final OutputStream getOutputStream() {
        return new ff(this);
    }

    @Override // java.lang.Process
    public final synchronized int waitFor() {
        while (this.e == null) {
            try {
                wait();
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.e.intValue();
    }

    @Override // java.lang.Process
    public final synchronized boolean waitFor(long j, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime() + timeUnit.toNanos(j);
        while (this.e == null) {
            long jNanoTime2 = jNanoTime - System.nanoTime();
            if (jNanoTime2 <= 0) {
                return false;
            }
            TimeUnit.NANOSECONDS.timedWait(this, jNanoTime2);
        }
        return true;
    }
}
