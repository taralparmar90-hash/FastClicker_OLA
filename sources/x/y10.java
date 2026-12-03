package x;

import android.content.ComponentName;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import com.fastclicker.FastInputService;
import com.fastclicker.IFastInput;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class y10 {
    public static final p20 A;
    public static final p20 B;
    public static final AtomicBoolean C;
    public static final AtomicBoolean D;
    public static final AtomicBoolean E;
    public static volatile boolean F;
    public static final AtomicLong G;
    public static final ThreadPoolExecutor H;
    public static final p20 I;
    public static final AtomicBoolean J;
    public static final AtomicLong K;
    public static final AtomicBoolean L;
    public static final AtomicBoolean M;
    public static final AtomicBoolean N;
    public static final AtomicLong O;
    public static final ThreadPoolExecutor P;
    public static final AtomicBoolean Q;
    public static final AtomicLong R;
    public static final String[] a = {"/data/user_de/0/com.android.providers.settings/databases/settings.db", "/data/data/com.android.providers.settings/databases/settings.db", "/data/system/users/0/settings_global.xml"};
    public static final ExecutorService b;
    public static final ThreadPoolExecutor c;
    public static final ExecutorService d;
    public static final ExecutorService e;
    public static final ExecutorService f;
    public static final AtomicBoolean g;
    public static volatile IFastInput h;
    public static volatile boolean i;
    public static volatile long j;
    public static final com.fastclicker.a k;
    public static final ReentrantLock l;
    public static Process m;
    public static BufferedWriter n;
    public static long o;
    public static volatile long p;
    public static final AtomicBoolean q;
    public static volatile long r;
    public static volatile Method s;
    public static final AtomicInteger t;
    public static final ThreadPoolExecutor u;
    public static final ScheduledExecutorService v;
    public static final p20 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final p20 f61x;
    public static final p20 y;
    public static final p20 z;

    static {
        final int i2 = 1;
        b = Executors.newSingleThreadExecutor(new c10(i2));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new SynchronousQueue(), new c10(7), new ThreadPoolExecutor.AbortPolicy());
        d = Executors.newSingleThreadExecutor(new c10(8));
        e = Executors.newSingleThreadExecutor(new c10(9));
        f = Executors.newSingleThreadExecutor(new c10(10));
        final int i3 = 0;
        g = new AtomicBoolean(false);
        i = false;
        j = 0L;
        y40.a(new u40() { // from class: x.l10
            @Override // x.u40
            public final void a() {
                switch (i2) {
                    case 0:
                        if (y10.F) {
                            y10.Q();
                        }
                        break;
                    default:
                        y10.h = null;
                        y10.i = false;
                        break;
                }
            }
        });
        y40.b(new v40() { // from class: x.k10
            @Override // x.v40
            public final void a() {
                switch (i2) {
                    case 0:
                        if (y10.F) {
                            y10.Q();
                        }
                        break;
                    default:
                        y10.j = 0L;
                        y10.i = false;
                        try {
                            y10.e.execute(new cl(7));
                        } catch (RuntimeException unused) {
                            return;
                        }
                        break;
                }
            }
        });
        y40.c(new w40() { // from class: x.m10
            @Override // x.w40
            public final void a(int i4, int i5) {
                switch (i2) {
                    case 0:
                        if (y10.F && i5 == 0) {
                            y10.Q();
                            break;
                        }
                        break;
                    default:
                        if (i5 == 0) {
                            y10.j = 0L;
                            try {
                                y10.e.execute(new cl(9));
                            } catch (RuntimeException unused) {
                                return;
                            }
                            break;
                        }
                        break;
                }
            }
        });
        k = new com.fastclicker.a();
        l = new ReentrantLock();
        m = null;
        n = null;
        o = 0L;
        p = 0L;
        q = new AtomicBoolean(false);
        r = 0L;
        new AtomicBoolean(false);
        t = new AtomicInteger(0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new SynchronousQueue(), new c10(11), new ThreadPoolExecutor.AbortPolicy());
        u = threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new SynchronousQueue(), new c10(12), new ThreadPoolExecutor.AbortPolicy());
        try {
            threadPoolExecutor.prestartAllCoreThreads();
            threadPoolExecutor2.prestartAllCoreThreads();
        } catch (Throwable unused) {
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new c10(2));
        v = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        w = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        f61x = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        y = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        z = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        A = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        B = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        C = new AtomicBoolean();
        D = new AtomicBoolean();
        E = new AtomicBoolean();
        G = new AtomicLong();
        y40.b(new v40() { // from class: x.k10
            @Override // x.v40
            public final void a() {
                switch (i3) {
                    case 0:
                        if (y10.F) {
                            y10.Q();
                        }
                        break;
                    default:
                        y10.j = 0L;
                        y10.i = false;
                        try {
                            y10.e.execute(new cl(7));
                        } catch (RuntimeException unused2) {
                            return;
                        }
                        break;
                }
            }
        });
        y40.a(new u40() { // from class: x.l10
            @Override // x.u40
            public final void a() {
                switch (i3) {
                    case 0:
                        if (y10.F) {
                            y10.Q();
                        }
                        break;
                    default:
                        y10.h = null;
                        y10.i = false;
                        break;
                }
            }
        });
        y40.c(new w40() { // from class: x.m10
            @Override // x.w40
            public final void a(int i4, int i5) {
                switch (i3) {
                    case 0:
                        if (y10.F && i5 == 0) {
                            y10.Q();
                            break;
                        }
                        break;
                    default:
                        if (i5 == 0) {
                            y10.j = 0L;
                            try {
                                y10.e.execute(new cl(9));
                            } catch (RuntimeException unused2) {
                                return;
                            }
                            break;
                        }
                        break;
                }
            }
        });
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        H = new ThreadPoolExecutor(2, 2, 0L, timeUnit2, new ArrayBlockingQueue(4), new c10(3), new ThreadPoolExecutor.AbortPolicy());
        I = new p20(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
        J = new AtomicBoolean();
        K = new AtomicLong();
        L = new AtomicBoolean();
        M = new AtomicBoolean();
        N = new AtomicBoolean();
        O = new AtomicLong();
        P = new ThreadPoolExecutor(3, 3, 0L, timeUnit2, new ArrayBlockingQueue(6), new c10(4), new ThreadPoolExecutor.AbortPolicy());
        Executors.newFixedThreadPool(2, new c10(5));
        new AtomicInteger();
        new AtomicBoolean();
        Executors.newSingleThreadExecutor(new c10(6));
        Q = new AtomicBoolean(false);
        R = new AtomicLong(0L);
    }

    public static boolean A(String[] strArr) {
        Arrays.toString(strArr);
        Process process = null;
        try {
            Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            declaredMethod.setAccessible(true);
            Process process2 = (Process) declaredMethod.invoke(null, strArr, null, null);
            try {
                if (N(process2, 1500L)) {
                    boolean z2 = process2.exitValue() == 0;
                    try {
                        process2.destroy();
                    } catch (Throwable unused) {
                    }
                    return z2;
                }
                if (process2 != null) {
                    try {
                        process2.destroy();
                    } catch (Throwable unused2) {
                    }
                }
                return false;
            } catch (Throwable unused3) {
                process = process2;
                if (process != null) {
                    try {
                        process.destroy();
                    } catch (Throwable unused4) {
                    }
                }
                return false;
            }
        } catch (Throwable unused5) {
        }
    }

    public static boolean B(boolean z2) {
        int i2;
        if (!j()) {
            return false;
        }
        String str = z2 ? "0" : "1";
        String strH = h("ro.product.manufacturer");
        Locale locale = Locale.ROOT;
        String lowerCase = strH.toLowerCase(locale);
        String lowerCase2 = h("ro.product.brand").toLowerCase(locale);
        h("ro.product.model").toLowerCase(locale);
        if (lowerCase.isEmpty()) {
            lowerCase = h("ro.manufacturer").toLowerCase(locale);
        }
        boolean z3 = lowerCase.contains("vivo") || lowerCase2.contains("vivo") || lowerCase2.contains("iqoo");
        boolean z4 = lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase2.contains("xiaomi") || lowerCase2.contains("redmi") || lowerCase2.contains("poco");
        boolean z5 = lowerCase.contains("samsung") || lowerCase2.contains("samsung");
        boolean z6 = lowerCase.contains("oppo") || lowerCase2.contains("oppo");
        boolean z7 = lowerCase.contains("realme") || lowerCase2.contains("realme");
        boolean z8 = lowerCase.contains("oneplus") || lowerCase2.contains("oneplus");
        boolean z9 = lowerCase.contains("huawei") || lowerCase2.contains("huawei") || lowerCase2.contains("honor");
        boolean z10 = lowerCase.contains("motorola") || lowerCase2.contains("motorola") || lowerCase.contains("lenovo") || lowerCase2.contains("lenovo");
        if (!lowerCase.contains("infinix") && !lowerCase2.contains("infinix") && !lowerCase.contains("tecno") && !lowerCase2.contains("tecno") && !lowerCase.contains("itel")) {
            lowerCase2.contains("itel");
        }
        ArrayList<String[]> arrayList = new ArrayList(150);
        boolean z11 = z10;
        arrayList.add(new String[]{"settings", "put", "global", "development_settings_enabled", str});
        boolean z12 = z9;
        arrayList.add(new String[]{"settings", "put", "global", "developer_options_enabled", str});
        boolean z13 = z8;
        arrayList.add(new String[]{"settings", "put", "global", "developer_mode_enabled", str});
        boolean z14 = z7;
        arrayList.add(new String[]{"settings", "put", "secure", "development_settings_enabled", str});
        arrayList.add(new String[]{"settings", "put", "secure", "developer_options_enabled", str});
        arrayList.add(new String[]{"settings", "put", "secure", "developer_mode_enabled", str});
        arrayList.add(new String[]{"settings", "put", "system", "developer_options_enabled", str});
        arrayList.add(new String[]{"settings", "put", "system", "development_settings_enabled", str});
        arrayList.add(new String[]{"settings", "put", "global", "adb_notification", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "show_touches", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "pointer_location", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "strict_mode_enabled", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "enable_gpu_debug_layers", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "show_gpu_overdraw", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "debug_app", ""});
        arrayList.add(new String[]{"settings", "put", "global", "wait_for_debugger", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "bug_report_in_power_menu", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "enable_freeform_support", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "force_hw_disabled", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "window_animation_scale", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "transition_animation_scale", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "animator_duration_scale", "0"});
        arrayList.add(new String[]{"settings", "put", "secure", "mock_location", "0"});
        arrayList.add(new String[]{"settings", "put", "secure", "allow_mock_location", "0"});
        arrayList.add(new String[]{"settings", "put", "global", "mock_location", "0"});
        arrayList.add(new String[]{"settings", "put", "secure", "mock_location_provider_name", ""});
        if (z2) {
            arrayList.add(new String[]{"settings", "put", "global", "stay_on_while_plugged_in", "0"});
            arrayList.add(new String[]{"settings", "put", "global", "wifi_verbose_logging_enabled", "0"});
            arrayList.add(new String[]{"settings", "put", "global", "mobile_data_always_on", "0"});
        }
        arrayList.add(new String[]{"content", "call", "--uri", "content://settings/global", "--method", "PUT_global", "--arg", "development_settings_enabled", "--extra", "value:s:".concat(str)});
        arrayList.add(new String[]{"content", "call", "--uri", "content://settings/global", "--method", "PUT_global", "--arg", "developer_options_enabled", "--extra", "value:s:".concat(str)});
        arrayList.add(new String[]{"content", "update", "--uri", "content://settings/global", "--bind", "value:s:".concat(str), "--where", "name='development_settings_enabled'"});
        arrayList.add(new String[]{"content", "update", "--uri", "content://settings/global", "--bind", "value:s:".concat(str), "--where", "name='developer_options_enabled'"});
        arrayList.add(new String[]{"content", "call", "--uri", "content://settings/secure", "--method", "PUT_secure", "--arg", "development_settings_enabled", "--extra", "value:s:".concat(str)});
        boolean z15 = z6;
        boolean z16 = z3;
        if (z3) {
            arrayList.add(new String[]{"settings", "put", "global", "vivo_developer_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "global", "vivo_development_settings_enabled", str});
            arrayList.add(new String[]{"settings", "put", "global", "vivo_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "system", "vivo_developer_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "system", "vivo_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "secure", "vivo_developer_options_enabled", str});
            arrayList.add(new String[]{"content", "call", "--uri", "content://settings/global", "--method", "PUT_global", "--arg", "vivo_developer_options_enabled", "--extra", "value:s:".concat(str)});
            arrayList.add(new String[]{"content", "update", "--uri", "content://settings/global", "--bind", "value:s:".concat(str), "--where", "name='vivo_developer_options_enabled'"});
            String[] strArr = new String[3];
            strArr[0] = "setprop";
            strArr[1] = "persist.vivo.developer_mode";
            strArr[2] = z2 ? "false" : "true";
            arrayList.add(strArr);
            String[] strArr2 = new String[3];
            strArr2[0] = "setprop";
            strArr2[1] = "persist.vivo.developer.mode";
            strArr2[2] = z2 ? "0" : "1";
            arrayList.add(strArr2);
            String[] strArr3 = new String[3];
            strArr3[0] = "setprop";
            strArr3[1] = "persist.sys.vivo.developer.mode";
            strArr3[2] = z2 ? "0" : "1";
            arrayList.add(strArr3);
            String[] strArr4 = new String[3];
            strArr4[0] = "setprop";
            strArr4[1] = "sys.vivo.developer_mode";
            strArr4[2] = z2 ? "0" : "1";
            arrayList.add(strArr4);
            String[] strArr5 = new String[3];
            strArr5[0] = "setprop";
            strArr5[1] = "vivo.developer_mode";
            strArr5[2] = z2 ? "false" : "true";
            arrayList.add(strArr5);
        }
        if (z4) {
            arrayList.add(new String[]{"settings", "put", "global", "miui_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "secure", "miui_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "global", "miui_optimization", "1"});
            arrayList.add(new String[]{"settings", "put", "secure", "force_hw_encoder", "0"});
            String[] strArr6 = new String[3];
            strArr6[0] = "setprop";
            strArr6[1] = "persist.miui.developer";
            strArr6[2] = z2 ? "false" : "true";
            arrayList.add(strArr6);
            String[] strArr7 = new String[3];
            strArr7[0] = "setprop";
            strArr7[1] = "persist.miui.devmode";
            strArr7[2] = z2 ? "false" : "true";
            arrayList.add(strArr7);
            String[] strArr8 = new String[3];
            strArr8[0] = "setprop";
            strArr8[1] = "persist.sys.miui.devmode";
            strArr8[2] = z2 ? "0" : "1";
            arrayList.add(strArr8);
        }
        if (z5) {
            arrayList.add(new String[]{"settings", "put", "global", "samsung_dev_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "global", "samsung_developer_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "secure", "samsung_developer_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "global", "enable_knox_developer_options", str});
            arrayList.add(new String[]{"settings", "put", "global", "samsung_experience_version", ""});
        }
        if (z15 || z14 || z13) {
            arrayList.add(new String[]{"settings", "put", "global", "oplus_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "global", "oppo_developer_mode", str});
            arrayList.add(new String[]{"settings", "put", "global", "oppo_developer_mode_enabled", str});
            arrayList.add(new String[]{"settings", "put", "secure", "oplus_developer_mode", str});
            String[] strArr9 = new String[3];
            strArr9[0] = "setprop";
            strArr9[1] = "persist.sys.oplus.developer.mode";
            strArr9[2] = z2 ? "0" : "1";
            arrayList.add(strArr9);
            String[] strArr10 = new String[3];
            strArr10[0] = "setprop";
            strArr10[1] = "persist.oplus.developer_mode";
            strArr10[2] = z2 ? "false" : "true";
            arrayList.add(strArr10);
        }
        if (z12) {
            arrayList.add(new String[]{"settings", "put", "global", "hw_developer_options_enabled", str});
            arrayList.add(new String[]{"settings", "put", "global", "huawei_developer_options", str});
            arrayList.add(new String[]{"settings", "put", "secure", "huawei_developer_options", str});
            String[] strArr11 = new String[3];
            i2 = 0;
            strArr11[0] = "setprop";
            strArr11[1] = "persist.sys.huawei.developer";
            strArr11[2] = z2 ? "false" : "true";
            arrayList.add(strArr11);
        } else {
            i2 = 0;
        }
        if (z11) {
            arrayList.add(new String[]{"settings", "put", "global", "motorola_developer_options", str});
            arrayList.add(new String[]{"settings", "put", "global", "mot_developer_options", str});
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String[] strArr12 = (String[]) it.next();
            int i3 = i2;
            while (i3 < strArr12.length) {
                if (i3 > 0) {
                    sb.append(' ');
                }
                sb.append('\'');
                sb.append(strArr12[i3].replace("'", "'\\''"));
                sb.append('\'');
                i3++;
                it = it;
            }
            sb.append(" >/dev/null 2>&1; ");
            it = it;
            i2 = 0;
        }
        if (sb.length() >= 60000 || !y(new String[]{"sh", "-c", sb.toString()})) {
            for (String[] strArr13 : arrayList) {
                if (!y(strArr13)) {
                    Arrays.toString(strArr13);
                }
            }
        } else {
            arrayList.size();
        }
        boolean zEquals = (z2 ? "0" : "1").equals(z(new String[]{"settings", "get", "global", "development_settings_enabled"}, 0L).trim());
        if (!zEquals) {
            y(new String[]{"content", "insert", "--uri", "content://settings/global", "--bind", "name:s:development_settings_enabled", "--bind", "value:s:".concat(str)});
            zEquals = (z2 ? "0" : "1").equals(z(new String[]{"settings", "get", "global", "development_settings_enabled"}, 0L).trim());
        }
        if (z16 && z2 && !"0".equals(z(new String[]{"settings", "get", "global", "vivo_developer_options_enabled"}, 0L).trim())) {
            y(new String[]{"content", "insert", "--uri", "content://settings/global", "--bind", "name:s:vivo_developer_options_enabled", "--bind", "value:s:0"});
        }
        if (z2) {
            C();
        } else {
            y(new String[]{"settings", "put", "global", "adb_enabled", "1"});
        }
        if (z2) {
            y(new String[]{"setprop", "debug.enable.developer", "0"});
            y(new String[]{"setprop", "persist.sys.developer", "false"});
            y(new String[]{"resetprop", "ro.debuggable", "0"});
            y(new String[]{"resetprop", "ro.build.tags", "release-keys"});
            y(new String[]{"resetprop", "ro.build.type", "user"});
        } else {
            y(new String[]{"setprop", "debug.enable.developer", "1"});
            y(new String[]{"setprop", "persist.sys.developer", "true"});
        }
        y(new String[]{"am", "broadcast", "-a", "android.provider.Settings.ACTION_SETTINGS_CHANGED", "--receiver-foreground"});
        y(new String[]{"am", "broadcast", "-a", "com.android.internal.intent.action.SETTINGS_CHANGED", "--receiver-foreground"});
        try {
            y40.n();
        } catch (Throwable unused) {
        }
        return zEquals && j();
    }

    public static void C() {
        String[] strArr = a;
        for (int i2 = 0; i2 < 3; i2++) {
            String str = strArr[i2];
            if (!str.endsWith(".xml")) {
                boolean zY = y(new String[]{"sqlite3", str, "UPDATE global SET value='0' WHERE name='adb_enabled';INSERT OR IGNORE INTO global(name,value) VALUES('adb_enabled','0');"});
                y(new String[]{"sqlite3", str, "UPDATE global SET value='0' WHERE name='adb_wifi_enabled';INSERT OR IGNORE INTO global(name,value) VALUES('adb_wifi_enabled','0');"});
                if (zY) {
                    return;
                }
            }
        }
    }

    public static void D(String str) {
        if (!j() || str == null || str.trim().isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        try {
            f.execute(new c4(th0.h(strTrim, "/com.fastclicker.RideAutoAcceptService"), 20, strTrim));
        } catch (Throwable unused) {
        }
    }

    public static void E() {
        F = false;
        O.incrementAndGet();
        try {
            P.execute(new cl(2));
        } catch (RuntimeException unused) {
        }
        try {
            H.execute(new cl(3));
        } catch (RuntimeException unused2) {
        }
    }

    public static void F() {
        K.incrementAndGet();
        try {
            ExecutorService executorService = b;
            p20 p20Var = I;
            Objects.requireNonNull(p20Var);
            executorService.execute(new gl(2, p20Var));
        } catch (RuntimeException unused) {
        }
    }

    public static Boolean G(int i2, int i3) {
        int iJ;
        int iJ2;
        if (y40.k(2) && (iJ2 = J(B, i2, i3, false, "shizuku-ready-input")) != 0) {
            if (iJ2 == 2) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (!y40.k(1) || (iJ = J(y, i2, i3, false, "powerlink-ready-input")) == 0) {
            return Boolean.FALSE;
        }
        if (iJ == 2) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static Boolean H(int i2, int i3) {
        Boolean boolValueOf = Boolean.FALSE;
        Boolean boolValueOf2 = null;
        if (y40.k(2)) {
            int iJ = J(z, i2, i3, true, "shizuku-primary");
            if (iJ == 0) {
                iJ = J(A, i2, i3, true, "shizuku-spare");
            }
            if (iJ == 2) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(iJ == 1);
            }
            if (boolValueOf == null || Boolean.TRUE.equals(boolValueOf)) {
                return boolValueOf;
            }
        }
        if (!y40.k(1)) {
            return boolValueOf;
        }
        int iJ2 = J(w, i2, i3, true, "powerlink-primary");
        if (iJ2 == 0) {
            iJ2 = J(f61x, i2, i3, true, "powerlink-spare");
        }
        if (iJ2 != 2) {
            boolValueOf2 = Boolean.valueOf(iJ2 == 1);
        }
        return boolValueOf2;
    }

    public static hp I(int i2, int i3) {
        int i4;
        int i5 = 1;
        int i6 = 0;
        if (Looper.myLooper() == Looper.getMainLooper() || i2 <= 0 || i3 <= 0) {
            return new hp(i6, i6, i5);
        }
        AtomicInteger atomicInteger = t;
        if (atomicInteger.incrementAndGet() > 1) {
            atomicInteger.decrementAndGet();
            return new hp(i6, i6, i5);
        }
        int i7 = 2;
        try {
            try {
                Boolean boolH = H(i2, i3);
                if (boolH == null) {
                    i4 = 2;
                } else {
                    i4 = Boolean.TRUE.equals(boolH) ? 1 : 0;
                }
            } finally {
                atomicInteger.decrementAndGet();
            }
        } catch (RuntimeException unused) {
        }
        if (i4 != 0) {
            return new hp(i4, 0);
        }
        try {
            Boolean boolG = G(i2, i3);
            if (boolG == null) {
                i5 = 2;
            } else if (!Boolean.TRUE.equals(boolG)) {
                i5 = 0;
            }
            i7 = i5;
        } catch (RuntimeException unused2) {
        }
        return new hp(i4, i7);
    }

    public static int J(p20 p20Var, int i2, int i3, boolean z2, String str) {
        String strE;
        p20Var.getClass();
        int i4 = 0;
        if (i2 <= 0 || i3 <= 0) {
            return 0;
        }
        ReentrantLock reentrantLock = p20Var.e;
        try {
            if (!reentrantLock.tryLock()) {
                return 0;
            }
            try {
                if (p20Var.a() && p20Var.f != null && p20Var.g != null && !p20Var.j) {
                    i4 = 1;
                    p20Var.j = true;
                    if (z2) {
                        strE = o6.e(p20Var.d, i2, i3);
                    } else {
                        strE = "input tap " + i2 + " " + i3;
                    }
                    p20Var.g.write(strE + "\nexit\n");
                    p20Var.g.flush();
                }
                return i4;
            } catch (IOException e2) {
                e = e2;
                "pipe_write_failed_".concat(e.getClass().getSimpleName());
                p20Var.c();
                reentrantLock.unlock();
                return 2;
            } catch (RuntimeException e3) {
                e = e3;
                "pipe_write_failed_".concat(e.getClass().getSimpleName());
                p20Var.c();
                reentrantLock.unlock();
                return 2;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static String K(String str, int i2) {
        StringBuilder sb = new StringBuilder("cmd activity set-bg-restriction-level --user 0 ");
        sb.append(str);
        sb.append(" unrestricted >/dev/null 2>&1; cmd deviceidle except-idle-whitelist +");
        sb.append(str);
        sb.append(" >/dev/null 2>&1; cmd appops set ");
        th0.o(sb, str, " ACCESS_ACCESSIBILITY allow >/dev/null 2>&1; cmd appops set ", str, " BACKGROUND_START_ACTIVITY allow >/dev/null 2>&1; cmd appops set ");
        th0.o(sb, str, " AUTO_START allow >/dev/null 2>&1; cmd appops set ", str, " BOOT_COMPLETED allow >/dev/null 2>&1; cmd appops set ");
        th0.o(sb, str, " 10008 allow >/dev/null 2>&1; cmd appops set ", str, " 10021 allow >/dev/null 2>&1; cmd netpolicy add restrict-background-whitelist ");
        sb.append(i2);
        sb.append(" >/dev/null 2>&1; pm unsuspend ");
        sb.append(str);
        sb.append(" >/dev/null 2>&1; pm unhide ");
        th0.o(sb, str, " >/dev/null 2>&1; am set-standby-bucket ", str, " active >/dev/null 2>&1; am set-inactive ");
        return th0.j(sb, str, " false >/dev/null 2>&1; ");
    }

    public static boolean L(int i2, int i3) {
        IFastInput iFastInput;
        if (SystemClock.uptimeMillis() < j || (iFastInput = h) == null) {
            return false;
        }
        try {
            return iFastInput.tap(i2, i3);
        } catch (Throwable unused) {
            h = null;
            j = SystemClock.uptimeMillis() + 30000;
            e();
            return false;
        }
    }

    public static boolean M(final int i2, final int i3, final int i4, final int i5, int i6, final u10 u10Var, final x10 x10Var) {
        final int iMax = Math.max(24, i6);
        if (!j() || i2 <= 0 || i3 <= 0 || i4 <= 0 || i5 <= 0) {
            return false;
        }
        try {
            d.execute(new Runnable() { // from class: x.r10
                /* JADX WARN: Code duplicated, block: B:11:0x0050 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:14:0x0058  */
                /* JADX WARN: Code duplicated, block: B:19:0x0061 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:12:0x0052, B:17:0x005c, B:19:0x0061, B:20:0x0067, B:23:0x0072, B:29:0x007d, B:26:0x0077), top: B:46:0x0052, inners: #4 }] */
                /* JADX WARN: Code duplicated, block: B:20:0x0067 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:12:0x0052, B:17:0x005c, B:19:0x0061, B:20:0x0067, B:23:0x0072, B:29:0x007d, B:26:0x0077), top: B:46:0x0052, inners: #4 }] */
                /* JADX WARN: Code duplicated, block: B:31:0x008c  */
                /* JADX WARN: Code duplicated, block: B:42:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:46:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    boolean zA;
                    IFastInput iFastInput;
                    u10 u10Var2 = u10Var;
                    int i7 = i2;
                    int i8 = i3;
                    int i9 = i4;
                    int i10 = i5;
                    int i11 = iMax;
                    x10 x10Var2 = x10Var;
                    boolean zSwipe = false;
                    if (u10Var2 != null) {
                        try {
                            if (u10Var2.a()) {
                                zA = y10.A(new String[]{"input", "swipe", String.valueOf(i7), String.valueOf(i8), String.valueOf(i9), String.valueOf(i10), String.valueOf(i11)});
                                if (zA) {
                                    zSwipe = zA;
                                } else {
                                    if (u10Var2 != null) {
                                        try {
                                            if (u10Var2.a()) {
                                                zSwipe = zA;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            zSwipe = zA;
                                            if (x10Var2 != null) {
                                                try {
                                                    x10Var2.b(zSwipe);
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                    y10.e();
                                    if (i11 == 0) {
                                        zSwipe = y10.L(i7, i8);
                                    } else if (SystemClock.uptimeMillis() >= y10.j && (iFastInput = y10.h) != null) {
                                        try {
                                            zSwipe = iFastInput.swipe(i7, i8, i9, i10, i11);
                                        } catch (Throwable unused2) {
                                            y10.h = null;
                                            y10.j = SystemClock.uptimeMillis() + 30000;
                                            y10.e();
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (x10Var2 != null) {
                                x10Var2.b(zSwipe);
                            }
                            throw th;
                        }
                    } else {
                        zA = y10.A(new String[]{"input", "swipe", String.valueOf(i7), String.valueOf(i8), String.valueOf(i9), String.valueOf(i10), String.valueOf(i11)});
                        if (zA) {
                            zSwipe = zA;
                        } else {
                            if (u10Var2 != null) {
                                if (u10Var2.a()) {
                                    zSwipe = zA;
                                }
                            }
                            y10.e();
                            if (i11 == 0) {
                                zSwipe = y10.L(i7, i8);
                            } else if (SystemClock.uptimeMillis() >= y10.j) {
                                zSwipe = iFastInput.swipe(i7, i8, i9, i10, i11);
                            }
                        }
                    }
                    if (x10Var2 != null) {
                        try {
                            x10Var2.b(zSwipe);
                        } catch (Throwable unused3) {
                        }
                    }
                }
            });
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean N(Process process, long j2) throws InterruptedException {
        if (Build.VERSION.SDK_INT >= 26) {
            return process.waitFor(j2, TimeUnit.MILLISECONDS);
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(j2) + System.nanoTime();
        while (System.nanoTime() < nanos) {
            try {
                process.exitValue();
                return true;
            } catch (IllegalThreadStateException unused) {
                Thread.sleep(10L);
            }
        }
        return false;
    }

    public static void O() {
        if (j()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = R;
            long j2 = atomicLong.get();
            if (jCurrentTimeMillis - j2 >= 2500 && atomicLong.compareAndSet(j2, jCurrentTimeMillis)) {
                try {
                    f.execute(new cl(10));
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static boolean P(boolean z2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ReentrantLock reentrantLock = l;
        if (!reentrantLock.tryLock()) {
            return false;
        }
        if (!z2) {
            try {
                if (n != null && m != null && jCurrentTimeMillis - o < 120000) {
                    reentrantLock.unlock();
                    return true;
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return T(":");
    }

    public static void Q() {
        S(w, L, "primary");
        S(f61x, M, "spare");
        S(y, N, "fallback");
        S(z, D, "shizuku-primary");
        S(A, E, "shizuku-spare");
        S(B, C, "shizuku-input-fallback");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [x.o10] */
    public static void R(final int i2, long j2, final p20 p20Var, final String str, final AtomicBoolean atomicBoolean) {
        final long j3 = O.get();
        if (j3 != j2) {
            return;
        }
        final int i3 = str.startsWith("shizuku-") ? 2 : 1;
        if (y40.k(i3)) {
            ThreadPoolExecutor threadPoolExecutor = i3 == 2 ? H : P;
            ?? r0 = new Runnable() { // from class: x.o10
                @Override // java.lang.Runnable
                public final void run() {
                    final long j4 = j3;
                    final String str2 = str;
                    final int i4 = i2;
                    final AtomicBoolean atomicBoolean2 = atomicBoolean;
                    AtomicLong atomicLong = y10.O;
                    if (j4 == atomicLong.get()) {
                        int i5 = i3;
                        if (y40.k(i5)) {
                            y10.u.prestartAllCoreThreads();
                            t10 t10Var = new t10();
                            t10Var.f = i5;
                            final p20 p20Var2 = p20Var;
                            boolean zH = p20Var2.h(t10Var);
                            if (j4 != atomicLong.get()) {
                                p20Var2.b();
                                return;
                            }
                            long j5 = -1;
                            if (!zH) {
                                boolean z2 = j4 == atomicLong.get();
                                boolean zJ = y10.j();
                                if (z2 && zJ && i4 >= 0 && i4 < 2) {
                                    j5 = i4 == 0 ? 100L : 200L;
                                }
                            }
                            if (j5 >= 0) {
                                y10.v.schedule(new Runnable() { // from class: x.q10
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        long j6 = j4;
                                        p20 p20Var3 = p20Var2;
                                        AtomicBoolean atomicBoolean3 = atomicBoolean2;
                                        String str3 = str2;
                                        if (j6 == y10.O.get() && y10.j()) {
                                            y10.R(i4 + 1, j6, p20Var3, str3, atomicBoolean3);
                                        }
                                    }
                                }, j5, TimeUnit.MILLISECONDS);
                            }
                        }
                    }
                }
            };
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    threadPoolExecutor.execute(new c4(r0, atomicBoolean));
                } catch (RejectedExecutionException unused) {
                    atomicBoolean.set(false);
                }
            }
        }
    }

    public static void S(p20 p20Var, AtomicBoolean atomicBoolean, String str) {
        R(0, O.get(), p20Var, str, atomicBoolean);
    }

    public static boolean T(String str) {
        if (Looper.myLooper() == Looper.getMainLooper() || str == null || str.trim().isEmpty() || !j() || SystemClock.uptimeMillis() < p) {
            return false;
        }
        ReentrantLock reentrantLock = l;
        if (!reentrantLock.tryLock()) {
            return false;
        }
        try {
            if (m == null || n == null) {
                Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
                declaredMethod.setAccessible(true);
                m = (Process) declaredMethod.invoke(null, new String[]{"sh"}, null, null);
                n = new BufferedWriter(new OutputStreamWriter(m.getOutputStream()));
            }
            if (!g(str)) {
                reentrantLock.unlock();
                return false;
            }
            o = System.currentTimeMillis();
            reentrantLock.unlock();
            return true;
        } catch (Throwable th) {
            try {
                th.getMessage();
                p = SystemClock.uptimeMillis() + 30000;
                f();
                return false;
            } finally {
                l.unlock();
            }
        }
    }

    public static String a(String str) {
        String strH = th0.h(str, "/com.fastclicker.RideAutoAcceptService");
        StringBuilder sb = new StringBuilder("pm grant ");
        sb.append(str);
        sb.append(" android.permission.POST_NOTIFICATIONS >/dev/null 2>&1; pm grant ");
        sb.append(str);
        sb.append(" android.permission.WRITE_SECURE_SETTINGS >/dev/null 2>&1; ");
        String[] strArr = {"SYSTEM_ALERT_WINDOW", "SCHEDULE_EXACT_ALARM", "REQUEST_INSTALL_PACKAGES", "GET_USAGE_STATS", "ACCESS_RESTRICTED_SETTINGS", "USE_FULL_SCREEN_INTENT", "POST_NOTIFICATION", "RUN_IN_BACKGROUND", "RUN_ANY_IN_BACKGROUND", "START_FOREGROUND", "WAKE_LOCK"};
        for (int i2 = 0; i2 < 11; i2++) {
            String str2 = strArr[i2];
            sb.append("cmd appops set ");
            sb.append(str);
            sb.append(' ');
            sb.append(str2);
            sb.append(" allow >/dev/null 2>&1; ");
        }
        th0.o(sb, "cmd deviceidle whitelist +", str, " >/dev/null 2>&1; am set-standby-bucket ", str);
        th0.o(sb, " active >/dev/null 2>&1; cmd notification allow_listener ", str, "/com.fastclicker.NotificationRideListener >/dev/null 2>&1; cmd notification allow_dnd ", str);
        th0.o(sb, " >/dev/null 2>&1; e=$(settings get secure enabled_accessibility_services 2>/dev/null); rc=$?; if [ $rc -eq 0 ]; then case \"$e\" in *", strH, "*) : ;; \"\"|null) settings put secure enabled_accessibility_services ", strH);
        th0.o(sb, " ;; *) settings put secure enabled_accessibility_services \"$e:", strH, "\"; n=$(settings get secure enabled_accessibility_services 2>/dev/null); for x in $(echo \"$e\" | tr ':' ' '); do case \"$n\" in *\"$x\"*) : ;; *) settings put secure enabled_accessibility_services \"$e:", strH);
        sb.append("\"; break ;; esac; done ;; esac; settings put secure accessibility_enabled 1; fi");
        return sb.toString();
    }

    public static void b() {
        y(new String[]{"settings", "put", "global", "settings_enable_monitor_phantom_procs", "false"});
        y(new String[]{"device_config", "put", "activity_manager", "max_phantom_processes", "2147483647"});
        y(new String[]{"device_config", "set_sync_disabled_for_tests", "persistent"});
        String str = "cached_apps_freezer";
        y(new String[]{"settings", "put", "global", "cached_apps_freezer", "disabled"});
        y(new String[]{"device_config", "put", "activity_manager_native_boot", "use_freezer", "false"});
        y(new String[]{"device_config", "put", "activity_manager", "use_compaction", "false"});
        y(new String[]{"device_config", "put", "activity_manager", "max_cached_processes", "256"});
        y(new String[]{"settings", "put", "global", "app_standby_enabled", "0"});
        y(new String[]{"settings", "put", "global", "adaptive_battery_management_enabled", "0"});
        y(new String[]{"settings", "put", "global", "forced_app_standby_enabled", "0"});
        y(new String[]{"settings", "put", "global", "forced_app_standby_for_small_battery_enabled", "0"});
        y(new String[]{"settings", "put", "global", "hidden_api_policy", "1"});
        y(new String[]{"settings", "put", "global", "hidden_api_policy_pre_p_apps", "1"});
        y(new String[]{"settings", "put", "global", "hidden_api_policy_p_apps", "1"});
        y(new String[]{"settings", "put", "global", "always_finish_activities", "0"});
        y(new String[]{"settings", "put", "secure", "immersive_mode_confirmations", "confirmed"});
        y(new String[]{"svc", "power", "stayon", "true"});
        r("global");
        r("system");
        r("secure");
        y(new String[]{"cmd", "power", "set-fixed-performance-mode-enabled", "true"});
        String str2 = "com.rapido.rider";
        String[] strArr = {"com.rapido.rider", "com.rapido.captain", "com.olacabs.oladriver", "com.fastclicker"};
        int i2 = 0;
        while (i2 < 4) {
            y(new String[]{"cmd", "game", "mode", "performance", strArr[i2]});
            i2++;
            strArr = strArr;
            str2 = str2;
            str = str;
        }
        y(new String[]{"cmd", "wifi", "force-low-latency-mode", "enabled"});
        y(new String[]{"cmd", "wifi", "force-hi-perf-mode", "enabled"});
        y(new String[]{"settings", "put", "global", "mobile_data_always_on", "1"});
        y(new String[]{"settings", "put", "global", "wifi_scan_always_enabled", "1"});
        y(new String[]{"settings", "put", "global", "wifi_sleep_policy", "2"});
        y(new String[]{"settings", "put", "global", "captive_portal_detection_enabled", "0"});
        y(new String[]{"settings", "put", "global", "captive_portal_mode", "0"});
        y(new String[]{"settings", "put", "global", "network_avoid_bad_wifi", "0"});
        y(new String[]{"settings", "put", "global", "network_recommendations_enabled", "0"});
        y(new String[]{"settings", "put", "global", "network_scoring_ui_enabled", "0"});
        y(new String[]{"settings", "put", "secure", "adaptive_connectivity_enabled", "0"});
        y(new String[]{"cmd", "netpolicy", "set", "restrict-background", "false"});
        y(new String[]{"settings", "put", "global", "low_power", "0"});
        y(new String[]{"cmd", "power", "set-mode", "0"});
        y(new String[]{"settings", "put", "global", "private_dns_mode", "off"});
        y(new String[]{"settings", "put", "global", "tcp_default_init_rwnd", "60"});
        y(new String[]{"settings", "put", "global", "ble_scan_always_enabled", "0"});
        y(new String[]{"settings", "put", "global", "radio_wifi_power_save", "0"});
        y(new String[]{"settings", "put", "secure", "long_press_timeout", "250"});
        y(new String[]{"settings", "put", "secure", "multi_press_timeout", "250"});
        y(new String[]{"settings", "put", "secure", "tap_duration_threshold", "0"});
        y(new String[]{"settings", "put", "secure", "touch_blocking_period", "0"});
        y(new String[]{"settings", "put", "system", "multicore_packet_scheduler", "1"});
        y(new String[]{"cmd", "deviceidle", "disable"});
        y(new String[]{"dumpsys", "deviceidle", "disable"});
        y(new String[]{"settings", "put", "secure", "doze_always_on", "0"});
        y(new String[]{"settings", "put", "global", str, "disabled"});
        y(new String[]{"svc", "data", "enable"});
        y(new String[]{"sh", "-c", "mx=$(dumpsys display 2>/dev/null | grep -o 'fps=[0-9.]*' | cut -d= -f2 | sort -n | tail -1); [ -z \"$mx\" ] && mx=120; settings put system min_refresh_rate $mx; settings put system peak_refresh_rate $mx"});
        y(new String[]{"cmd", "power", "set-adaptive-power-saver-enabled", "false"});
        y(new String[]{"settings", "put", "global", "wifi_scan_throttle_enabled", "0"});
        y(new String[]{"settings", "put", "global", "sem_enhanced_cpu_responsiveness", "1"});
        y(new String[]{"settings", "put", "system", "multicore_packet_scheduler", "1"});
        y(new String[]{"settings", "put", "global", "heads_up_notifications_enabled", "1"});
        y(new String[]{"settings", "put", "secure", "accessibility_interactive_ui_timeout_ms", "0"});
        y(new String[]{"settings", "put", "secure", "accessibility_non_interactive_ui_timeout_ms", "0"});
        y(new String[]{"cmd", "appops", "set", "com.fastclicker", "GET_USAGE_STATS", "allow"});
        y(new String[]{"settings", "put", "global", "block_untrusted_touches", "0"});
        q(str2);
        q("com.rapido.captain");
        q("com.olacabs.oladriver");
        q("com.theporter.android.driverapp");
        q("com.ubercab.driver");
    }

    public static void c(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        y(new String[]{"cmd", "deviceidle", "whitelist", th0.q("+", strTrim)});
        y(new String[]{"dumpsys", "deviceidle", "whitelist", th0.q("+", strTrim)});
        y(new String[]{"cmd", "appops", "set", strTrim, "RUN_ANY_IN_BACKGROUND", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "RUN_IN_BACKGROUND", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "START_FOREGROUND", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "WAKE_LOCK", "allow"});
        y(new String[]{"am", "set-standby-bucket", strTrim, "active"});
        y(new String[]{"cmd", "usagestats", "set-standby-bucket", strTrim, "active"});
        y(new String[]{"am", "set-inactive", strTrim, "false"});
        y(new String[]{"cmd", "appops", "set", strTrim, "SYSTEM_EXEMPT_FROM_HIBERNATION", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "SYSTEM_EXEMPT_FROM_POWER_RESTRICTIONS", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "SYSTEM_EXEMPT_FROM_ACTIVITY_BG_START_RESTRICTION", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "AUTO_REVOKE_PERMISSIONS_IF_UNUSED", "ignore"});
        y(new String[]{"pm", "set-app-hibernation-enabled", strTrim, "false"});
        y(new String[]{"cmd", "appops", "set", strTrim, "MANAGE_IGNORE_BATTERY_OPTIMIZATIONS", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "RUN_USER_INITIATED_JOBS", "allow"});
        y(new String[]{"cmd", "appops", "set", strTrim, "INSTANT_APP_START_FOREGROUND", "allow"});
        y(new String[]{"dumpsys", "deviceidle", "sys-whitelist", th0.q("+", strTrim)});
        y(new String[]{"sh", "-c", K(strTrim, Process.myUid())});
        String strH = h("ro.product.brand");
        Locale locale = Locale.ROOT;
        String lowerCase = strH.toLowerCase(locale);
        if (lowerCase.isEmpty()) {
            lowerCase = h("ro.product.manufacturer").toLowerCase(locale);
        }
        if (lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains("poco")) {
            y(new String[]{"cmd", "appops", "set", strTrim, "AUTO_START", "allow"});
            y(new String[]{"cmd", "appops", "set", strTrim, "BOOT_COMPLETED", "allow"});
        }
        y(new String[]{"cmd", "appops", "set", strTrim, "START_FOREGROUND", "allow"});
        q(strTrim);
    }

    public static void d(String str) {
        if (!j() || str == null || str.trim().isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        try {
            b.execute(new cl(5));
            f.execute(new j10(strTrim, 1));
        } catch (Throwable unused) {
            g.set(false);
        }
    }

    public static void e() {
        if (h != null || i || !j() || SystemClock.uptimeMillis() < j) {
            return;
        }
        try {
            i = true;
            x40 x40Var = new x40(new ComponentName("com.fastclicker", FastInputService.class.getName()));
            x40Var.e = false;
            x40Var.c = "fastinput";
            x40Var.d = false;
            x40Var.b = 3;
            y40.f(x40Var, k);
        } catch (Throwable th) {
            i = false;
            j = SystemClock.uptimeMillis() + 30000;
            th.getMessage();
        }
    }

    public static void f() {
        Process process = m;
        BufferedWriter bufferedWriter = n;
        n = null;
        m = null;
        o = 0L;
        if (process != null) {
            try {
                process.destroy();
            } catch (Throwable unused) {
            }
        }
        if (bufferedWriter != null) {
            try {
                bufferedWriter.close();
            } catch (Throwable unused2) {
            }
        }
    }

    public static boolean g(String str) {
        Process process = m;
        AtomicInteger atomicInteger = new AtomicInteger();
        ScheduledFuture<?> scheduledFutureSchedule = v.schedule(new c4(atomicInteger, 21, process), 250L, TimeUnit.MILLISECONDS);
        try {
            n.write(str);
            n.newLine();
            n.flush();
            if (atomicInteger.compareAndSet(0, 1)) {
                return true;
            }
            f();
            return false;
        } finally {
            scheduledFutureSchedule.cancel(false);
        }
    }

    public static String h(String str) {
        return z(new String[]{"getprop", str}, 0L).trim();
    }

    public static boolean i(String str) {
        if (!j() || str == null || str.trim().isEmpty()) {
            return false;
        }
        return y(new String[]{"sh", "-c", a(str.trim())});
    }

    public static boolean j() {
        try {
            return y40.n() && y40.g() == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void k() {
        F = true;
        if (y40.j()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            AtomicLong atomicLong = G;
            long j2 = atomicLong.get();
            if ((jUptimeMillis < j2 || jUptimeMillis - j2 >= 2000) && atomicLong.compareAndSet(j2, jUptimeMillis)) {
                Q();
            }
        }
    }

    public static void l() {
        c.prestartAllCoreThreads();
        if (j()) {
            AtomicBoolean atomicBoolean = J;
            if (atomicBoolean.compareAndSet(false, true)) {
                final long j2 = K.get();
                try {
                    b.execute(new Runnable() { // from class: x.n10
                        @Override // java.lang.Runnable
                        public final void run() {
                            AtomicBoolean atomicBoolean2 = y10.J;
                            try {
                                if (j2 == y10.K.get() && y10.j()) {
                                    y10.I.h(new zg(8));
                                }
                            } finally {
                                atomicBoolean2.set(false);
                            }
                        }
                    });
                } catch (RuntimeException unused) {
                    atomicBoolean.set(false);
                }
            }
        }
    }

    public static String[] m() {
        String strH = h("ro.product.brand");
        Locale locale = Locale.ROOT;
        String lowerCase = strH.toLowerCase(locale);
        if (lowerCase.isEmpty()) {
            lowerCase = h("ro.product.manufacturer").toLowerCase(locale);
        }
        if (lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains("poco")) {
            return new String[]{"com.miui.securitycenter/com.miui.permcenter.autostart.AutoStartManagementActivity", "com.miui.securitycenter/com.miui.permcenter.permissions.PermissionsEditorActivity", "com.miui.powerkeeper/com.miui.powerkeeper.ui.HiddenAppsConfigActivity", "com.miui.securitycenter/com.miui.powercenter.PowerSettings"};
        }
        if (lowerCase.contains("vivo") || lowerCase.contains("iqoo")) {
            return new String[]{"com.iqoo.secure/.ui.phoneoptimize.AddWhiteListActivity", "com.vivo.permissionmanager/.activity.BgStartUpManagerActivity", "com.iqoo.secure/.ui.phoneoptimize.BgStartUpManager", "com.iqoo.secure/.safeguard.PurviewTabActivity", "com.vivo.abe/com.vivo.applicationbehaviorengine.ui.ExcessivePowerManagerActivity", "com.vivo.permissionmanager/com.vivo.permissionmanager.activity.PurviewTabActivity"};
        }
        if (lowerCase.contains("oppo") || lowerCase.contains("realme")) {
            return new String[]{"com.coloros.safecenter/.permission.startup.StartupAppListActivity", "com.coloros.safecenter/.startupapp.StartupAppListActivity", "com.oppo.safe/.permission.startup.StartupAppListActivity", "com.coloros.safecenter/com.coloros.privacypermissionsentry.PermissionTopActivity", "com.coloros.oppoguardelf/com.coloros.powermanager.fuelgaue.PowerUsageModelActivity", "com.oplus.battery/.startupapp.StartupAppListActivity"};
        }
        if (lowerCase.contains("oneplus")) {
            return new String[]{"com.oneplus.security/.chainlaunch.view.ChainLaunchAppListActivity"};
        }
        if (lowerCase.contains("samsung")) {
            return new String[]{"com.samsung.android.lool/com.samsung.android.sm.ui.battery.BatteryActivity", "com.samsung.android.lool/com.samsung.android.sm.battery.ui.BatteryActivity", "com.samsung.android.lool/com.samsung.android.sm.battery.ui.usage.CheckableAppListActivity"};
        }
        if (lowerCase.contains("infinix") || lowerCase.contains("tecno") || lowerCase.contains("itel")) {
            return new String[]{"com.transsion.phonemaster/com.cyin.himgr.autostart.AutoStartActivity"};
        }
        if (lowerCase.contains("huawei") || lowerCase.contains("honor")) {
            return new String[]{"com.huawei.systemmanager/.startupmgr.ui.StartupNormalAppListActivity", "com.huawei.systemmanager/.optimize.process.ProtectActivity", "com.huawei.systemmanager/.appcontrol.activity.StartupAppControlActivity", "com.hihonor.systemmanager/com.hihonor.systemmanager.startupmgr.ui.StartupNormalAppListActivity", "com.hihonor.systemmanager/com.hihonor.systemmanager.optimize.process.ProtectActivity"};
        }
        if (lowerCase.contains("asus")) {
            return new String[]{"com.asus.mobilemanager/.autostart.AutoStartActivity", "com.asus.mobilemanager/.powersaver.PowerSaverSettings"};
        }
        if (lowerCase.contains("nokia") || lowerCase.contains("hmd")) {
            return new String[]{"com.evenwell.powersaving.g3/.exception.PowerSaverExceptionActivity"};
        }
        if (lowerCase.contains("htc")) {
            return new String[]{"com.htc.pitroad/.landingpage.activity.LandingPageActivity"};
        }
        if (lowerCase.contains("meizu")) {
            return new String[]{"com.meizu.safe/.permission.SmartBGActivity", "com.meizu.safe/.security.HomeActivity"};
        }
        return (lowerCase.contains("lenovo") || lowerCase.contains("motorola")) ? new String[]{"com.lenovo.security/.purebackground.PureBackgroundActivity"} : new String[0];
    }

    public static boolean n(final int i2, final int i3, final u10 u10Var, final v10 v10Var, final long j2, final u10 u10Var2, final boolean z2, final boolean z3) {
        final long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        final long j3 = O.get();
        if (i2 <= 0 || i3 <= 0) {
            return false;
        }
        AtomicInteger atomicInteger = t;
        if (atomicInteger.incrementAndGet() > 1) {
            atomicInteger.decrementAndGet();
            return false;
        }
        try {
            try {
                u.execute(new Runnable(j2, jElapsedRealtimeNanos, i2, i3, j3, u10Var, z2, u10Var2, z3, v10Var) { // from class: x.i10
                    public final /* synthetic */ int f;
                    public final /* synthetic */ int g;
                    public final /* synthetic */ long h;
                    public final /* synthetic */ u10 i;
                    public final /* synthetic */ boolean j;
                    public final /* synthetic */ u10 k;
                    public final /* synthetic */ boolean l;
                    public final /* synthetic */ v10 m;

                    {
                        this.f = i2;
                        this.g = i3;
                        this.h = j3;
                        this.i = u10Var;
                        this.j = z2;
                        this.k = u10Var2;
                        this.l = z3;
                        this.m = v10Var;
                    }

                    /* JADX WARN: Code duplicated, block: B:87:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        v10 v10Var2;
                        u10 u10Var3;
                        Boolean boolH;
                        int i4;
                        boolean zA;
                        AtomicInteger atomicInteger2 = y10.t;
                        int i5 = 2;
                        try {
                            try {
                                int i6 = 0;
                                if (y40.j() || y40.i() || y10.j()) {
                                    AtomicLong atomicLong = y10.O;
                                    long j4 = atomicLong.get();
                                    long j5 = this.h;
                                    if (j5 == j4 && (u10Var3 = this.i) != null && u10Var3.a()) {
                                        int i7 = this.f;
                                        int i8 = this.g;
                                        try {
                                            boolH = this.j ? Boolean.FALSE : y10.H(i7, i8);
                                        } catch (RuntimeException unused) {
                                            boolH = null;
                                        }
                                        if (boolH == null) {
                                            i4 = 2;
                                        } else {
                                            i4 = boolH.booleanValue() ? 1 : 0;
                                        }
                                        u10 u10Var4 = this.k;
                                        if (i4 == 0 && j5 == atomicLong.get() && u10Var4 != null) {
                                            try {
                                                zA = u10Var4.a();
                                            } catch (RuntimeException unused2) {
                                                zA = false;
                                            }
                                        } else {
                                            zA = false;
                                        }
                                        if (i4 == 0 && j5 == atomicLong.get() && u10Var4 != null && zA) {
                                            boolean z4 = this.l;
                                            Boolean boolG = z4 ? Boolean.FALSE : y10.G(i7, i8);
                                            if (boolG == null) {
                                                i6 = 2;
                                            } else if (boolG.booleanValue()) {
                                                i6 = 1;
                                            }
                                            if (i6 == 0 && j5 == atomicLong.get() && (z4 || u10Var4.a())) {
                                                i4 = y10.x(i7, i8) ? 1 : 2;
                                            } else {
                                                i4 = i6;
                                            }
                                        }
                                        i5 = i4;
                                    }
                                    v10Var2 = this.m;
                                    if (v10Var2 != null) {
                                        try {
                                            v10Var2.a(i5);
                                        } catch (Throwable unused3) {
                                            return;
                                        }
                                    }
                                }
                                y40.h();
                                i5 = 0;
                            } catch (RuntimeException unused4) {
                            }
                            v10Var2 = this.m;
                            if (v10Var2 != null) {
                                v10Var2.a(i5);
                            }
                        } finally {
                            atomicInteger2.decrementAndGet();
                            y10.u();
                        }
                    }
                });
                return true;
            } catch (Throwable unused) {
                atomicInteger.decrementAndGet();
                return false;
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static boolean o(Method method, String[] strArr, int i2) {
        ScheduledFuture<?> scheduledFuture;
        ?? r1;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        scheduledFutureSchedule = null;
        try {
            Process processL = method == null ? y40.l(i2, strArr) : (Process) method.invoke(null, strArr, null, null);
            try {
                scheduledFutureSchedule = v.schedule(new h10(processL, 0), 1500L, TimeUnit.MILLISECONDS);
                boolean z2 = processL.waitFor() == 0;
                if (scheduledFutureSchedule != null) {
                    scheduledFutureSchedule.cancel(false);
                }
                p20.f(processL);
                return z2;
            } catch (Throwable unused) {
                ScheduledFuture<?> scheduledFuture2 = scheduledFutureSchedule;
                r1 = processL;
                scheduledFuture = scheduledFuture2;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                p20.f(r1);
                return false;
            }
        } catch (Throwable unused2) {
            scheduledFuture = scheduledFutureSchedule;
            r1 = scheduledFutureSchedule;
        }
    }

    public static boolean p() {
        if (!j()) {
            return false;
        }
        String[] strArrM = m();
        if (strArrM.length == 0) {
            return false;
        }
        for (String str : strArrM) {
            try {
                String strZ = z(new String[]{"am", "start", "-n", str}, 2500L);
                if (strZ != null && !strZ.toLowerCase(Locale.ROOT).contains("error")) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void q(String str) {
        int uid;
        try {
            IBinder iBinder = y40.a;
            if (hf.c) {
                uid = hf.d;
            } else {
                uid = y40.c;
                if (uid == -1) {
                    try {
                        uid = y40.p().getUid();
                        y40.c = uid;
                    } catch (RemoteException e2) {
                        throw new RuntimeException(e2);
                    }
                }
            }
            if (uid == 0) {
                y(new String[]{"sh", "-c", th0.i("for q in $(pidof ", str, "); do echo -900 > /proc/$q/oom_score_adj 2>/dev/null; echo -17 > /proc/$q/oom_adj 2>/dev/null; renice -n -20 -p $q 2>/dev/null; done")});
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean r(String str) {
        return y(new String[]{"settings", "put", str, "window_animation_scale", "0"}) && y(new String[]{"settings", "put", str, "transition_animation_scale", "0"}) && y(new String[]{"settings", "put", str, "animator_duration_scale", "0"});
    }

    public static boolean s(String str, boolean z2) {
        if (j() && str != null && !str.trim().isEmpty()) {
            String strTrim = str.trim();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if ((!z2 && jElapsedRealtime - r < 90000) || !q.compareAndSet(false, true)) {
                return true;
            }
            r = jElapsedRealtime;
            try {
                f.execute(new j10(strTrim, 0));
                return true;
            } catch (Throwable unused) {
                q.set(false);
            }
        }
        return false;
    }

    public static boolean t(String str) {
        if (!j() || str == null || str.trim().isEmpty()) {
            return false;
        }
        String str2 = str.trim() + "/com.fastclicker.RideAutoAcceptService";
        StringBuilder sb = new StringBuilder("e=$(settings get secure enabled_accessibility_services 2>/dev/null); rc=$?; if [ $rc -eq 0 ]; then case \"$e\" in \"\"|null) n=\"\" ;; *) n=$(echo \"$e\" | sed \"s#");
        sb.append(str2);
        sb.append("##g; s#::#:#g; s#^:##; s#:\\$##\") ;; esac; settings put secure enabled_accessibility_services \"$n\"; sleep 1; e2=$(settings get secure enabled_accessibility_services 2>/dev/null); case \"$e2\" in \"\"|null) settings put secure enabled_accessibility_services ");
        sb.append(str2);
        sb.append(" ;; *) settings put secure enabled_accessibility_services \"$e2:");
        return y(new String[]{"sh", "-c", th0.j(sb, str2, "\" ;; esac; settings put secure accessibility_enabled 1; fi")});
    }

    public static void u() {
        if (F && y40.j()) {
            long j2 = hf.i;
            long j3 = y40.i;
            v(w, L, "primary", j2);
            v(f61x, M, "spare", j2);
            v(y, N, "fallback", j2);
            v(z, D, "shizuku-primary", j3);
            v(A, E, "shizuku-spare", j3);
            v(B, C, "shizuku-input-fallback", j3);
        }
    }

    public static void v(p20 p20Var, AtomicBoolean atomicBoolean, String str, long j2) {
        if (atomicBoolean.get()) {
            return;
        }
        ReentrantLock reentrantLock = p20Var.e;
        if (reentrantLock.tryLock()) {
            try {
                boolean z2 = p20Var.j || p20Var.f == null || p20Var.g == null || p20Var.h == null || p20Var.b != j2;
                reentrantLock.unlock();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        S(p20Var, atomicBoolean, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r4 == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (x.y40.i() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (j() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
    
        r3.a(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        r1 = new x.s10(r3);
        x.y40.c(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
    
        if (r4 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        if (x.y40.h() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0037, code lost:
    
        x.y40.p().requestPermission(1003);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        throw new java.lang.RuntimeException(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        throw new java.lang.IllegalStateException("External Shizuku is not running");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (x.hf.c == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        x.y40.s(1003, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        x.y40.p().requestPermission(1003);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        throw new java.lang.RuntimeException(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        x.y40.o(r1);
        r3.a(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0007, code lost:
    
        if (x.y40.h() != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (x.y40.n() == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void w(x.lv r3, boolean r4) {
        /*
            r0 = 0
            if (r4 == 0) goto La
            boolean r1 = x.y40.h()
            if (r1 == 0) goto L6c
            goto L11
        La:
            boolean r1 = x.y40.n()     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L11
            goto L6c
        L11:
            if (r4 == 0) goto L1a
            boolean r1 = x.y40.i()
            if (r1 == 0) goto L25
            goto L20
        L1a:
            boolean r1 = j()
            if (r1 == 0) goto L25
        L20:
            r4 = 1
            r3.a(r4)
            return
        L25:
            x.s10 r1 = new x.s10
            r1.<init>(r3)
            x.y40.c(r1)
            r2 = 1003(0x3eb, float:1.406E-42)
            if (r4 == 0) goto L4e
            boolean r4 = x.y40.h()     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L46
            moe.shizuku.server.IShizukuService r4 = x.y40.p()     // Catch: android.os.RemoteException -> L3f java.lang.Throwable -> L65
            r4.requestPermission(r2)     // Catch: android.os.RemoteException -> L3f java.lang.Throwable -> L65
            goto L6b
        L3f:
            r4 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L65
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L65
            throw r2     // Catch: java.lang.Throwable -> L65
        L46:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "External Shizuku is not running"
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L65
            throw r4     // Catch: java.lang.Throwable -> L65
        L4e:
            boolean r4 = x.hf.c     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L56
            x.y40.s(r2, r0)     // Catch: java.lang.Throwable -> L65
            goto L6b
        L56:
            moe.shizuku.server.IShizukuService r4 = x.y40.p()     // Catch: android.os.RemoteException -> L5e java.lang.Throwable -> L65
            r4.requestPermission(r2)     // Catch: android.os.RemoteException -> L5e java.lang.Throwable -> L65
            goto L6b
        L5e:
            r4 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L65
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L65
            throw r2     // Catch: java.lang.Throwable -> L65
        L65:
            x.y40.o(r1)
            r3.a(r0)
        L6b:
            return
        L6c:
            r3.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x.y10.w(x.lv, boolean):void");
    }

    public static boolean x(int i2, int i3) {
        try {
            if (y40.k(2)) {
                return o(null, o6.m(i2, i3), 2);
            }
            if (y40.k(1)) {
                return o(null, o6.m(i2, i3), 1);
            }
            Method declaredMethod = s;
            if (declaredMethod == null) {
                declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
                declaredMethod.setAccessible(true);
                s = declaredMethod;
            }
            return o(declaredMethod, o6.m(i2, i3), 0);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean y(String[] strArr) {
        Process process = null;
        try {
            Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            declaredMethod.setAccessible(true);
            Process process2 = (Process) declaredMethod.invoke(null, strArr, null, null);
            try {
                boolean z2 = process2.waitFor() == 0;
                try {
                    process2.destroy();
                } catch (Throwable unused) {
                }
                return z2;
            } catch (Throwable unused2) {
                process = process2;
                try {
                    Arrays.toString(strArr);
                    return false;
                } finally {
                    if (process != null) {
                        try {
                            process.destroy();
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public static String z(String[] strArr, long j2) {
        Process process = null;
        try {
            Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            declaredMethod.setAccessible(true);
            Process process2 = (Process) declaredMethod.invoke(null, strArr, null, null);
            try {
                InputStream inputStream = process2.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[256];
                while (true) {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                if (j2 <= 0) {
                    process2.waitFor();
                } else if (!N(process2, j2)) {
                    try {
                        process2.destroy();
                    } catch (Throwable unused) {
                    }
                    try {
                        process2.destroy();
                    } catch (Throwable unused2) {
                    }
                    return "";
                }
                String string = byteArrayOutputStream.toString("UTF-8");
                try {
                    process2.destroy();
                } catch (Throwable unused3) {
                }
                return string;
            } catch (Throwable unused4) {
                process = process2;
                try {
                    Arrays.toString(strArr);
                    return "";
                } finally {
                    if (process != null) {
                        try {
                            process.destroy();
                        } catch (Throwable unused5) {
                        }
                    }
                }
            }
        } catch (Throwable unused6) {
        }
    }
}
