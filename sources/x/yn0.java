package x;

import android.R;
import android.accessibilityservice.GestureDescription;
import android.animation.TimeInterpolator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import com.fastclicker.RideAutoAcceptService;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class yn0 {
    public static volatile boolean e = false;
    public static volatile long f = 0;
    public static volatile boolean g = false;
    public static volatile long i = 0;
    public static boolean o = true;
    public static final int[] a = new int[0];
    public static final Object[] b = new Object[0];
    public static final int[] c = {R.attr.theme, com.fastclicker.R.attr.theme};
    public static final int[] d = {com.fastclicker.R.attr.materialThemeOverlay};
    public static final String[] h = {"com.android.settings", "com.google.android.settings", "com.android.permissioncontroller", "com.google.android.permissioncontroller", "com.android.packageinstaller", "com.google.android.packageinstaller", "com.android.systemui", "com.android.launcher", "com.android.launcher3", "com.google.android.apps.nexuslauncher", "com.oplus.", "com.coloros.", "com.oppo.", "com.oneplus.", "com.heytap.", "com.realme.", "com.miui.", "com.xiaomi.", "com.mi.android.globallauncher", "com.samsung.", "com.sec.", "com.vivo.", "com.iqoo.", "com.bbk.", "com.transsion.", "com.huawei.", "com.hihonor.", "com.nothing.", "com.motorola.", "com.asus.", "com.lenovo.", "com.lge.", "com.sonyericsson.", "com.sony.", "com.hmdglobal."};
    public static final int[] j = {R.attr.state_pressed};
    public static final int[] k = {R.attr.state_focused};
    public static final int[] l = {R.attr.state_selected, R.attr.state_pressed};
    public static final int[] m = {R.attr.state_selected};
    public static final int[] n = {R.attr.state_enabled, R.attr.state_pressed};

    public static Drawable A(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableT;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableT = eq.t(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableT;
    }

    public static float B(int i2, String[] strArr) {
        float f2 = Float.parseFloat(strArr[i2]);
        if (f2 >= 0.0f && f2 <= 1.0f) {
            return f2;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f2);
    }

    public static void C(int i2, int i3) {
        if (d0()) {
            X("sh", "-c", th0.f("input keyevent ", i2));
            return;
        }
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService != null) {
            rideAutoAcceptService.performGlobalAction(i3);
        }
    }

    public static Intent D(String[] strArr) {
        int i2;
        Intent intent = new Intent();
        int i3 = 0;
        while (i3 < strArr.length) {
            if ("-a".equals(strArr[i3]) && (i2 = i3 + 1) < strArr.length) {
                intent.setAction(strArr[i2]);
            } else if ("-d".equals(strArr[i3]) && (i2 = i3 + 1) < strArr.length) {
                intent.setData(Uri.parse(strArr[i2]));
            } else if (!"-n".equals(strArr[i3]) || (i2 = i3 + 1) >= strArr.length) {
                if ("--es".equals(strArr[i3]) && (i2 = i3 + 2) < strArr.length) {
                    intent.putExtra(strArr[i3 + 1], strArr[i2]);
                }
                i3++;
            } else {
                intent.setComponent(ComponentName.unflattenFromString(strArr[i2]));
            }
            i3 = i2;
            i3++;
        }
        return intent.addFlags(268435456);
    }

    public static boolean E(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            return (i3 > i4 || rect.left >= i4) && rect.left > rect2.left;
        }
        if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            return (i5 > i6 || rect.top >= i6) && rect.top > rect2.top;
        }
        if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            return (i7 < i8 || rect.right <= i8) && rect.right < rect2.right;
        }
        if (i2 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        return (i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom;
    }

    public static boolean F(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static boolean G(View view) {
        WeakHashMap weakHashMap = lp0.a;
        return view.getLayoutDirection() == 1;
    }

    public static boolean H(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static int I(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String J(String str, String str2) {
        byte b2 = -1;
        switch (str2.hashCode()) {
            case -1332194002:
                if (str2.equals("background")) {
                    b2 = 0;
                }
                break;
            case -331239923:
                if (str2.equals("battery")) {
                    b2 = 1;
                }
                break;
            case -213139122:
                if (str2.equals("accessibility")) {
                    b2 = 2;
                }
                break;
            case 949122880:
                if (str2.equals("security")) {
                    b2 = 3;
                }
                break;
            case 1082295672:
                if (str2.equals("recents")) {
                    b2 = 4;
                }
                break;
            case 1679760403:
                if (str2.equals("autostart")) {
                    b2 = 5;
                }
                break;
        }
        if (b2 == 0) {
            if (str.equals("xiaomi")) {
                return "Settings > Apps > Manage apps > FastClicker > Battery saver > No restrictions. Older MIUI: Security > Battery > App battery saver > FastClicker > No restrictions. Also turn on Keep running after screen off if it is shown.";
            }
            if (p(str)) {
                return "Settings > Apps > App management > FastClicker > Battery usage > turn on Allow background activity (and Allow foreground activity). realme UI: Settings > Battery > Power saving settings > App battery management > FastClicker.";
            }
            if (str.equals("vivo")) {
                return "Settings > Battery > High background power consumption (some versions: Background power consumption management) > FastClicker on.";
            }
            if (str.equals("samsung")) {
                return "Settings > Battery > Background usage limits > Never sleeping apps > add FastClicker. Make sure FastClicker is not in Sleeping apps or Deep sleeping apps, and turn off Put unused apps to sleep.";
            }
            if (str.equals("huawei") || str.equals("honor")) {
                return "Settings > Battery > App launch > FastClicker > Manage manually > Run in background on.";
            }
            return str.equals("transsion") ? "Phone Master > Toolbox > Auto-start management > Allow app to run in background. Settings > Battery Lab > turn off Power Saving Management For Apps." : "Settings > Apps > FastClicker > Battery > Unrestricted.";
        }
        if (b2 == 1) {
            if (str.equals("samsung")) {
                return "Settings > Apps > FastClicker > Battery > Unrestricted (older: Battery > Optimize battery usage > All apps > FastClicker off).";
            }
            if (str.equals("oneplus")) {
                return "Settings > Battery > Battery optimization > All apps > FastClicker > Don't optimize. Then turn off Deep optimization and Sleep standby optimization (Battery optimization > three dots > Advanced optimization).";
            }
            if (p(str)) {
                return "Settings > Battery > More battery settings > Optimize battery use > FastClicker > Don't optimise.";
            }
            if (str.equals("xiaomi")) {
                return "Settings > Apps > Manage apps > FastClicker > Battery saver > No restrictions (HyperOS 3 may call it Battery mode: pick the one that does not limit the app).";
            }
            if (str.equals("vivo")) {
                return "Long-press FastClicker > App info > Battery > Battery optimization > FastClicker > Not optimized.";
            }
            return (str.equals("huawei") || str.equals("honor")) ? "Settings > Battery > Battery optimization (EMUI 8 and older: Ignore battery optimization) > All apps > FastClicker > Don't allow optimization." : "Settings > Apps > FastClicker > Battery > Unrestricted (Android 8 to 11: Battery optimization > All apps > FastClicker > Don't optimize).";
        }
        if (b2 == 2) {
            return "Settings > Accessibility > Installed apps > FastClicker > On. Android 13 and newer: if the switch is grey, open App info > three dots (top right) > Allow restricted settings, then try again.";
        }
        if (b2 == 3) {
            if (str.equals("xiaomi")) {
                return "Settings > Additional settings > Developer options: turn on USB debugging (Security settings) and Install via USB (the phone may ask for a Mi account and a SIM). Older MIUI: also turn off MIUI optimization.";
            }
            if (p(str)) {
                return "Settings > System > Developer options, last section: turn ON Disable permission monitoring (some builds call it Disable system optimization). Restart the phone afterwards (OnePlus).";
            }
            if (str.equals("vivo")) {
                return "Developer options: turn on USB debugging (Security settings) (needs a vivo account and a SIM). If the phone has Permission Monitoring: Developer options > Running services > Permission Monitoring > Stop.";
            }
            return (str.equals("huawei") || str.equals("honor")) ? "Developer options: turn on Allow ADB debugging in charge only mode." : "";
        }
        if (b2 == 4) {
            if (str.equals("xiaomi")) {
                return "Open Recents, long-press the FastClicker card and tap the lock icon (older MIUI: drag the card down).";
            }
            if (str.equals("samsung")) {
                return "Open Recents, tap the FastClicker icon on its card and choose Keep open (older One UI: Lock this app).";
            }
            return str.equals("vivo") ? "Open Recents, open the card's menu and choose Lock (or Lockdown)." : "Open Recents, long-press the FastClicker card (or tap its three dots) and choose Lock.";
        }
        if (b2 != 5) {
            return "";
        }
        if (str.equals("xiaomi")) {
            return "Settings > Apps > Manage apps > FastClicker > Autostart (HyperOS: Permissions > Autostart or Background autostart). Older MIUI: Security app > Permissions > Autostart > FastClicker on.";
        }
        if (p(str)) {
            return "Settings > Apps > Auto launch > FastClicker on (ColorOS 12 and newer). Older: Settings > Apps > App management > FastClicker > Allow Auto Start-up, or Security > Startup manager. realme UI 1 to 4: Settings > Battery > App battery management > FastClicker > Allow auto-launch.";
        }
        if (str.equals("vivo")) {
            return "Settings > Apps > Autostart > FastClicker on (some versions: Settings > More settings > Applications > Autostart). Funtouch 2.6 and older: i Manager > App manager > Autostart manager.";
        }
        if (str.equals("huawei") || str.equals("honor")) {
            return "Settings > Battery > App launch > FastClicker > Manage manually, then turn on Auto-launch, Secondary launch and Run in background.";
        }
        if (str.equals("transsion")) {
            return "Phone Master > Toolbox > Auto-start management > FastClicker on.";
        }
        return str.equals("samsung") ? "Samsung has no auto-start list: use Battery > Background usage limits > Never sleeping apps > add FastClicker." : "";
    }

    public static int K(int i2) {
        if (i2 < 0) {
            return i2;
        }
        if (i2 < 3) {
            return i2 + 1;
        }
        if (i2 < 1073741824) {
            return (int) ((i2 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public static int L(int i2, Rect rect, Rect rect2) {
        int iHeight;
        int i3;
        int iHeight2;
        if (i2 == 17) {
            iHeight = (rect.height() / 2) + rect.top;
            i3 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i2 != 33) {
                if (i2 == 66) {
                    iHeight = (rect.height() / 2) + rect.top;
                    i3 = rect2.top;
                    iHeight2 = rect2.height();
                } else if (i2 != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
            }
            iHeight = (rect.width() / 2) + rect.left;
            i3 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - ((iHeight2 / 2) + i3));
    }

    public static boolean M(String... strArr) {
        if (T()) {
            String[] strArr2 = new String[strArr.length + 2];
            strArr2[0] = "am";
            strArr2[1] = "start";
            System.arraycopy(strArr, 0, strArr2, 2, strArr.length);
            w2 w2VarX = X(strArr2);
            String lowerCase = ((String) w2VarX.h).toLowerCase(Locale.ROOT);
            if (w2VarX.g == 0 && !lowerCase.contains("error") && !lowerCase.contains("exception") && !lowerCase.contains("does not exist")) {
                return true;
            }
        }
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService != null) {
            try {
                rideAutoAcceptService.startActivity(D(strArr));
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static nd N(String str) {
        nd ndVar = new nd();
        if (str == null) {
            return ndVar;
        }
        int iIndexOf = str.indexOf(60);
        w50 w50Var = null;
        while (iIndexOf >= 0 && iIndexOf < str.length()) {
            int i2 = iIndexOf + 1;
            int i3 = i2;
            boolean z = false;
            while (true) {
                if (i3 >= str.length()) {
                    i3 = -1;
                    break;
                }
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\"') {
                    if (cCharAt == '>' && !z) {
                        break;
                    }
                } else {
                    z = !z;
                }
                i3++;
            }
            if (i3 < 0) {
                break;
            }
            String strSubstring = str.substring(i2, i3);
            if (strSubstring.startsWith("node ") || strSubstring.startsWith("node\n")) {
                boolean zEndsWith = strSubstring.endsWith("/");
                w50 w50Var2 = new w50();
                w50Var2.n = w50Var;
                w50Var2.a = e(strSubstring, "text");
                w50Var2.b = e(strSubstring, "content-desc");
                w50Var2.c = e(strSubstring, "resource-id");
                w50Var2.d = e(strSubstring, "class");
                w50Var2.e = e(strSubstring, "package");
                w50Var2.j = "true".equals(e(strSubstring, "checkable"));
                w50Var2.k = "true".equals(e(strSubstring, "checked"));
                w50Var2.l = "true".equals(e(strSubstring, "clickable"));
                w50Var2.m = !"false".equals(e(strSubstring, "enabled"));
                "true".equals(e(strSubstring, "scrollable"));
                try {
                    String[] strArrSplit = e(strSubstring, "bounds").replace("][", ",").replace("[", "").replace("]", "").split(",");
                    w50Var2.f = Integer.parseInt(strArrSplit[0].trim());
                    w50Var2.g = Integer.parseInt(strArrSplit[1].trim());
                    w50Var2.h = Integer.parseInt(strArrSplit[2].trim());
                    w50Var2.i = Integer.parseInt(strArrSplit[3].trim());
                } catch (Throwable unused) {
                }
                if (w50Var != null) {
                    w50Var.p.add(w50Var2);
                }
                ((List) ndVar.h).add(w50Var2);
                if (((List) ndVar.h).size() == 1) {
                    ndVar.i = w50Var2.e;
                }
                ndVar.f = Math.max(ndVar.f, w50Var2.h);
                ndVar.g = Math.max(ndVar.g, w50Var2.i);
                if (!zEndsWith) {
                    w50Var = w50Var2;
                }
            } else if (strSubstring.equals("/node") && w50Var != null) {
                w50Var = w50Var.n;
            }
            iIndexOf = str.indexOf(60, i3);
        }
        return ndVar;
    }

    public static PorterDuff.Mode O(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void P(long j2) {
        try {
            Thread.sleep(j2);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static int Q(Context context, String str, String str2) {
        if ((context.getResources().getConfiguration().uiMode & 48) != 32) {
            str = str2;
        }
        return Color.parseColor(str);
    }

    public static nd R() {
        nd ndVar = new nd();
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        for (int i2 = 0; i2 < 3 && ndVar.b(); i2++) {
            if (i2 > 0) {
                P(450L);
            }
            ndVar = rideAutoAcceptService != null ? S(rideAutoAcceptService) : N((String) X("sh", "-c", "rm -f /data/local/tmp/fc_ui.xml; uiautomator dump /data/local/tmp/fc_ui.xml >/dev/null 2>&1; cat /data/local/tmp/fc_ui.xml 2>/dev/null").h);
        }
        if (!ndVar.b() || rideAutoAcceptService == null) {
            return ndVar;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f < 30000) {
            return ndVar;
        }
        f = jElapsedRealtime;
        return N((String) X("sh", "-c", "rm -f /data/local/tmp/fc_ui.xml; uiautomator dump /data/local/tmp/fc_ui.xml >/dev/null 2>&1; cat /data/local/tmp/fc_ui.xml 2>/dev/null").h);
    }

    public static nd S(RideAutoAcceptService rideAutoAcceptService) {
        nd ndVar = new nd();
        try {
            AccessibilityNodeInfo rootInActiveWindow = rideAutoAcceptService.getRootInActiveWindow();
            if (rootInActiveWindow == null) {
                return ndVar;
            }
            int[] iArr = {1000};
            o0(rootInActiveWindow, null, ndVar, iArr);
            a(rideAutoAcceptService, rootInActiveWindow, ndVar, iArr);
        } catch (Throwable unused) {
        }
        return ndVar;
    }

    public static boolean T() {
        try {
            return y40.n() && y40.g() == 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void U(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static int V(Context context, int i2, int i3) {
        TypedValue typedValueZ0 = oo0.Z0(context, i2);
        return (typedValueZ0 == null || typedValueZ0.type != 16) ? i3 : typedValueZ0.data;
    }

    public static TimeInterpolator W(Context context, int i2, Interpolator interpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return interpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!H(strValueOf, "cubic-bezier") && !H(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!H(strValueOf, "cubic-bezier")) {
            if (H(strValueOf, "path")) {
                return new PathInterpolator(vt.l(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(B(0, strArrSplit), B(1, strArrSplit), B(2, strArrSplit), B(3, strArrSplit));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static w2 X(String... strArr) {
        int i2 = -1;
        int i3 = 1;
        Process process = null;
        try {
            Method declaredMethod = y40.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
            declaredMethod.setAccessible(true);
            Process process2 = (Process) declaredMethod.invoke(null, strArr, null, null);
            try {
                InputStream inputStream = process2.getInputStream();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[512];
                while (true) {
                    int i4 = inputStream.read(bArr);
                    if (i4 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i4);
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    if (!process2.waitFor(8000L, TimeUnit.MILLISECONDS)) {
                        w2 w2Var = new w2(i2, byteArrayOutputStream.toString("UTF-8"), i3);
                        try {
                            process2.destroy();
                        } catch (Throwable unused) {
                        }
                        return w2Var;
                    }
                    w2 w2Var2 = new w2(process2.exitValue(), byteArrayOutputStream.toString("UTF-8"), i3);
                    try {
                        process2.destroy();
                    } catch (Throwable unused2) {
                    }
                    return w2Var2;
                }
                long nanos = TimeUnit.MILLISECONDS.toNanos(8000L) + System.nanoTime();
                while (true) {
                    if (System.nanoTime() >= nanos) {
                        w2 w2Var3 = new w2(i2, byteArrayOutputStream.toString("UTF-8"), i3);
                        process2.destroy();
                        return w2Var3;
                    }
                    try {
                        process2.exitValue();
                        w2 w2Var4 = new w2(process2.exitValue(), byteArrayOutputStream.toString("UTF-8"), i3);
                        process2.destroy();
                        return w2Var4;
                    } catch (IllegalThreadStateException unused3) {
                        Thread.sleep(20L);
                    }
                }
            } catch (Throwable unused4) {
                process = process2;
                try {
                    return new w2(i2, "", i3);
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

    public static ColorStateList Y(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0) {
            Color.alpha(colorStateList.getColorForState(n, 0));
        }
        return colorStateList;
    }

    public static void Z(String str, RuntimeException runtimeException) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089  */
    public static void a(RideAutoAcceptService rideAutoAcceptService, AccessibilityNodeInfo accessibilityNodeInfo, nd ndVar, int[] iArr) {
        int type;
        AccessibilityNodeInfo root;
        boolean z;
        try {
            List<AccessibilityWindowInfo> windows = rideAutoAcceptService.getWindows();
            if (windows == null) {
                return;
            }
            int windowId = accessibilityNodeInfo.getWindowId();
            int layer = -1;
            for (AccessibilityWindowInfo accessibilityWindowInfo : windows) {
                if (accessibilityWindowInfo.getId() == windowId) {
                    layer = accessibilityWindowInfo.getLayer();
                }
            }
            String string = accessibilityNodeInfo.getPackageName() == null ? "" : accessibilityNodeInfo.getPackageName().toString();
            String packageName = rideAutoAcceptService.getPackageName();
            for (AccessibilityWindowInfo accessibilityWindowInfo2 : windows) {
                if (accessibilityWindowInfo2.getId() != windowId && (type = accessibilityWindowInfo2.getType()) != 2 && type != 4 && type != 3 && (root = accessibilityWindowInfo2.getRoot()) != null) {
                    String string2 = root.getPackageName() == null ? "" : root.getPackageName().toString();
                    boolean zEquals = string2.equals(string);
                    if (layer < 0 || accessibilityWindowInfo2.getLayer() <= layer) {
                        z = false;
                    } else {
                        z = true;
                        if (type != 1) {
                            z = false;
                        }
                    }
                    if (!string2.equals(packageName) || zEquals) {
                        if (zEquals || z) {
                            o0(root, null, ndVar, iArr);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = lp0.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static void b(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        m(th, "<this>");
        m(th2, "exception");
        if (th != th2) {
            Integer num = ls.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = b40.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void b0(View view, ux uxVar) {
        ni niVar = uxVar.f.b;
        if (niVar == null || !niVar.a) {
            return;
        }
        float fE = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = lp0.a;
            fE += cp0.e((View) parent);
        }
        tx txVar = uxVar.f;
        if (txVar.m != fE) {
            txVar.m = fE;
            uxVar.o();
        }
    }

    public static void c(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static boolean c0(String str) {
        if (str != null && !str.isEmpty()) {
            if ("android".equals(str)) {
                return true;
            }
            String[] strArr = h;
            for (int i2 = 0; i2 < 35; i2++) {
                String str2 = strArr[i2];
                if (!str.equals(str2)) {
                    if (str2.endsWith(".")) {
                        if (!str.startsWith(str2)) {
                        }
                    } else if (!str.startsWith(str2.concat("."))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean d0() {
        return T() && !g;
    }

    public static String e(String str, String str2) {
        int length;
        int iIndexOf;
        String strI = th0.i(" ", str2, "=\"");
        int iIndexOf2 = str.indexOf(strI);
        if (iIndexOf2 < 0 || (iIndexOf = str.indexOf(34, (length = strI.length() + iIndexOf2))) < 0) {
            return "";
        }
        String strSubstring = str.substring(length, iIndexOf);
        return strSubstring.indexOf(38) < 0 ? strSubstring : strSubstring.replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&apos;", "'").replace("&#10;", "\n").replace("&#13;", "").replace("&amp;", "&");
    }

    public static boolean e0(int i2, int i3) {
        w2 w2VarX = X("sh", "-c", "input tap " + i2 + " " + i3 + " 2>&1");
        boolean z = false;
        if ((w2VarX.g == 0) && !((String) w2VarX.h).contains("Exception")) {
            z = true;
        }
        if (!z && ((String) w2VarX.h).contains("Exception")) {
            g = true;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    public static boolean f(int i2, Rect rect, Rect rect2, Rect rect3) {
        int I;
        int i3;
        int i4;
        boolean zG = g(i2, rect, rect2);
        if (g(i2, rect, rect3) || !zG) {
            return false;
        }
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    if (rect.bottom <= rect3.top) {
                        if (i2 != 17 && i2 != 66) {
                            I = I(i2, rect, rect2);
                            if (i2 != 17) {
                                i3 = rect.left;
                                i4 = rect3.left;
                            } else if (i2 != 33) {
                                i3 = rect.top;
                                i4 = rect3.top;
                            } else if (i2 != 66) {
                                i3 = rect3.right;
                                i4 = rect.right;
                            } else {
                                if (i2 == 130) {
                                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                }
                                i3 = rect3.bottom;
                                i4 = rect.bottom;
                            }
                            if (I < Math.max(1, i3 - i4)) {
                                return true;
                            }
                            return false;
                        }
                    }
                } else if (rect.right <= rect3.left) {
                    if (i2 != 17) {
                        I = I(i2, rect, rect2);
                        if (i2 != 17) {
                            i3 = rect.left;
                            i4 = rect3.left;
                        } else if (i2 != 33) {
                            i3 = rect.top;
                            i4 = rect3.top;
                        } else if (i2 != 66) {
                            i3 = rect3.right;
                            i4 = rect.right;
                        } else {
                            if (i2 == 130) {
                                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            }
                            i3 = rect3.bottom;
                            i4 = rect.bottom;
                        }
                        if (I < Math.max(1, i3 - i4)) {
                            return true;
                        }
                        return false;
                    }
                }
            } else if (rect.top >= rect3.bottom) {
                if (i2 != 17) {
                    I = I(i2, rect, rect2);
                    if (i2 != 17) {
                        i3 = rect.left;
                        i4 = rect3.left;
                    } else if (i2 != 33) {
                        i3 = rect.top;
                        i4 = rect3.top;
                    } else if (i2 != 66) {
                        i3 = rect3.right;
                        i4 = rect.right;
                    } else {
                        if (i2 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i3 = rect3.bottom;
                        i4 = rect.bottom;
                    }
                    if (I < Math.max(1, i3 - i4)) {
                        return true;
                    }
                    return false;
                }
            }
        } else if (rect.left >= rect3.right) {
            if (i2 != 17) {
                I = I(i2, rect, rect2);
                if (i2 != 17) {
                    i3 = rect.left;
                    i4 = rect3.left;
                } else if (i2 != 33) {
                    i3 = rect.top;
                    i4 = rect3.top;
                } else if (i2 != 66) {
                    i3 = rect3.right;
                    i4 = rect.right;
                } else {
                    if (i2 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i3 = rect3.bottom;
                    i4 = rect.bottom;
                }
                if (I < Math.max(1, i3 - i4)) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public static boolean f0(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }

    public static boolean g(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static hs g0(js jsVar, int i2) {
        m(jsVar, "<this>");
        boolean z = i2 > 0;
        Integer numValueOf = Integer.valueOf(i2);
        m(numValueOf, "step");
        if (z) {
            if (jsVar.h <= 0) {
                i2 = -i2;
            }
            return new hs(jsVar.f, jsVar.g, i2);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
    }

    public static final int h(int i2, int i3, int[] iArr) {
        m(iArr, "array");
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static void h0(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            pp0.b(viewGroup, z);
        } else if (o) {
            try {
                pp0.b(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                o = false;
            }
        }
    }

    public static final int i(long[] jArr, int i2, long j2) {
        m(jArr, "array");
        int i3 = i2 - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j3 = jArr[i5];
            if (j3 < j2) {
                i4 = i5 + 1;
            } else {
                if (j3 <= j2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static void i0(nd ndVar, boolean z) {
        if (v()) {
            int i2 = ndVar.f;
            if (i2 <= 0) {
                i2 = 1080;
            }
            int i3 = ndVar.g;
            if (i3 <= 0) {
                i3 = 2400;
            }
            int i4 = i2 / 2;
            double d2 = i3;
            int i5 = (int) (0.72d * d2);
            r50.e(i4, i5, true);
            int i6 = (int) (d2 * 0.3d);
            r50.e(i4, i6, false);
            if (z || !d0()) {
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                if (rideAutoAcceptService != null) {
                    try {
                        Path path = new Path();
                        float f2 = i2 / 2.0f;
                        float f3 = i3;
                        path.moveTo(f2, 0.72f * f3);
                        path.lineTo(f2, f3 * 0.3f);
                        rideAutoAcceptService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 320L)).build(), null, null);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            X("sh", "-c", "input swipe " + i4 + " " + i5 + " " + i4 + " " + i6 + " 320");
        }
    }

    public static void j(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        Z(yn0.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void j0(w50 w50Var) {
        if (v()) {
            r50.f(w50Var.f(), w50Var.b());
            if (!d0()) {
                if (w(w50Var.f(), w50Var.b())) {
                    return;
                }
                n(w50Var);
            } else {
                if (e0(w50Var.f(), w50Var.b()) || n(w50Var)) {
                    return;
                }
                w(w50Var.f(), w50Var.b());
            }
        }
    }

    public static void k(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        Z(yn0.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void k0(w50 w50Var) {
        if (v()) {
            r50.f(w50Var.f(), w50Var.b());
            w(w50Var.f(), w50Var.b());
        }
    }

    public static void l(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        Z(yn0.class.getName(), nullPointerException);
        throw nullPointerException;
    }

    public static void l0(String str) {
        qm qmVar = new qm(th0.i("lateinit property ", str, " has not been initialized"));
        Z(yn0.class.getName(), qmVar);
        throw qmVar;
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = yn0.class.getName();
            int i2 = 0;
            while (!stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            while (stackTrace[i2].getClassName().equals(name)) {
                i2++;
            }
            StackTraceElement stackTraceElement = stackTrace[i2];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            Z(yn0.class.getName(), nullPointerException);
            throw nullPointerException;
        }
    }

    public static final Map m0(LinkedHashMap linkedHashMap) {
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        l(mapSingletonMap, "with(entries.iterator().…ingletonMap(key, value) }");
        return mapSingletonMap;
    }

    public static boolean n(w50 w50Var) {
        AccessibilityNodeInfo parent;
        if (w50Var != null && (parent = w50Var.o) != null) {
            for (int i2 = 0; parent != null && i2 < 5; i2++) {
                try {
                    if (parent.isClickable() && parent.isEnabled() && parent.performAction(16)) {
                        return true;
                    }
                    parent = parent.getParent();
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    public static js n0(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new js(i2, i3 - 1, 1);
        }
        js jsVar = js.i;
        return js.i;
    }

    public static final void o(Closeable closeable, Throwable th) throws IllegalAccessException, IOException, InvocationTargetException {
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            b(th, th2);
        }
    }

    public static void o0(AccessibilityNodeInfo accessibilityNodeInfo, w50 w50Var, nd ndVar, int[] iArr) {
        int i2;
        if (accessibilityNodeInfo != null) {
            int i3 = iArr[0];
            iArr[0] = i3 - 1;
            if (i3 <= 0) {
                return;
            }
            if (!accessibilityNodeInfo.isVisibleToUser()) {
                if (!e) {
                    return;
                }
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                if (rect.isEmpty() || rect.bottom <= 0) {
                    return;
                }
                int i4 = rect.top;
                try {
                    i2 = RideAutoAcceptService.O4.getResources().getDisplayMetrics().heightPixels;
                } catch (Throwable unused) {
                    i2 = 2400;
                }
                if (i4 >= i2) {
                    return;
                }
            }
            w50 w50Var2 = new w50();
            w50Var2.n = w50Var;
            w50Var2.o = accessibilityNodeInfo;
            w50Var2.a = accessibilityNodeInfo.getText() == null ? "" : accessibilityNodeInfo.getText().toString();
            w50Var2.b = accessibilityNodeInfo.getContentDescription() == null ? "" : accessibilityNodeInfo.getContentDescription().toString();
            w50Var2.c = accessibilityNodeInfo.getViewIdResourceName() == null ? "" : accessibilityNodeInfo.getViewIdResourceName();
            w50Var2.d = accessibilityNodeInfo.getClassName() == null ? "" : accessibilityNodeInfo.getClassName().toString();
            w50Var2.e = accessibilityNodeInfo.getPackageName() != null ? accessibilityNodeInfo.getPackageName().toString() : "";
            Rect rect2 = new Rect();
            accessibilityNodeInfo.getBoundsInScreen(rect2);
            w50Var2.f = rect2.left;
            w50Var2.g = rect2.top;
            w50Var2.h = rect2.right;
            w50Var2.i = rect2.bottom;
            w50Var2.j = accessibilityNodeInfo.isCheckable();
            w50Var2.k = accessibilityNodeInfo.isChecked();
            w50Var2.l = accessibilityNodeInfo.isClickable();
            w50Var2.m = accessibilityNodeInfo.isEnabled();
            accessibilityNodeInfo.isScrollable();
            if (w50Var != null) {
                w50Var.p.add(w50Var2);
            }
            ((List) ndVar.h).add(w50Var2);
            if (((List) ndVar.h).size() == 1) {
                ndVar.i = w50Var2.e;
            }
            ndVar.f = Math.max(ndVar.f, w50Var2.h);
            ndVar.g = Math.max(ndVar.g, w50Var2.i);
            for (int i5 = 0; i5 < accessibilityNodeInfo.getChildCount(); i5++) {
                o0(accessibilityNodeInfo.getChild(i5), w50Var2, ndVar, iArr);
            }
        }
    }

    public static boolean p(String str) {
        return str.equals("oppo") || str.equals("realme") || str.equals("oneplus");
    }

    public static Context p0(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof ie) && ((ie) context).a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        ie ieVar = new ie(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, c);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            ieVar.getTheme().applyStyle(resourceId2, true);
        }
        return ieVar;
    }

    public static int q(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static void q0(DataOutputStream dataOutputStream, byte[] bArr, int i2, int i3) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("data");
        }
        if (i2 < 0 || i3 < 0 || i2 > bArr.length - i3 || i3 > 2147483642) {
            throw new IndexOutOfBoundsException();
        }
        if (i3 == 0) {
            return;
        }
        byte[] bArr2 = new byte[i3 + 5];
        bArr2[0] = 0;
        bArr2[1] = (byte) (i3 >>> 24);
        bArr2[2] = (byte) (i3 >>> 16);
        bArr2[3] = (byte) (i3 >>> 8);
        bArr2[4] = (byte) i3;
        System.arraycopy(bArr, i2, bArr2, 5, i3);
        dataOutputStream.write(bArr2);
        dataOutputStream.flush();
    }

    public static ImageView.ScaleType r(int i2) {
        if (i2 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i2 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i2 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i2 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i2 != 5) {
            return i2 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static va0 s(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new bf0() : new xe();
        }
        return new bf0();
    }

    public static li t() {
        return new li(0);
    }

    public static void u(View view, jq0 jq0Var) {
        WeakHashMap weakHashMap = lp0.a;
        cp0.l(view, new z4(jq0Var, 11, new t90(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        if (view.isAttachedToWindow()) {
            ap0.c(view);
        } else {
            view.addOnAttachStateChangeListener(new hq0());
        }
    }

    public static boolean v() {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService == null) {
            return true;
        }
        String string = "";
        for (int i2 = 0; i2 < 2 && string.isEmpty(); i2++) {
            if (i2 > 0) {
                P(250L);
            }
            try {
                AccessibilityNodeInfo rootInActiveWindow = rideAutoAcceptService.getRootInActiveWindow();
                if (rootInActiveWindow != null && rootInActiveWindow.getPackageName() != null) {
                    string = rootInActiveWindow.getPackageName().toString();
                }
            } catch (Throwable unused) {
            }
        }
        if (string.equals(rideAutoAcceptService.getPackageName()) || c0(string)) {
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - i > 5000) {
            i = jElapsedRealtime;
            StringBuilder sb = new StringBuilder("doctor: '");
            if (string.isEmpty()) {
                string = "unknown";
            }
            sb.append(string);
            sb.append("' is on the screen, nothing pressed there");
            wt.a(rideAutoAcceptService, sb.toString());
        }
        return false;
    }

    public static boolean w(int i2, int i3) {
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService != null) {
            try {
                Path path = new Path();
                path.moveTo(i2, i3);
                boolean zDispatchGesture = rideAutoAcceptService.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 60L)).build(), null, null);
                P(180L);
                return zDispatchGesture;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int x(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return hc.d(colorForState, Math.min(Color.alpha(colorForState) * 2, 255));
    }

    public static ColorStateList y(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListR;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListR = vt.r(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListR;
    }

    public static ColorStateList z(Context context, z1 z1Var, int i2) {
        int iQ;
        ColorStateList colorStateListR;
        return (!z1Var.t(i2) || (iQ = z1Var.q(i2, 0)) == 0 || (colorStateListR = vt.r(context, iQ)) == null) ? z1Var.h(i2) : colorStateListR;
    }
}
