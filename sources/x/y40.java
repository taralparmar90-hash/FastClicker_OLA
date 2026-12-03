package x;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.fastclicker.link.core.LinkRemoteProcess;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import moe.shizuku.server.IShizukuService;

/* JADX INFO: loaded from: classes.dex */
public abstract class y40 {
    public static volatile IBinder a = null;
    public static volatile IShizukuService b = null;
    public static int c = -1;
    public static volatile boolean d = false;
    public static volatile boolean e = false;
    public static volatile boolean f = false;
    public static volatile long i;
    public static final s40 g = new s40();
    public static final q40 h = new q40();
    public static final ArrayList j = new ArrayList();
    public static final ArrayList k = new ArrayList();
    public static final ArrayList l = new ArrayList();
    public static final Handler m = new Handler(Looper.getMainLooper());

    public static void a(u40 u40Var) {
        synchronized (j) {
            k.add(new t40(u40Var));
        }
    }

    public static void b(v40 v40Var) {
        ArrayList arrayList = j;
        synchronized (arrayList) {
            arrayList.add(new t40(v40Var));
        }
    }

    public static void c(w40 w40Var) {
        synchronized (j) {
            l.add(new t40(w40Var));
        }
    }

    public static boolean d(IBinder iBinder, String str) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IShizukuService.DESCRIPTOR);
            parcelObtain.writeStrongBinder(g.asBinder());
            parcelObtain.writeString(str);
            boolean zTransact = iBinder.transact(14, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static boolean e(IBinder iBinder, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("shizuku:attach-api-version", 13);
        bundle.putString("shizuku:attach-package-name", str);
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IShizukuService.DESCRIPTOR);
            parcelObtain.writeStrongBinder(g.asBinder());
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            boolean zTransact = iBinder.transact(18, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return zTransact;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public static void f(x40 x40Var, com.fastclicker.a aVar) {
        if (hf.c) {
            ComponentName componentName = x40Var.a;
            hf.k = componentName;
            CopyOnWriteArrayList copyOnWriteArrayList = hf.g;
            if (!copyOnWriteArrayList.contains(aVar)) {
                copyOnWriteArrayList.add(aVar);
            }
            hf.a.post(new g1(aVar, componentName, 10));
            return;
        }
        Map map = bu.a;
        String className = x40Var.a.getClassName();
        Map map2 = bu.a;
        au auVar = (au) map2.get(className);
        if (auVar == null) {
            auVar = new au(x40Var);
            map2.put(className, auVar);
        }
        if (aVar != null) {
            auVar.a.add(aVar);
        }
        try {
            p().addUserService(auVar, x40.a(x40Var));
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static int g() {
        if (hf.c || d) {
            return 0;
        }
        try {
            d = p().checkSelfPermission();
            return d ? 0 : -1;
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static boolean h() {
        IBinder iBinder = a;
        return iBinder != null && iBinder.isBinderAlive();
    }

    public static boolean i() {
        if (!h()) {
            return false;
        }
        try {
            d = p().checkSelfPermission();
            return d;
        } catch (RemoteException | RuntimeException unused) {
            return false;
        }
    }

    public static boolean j() {
        if (hf.c) {
            return true;
        }
        IBinder iBinder = a;
        return iBinder != null && d && iBinder.isBinderAlive();
    }

    public static boolean k(int i2) {
        if (i2 == 1) {
            return hf.c;
        }
        return i2 == 2 && h() && d;
    }

    public static Process l(int i2, String[] strArr) throws IOException {
        if (!k(i2)) {
            throw new IOException("Input backend unavailable or unauthorized");
        }
        if (i2 == 1) {
            return hf.d(strArr, null, null);
        }
        try {
            return new LinkRemoteProcess(p().newProcess(strArr, null, null));
        } catch (RemoteException e2) {
            throw new IOException(e2);
        }
    }

    public static void m(IBinder iBinder, String str) {
        if (a == iBinder) {
            return;
        }
        i++;
        d = false;
        if (iBinder == null) {
            a = null;
            b = null;
            c = -1;
            e = false;
            f = false;
            q();
            return;
        }
        e = false;
        f = false;
        if (a != null) {
            a.unlinkToDeath(h, 0);
        }
        a = iBinder;
        b = IShizukuService.Stub.asInterface(iBinder);
        try {
            a.linkToDeath(h, 0);
        } catch (Throwable unused) {
        }
        try {
            if (!e(a, str) && !d(a, str)) {
                f = true;
            }
        } catch (Throwable th) {
            Log.getStackTraceString(th);
        }
        if (f) {
            r();
        }
    }

    public static boolean n() {
        IBinder iBinder = a;
        return (iBinder != null && iBinder.pingBinder()) || hf.c;
    }

    private static Process newProcess(String[] strArr, String[] strArr2, String str) {
        if (!hf.c) {
            try {
                return new LinkRemoteProcess(p().newProcess(strArr, strArr2, str));
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }
        try {
            return hf.d(strArr, strArr2, str);
        } catch (IOException e3) {
            if (!(e3 instanceof cf) || !k(2)) {
                throw new RuntimeException(e3);
            }
            try {
                return new LinkRemoteProcess(p().newProcess(strArr, strArr2, str));
            } catch (RemoteException e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public static void o(final w40 w40Var) {
        synchronized (j) {
            l.removeIf(new Predicate() { // from class: x.r40
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((t40) obj).a == w40Var;
                }
            });
        }
    }

    public static IShizukuService p() {
        if (b != null) {
            return b;
        }
        throw new IllegalStateException("binder haven't been received");
    }

    public static void q() {
        Runnable runnable;
        synchronized (j) {
            try {
                for (t40 t40Var : k) {
                    Handler handler = t40Var.b;
                    if (handler != null) {
                        final u40 u40Var = (u40) t40Var.a;
                        Objects.requireNonNull(u40Var);
                        final int i2 = 0;
                        runnable = new Runnable() { // from class: x.p40
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = i2;
                                u40Var.a();
                            }
                        };
                    } else if (Looper.myLooper() == Looper.getMainLooper()) {
                        ((u40) t40Var.a).a();
                    } else {
                        handler = m;
                        final u40 u40Var2 = (u40) t40Var.a;
                        Objects.requireNonNull(u40Var2);
                        final int i3 = 1;
                        runnable = new Runnable() { // from class: x.p40
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                u40Var2.a();
                            }
                        };
                    }
                    handler.post(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void r() {
        Runnable runnable;
        ArrayList<t40> arrayList = j;
        synchronized (arrayList) {
            try {
                for (t40 t40Var : arrayList) {
                    Handler handler = t40Var.b;
                    if (handler != null) {
                        final v40 v40Var = (v40) t40Var.a;
                        Objects.requireNonNull(v40Var);
                        final int i2 = 2;
                        runnable = new Runnable() { // from class: x.n40
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = i2;
                                v40Var.a();
                            }
                        };
                    } else if (Looper.myLooper() == Looper.getMainLooper()) {
                        ((v40) t40Var.a).a();
                    } else {
                        handler = m;
                        final v40 v40Var2 = (v40) t40Var.a;
                        Objects.requireNonNull(v40Var2);
                        final int i3 = 3;
                        runnable = new Runnable() { // from class: x.n40
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                v40Var2.a();
                            }
                        };
                    }
                    handler.post(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void s(int i2, int i3) {
        o40 o40Var;
        synchronized (j) {
            try {
                for (t40 t40Var : l) {
                    Handler handler = t40Var.b;
                    if (handler != null) {
                        o40Var = new o40(t40Var, i2, i3, 0);
                    } else if (Looper.myLooper() == Looper.getMainLooper()) {
                        ((w40) t40Var.a).a(i2, i3);
                    } else {
                        handler = m;
                        o40Var = new o40(t40Var, i2, i3, 1);
                    }
                    handler.post(o40Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
