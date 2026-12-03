package x;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class bm {
    public static final zu a = new zu(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final kh0 d;

    static {
        cb0 cb0Var = new cb0();
        cb0Var.a = "fonts-androidx";
        cb0Var.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), cb0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new kh0(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((tl) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    public static am b(String str, Context context, List list, int i) {
        int i2;
        Typeface typefaceV;
        eq.d("getFontSync");
        zu zuVar = a;
        try {
            Typeface typeface = (Typeface) zuVar.a(str);
            if (typeface != null) {
                am amVar = new am(typeface);
                Trace.endSection();
                return amVar;
            }
            try {
                gm gmVarA = sl.a(context, list);
                int i3 = gmVarA.b;
                List list2 = gmVarA.a;
                if (i3 == 0) {
                    hm[] hmVarArr = (hm[]) list2.get(0);
                    if (hmVarArr == null || hmVarArr.length == 0) {
                        i2 = 1;
                    } else {
                        int length = hmVarArr.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i2 = 0;
                                break;
                            }
                            int i5 = hmVarArr[i4].e;
                            if (i5 != 0) {
                                if (i5 >= 0) {
                                    i2 = i5;
                                    break;
                                }
                                i2 = -3;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        i2 = -3;
                        break;
                    }
                    i2 = -2;
                }
                if (i2 != 0) {
                    am amVar2 = new am(i2);
                    Trace.endSection();
                    return amVar2;
                }
                if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                    hm[] hmVarArr2 = (hm[]) list2.get(0);
                    vs vsVar = mm0.a;
                    eq.d("TypefaceCompat.createFromFontInfo");
                    try {
                        typefaceV = mm0.a.v(context, hmVarArr2, i);
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    vs vsVar2 = mm0.a;
                    eq.d("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceV = mm0.a.w(context, list2, i);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (typefaceV == null) {
                    am amVar3 = new am(-3);
                    Trace.endSection();
                    return amVar3;
                }
                zuVar.b(str, typefaceV);
                am amVar4 = new am(typefaceV);
                Trace.endSection();
                return amVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                am amVar5 = new am(-1);
                Trace.endSection();
                return amVar5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
