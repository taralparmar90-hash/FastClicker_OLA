package x;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class m7 extends tk0 {
    public static final ReentrantLock h;
    public static final Condition i;
    public static final long j;
    public static final long k;
    public static m7 l;
    public boolean e;
    public m7 f;
    public long g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        yn0.l(conditionNewCondition, "newCondition(...)");
        i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void i() {
        long jC;
        m7 m7Var;
        long j2 = this.c;
        boolean z = this.a;
        if (j2 != 0 || z) {
            ReentrantLock reentrantLock = h;
            reentrantLock.lock();
            try {
                if (!(!this.e)) {
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                this.e = true;
                if (l == null) {
                    l = new m7();
                    j7 j7Var = new j7("Okio Watchdog");
                    j7Var.setDaemon(true);
                    j7Var.start();
                }
                long jNanoTime = System.nanoTime();
                if (j2 != 0 && z) {
                    jC = Math.min(j2, c() - jNanoTime) + jNanoTime;
                } else if (j2 != 0) {
                    jC = j2 + jNanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    jC = c();
                }
                this.g = jC;
                long j3 = this.g - jNanoTime;
                m7 m7Var2 = l;
                yn0.j(m7Var2);
                while (true) {
                    m7Var = m7Var2.f;
                    if (m7Var == null || j3 < m7Var.g - jNanoTime) {
                        break;
                        break;
                    }
                    m7Var2 = m7Var;
                }
                this.f = m7Var;
                m7Var2.f = this;
                if (m7Var2 == l) {
                    i.signal();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean j() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (this.e) {
                this.e = false;
                m7 m7Var = l;
                while (m7Var != null) {
                    m7 m7Var2 = m7Var.f;
                    if (m7Var2 == this) {
                        m7Var.f = this.f;
                        this.f = null;
                    } else {
                        m7Var = m7Var2;
                    }
                }
                return true;
            }
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException k(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void l() {
    }
}
