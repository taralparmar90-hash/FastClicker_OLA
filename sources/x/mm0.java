package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class mm0 {
    public static final vs a;
    public static final zu b;

    static {
        vs om0Var;
        eq.d("TypefaceCompat static init");
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            om0Var = new rm0(9);
        } else if (i >= 28) {
            om0Var = new qm0();
        } else if (i >= 26) {
            om0Var = new pm0();
        } else {
            om0Var = om0.j != null ? new om0(9) : new nm0();
        }
        a = om0Var;
        b = new zu(16);
        Trace.endSection();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    public static Typeface a(Context context, cm cmVar, Resources resources, int i, String str, int i2, int i3, va0 va0Var, boolean z) {
        Typeface typefaceU;
        Typeface typefaceCreate;
        ArrayList arrayList;
        Typeface typeface;
        int i4 = -3;
        if (cmVar instanceof fm) {
            fm fmVar = (fm) cmVar;
            String str2 = fmVar.e;
            typefaceU = null;
            int i5 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (va0Var != null) {
                    va0Var.r(typefaceCreate);
                }
                return typefaceCreate;
            }
            int i6 = 1;
            boolean z2 = !z ? va0Var != null : fmVar.d != 0;
            int i7 = z ? fmVar.c : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            vs vsVar = new vs(va0Var);
            tl tlVar = fmVar.b;
            int i8 = 2;
            if (tlVar != null) {
                Object[] objArr = {fmVar.a, tlVar};
                arrayList = new ArrayList(2);
                for (int i9 = 0; i9 < 2; i9++) {
                    Object obj = objArr[i9];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
            } else {
                Object[] objArr2 = {fmVar.a};
                arrayList = new ArrayList(1);
                Object obj2 = objArr2[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            z4 z4Var = new z4(vsVar, 3, new db0(handler));
            if (!z2) {
                String strA = bm.a(i3, listUnmodifiableList);
                typeface = (Typeface) bm.a.a(strA);
                if (typeface != null) {
                    ((Executor) z4Var.h).execute(new z9(z4Var, (vs) z4Var.g, typeface, i5));
                    typefaceU = typeface;
                } else {
                    zl zlVar = new zl(i5, z4Var);
                    synchronized (bm.c) {
                        try {
                            kh0 kh0Var = bm.d;
                            ArrayList arrayList2 = (ArrayList) kh0Var.get(strA);
                            if (arrayList2 != null) {
                                arrayList2.add(zlVar);
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(zlVar);
                                kh0Var.put(strA, arrayList3);
                                bm.b.execute(new z9(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new yl(strA, context, listUnmodifiableList, i3, 1), new zl(i6, strA), i8));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                if (listUnmodifiableList.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                tl tlVar2 = (tl) listUnmodifiableList.get(0);
                zu zuVar = bm.a;
                ArrayList arrayList4 = new ArrayList(1);
                Object obj3 = new Object[]{tlVar2}[0];
                Objects.requireNonNull(obj3);
                arrayList4.add(obj3);
                String strA2 = bm.a(i3, Collections.unmodifiableList(arrayList4));
                typeface = (Typeface) bm.a.a(strA2);
                if (typeface != null) {
                    ((Executor) z4Var.h).execute(new z9(z4Var, (vs) z4Var.g, typeface, i5));
                    typefaceU = typeface;
                } else if (i7 == -1) {
                    ArrayList arrayList5 = new ArrayList(1);
                    Object obj4 = new Object[]{tlVar2}[0];
                    Objects.requireNonNull(obj4);
                    arrayList5.add(obj4);
                    am amVarB = bm.b(strA2, context, Collections.unmodifiableList(arrayList5), i3);
                    z4Var.y(amVarB);
                    typefaceU = amVarB.a;
                } else {
                    try {
                        try {
                            try {
                                am amVar = (am) bm.b.submit(new yl(strA2, context, tlVar2, i3, 0)).get(i7, TimeUnit.MILLISECONDS);
                                z4Var.y(amVar);
                                typefaceU = amVar.a;
                            } catch (ExecutionException e) {
                                throw new RuntimeException(e);
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException e2) {
                            throw e2;
                        }
                    } catch (InterruptedException unused2) {
                        ((Executor) z4Var.h).execute(new q1(z4Var, (vs) z4Var.g, i4, i6));
                    }
                }
            }
        } else {
            typefaceU = a.u(context, (dm) cmVar, resources, i3);
            if (va0Var != null) {
                if (typefaceU != null) {
                    va0Var.r(typefaceU);
                } else {
                    va0Var.q(-3);
                }
            }
        }
        if (typefaceU != null) {
            b.b(b(resources, i, str, i2, i3), typefaceU);
        }
        return typefaceU;
    }

    public static String b(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
