package x;

import android.os.Build;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class p20 {
    public static final AtomicInteger l = new AtomicInteger();
    public static final Set m = Collections.newSetFromMap(new IdentityHashMap());
    public static final ThreadPoolExecutor n;
    public static final ThreadPoolExecutor o;
    public o20 a;
    public long b;
    public final ScheduledExecutorService c;
    public final int d;
    public final ReentrantLock e;
    public Process f;
    public BufferedWriter g;
    public BufferedReader h;
    public long i;
    public boolean j;
    public final ConcurrentHashMap.KeySetView k;

    static {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        n = new ThreadPoolExecutor(2, 2, 0L, timeUnit, new ArrayBlockingQueue(4), new c10(16), new ThreadPoolExecutor.AbortPolicy());
        o = new ThreadPoolExecutor(2, 2, 0L, timeUnit, new ArrayBlockingQueue(4), new c10(17), new ThreadPoolExecutor.AbortPolicy());
    }

    public p20(ScheduledExecutorService scheduledExecutorService) {
        int i = Build.VERSION.SDK_INT;
        this.e = new ReentrantLock();
        this.k = ConcurrentHashMap.newKeySet();
        this.c = scheduledExecutorService;
        this.d = i;
    }

    public static void d(Process process) {
        try {
            process.destroy();
        } catch (RuntimeException unused) {
        }
        try {
            process.getOutputStream().close();
        } catch (IOException | RuntimeException unused2) {
        }
        try {
            process.getInputStream().close();
        } catch (IOException | RuntimeException unused3) {
        }
        try {
            process.getErrorStream().close();
        } catch (IOException | RuntimeException unused4) {
        }
    }

    public static void f(Process process) {
        if (process == null) {
            return;
        }
        Set set = m;
        synchronized (set) {
            try {
                if (set.add(process)) {
                    l.incrementAndGet();
                    try {
                        n.execute(new h10(process, 1));
                    } catch (RejectedExecutionException unused) {
                        l.decrementAndGet();
                        Set set2 = m;
                        synchronized (set2) {
                            set2.remove(process);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void g(Process process) {
        if (Build.VERSION.SDK_INT >= 26) {
            process.waitFor(30000L, TimeUnit.MILLISECONDS);
            return;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(30000L) + System.nanoTime();
        while (System.nanoTime() < nanos) {
            try {
                process.exitValue();
                return;
            } catch (IllegalThreadStateException unused) {
                Thread.sleep(20L);
            }
        }
    }

    public final boolean a() {
        o20 o20Var = this.a;
        return o20Var == null || (o20Var.a() && this.a.c() == this.b);
    }

    public final void b() {
        ReentrantLock reentrantLock = this.e;
        if (reentrantLock.tryLock()) {
            try {
                ConcurrentHashMap.KeySetView keySetView = this.k;
                Iterator it = keySetView.iterator();
                while (it.hasNext()) {
                    f((Process) it.next());
                }
                keySetView.clear();
                Process process = this.f;
                this.f = null;
                this.g = null;
                this.h = null;
                if (process != null) {
                    d(process);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void c() {
        Process process = this.f;
        this.f = null;
        this.g = null;
        this.h = null;
        f(process);
    }

    public final boolean e() {
        final Process process = this.f;
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        StringBuilder sb = new StringBuilder("__FC_OLA_RESULT_");
        long j = this.i + 1;
        this.i = j;
        sb.append(j);
        sb.append(":");
        String string = sb.toString();
        long jNanoTime = System.nanoTime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long nanos = timeUnit.toNanos(1500L) + jNanoTime;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        try {
            try {
                scheduledFutureSchedule = this.c.schedule(new Runnable() { // from class: x.n20
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            p20.f(process);
                        }
                    }
                }, 1500L, timeUnit);
                this.g.write(":");
                this.g.write("\nprintf '" + string + "%s\\n' \"$?\"\n");
                this.g.flush();
                StringBuilder sb2 = new StringBuilder();
                int i = 0;
                while (!atomicBoolean.get() && System.nanoTime() < nanos && i < 32) {
                    if (this.h.ready()) {
                        int i2 = this.h.read();
                        if (i2 < 0) {
                            break;
                        }
                        if (i2 == 10) {
                            String strTrim = sb2.toString().trim();
                            sb2.setLength(0);
                            i++;
                            if (strTrim.startsWith(string)) {
                                if (!atomicBoolean.compareAndSet(false, true)) {
                                    break;
                                }
                                if (!strTrim.equals(string + "0")) {
                                    break;
                                }
                                atomicBoolean.set(true);
                                if (scheduledFutureSchedule == null) {
                                    return true;
                                }
                                scheduledFutureSchedule.cancel(false);
                                return true;
                            }
                        } else {
                            if (sb2.length() >= 4096) {
                                break;
                            }
                            sb2.append((char) i2);
                        }
                        c();
                        return false;
                    }
                    LockSupport.parkNanos(200000L);
                }
                if (!atomicBoolean.get() && System.nanoTime() >= nanos) {
                    atomicBoolean.compareAndSet(false, true);
                }
                atomicBoolean.set(true);
                if (scheduledFutureSchedule != null) {
                    scheduledFutureSchedule.cancel(false);
                }
            } catch (Throwable th) {
                atomicBoolean.set(true);
                if (scheduledFutureSchedule != null) {
                    scheduledFutureSchedule.cancel(false);
                }
                throw th;
            }
        } catch (IOException | RuntimeException unused) {
            atomicBoolean.set(true);
            if (scheduledFutureSchedule != null) {
            }
        }
        c();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x008a A[Catch: all -> 0x002c, Exception -> 0x00e5, TRY_LEAVE, TryCatch #4 {Exception -> 0x00e5, blocks: (B:5:0x000c, B:9:0x0016, B:11:0x001a, B:13:0x001e, B:15:0x0028, B:18:0x002f, B:20:0x0033, B:23:0x0039, B:24:0x003c, B:26:0x0049, B:27:0x0050, B:30:0x0057, B:32:0x005b, B:49:0x0083, B:51:0x008a, B:46:0x007e, B:47:0x0081, B:59:0x0099, B:64:0x00a6), top: B:79:0x000c, outer: #6 }] */
    public final boolean h(o20 o20Var) {
        boolean z;
        Process process;
        o20 o20Var2;
        ReentrantLock reentrantLock = this.e;
        try {
            if (!reentrantLock.tryLock()) {
                return false;
            }
            try {
                if (!o20Var.a()) {
                    reentrantLock.unlock();
                    return false;
                }
                if (!this.j && (o20Var2 = this.a) != null && o20Var2.c() != this.b) {
                    c();
                }
                if (this.j && (process = this.f) != null) {
                    ConcurrentHashMap.KeySetView keySetView = this.k;
                    keySetView.add(process);
                    try {
                        o.execute(new c4(this, 23, process));
                        this.f = null;
                        this.g = null;
                        this.h = null;
                    } catch (RejectedExecutionException unused) {
                        keySetView.remove(process);
                        reentrantLock.unlock();
                        return false;
                    }
                }
                Process process2 = this.f;
                if (process2 != null) {
                    reentrantLock.unlock();
                    try {
                        try {
                            process2.exitValue();
                        } catch (IllegalThreadStateException unused2) {
                            z = true;
                            reentrantLock.lock();
                            if (this.f == process2) {
                            }
                            reentrantLock.unlock();
                            return false;
                        } catch (IllegalArgumentException e) {
                            String message = e.getMessage();
                            if (message != null && (message.contains("hasn't exited") || message.contains("has not exited"))) {
                                z = true;
                            }
                            reentrantLock.lock();
                            if (this.f == process2) {
                            }
                            reentrantLock.unlock();
                            return false;
                        } catch (RuntimeException unused3) {
                        }
                        z = false;
                        reentrantLock.lock();
                        if (this.f == process2 || this.j) {
                            reentrantLock.unlock();
                            return false;
                        }
                        if (z) {
                            reentrantLock.unlock();
                            return true;
                        }
                    } catch (Throwable th) {
                        reentrantLock.lock();
                        throw th;
                    }
                }
                if (l.get() >= 6) {
                    reentrantLock.unlock();
                    return false;
                }
                c();
                long jC = o20Var.c();
                this.f = o20Var.b();
                this.a = o20Var;
                this.b = jC;
                this.j = false;
                this.g = new BufferedWriter(new OutputStreamWriter(this.f.getOutputStream(), "UTF-8"));
                this.h = new BufferedReader(new InputStreamReader(this.f.getInputStream(), "UTF-8"));
                boolean zE = e();
                reentrantLock.unlock();
                return zE;
            } catch (Exception unused4) {
                c();
                reentrantLock.unlock();
                return false;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
