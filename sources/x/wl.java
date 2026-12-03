package x;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Trace;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class wl implements ti {
    public final Context a;
    public final tl b;
    public final li c;
    public final Object d;
    public Handler e;
    public Executor f;
    public ThreadPoolExecutor g;
    public af0 h;
    public vl i;

    public wl(Context context, tl tlVar) {
        li liVar = xl.d;
        this.d = new Object();
        if (context == null) {
            throw new NullPointerException("Context cannot be null");
        }
        this.a = context.getApplicationContext();
        this.b = tlVar;
        this.c = liVar;
    }

    @Override // x.ti
    public final void a(af0 af0Var) {
        synchronized (this.d) {
            this.h = af0Var;
        }
        c();
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                vl vlVar = this.i;
                if (vlVar != null) {
                    li liVar = this.c;
                    Context context = this.a;
                    liVar.getClass();
                    context.getContentResolver().unregisterContentObserver(vlVar);
                    this.i = null;
                }
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                if (this.f == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new vc("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.g = threadPoolExecutor;
                    this.f = threadPoolExecutor;
                }
                final int i = 0;
                this.f.execute(new Runnable(this) { // from class: x.ul
                    public final /* synthetic */ wl g;

                    {
                        this.g = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                wl wlVar = this.g;
                                synchronized (wlVar.d) {
                                    try {
                                        if (wlVar.h == null) {
                                            return;
                                        }
                                        try {
                                            hm hmVarD = wlVar.d();
                                            int i2 = hmVarD.e;
                                            if (i2 == 2) {
                                                synchronized (wlVar.d) {
                                                }
                                            }
                                            if (i2 != 0) {
                                                throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                                            }
                                            try {
                                                int i3 = ol0.a;
                                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                                li liVar = wlVar.c;
                                                Context context = wlVar.a;
                                                liVar.getClass();
                                                hm[] hmVarArr = {hmVarD};
                                                vs vsVar = mm0.a;
                                                eq.d("TypefaceCompat.createFromFontInfo");
                                                try {
                                                    Typeface typefaceV = mm0.a.v(context, hmVarArr, 0);
                                                    Trace.endSection();
                                                    MappedByteBuffer mappedByteBufferA = eq.A(wlVar.a, hmVarD.a);
                                                    if (mappedByteBufferA == null || typefaceV == null) {
                                                        throw new RuntimeException("Unable to open file.");
                                                    }
                                                    try {
                                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                                        aj0 aj0Var = new aj0(typefaceV, vt.G(mappedByteBufferA));
                                                        Trace.endSection();
                                                        Trace.endSection();
                                                        synchronized (wlVar.d) {
                                                            try {
                                                                af0 af0Var = wlVar.h;
                                                                if (af0Var != null) {
                                                                    af0Var.o(aj0Var);
                                                                }
                                                            } catch (Throwable th) {
                                                                throw th;
                                                            }
                                                            break;
                                                        }
                                                        wlVar.b();
                                                        return;
                                                    } catch (Throwable th2) {
                                                        int i4 = ol0.a;
                                                        Trace.endSection();
                                                        throw th2;
                                                    }
                                                } catch (Throwable th3) {
                                                    Trace.endSection();
                                                    throw th3;
                                                }
                                            } catch (Throwable th4) {
                                                int i5 = ol0.a;
                                                Trace.endSection();
                                                throw th4;
                                            }
                                            break;
                                        } catch (Throwable th5) {
                                            synchronized (wlVar.d) {
                                                try {
                                                    af0 af0Var2 = wlVar.h;
                                                    if (af0Var2 != null) {
                                                        af0Var2.n(th5);
                                                    }
                                                    wlVar.b();
                                                    return;
                                                } catch (Throwable th6) {
                                                    throw th6;
                                                }
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        throw th7;
                                    }
                                }
                            default:
                                this.g.c();
                                return;
                        }
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final hm d() {
        try {
            li liVar = this.c;
            Context context = this.a;
            tl tlVar = this.b;
            liVar.getClass();
            Object[] objArr = {tlVar};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            gm gmVarA = sl.a(context, Collections.unmodifiableList(arrayList));
            if (gmVarA.b != 0) {
                throw new RuntimeException("fetchFonts failed (" + gmVarA.b + ")");
            }
            hm[] hmVarArr = (hm[]) gmVarA.a.get(0);
            if (hmVarArr == null || hmVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return hmVarArr[0];
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }
}
