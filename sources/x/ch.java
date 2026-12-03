package x;

import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ch {
    public ThreadPoolExecutor a;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public final void a(a90 a90Var) {
        yn0.m(a90Var, "call");
        a90Var.g.decrementAndGet();
        ArrayDeque arrayDeque = this.c;
        synchronized (this) {
            if (!arrayDeque.remove(a90Var)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:22:0x0062, B:24:0x0066, B:27:0x009b), top: B:50:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0066, please report this as an issue */
    public final void b() {
        int size;
        int i;
        a90 a90Var;
        byte[] bArr = wn0.a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.b.iterator();
                yn0.l(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    a90 a90Var2 = (a90) it.next();
                    if (this.c.size() >= 64) {
                        break;
                    }
                    if (a90Var2.g.get() < 5) {
                        it.remove();
                        a90Var2.g.incrementAndGet();
                        arrayList.add(a90Var2);
                        this.c.add(a90Var2);
                    }
                }
                synchronized (this) {
                    this.c.size();
                    this.d.size();
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    a90Var = (a90) arrayList.get(i);
                    synchronized (this) {
                        try {
                            if (this.a == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String str = wn0.f + " Dispatcher";
                                yn0.m(str, "name");
                                this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new vn0(str, false));
                            }
                            ThreadPoolExecutor threadPoolExecutor = this.a;
                            yn0.j(threadPoolExecutor);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    a90Var.getClass();
                    d90 d90Var = a90Var.h;
                    ch chVar = d90Var.f.f;
                    byte[] bArr2 = wn0.a;
                    try {
                        try {
                            threadPoolExecutor.execute(a90Var);
                        } catch (Throwable th2) {
                            d90Var.f.f.a(a90Var);
                            throw th2;
                        }
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        d90Var.h(interruptedIOException);
                        a90Var.f.a(d90Var, interruptedIOException);
                        d90Var.f.f.a(a90Var);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        while (i < size) {
            a90Var = (a90) arrayList.get(i);
            synchronized (this) {
                if (this.a == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String str2 = wn0.f + " Dispatcher";
                    yn0.m(str2, "name");
                    this.a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new vn0(str2, false));
                }
                ThreadPoolExecutor threadPoolExecutor2 = this.a;
                yn0.j(threadPoolExecutor2);
                a90Var.getClass();
                d90 d90Var2 = a90Var.h;
                ch chVar2 = d90Var2.f.f;
                byte[] bArr3 = wn0.a;
                threadPoolExecutor2.execute(a90Var);
            }
        }
    }
}
