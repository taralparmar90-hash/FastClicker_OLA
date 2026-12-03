package x;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vi implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ vi(Object obj, Object obj2, Object obj3, int i) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:172:0x02fc A[Catch: all -> 0x02ee, TRY_LEAVE, TryCatch #8 {all -> 0x02ee, blocks: (B:134:0x0274, B:137:0x0280, B:139:0x0296, B:141:0x029c, B:143:0x02a6, B:146:0x02b1, B:161:0x02ea, B:172:0x02fc, B:170:0x02f9, B:169:0x02f6, B:150:0x02c0, B:153:0x02cb, B:155:0x02d8, B:157:0x02df, B:165:0x02f0), top: B:283:0x0274, inners: #4, #13 }] */
    /* JADX WARN: Code duplicated, block: B:339:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        AccessibilityEvent accessibilityEvent;
        AccessibilityNodeInfo source;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        switch (this.f) {
            case 0:
                a1 a1Var = (a1) this.g;
                af0 af0Var = (af0) this.h;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.i;
                a1Var.getClass();
                try {
                    xl xlVarJ = vt.j(a1Var.a);
                    if (xlVarJ == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    wl wlVar = (wl) xlVarJ.a;
                    synchronized (wlVar.d) {
                        wlVar.f = threadPoolExecutor;
                        break;
                    }
                    xlVarJ.a.a(new wi(af0Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    af0Var.n(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                s7 s7Var = (s7) this.g;
                ViewGroup viewGroup = (ViewGroup) this.h;
                Activity activity = (Activity) this.i;
                if (s7Var.b.getBoolean("noticeAccepted", false) || s7Var.d || viewGroup.getVisibility() != 0 || !viewGroup.isShown() || activity.isFinishing()) {
                    return;
                }
                s7Var.d = true;
                s7Var.h(null);
                return;
            case 2:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.g;
                Handler handler = (Handler) this.h;
                AtomicReference atomicReference = rideAutoAcceptService.e0;
                AtomicReference atomicReference2 = rideAutoAcceptService.d0;
                try {
                    if (atomicReference2.get() != handler) {
                        while (!atomicReference2.compareAndSet(handler, null)) {
                            if (atomicReference2.get() != handler) {
                                return;
                            }
                        }
                        if (atomicReference.get() == null) {
                            return;
                        }
                    } else {
                        accessibilityEvent = (AccessibilityEvent) atomicReference.getAndSet(null);
                        try {
                            if (rideAutoAcceptService.D0()) {
                                if (accessibilityEvent != null) {
                                    rideAutoAcceptService.P0.j(accessibilityEvent);
                                } else {
                                    rideAutoAcceptService.P0.s();
                                }
                                if (accessibilityEvent != null) {
                                    accessibilityEvent.recycle();
                                }
                                while (!atomicReference2.compareAndSet(handler, null)) {
                                    if (atomicReference2.get() != handler) {
                                        return;
                                    }
                                }
                                if (atomicReference.get() == null) {
                                    return;
                                }
                                rideAutoAcceptService.b6("coalesced-event");
                                return;
                            }
                            if (accessibilityEvent != null) {
                                accessibilityEvent.recycle();
                            }
                            while (!atomicReference2.compareAndSet(handler, null)) {
                                if (atomicReference2.get() != handler) {
                                    return;
                                }
                            }
                            if (atomicReference.get() == null) {
                                return;
                            }
                        } catch (RuntimeException unused) {
                            if (accessibilityEvent != null) {
                                accessibilityEvent.recycle();
                            }
                            while (!atomicReference2.compareAndSet(handler, null)) {
                                if (atomicReference2.get() != handler) {
                                    return;
                                }
                            }
                            if (atomicReference.get() == null) {
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (accessibilityEvent != null) {
                                accessibilityEvent.recycle();
                            }
                            while (!atomicReference2.compareAndSet(handler, null)) {
                                if (atomicReference2.get() != handler) {
                                    throw th;
                                }
                            }
                            if (atomicReference.get() != null) {
                                rideAutoAcceptService.b6("coalesced-event");
                            }
                            throw th;
                        }
                    }
                    rideAutoAcceptService.b6("coalesced-event");
                    return;
                } catch (RuntimeException unused2) {
                    accessibilityEvent = null;
                } catch (Throwable th3) {
                    th = th3;
                    accessibilityEvent = null;
                }
                break;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService2 = (RideAutoAcceptService) this.g;
                String str = (String) this.h;
                AccessibilityEvent accessibilityEvent2 = (AccessibilityEvent) this.i;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService2.getClass();
                try {
                    if (str.equals(rideAutoAcceptService2.g1()) && rideAutoAcceptService2.A4()) {
                        source = Build.VERSION.SDK_INT >= 33 ? accessibilityEvent2.getSource(0) : accessibilityEvent2.getSource();
                        if (source != null) {
                            try {
                                if (source.getWindowId() == accessibilityEvent2.getWindowId()) {
                                    DisplayMetrics displayMetrics = rideAutoAcceptService2.getResources().getDisplayMetrics();
                                    mn0 mn0VarX = (va0.N(source.getPackageName()) && source.isVisibleToUser() && (va0.H(source.getText()) || va0.H(source.getContentDescription()))) ? af0.x(AccessibilityNodeInfo.obtain(source), displayMetrics.widthPixels, displayMetrics.heightPixels, true, af0.r) : null;
                                    if (mn0VarX != null) {
                                        try {
                                            if (str.equals(rideAutoAcceptService2.g1())) {
                                                rideAutoAcceptService2.O6("uber");
                                                we0 we0VarQ4 = rideAutoAcceptService2.q4(mn0VarX.i);
                                                if (we0VarQ4 != null && we0VarQ4.f > 0.0f) {
                                                    rideAutoAcceptService2.A5(we0VarQ4, "rejected", "Reject/Decline selected on the Uber ride card.");
                                                }
                                                mn0VarX.close();
                                            } else if (mn0VarX != null) {
                                                mn0VarX.close();
                                            }
                                            break;
                                        } catch (Throwable th4) {
                                            try {
                                                mn0VarX.close();
                                                throw th4;
                                            } catch (Throwable th5) {
                                                th4.addSuppressed(th5);
                                                throw th4;
                                            }
                                        }
                                    } else if (mn0VarX != null) {
                                        mn0VarX.close();
                                    }
                                } else if (source != null) {
                                }
                                source.recycle();
                            } catch (Throwable th6) {
                                th = th6;
                                if (source != null) {
                                    source.recycle();
                                }
                                accessibilityEvent2.recycle();
                                throw th;
                            }
                        } else if (source != null) {
                            source.recycle();
                        }
                    }
                    accessibilityEvent2.recycle();
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    source = null;
                }
                break;
            case LinkWire.F_ERROR /* 4 */:
                RideAutoAcceptService rideAutoAcceptService4 = (RideAutoAcceptService) this.g;
                Boolean bool = (Boolean) this.h;
                String str2 = (String) this.i;
                if (bool.equals(rideAutoAcceptService4.y4.get(str2))) {
                    String strQ = th0.q("smartLogic.rapido.oneShotWindow.", str2);
                    if (rideAutoAcceptService4.g.getBoolean(strQ, false) != bool.booleanValue()) {
                        rideAutoAcceptService4.g.edit().putBoolean(strQ, bool.booleanValue()).apply();
                        return;
                    }
                    return;
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                RideAutoAcceptService rideAutoAcceptService5 = (RideAutoAcceptService) this.g;
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) this.h;
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) this.i;
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                rideAutoAcceptService5.m2(accessibilityNodeInfo, true, accessibilityNodeInfo2, null, null);
                return;
            case LinkWire.F_DESTROY /* 6 */:
                RideAutoAcceptService rideAutoAcceptService7 = (RideAutoAcceptService) this.g;
                AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) this.h;
                AccessibilityNodeInfo[] accessibilityNodeInfoArr = (AccessibilityNodeInfo[]) this.i;
                a80 a80Var = rideAutoAcceptService7.N0;
                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfoArr[0];
                a80Var.u(accessibilityNodeInfo3, accessibilityNodeInfo4, accessibilityNodeInfo4 != null);
                return;
            default:
                String str3 = (String) this.g;
                Activity activity2 = (Activity) this.h;
                ImageView imageView = (ImageView) this.i;
                ng0 ng0Var = og0.a;
                try {
                    Bitmap bitmap = (Bitmap) ng0Var.get(str3);
                    if (bitmap == null) {
                        File file = new File(activity2.getCacheDir(), "server-posters");
                        file.mkdirs();
                        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str3.getBytes(StandardCharsets.UTF_8));
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArrDigest) {
                            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b & 255)));
                        }
                        File file2 = new File(file, ((Object) sb) + ".img");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte b2 = file2.isFile() && file2.length() > 0 && file2.length() <= 5242880;
                        if (b2 == true) {
                            httpURLConnection2 = null;
                        } else {
                            HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(str3).openConnection();
                            try {
                                httpURLConnection3.setConnectTimeout(5000);
                                httpURLConnection3.setReadTimeout(8000);
                                if (httpURLConnection3.getResponseCode() != 200) {
                                    httpURLConnection3.disconnect();
                                    return;
                                }
                                httpURLConnection2 = httpURLConnection3;
                            } catch (Exception unused3) {
                                httpURLConnection = httpURLConnection3;
                                if (httpURLConnection == null) {
                                    return;
                                }
                                httpURLConnection.disconnect();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                httpURLConnection = httpURLConnection3;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                throw th;
                            }
                        }
                        try {
                            InputStream fileInputStream = b2 != false ? new FileInputStream(file2) : httpURLConnection2.getInputStream();
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        fileInputStream.close();
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                        options2.inSampleSize = 1;
                                        while (true) {
                                            int i2 = options.outWidth;
                                            int i3 = options2.inSampleSize;
                                            if (i2 / i3 <= 1440 && options.outHeight / i3 <= 2560) {
                                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options2);
                                                if (bitmapDecodeByteArray == null) {
                                                    file2.delete();
                                                    if (httpURLConnection2 == null) {
                                                        return;
                                                    }
                                                } else {
                                                    ng0Var.put(str3, bitmapDecodeByteArray);
                                                    if (b2 == false) {
                                                        File[] fileArrListFiles = file.listFiles();
                                                        if (fileArrListFiles != null && fileArrListFiles.length >= 30) {
                                                            Arrays.sort(fileArrListFiles, Comparator.comparingLong(new mg0()));
                                                            for (int i4 = 0; i4 <= fileArrListFiles.length - 30; i4++) {
                                                                fileArrListFiles[i4].delete();
                                                            }
                                                        }
                                                        File file3 = new File(file, ((Object) sb) + ".tmp");
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                                        try {
                                                            fileOutputStream.write(byteArray);
                                                            fileOutputStream.close();
                                                            file3.renameTo(file2);
                                                        } catch (Throwable th9) {
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th9;
                                                            } catch (Throwable th10) {
                                                                th9.addSuppressed(th10);
                                                                throw th9;
                                                            }
                                                        }
                                                    }
                                                    bitmap = bitmapDecodeByteArray;
                                                    httpURLConnection = httpURLConnection2;
                                                }
                                            }
                                            options2.inSampleSize = i3 * 2;
                                        }
                                    } else if (byteArrayOutputStream.size() + i > 5242880) {
                                        fileInputStream.close();
                                        if (httpURLConnection2 == null) {
                                            return;
                                        }
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                    httpURLConnection2.disconnect();
                                    return;
                                }
                            } catch (Throwable th11) {
                                if (fileInputStream == null) {
                                    throw th11;
                                }
                                try {
                                    fileInputStream.close();
                                    throw th11;
                                } catch (Throwable th12) {
                                    th11.addSuppressed(th12);
                                    throw th11;
                                }
                            }
                        } catch (Exception unused4) {
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection == null) {
                                return;
                            }
                            httpURLConnection.disconnect();
                            return;
                        } catch (Throwable th13) {
                            th = th13;
                            httpURLConnection = httpURLConnection2;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    httpURLConnection = null;
                    try {
                        activity2.runOnUiThread(new lg0(activity2, imageView, bitmap, 1));
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Exception unused5) {
                        if (httpURLConnection == null) {
                            return;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Exception unused6) {
                    httpURLConnection = null;
                } catch (Throwable th15) {
                    th = th15;
                    httpURLConnection = null;
                }
                httpURLConnection.disconnect();
                return;
        }
    }
}
