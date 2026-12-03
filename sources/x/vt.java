package x;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class vt {
    public static Field a;
    public static boolean b;
    public static Class c;
    public static boolean d;
    public static Field e;
    public static boolean f;
    public static Field g;
    public static boolean h;
    public static final float[][] i = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] j = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] k = {95.047f, 100.0f, 108.883f};
    public static final float[][] l = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final int[] m = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};
    public static final String[] n = {"com.rapido.rider", "com.rapido.captain"};
    public static final String[] o = {"com.olacabs.oladriver", "com.olacabs.captain"};
    public static final String[] p = {"com.theporter.android.driverapp"};
    public static final String[] q = {"com.ubercab.driver", "com.ubercab.partner"};
    public static final String[] r = {"com.android.systemui", "android"};
    public static final byte[] s = {48, 49, 53, 0};
    public static final byte[] t = {48, 49, 48, 0};
    public static final byte[] u = {48, 48, 57, 0};
    public static final byte[] v = {48, 48, 53, 0};
    public static final byte[] w = {48, 48, 49, 0};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f56x = {48, 48, 49, 0};
    public static final byte[] y = {48, 48, 50, 0};
    public static final String[] z = {"₹", "Rs", "INR", "km", "min", " "};

    public static boolean A(String str) {
        return "rapido".equals(str) || "ola".equals(str) || "porter".equals(str) || "uber".equals(str) || "nammayatri".equals(str);
    }

    public static float B(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static boolean C(List list) {
        m80 m80VarB = ln0.b(list, true, true);
        return hn0.a(list) <= 0.0f || m80VarB.a < 0.0f || m80VarB.b < 0.0f || ((String) m80VarB.c).isEmpty() || ((String) m80VarB.d).isEmpty();
    }

    public static String D(Context context) {
        String str = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (eq.j(context, str) == 0) {
            return str;
        }
        throw new RuntimeException(th0.i("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static TypedArray E(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean F(String str, String str2, String str3) {
        String strF = f(str);
        String strF2 = f(str3);
        if (A(strF2)) {
            return "combo".equals(strF) ? y(str2, strF2) : strF2.equals(strF);
        }
        return false;
    }

    public static zy G(MappedByteBuffer mappedByteBuffer) throws IOException {
        long jE;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        vs vsVar = new vs(byteBufferDuplicate);
        vsVar.F(4);
        int i2 = ((ByteBuffer) vsVar.g).getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        vsVar.F(6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                jE = -1;
                break;
            }
            int i4 = ((ByteBuffer) vsVar.g).getInt();
            vsVar.F(4);
            jE = vsVar.E();
            vsVar.F(4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (jE != -1) {
            vsVar.F((int) (jE - ((long) ((ByteBuffer) vsVar.g).position())));
            vsVar.F(12);
            long jE2 = vsVar.E();
            for (int i5 = 0; i5 < jE2; i5++) {
                int i6 = ((ByteBuffer) vsVar.g).getInt();
                long jE3 = vsVar.E();
                vsVar.E();
                if (1164798569 == i6 || 1701669481 == i6) {
                    byteBufferDuplicate.position((int) (jE3 + jE));
                    zy zyVar = new zy();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    zyVar.b(byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position()), byteBufferDuplicate);
                    return zyVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static String H(String str, String str2, String str3, boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = new StringBuilder();
        if (z4) {
            th0.o(sb, "e=$(settings get secure enabled_accessibility_services 2>/dev/null); rc=$?; if [ $rc -eq 0 ]; then case \"$e\" in *", str2, "*) : ;; \"\"|null) settings put secure enabled_accessibility_services ", str2);
            sb.append("; settings put secure accessibility_enabled 1; echo ADDED ;; *) settings put secure enabled_accessibility_services \"$e:");
            sb.append(str2);
            sb.append("\"; settings put secure accessibility_enabled 1; echo ADDED ;; esac; fi; a=$(settings get secure accessibility_enabled 2>/dev/null); if [ \"$a\" != \"1\" ]; then settings put secure accessibility_enabled 1; echo ADDED; fi; ");
        }
        if (z3) {
            sb.append("s=$(settings list global 2>/dev/null); for k in window_animation_scale transition_animation_scale animator_duration_scale; do l=$(echo \"$s\" | grep \"^$k=\"); if [ \"$l\" != \"$k=0\" ] && [ \"$l\" != \"$k=0.0\" ]; then settings put global $k 0; fi; done; if dumpsys accessibility 2>/dev/null | grep -i crashed | grep -q ");
            sb.append(str);
            sb.append("; then echo CRASHED; fi; ");
        }
        th0.o(sb, "HB=/sdcard/Android/data/", str, "/files/fc_echo; if [ -f \"$HB\" ]; then m=$(stat -c %Y \"$HB\" 2>/dev/null); nw=$(date +%s); if [ -n \"$m\" ] && [ $((nw-m)) -gt 30 ]; then if dumpsys power 2>/dev/null | grep -q mWakefulness=Awake; then echo STALE; fi; fi; fi; if [ -x /system/bin/pidof ] && [ -z \"$(pidof ", str);
        sb.append(" 2>/dev/null)\" ]; then echo DEAD; fi; ");
        if (z2) {
            th0.o(sb, "pm grant ", str, " android.permission.WRITE_SECURE_SETTINGS >/dev/null 2>&1; cmd activity set-bg-restriction-level --user 0 ", str);
            th0.o(sb, " unrestricted >/dev/null 2>&1; cmd deviceidle whitelist +", str, " >/dev/null 2>&1; cmd deviceidle except-idle-whitelist +", str);
            th0.o(sb, " >/dev/null 2>&1; cmd appops set ", str, " RUN_ANY_IN_BACKGROUND allow >/dev/null 2>&1; cmd appops set ", str);
            th0.o(sb, " RUN_IN_BACKGROUND allow >/dev/null 2>&1; cmd appops set ", str, " ACCESS_ACCESSIBILITY allow >/dev/null 2>&1; cmd appops set ", str);
            th0.o(sb, " BACKGROUND_START_ACTIVITY allow >/dev/null 2>&1; cmd appops set ", str, " AUTO_START allow >/dev/null 2>&1; cmd appops set ", str);
            th0.o(sb, " BOOT_COMPLETED allow >/dev/null 2>&1; cmd appops set ", str, " REQUEST_INSTALL_PACKAGES allow >/dev/null 2>&1; cmd appops set ", str);
            th0.o(sb, " SYSTEM_ALERT_WINDOW allow >/dev/null 2>&1; cmd appops set ", str, " SCHEDULE_EXACT_ALARM allow >/dev/null 2>&1; pm grant ", str);
            sb.append(" android.permission.POST_NOTIFICATIONS >/dev/null 2>&1; ");
            if (str3 != null && str3.matches("\\d+")) {
                sb.append("cmd netpolicy add restrict-background-whitelist ");
                sb.append(str3);
                sb.append(" >/dev/null 2>&1; ");
            }
            th0.o(sb, "pm unsuspend ", str, " >/dev/null 2>&1; pm unhide ", str);
            th0.o(sb, " >/dev/null 2>&1; am set-standby-bucket ", str, " active >/dev/null 2>&1; am set-inactive ", str);
            sb.append(" false >/dev/null 2>&1; ");
        }
        return sb.toString();
    }

    public static void I(Drawable drawable, int i2) {
        drawable.setTint(i2);
    }

    public static void J(Drawable drawable, ColorStateList colorStateList) {
        drawable.setTintList(colorStateList);
    }

    public static void K(Drawable drawable, PorterDuff.Mode mode) {
        drawable.setTintMode(mode);
    }

    public static void L(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            jl0.a(view, charSequence);
            return;
        }
        ll0 ll0Var = ll0.p;
        if (ll0Var != null && ll0Var.f == view) {
            ll0.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ll0(view, charSequence);
            return;
        }
        ll0 ll0Var2 = ll0.q;
        if (ll0Var2 != null && ll0Var2.f == view) {
            ll0Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static s8 M(int i2, s8 s8Var) {
        s8 s8Var2 = new s8();
        int i3 = s8Var.g;
        int i4 = (1 << i2) - 2;
        int i5 = 0;
        while (i5 < i3) {
            int i6 = 0;
            for (int i7 = 0; i7 < i2; i7++) {
                int i8 = i5 + i7;
                if (i8 >= i3 || s8Var.d(i8)) {
                    i6 |= 1 << ((i2 - 1) - i7);
                }
            }
            int i9 = i6 & i4;
            if (i9 == i4) {
                s8Var2.b(i9, i2);
                i5--;
            } else if (i9 == 0) {
                i9 = i6 | 1;
                s8Var2.b(i9, i2);
                i5--;
            } else {
                s8Var2.b(i6, i2);
            }
            i5 += i2;
        }
        return s8Var2;
    }

    public static final String N(String str) {
        yn0.m(str, "<this>");
        int i2 = 0;
        int i3 = -1;
        if (!wi0.T(str, ":")) {
            try {
                String ascii = IDN.toASCII(str);
                yn0.l(ascii, "toASCII(host)");
                Locale locale = Locale.US;
                yn0.l(locale, "US");
                String lowerCase = ascii.toLowerCase(locale);
                yn0.l(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i4 = 0; i4 < length; i4++) {
                    char cCharAt = lowerCase.charAt(i4);
                    if (yn0.q(cCharAt, 31) <= 0 || yn0.q(cCharAt, 127) >= 0 || wi0.Y(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressM = (wi0.k0(str, "[", false) && str.endsWith("]")) ? m(str, 1, str.length() - 1) : m(str, 0, str.length());
        if (inetAddressM == null) {
            return null;
        }
        byte[] address = inetAddressM.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressM.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < address.length) {
            int i7 = i5;
            while (i7 < 16 && address[i7] == 0 && address[i7 + 1] == 0) {
                i7 += 2;
            }
            int i8 = i7 - i5;
            if (i8 > i6 && i8 >= 4) {
                i3 = i5;
                i6 = i8;
            }
            i5 = i7 + 2;
        }
        k9 k9Var = new k9();
        while (i2 < address.length) {
            if (i2 == i3) {
                k9Var.N(58);
                i2 += i6;
                if (i2 == 16) {
                    k9Var.N(58);
                }
            } else {
                if (i2 > 0) {
                    k9Var.N(58);
                }
                byte b2 = address[i2];
                byte[] bArr = wn0.a;
                k9Var.O(((b2 & 255) << 8) | (address[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return k9Var.G();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009e A[PHI: r9
  0x009e: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v3 java.lang.String) binds: [B:24:0x009c, B:46:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    public static String O(String str) {
        List listW0;
        yn0.m(str, "<this>");
        if (!(!wi0.b0("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        wi0.h0(0);
        List listAsList = Arrays.asList("\r\n", "\n", "\r");
        yn0.l(listAsList, "asList(this)");
        ng ngVar = new ng(str, 0, 0, new vi0(listAsList, false, 1));
        g gVar = new g(2, str);
        Iterator it = ngVar.iterator();
        if (it.hasNext()) {
            Object objB = gVar.b(it.next());
            if (it.hasNext()) {
                ArrayList arrayList = new ArrayList();
                while (true) {
                    arrayList.add(objB);
                    if (!it.hasNext()) {
                        break;
                    }
                    objB = gVar.b(it.next());
                }
                listW0 = arrayList;
            } else {
                listW0 = oo0.w0(objB);
            }
        } else {
            listW0 = qj.f;
        }
        int length = str.length();
        listW0.size();
        int iQ = oo0.Q(listW0);
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        for (Object obj : listW0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            String str2 = (String) obj;
            String strSubstring = null;
            if ((i2 == 0 || i2 == iQ) && wi0.b0(str2)) {
                str2 = strSubstring;
            } else {
                int length2 = str2.length();
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i4 = -1;
                        break;
                    }
                    char cCharAt = str2.charAt(i4);
                    if (!(Character.isWhitespace(cCharAt) || Character.isSpaceChar(cCharAt))) {
                        break;
                    }
                    i4++;
                }
                if (i4 != -1 && wi0.j0(str2, "|", i4, false)) {
                    strSubstring = str2.substring(i4 + 1);
                    yn0.l(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i2 = i3;
        }
        StringBuilder sb = new StringBuilder(length);
        fc.F1(arrayList2, sb, "\n", "", "", -1, "...", null);
        String string = sb.toString();
        yn0.l(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static String P(String str, String str2, String str3) {
        String strF = f(str);
        String strF2 = f(str2);
        if (A(strF2)) {
            return strF2;
        }
        if ("combo".equals(strF2)) {
            return g(strF, strF2, str3) ? strF : "combo";
        }
        return (A(strF) || "combo".equals(strF)) ? strF : "rapido";
    }

    public static float Q() {
        return ((float) Math.pow((((double) 50.0f) + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x0016, B:5:0x0023, B:26:0x0076, B:28:0x007a, B:29:0x007e, B:13:0x0044, B:14:0x0051, B:16:0x0057, B:18:0x005f, B:21:0x0066, B:8:0x002c, B:9:0x0039, B:12:0x0041, B:25:0x0072), top: B:39:0x0016, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007e A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:3:0x0016, B:5:0x0023, B:26:0x0076, B:28:0x007a, B:29:0x007e, B:13:0x0044, B:14:0x0051, B:16:0x0057, B:18:0x005f, B:21:0x0066, B:8:0x002c, B:9:0x0039, B:12:0x0041, B:25:0x0072), top: B:39:0x0016, inners: #3 }] */
    public static String a(String str) throws IOException {
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        int i2;
        String string;
        Process processStart = new ProcessBuilder("sh", "-c", str).redirectErrorStream(true).start();
        try {
            processStart.getOutputStream().close();
            if (Build.VERSION.SDK_INT < 26) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(20000L) + System.nanoTime();
                while (true) {
                    if (System.nanoTime() < nanos) {
                        try {
                            processStart.exitValue();
                            inputStream = processStart.getInputStream();
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bArr = new byte[1024];
                            while (true) {
                                i2 = inputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                break;
                                break;
                                byteArrayOutputStream.write(bArr, 0, i2);
                            }
                            string = byteArrayOutputStream.toString("UTF-8");
                        } catch (IllegalThreadStateException unused) {
                            Thread.sleep(20L);
                        }
                    } else {
                        if (Build.VERSION.SDK_INT >= 26) {
                            processStart.destroyForcibly();
                        } else {
                            processStart.destroy();
                        }
                        string = "";
                    }
                }
            } else if (processStart.waitFor(20000L, TimeUnit.MILLISECONDS)) {
                inputStream = processStart.getInputStream();
                byteArrayOutputStream = new ByteArrayOutputStream();
                bArr = new byte[1024];
                while (true) {
                    i2 = inputStream.read(bArr);
                    if (i2 <= 0 || byteArrayOutputStream.size() >= 8192) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                string = byteArrayOutputStream.toString("UTF-8");
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    processStart.destroyForcibly();
                } else {
                    processStart.destroy();
                }
                string = "";
            }
            try {
                processStart.destroy();
            } catch (Throwable unused2) {
            }
            return string;
        } catch (Throwable th) {
            try {
                processStart.destroy();
            } catch (Throwable unused3) {
            }
            throw th;
        }
    }

    public static void b(String str) {
        synchronized (vt.class) {
            try {
                File file = new File("/data/local/tmp/fc_guard.log");
                if (file.length() > 65536) {
                    file.delete();
                }
                FileWriter fileWriter = new FileWriter(file, true);
                try {
                    fileWriter.write(new SimpleDateFormat("MM-dd HH:mm:ss", Locale.US).format(new Date()) + " " + str + "\n");
                    fileWriter.close();
                } catch (Throwable th) {
                    fileWriter.close();
                    throw th;
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void c(StringBuilder sb, Object obj, to toVar) {
        CharSequence charSequenceValueOf;
        if (toVar == null) {
            if (obj != null && !(obj instanceof CharSequence)) {
                if (obj instanceof Character) {
                    sb.append(((Character) obj).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf(obj);
            }
            sb.append(charSequenceValueOf);
        }
        obj = toVar.b(obj);
        charSequenceValueOf = (CharSequence) obj;
        sb.append(charSequenceValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:184:0x0284  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x02db  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:207:0x0302  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:316:0x050c  */
    /* JADX WARN: Code duplicated, block: B:318:0x0513  */
    /* JADX WARN: Code duplicated, block: B:321:0x051c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0524  */
    /* JADX WARN: Code duplicated, block: B:327:0x0535 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:412:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:413:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:416:0x06be  */
    /* JADX WARN: Code duplicated, block: B:417:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:420:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:421:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:423:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:425:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:428:0x06de  */
    /* JADX WARN: Code duplicated, block: B:430:0x06e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:440:0x06ff A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    public static void d(yd ydVar, st stVar, ArrayList arrayList, int i2) {
        int i3;
        ua[] uaVarArr;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        hd[] hdVarArr;
        int i6;
        ua[] uaVarArr2;
        xd xdVar;
        int i7;
        int i8;
        int i9;
        xd xdVar2;
        uh0 uh0Var;
        uh0 uh0Var2;
        hd hdVar;
        hd hdVar2;
        int i10;
        int iE;
        hd hdVar3;
        uh0 uh0Var3;
        xd xdVar3;
        hd[] hdVarArr2;
        xd xdVar4;
        int i11;
        hd hdVar4;
        hd hdVar5;
        uh0 uh0Var4;
        hd hdVar6;
        uh0 uh0Var5;
        int size;
        float f2;
        f7 f7Var;
        boolean z6;
        hd hdVar7;
        xd xdVar5;
        int i12;
        xd xdVar6;
        yd ydVar2 = ydVar;
        int i13 = 2;
        if (i2 == 0) {
            i3 = ydVar2.z0;
            uaVarArr = ydVar2.C0;
            i4 = 0;
        } else {
            i3 = ydVar2.A0;
            uaVarArr = ydVar2.B0;
            i4 = 2;
        }
        int i14 = 0;
        while (i14 < i3) {
            ua uaVar = uaVarArr[i14];
            boolean z7 = uaVar.q;
            xd xdVar7 = uaVar.a;
            int i15 = 3;
            int i16 = 1;
            int i17 = 8;
            if (z7) {
                i5 = i14;
                z2 = true;
            } else {
                int i18 = uaVar.l;
                int i19 = i18 * 2;
                xd xdVar8 = xdVar7;
                xd xdVar9 = xdVar8;
                boolean z8 = false;
                while (!z8) {
                    uaVar.i += i16;
                    xdVar8.m0[i18] = null;
                    xdVar8.l0[i18] = null;
                    int i20 = xdVar8.g0;
                    hd[] hdVarArr3 = xdVar8.Q;
                    if (i20 != i17) {
                        xdVar8.k(i18);
                        hdVarArr3[i19].e();
                        int i21 = i19 + 1;
                        hdVarArr3[i21].e();
                        hdVarArr3[i19].e();
                        hdVarArr3[i21].e();
                        if (uaVar.b == null) {
                            uaVar.b = xdVar8;
                        }
                        uaVar.d = xdVar8;
                        int i22 = xdVar8.p0[i18];
                        if (i22 == i15) {
                            int i23 = xdVar8.t[i18];
                            if (i23 == 0 || i23 == i15 || i23 == i13) {
                                uaVar.j++;
                                float f3 = xdVar8.k0[i18];
                                if (f3 > 0.0f) {
                                    uaVar.k += f3;
                                }
                                if (xdVar8.g0 != 8 && i22 == 3 && (i23 == 0 || i23 == 3)) {
                                    if (f3 < 0.0f) {
                                        uaVar.n = true;
                                    } else {
                                        uaVar.o = true;
                                    }
                                    if (uaVar.h == null) {
                                        uaVar.h = new ArrayList();
                                    }
                                    uaVar.h.add(xdVar8);
                                }
                                if (uaVar.f == null) {
                                    uaVar.f = xdVar8;
                                }
                                xd xdVar10 = uaVar.g;
                                if (xdVar10 != null) {
                                    xdVar10.l0[i18] = xdVar8;
                                }
                                uaVar.g = xdVar8;
                            }
                            if (i18 == 0) {
                                if (xdVar8.r == 0 && xdVar8.u == 0) {
                                    int i24 = xdVar8.v;
                                }
                            } else if (xdVar8.s == 0 && xdVar8.f59x == 0) {
                                int i25 = xdVar8.y;
                            }
                        } else {
                            i14 = i14;
                        }
                    } else {
                        i14 = i14;
                    }
                    xd xdVar11 = xdVar9;
                    if (xdVar11 != xdVar8) {
                        xdVar11.m0[i18] = xdVar8;
                    }
                    hd hdVar8 = hdVarArr3[i19 + 1].f;
                    if (hdVar8 != null) {
                        xdVar6 = hdVar8.d;
                        hd hdVar9 = xdVar6.Q[i19].f;
                        if (hdVar9 == null || hdVar9.d != xdVar8) {
                            xdVar6 = null;
                        }
                    } else {
                        xdVar6 = null;
                    }
                    if (xdVar6 == null) {
                        xdVar6 = xdVar8;
                        z8 = true;
                    }
                    xdVar9 = xdVar8;
                    i14 = i14;
                    i16 = 1;
                    i17 = 8;
                    i13 = 2;
                    xdVar8 = xdVar6;
                    i15 = 3;
                }
                i5 = i14;
                xd xdVar12 = uaVar.b;
                if (xdVar12 != null) {
                    xdVar12.Q[i19].e();
                }
                xd xdVar13 = uaVar.d;
                if (xdVar13 != null) {
                    xdVar13.Q[i19 + 1].e();
                }
                uaVar.c = xdVar8;
                if (i18 == 0 && uaVar.m) {
                    uaVar.e = xdVar8;
                } else {
                    uaVar.e = xdVar7;
                }
                uaVar.p = uaVar.o && uaVar.n;
                z2 = true;
            }
            uaVar.q = z2;
            if (arrayList == 0 || arrayList.contains(xdVar7)) {
                xd xdVar14 = uaVar.c;
                xd xdVar15 = uaVar.b;
                xd xdVar16 = uaVar.d;
                xd xdVar17 = uaVar.e;
                float f4 = uaVar.k;
                boolean z9 = ydVar2.p0[i2] == 2;
                if (i2 == 0) {
                    int i26 = xdVar17.i0;
                    boolean z10 = i26 == 0;
                    z5 = i26 == 1;
                    z3 = i26 == 2;
                    z4 = z10;
                } else {
                    int i27 = xdVar17.j0;
                    boolean z11 = i27 == 0;
                    boolean z12 = i27 == 1;
                    z3 = i27 == 2;
                    z4 = z11;
                    z5 = z12;
                }
                boolean z13 = false;
                while (true) {
                    hdVarArr = ydVar2.Q;
                    if (z13) {
                        break;
                    }
                    hd hdVar10 = xdVar7.Q[i4];
                    int i28 = z3 ? 1 : 4;
                    int iE2 = hdVar10.e();
                    boolean z14 = z13;
                    int[] iArr = xdVar7.p0;
                    int i29 = i3;
                    ua[] uaVarArr3 = uaVarArr;
                    boolean z15 = iArr[i2] == 3 && xdVar7.t[i2] == 0;
                    hd hdVar11 = hdVar10.f;
                    if (hdVar11 != null && xdVar7 != xdVar7) {
                        iE2 = hdVar11.e() + iE2;
                    }
                    int i30 = iE2;
                    if (z3 && xdVar7 != xdVar7 && xdVar7 != xdVar15) {
                        i28 = 8;
                    }
                    hd hdVar12 = hdVar10.f;
                    if (hdVar12 != null) {
                        if (xdVar7 == xdVar15) {
                            stVar.f(hdVar10.i, hdVar12.i, i30, 6);
                        } else {
                            stVar.f(hdVar10.i, hdVar12.i, i30, 8);
                        }
                        if (z15 && !z3) {
                            i28 = 5;
                        }
                        stVar.e(hdVar10.i, hdVar10.f.i, i30, (xdVar7 == xdVar15 && z3 && xdVar7.S[i2]) ? 5 : i28);
                    } else {
                        uaVar = uaVar;
                        xdVar7 = xdVar7;
                    }
                    hd[] hdVarArr4 = xdVar7.Q;
                    if (z9) {
                        if (xdVar7.g0 == 8 || iArr[i2] != 3) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                            stVar.f(hdVarArr4[i4 + 1].i, hdVarArr4[i4].i, 0, 5);
                        }
                        stVar.f(hdVarArr4[i4].i, hdVarArr[i4].i, i12, 8);
                    }
                    hd hdVar13 = hdVarArr4[i4 + 1].f;
                    if (hdVar13 != null) {
                        xdVar5 = hdVar13.d;
                        hd hdVar14 = xdVar5.Q[i4].f;
                        if (hdVar14 == null || hdVar14.d != xdVar7) {
                            xdVar5 = null;
                        }
                    } else {
                        xdVar5 = null;
                    }
                    if (xdVar5 != null) {
                        xdVar7 = xdVar5;
                        z13 = z14;
                    } else {
                        z13 = true;
                    }
                    xdVar17 = xdVar17;
                    i3 = i29;
                    uaVarArr = uaVarArr3;
                    xdVar7 = xdVar7;
                    uaVar = uaVar;
                }
                ua uaVar2 = uaVar;
                xd xdVar18 = xdVar17;
                xd xdVar19 = xdVar7;
                i6 = i3;
                uaVarArr2 = uaVarArr;
                if (xdVar16 != null) {
                    int i31 = i4 + 1;
                    if (xdVar14.Q[i31].f != null) {
                        hd hdVar15 = xdVar16.Q[i31];
                        if (xdVar16.p0[i2] == 3 && xdVar16.t[i2] == 0 && !z3) {
                            hd hdVar16 = hdVar15.f;
                            if (hdVar16.d == ydVar2) {
                                stVar.e(hdVar15.i, hdVar16.i, -hdVar15.e(), 5);
                            } else if (z3) {
                                hdVar7 = hdVar15.f;
                                if (hdVar7.d == ydVar2) {
                                    stVar.e(hdVar15.i, hdVar7.i, -hdVar15.e(), 4);
                                }
                            }
                        } else if (z3) {
                            hdVar7 = hdVar15.f;
                            if (hdVar7.d == ydVar2) {
                                stVar.e(hdVar15.i, hdVar7.i, -hdVar15.e(), 4);
                            }
                        }
                        stVar.g(hdVar15.i, xdVar14.Q[i31].f.i, -hdVar15.e(), 6);
                    }
                }
                if (z9) {
                    int i32 = i4 + 1;
                    uh0 uh0Var6 = hdVarArr[i32].i;
                    hd hdVar17 = xdVar14.Q[i32];
                    stVar.f(uh0Var6, hdVar17.i, hdVar17.e(), 8);
                }
                ArrayList arrayList2 = uaVar2.h;
                if (arrayList2 != null && (size = arrayList2.size()) > 1) {
                    float f5 = (!uaVar2.n || uaVar2.p) ? f4 : uaVar2.j;
                    xd xdVar20 = null;
                    float f6 = 0.0f;
                    int i33 = 0;
                    while (i33 < size) {
                        xd xdVar21 = (xd) arrayList2.get(i33);
                        float f7 = xdVar21.k0[i2];
                        hd[] hdVarArr5 = xdVar21.Q;
                        if (f7 < 0.0f) {
                            if (uaVar2.p) {
                                uh0 uh0Var7 = hdVarArr5[i4 + 1].i;
                                uh0 uh0Var8 = hdVarArr5[i4].i;
                                z6 = false;
                                stVar.e(uh0Var7, uh0Var8, 0, 4);
                            } else {
                                f7 = 1.0f;
                            }
                            arrayList2 = arrayList2;
                            size = size;
                            i33++;
                            size = size;
                            arrayList2 = arrayList2;
                        }
                        if (f7 == 0.0f) {
                            uh0 uh0Var9 = hdVarArr5[i4 + 1].i;
                            uh0 uh0Var10 = hdVarArr5[i4].i;
                            z6 = false;
                            stVar.e(uh0Var9, uh0Var10, 0, 8);
                            arrayList2 = arrayList2;
                            size = size;
                        } else {
                            if (xdVar20 != null) {
                                hd[] hdVarArr6 = xdVar20.Q;
                                uh0 uh0Var11 = hdVarArr6[i4].i;
                                int i34 = i4 + 1;
                                uh0 uh0Var12 = hdVarArr6[i34].i;
                                uh0 uh0Var13 = hdVarArr5[i4].i;
                                uh0 uh0Var14 = hdVarArr5[i34].i;
                                g7 g7VarL = stVar.l();
                                g7VarL.b = 0.0f;
                                if (f5 == 0.0f || f6 == f7) {
                                    f2 = -1.0f;
                                    g7VarL.d.e(uh0Var11, 1.0f);
                                    g7VarL.d.e(uh0Var12, -1.0f);
                                    g7VarL.d.e(uh0Var14, 1.0f);
                                    f7Var = g7VarL.d;
                                } else {
                                    if (f6 == 0.0f) {
                                        g7VarL.d.e(uh0Var11, 1.0f);
                                        g7VarL.d.e(uh0Var12, -1.0f);
                                    } else if (f7 == 0.0f) {
                                        g7VarL.d.e(uh0Var13, 1.0f);
                                        g7VarL.d.e(uh0Var14, -1.0f);
                                    } else {
                                        float f8 = (f6 / f5) / (f7 / f5);
                                        g7VarL.d.e(uh0Var11, 1.0f);
                                        g7VarL.d.e(uh0Var12, -1.0f);
                                        g7VarL.d.e(uh0Var14, f8);
                                        f7Var = g7VarL.d;
                                        f2 = -f8;
                                    }
                                    f7 = f7;
                                    stVar.c(g7VarL);
                                }
                                f7Var.e(uh0Var13, f2);
                                stVar.c(g7VarL);
                            } else {
                                f7 = f7;
                            }
                            f6 = f7;
                            xdVar20 = xdVar21;
                        }
                        i33++;
                        size = size;
                        arrayList2 = arrayList2;
                    }
                }
                if (xdVar15 == null || !(xdVar15 == xdVar16 || z3)) {
                    xdVar = xdVar16;
                    i7 = i5;
                    if (!z4 || xdVar15 == null) {
                        int i35 = 8;
                        if (z5 && xdVar15 != null) {
                            int i36 = uaVar2.j;
                            boolean z16 = i36 > 0 && uaVar2.i == i36;
                            xd xdVar22 = xdVar15;
                            xd xdVar23 = xdVar22;
                            while (xdVar23 != null) {
                                xd xdVar24 = xdVar23.m0[i2];
                                while (xdVar24 != null && xdVar24.g0 == i35) {
                                    xdVar24 = xdVar24.m0[i2];
                                }
                                if (xdVar23 == xdVar15 || xdVar23 == xdVar || xdVar24 == null) {
                                    xdVar22 = xdVar22;
                                    i7 = i7;
                                    i9 = i35;
                                } else {
                                    xd xdVar25 = xdVar24 == xdVar ? null : xdVar24;
                                    hd[] hdVarArr7 = xdVar23.Q;
                                    hd hdVar18 = hdVarArr7[i4];
                                    uh0 uh0Var15 = hdVar18.i;
                                    int i37 = i4 + 1;
                                    uh0 uh0Var16 = xdVar22.Q[i37].i;
                                    int iE3 = hdVar18.e();
                                    int iE4 = hdVarArr7[i37].e();
                                    if (xdVar25 != null) {
                                        hdVar = xdVar25.Q[i4];
                                        uh0Var = hdVar.i;
                                        xdVar2 = xdVar25;
                                        hd hdVar19 = hdVar.f;
                                        uh0Var2 = hdVar19 != null ? hdVar19.i : null;
                                    } else {
                                        xdVar2 = xdVar25;
                                        hd hdVar20 = xdVar.Q[i4];
                                        uh0Var = hdVar20 != null ? hdVar20.i : null;
                                        uh0Var2 = hdVarArr7[i37].i;
                                        hdVar = hdVar20;
                                    }
                                    int iE5 = hdVar != null ? hdVar.e() + iE4 : iE4;
                                    int iE6 = xdVar22.Q[i37].e() + iE3;
                                    int i38 = z16 ? 8 : 4;
                                    if (uh0Var15 == null || uh0Var16 == null || uh0Var == null || uh0Var2 == null) {
                                        i9 = 8;
                                    } else {
                                        i9 = 8;
                                        stVar.b(uh0Var15, uh0Var16, iE6, 0.5f, uh0Var, uh0Var2, iE5, i38);
                                    }
                                    xdVar24 = xdVar2;
                                }
                                xdVar22 = xdVar23.g0 != i9 ? xdVar23 : xdVar22;
                                xdVar23 = xdVar24;
                                i35 = i9;
                                i7 = i7;
                            }
                            i8 = i7;
                            hd hdVar21 = xdVar15.Q[i4];
                            hd hdVar22 = xdVar19.Q[i4].f;
                            int i39 = i4 + 1;
                            hd hdVar23 = xdVar.Q[i39];
                            hd hdVar24 = xdVar14.Q[i39].f;
                            if (hdVar22 != null) {
                                if (xdVar15 != xdVar) {
                                    stVar.e(hdVar21.i, hdVar22.i, hdVar21.e(), 5);
                                } else if (hdVar24 != null) {
                                    stVar.b(hdVar21.i, hdVar22.i, hdVar21.e(), 0.5f, hdVar23.i, hdVar24.i, hdVar23.e(), 5);
                                }
                            }
                            if (hdVar24 != null && xdVar15 != xdVar) {
                                stVar.e(hdVar23.i, hdVar24.i, -hdVar23.e(), 5);
                            }
                        }
                        if ((z4 || z5) && xdVar15 != null && xdVar15 != xdVar) {
                            hdVarArr2 = xdVar15.Q;
                            hd hdVar25 = hdVarArr2[i4];
                            if (xdVar == null) {
                                xdVar4 = xdVar15;
                            } else {
                                xdVar4 = xdVar;
                            }
                            i11 = i4 + 1;
                            hd[] hdVarArr8 = xdVar4.Q;
                            hdVar4 = hdVarArr8[i11];
                            hdVar5 = hdVar25.f;
                            if (hdVar5 != null) {
                                uh0Var4 = hdVar5.i;
                            } else {
                                uh0Var4 = null;
                            }
                            hdVar6 = hdVar4.f;
                            if (hdVar6 != null) {
                                uh0Var5 = hdVar6.i;
                            } else {
                                uh0Var5 = null;
                            }
                            if (xdVar14 != xdVar4) {
                                hd hdVar26 = xdVar14.Q[i11].f;
                                uh0Var5 = hdVar26 != null ? hdVar26.i : null;
                            }
                            if (xdVar15 == xdVar4) {
                                hdVar4 = hdVarArr2[i11];
                            }
                            if (uh0Var4 == null && uh0Var5 != null) {
                                stVar.b(hdVar25.i, uh0Var4, hdVar25.e(), 0.5f, uh0Var5, hdVar4.i, hdVarArr8[i11].e(), 5);
                            }
                        }
                    } else {
                        int i40 = uaVar2.j;
                        boolean z17 = i40 > 0 && uaVar2.i == i40;
                        xd xdVar26 = xdVar15;
                        xd xdVar27 = xdVar26;
                        while (xdVar27 != null) {
                            xd xdVar28 = xdVar27.m0[i2];
                            while (xdVar28 != null && xdVar28.g0 == 8) {
                                xdVar28 = xdVar28.m0[i2];
                            }
                            if (xdVar28 != null || xdVar27 == xdVar) {
                                hd[] hdVarArr9 = xdVar27.Q;
                                hd hdVar27 = hdVarArr9[i4];
                                uh0 uh0Var17 = hdVar27.i;
                                hd hdVar28 = hdVar27.f;
                                uh0 uh0Var18 = hdVar28 != null ? hdVar28.i : null;
                                if (xdVar26 != xdVar27) {
                                    hdVar2 = xdVar26.Q[i4 + 1];
                                } else {
                                    if (xdVar27 == xdVar15) {
                                        hdVar2 = xdVar19.Q[i4].f;
                                        if (hdVar2 == null) {
                                            uh0Var18 = null;
                                        }
                                    }
                                    int iE7 = hdVar27.e();
                                    i10 = i4 + 1;
                                    iE = hdVarArr9[i10].e();
                                    if (xdVar28 != null) {
                                        hdVar3 = xdVar28.Q[i4];
                                    } else {
                                        hdVar3 = xdVar14.Q[i10].f;
                                        if (hdVar3 != null) {
                                            uh0Var3 = null;
                                        }
                                        uh0 uh0Var19 = hdVarArr9[i10].i;
                                        if (hdVar3 != null) {
                                            iE = hdVar3.e() + iE;
                                        }
                                        int iE8 = xdVar26.Q[i10].e() + iE7;
                                        if (uh0Var17 != null || uh0Var18 == null || uh0Var3 == null || uh0Var19 == null) {
                                            xdVar3 = xdVar28;
                                        } else {
                                            if (xdVar27 == xdVar15) {
                                                iE8 = xdVar15.Q[i4].e();
                                            }
                                            if (xdVar27 == xdVar) {
                                                iE = xdVar.Q[i10].e();
                                            }
                                            int i41 = iE;
                                            xdVar3 = xdVar28;
                                            stVar.b(uh0Var17, uh0Var18, iE8, 0.5f, uh0Var3, uh0Var19, i41, z17 ? 8 : 5);
                                        }
                                    }
                                    uh0Var3 = hdVar3.i;
                                    uh0 uh0Var110 = hdVarArr9[i10].i;
                                    if (hdVar3 != null) {
                                        iE = hdVar3.e() + iE;
                                    }
                                    int iE9 = xdVar26.Q[i10].e() + iE7;
                                    if (uh0Var17 != null) {
                                        xdVar3 = xdVar28;
                                    } else {
                                        xdVar3 = xdVar28;
                                    }
                                }
                                uh0Var18 = hdVar2.i;
                                int iE10 = hdVar27.e();
                                i10 = i4 + 1;
                                iE = hdVarArr9[i10].e();
                                if (xdVar28 != null) {
                                    hdVar3 = xdVar28.Q[i4];
                                } else {
                                    hdVar3 = xdVar14.Q[i10].f;
                                    if (hdVar3 != null) {
                                        uh0Var3 = null;
                                    }
                                    uh0 uh0Var111 = hdVarArr9[i10].i;
                                    if (hdVar3 != null) {
                                        iE = hdVar3.e() + iE;
                                    }
                                    int iE11 = xdVar26.Q[i10].e() + iE10;
                                    if (uh0Var17 != null) {
                                        xdVar3 = xdVar28;
                                    } else {
                                        xdVar3 = xdVar28;
                                    }
                                }
                                uh0Var3 = hdVar3.i;
                                uh0 uh0Var112 = hdVarArr9[i10].i;
                                if (hdVar3 != null) {
                                    iE = hdVar3.e() + iE;
                                }
                                int iE12 = xdVar26.Q[i10].e() + iE10;
                                if (uh0Var17 != null) {
                                    xdVar3 = xdVar28;
                                } else {
                                    xdVar3 = xdVar28;
                                }
                            } else {
                                xdVar3 = xdVar28;
                            }
                            xdVar26 = xdVar27.g0 != 8 ? xdVar27 : xdVar26;
                            xdVar27 = xdVar3;
                        }
                    }
                } else {
                    hd hdVar29 = xdVar19.Q[i4];
                    int i42 = i4 + 1;
                    hd hdVar30 = xdVar14.Q[i42];
                    hd hdVar31 = hdVar29.f;
                    uh0 uh0Var20 = hdVar31 != null ? hdVar31.i : null;
                    hd hdVar32 = hdVar30.f;
                    uh0 uh0Var21 = hdVar32 != null ? hdVar32.i : null;
                    hd hdVar33 = xdVar15.Q[i4];
                    if (xdVar16 != null) {
                        hdVar30 = xdVar16.Q[i42];
                    }
                    if (uh0Var20 == null || uh0Var21 == null) {
                        xdVar = xdVar16;
                        i7 = i5;
                    } else {
                        xdVar = xdVar16;
                        i7 = i5;
                        stVar.b(hdVar33.i, uh0Var20, hdVar33.e(), i2 == 0 ? xdVar18.d0 : xdVar18.e0, uh0Var21, hdVar30.i, hdVar30.e(), 7);
                    }
                }
                i8 = i7;
                if (z4) {
                    hdVarArr2 = xdVar15.Q;
                    hd hdVar210 = hdVarArr2[i4];
                    if (xdVar == null) {
                        xdVar4 = xdVar15;
                    } else {
                        xdVar4 = xdVar;
                    }
                    i11 = i4 + 1;
                    hd[] hdVarArr10 = xdVar4.Q;
                    hdVar4 = hdVarArr10[i11];
                    hdVar5 = hdVar210.f;
                    if (hdVar5 != null) {
                        uh0Var4 = hdVar5.i;
                    } else {
                        uh0Var4 = null;
                    }
                    hdVar6 = hdVar4.f;
                    if (hdVar6 != null) {
                        uh0Var5 = hdVar6.i;
                    } else {
                        uh0Var5 = null;
                    }
                    if (xdVar14 != xdVar4) {
                        hd hdVar211 = xdVar14.Q[i11].f;
                        uh0Var5 = hdVar211 != null ? hdVar211.i : null;
                    }
                    if (xdVar15 == xdVar4) {
                        hdVar4 = hdVarArr2[i11];
                    }
                    if (uh0Var4 == null) {
                    }
                } else {
                    hdVarArr2 = xdVar15.Q;
                    hd hdVar212 = hdVarArr2[i4];
                    if (xdVar == null) {
                        xdVar4 = xdVar15;
                    } else {
                        xdVar4 = xdVar;
                    }
                    i11 = i4 + 1;
                    hd[] hdVarArr11 = xdVar4.Q;
                    hdVar4 = hdVarArr11[i11];
                    hdVar5 = hdVar212.f;
                    if (hdVar5 != null) {
                        uh0Var4 = hdVar5.i;
                    } else {
                        uh0Var4 = null;
                    }
                    hdVar6 = hdVar4.f;
                    if (hdVar6 != null) {
                        uh0Var5 = hdVar6.i;
                    } else {
                        uh0Var5 = null;
                    }
                    if (xdVar14 != xdVar4) {
                        hd hdVar213 = xdVar14.Q[i11].f;
                        uh0Var5 = hdVar213 != null ? hdVar213.i : null;
                    }
                    if (xdVar15 == xdVar4) {
                        hdVar4 = hdVarArr2[i11];
                    }
                    if (uh0Var4 == null) {
                    }
                }
            } else {
                i6 = i3;
                uaVarArr2 = uaVarArr;
                i8 = i5;
            }
            i14 = i8 + 1;
            i13 = 2;
            ydVar2 = ydVar;
            i3 = i6;
            uaVarArr = uaVarArr2;
        }
    }

    public static boolean e(x30[] x30VarArr, x30[] x30VarArr2) {
        if (x30VarArr == null || x30VarArr2 == null || x30VarArr.length != x30VarArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < x30VarArr.length; i2++) {
            x30 x30Var = x30VarArr[i2];
            char c2 = x30Var.a;
            x30 x30Var2 = x30VarArr2[i2];
            if (c2 != x30Var2.a || x30Var.b.length != x30Var2.b.length) {
                return false;
            }
        }
        return true;
    }

    public static String f(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.trim().toLowerCase(Locale.US);
        if (lowerCase.contains("combo")) {
            return "combo";
        }
        if ("namma yatri".equals(lowerCase) || "namma_yatri".equals(lowerCase)) {
            return "nammayatri";
        }
        if (lowerCase.contains("rapido")) {
            return "rapido";
        }
        if (lowerCase.contains("ola")) {
            return "ola";
        }
        if (lowerCase.contains("porter")) {
            return "porter";
        }
        return lowerCase.contains("uber") ? "uber" : lowerCase;
    }

    public static boolean g(String str, String str2, String str3) {
        String strF = f(str);
        String strF2 = f(str2);
        if (strF.isEmpty()) {
            return false;
        }
        if ("combo".equals(strF2)) {
            return "combo".equals(strF) || y(str3, strF);
        }
        return strF.equals(strF2);
    }

    public static int h(int i2, int i3, int i4) {
        if (i2 < i3) {
            return i3;
        }
        return i2 > i4 ? i4 : i2;
    }

    public static float[] i(float[] fArr, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static xl j(Context context) {
        ProviderInfo providerInfo;
        tl tlVar;
        ApplicationInfo applicationInfo;
        li pfVar = Build.VERSION.SDK_INT >= 28 ? new pf() : new of();
        PackageManager packageManager = context.getPackageManager();
        eq.h(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            tlVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrL = pfVar.l(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrL) {
                    arrayList.add(signature.toByteArray());
                }
                tlVar = new tl(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException unused) {
                tlVar = null;
            }
        }
        if (tlVar == null) {
            return null;
        }
        return new xl(new wl(context, tlVar));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7 A[SYNTHETIC] */
    public static x30[] k(String str) {
        int i2;
        String strTrim;
        float[] fArrI;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i5).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrI = new float[i3];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i6 = i3;
                                    int i7 = 1;
                                    while (i7 < length) {
                                        int i8 = i3;
                                        int i9 = i8;
                                        int i10 = i9;
                                        int i11 = i10;
                                        for (int i12 = i7; i12 < strTrim.length(); i12++) {
                                            char cCharAt2 = strTrim.charAt(i12);
                                            if (cCharAt2 == ' ') {
                                                i8 = 0;
                                                i10 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i8 = 0;
                                                        i10 = 1;
                                                        break;
                                                    case '-':
                                                        if (i12 == i7 || i8 != 0) {
                                                            i8 = 0;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 != 0) {
                                                if (i7 < i12) {
                                                    fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                                    i6++;
                                                }
                                                if (i11 != 0) {
                                                    i7 = i12;
                                                } else {
                                                    i7 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        if (i7 < i12) {
                                            fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                            i6++;
                                        }
                                        if (i11 != 0) {
                                            i7 = i12;
                                        } else {
                                            i7 = i12 + 1;
                                        }
                                        i3 = 0;
                                    }
                                    fArrI = i(fArr, i6);
                                    i3 = 0;
                                } catch (NumberFormatException e2) {
                                    throw new RuntimeException(th0.i("error in parsing \"", strTrim, "\""), e2);
                                }
                            }
                            arrayList.add(new x30(strTrim.charAt(i3), fArrI));
                        }
                        i4 = i5;
                        i5++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            strTrim = str.substring(i4, i5).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrI = new float[i3];
                } else {
                    fArrI = new float[i3];
                }
                arrayList.add(new x30(strTrim.charAt(i3), fArrI));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new x30(str.charAt(i4), new float[0]));
        }
        return (x30[]) arrayList.toArray(new x30[i2]);
    }

    public static Path l(String str) {
        Path path = new Path();
        try {
            x30.b(k(str), path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException("Error in parsing ".concat(str), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[LOOP:2: B:25:0x004c->B:50:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1 A[LOOP:1: B:56:0x00a5->B:59:0x00b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b7 A[EDGE_INSN: B:82:0x00b7->B:60:0x00b7 BREAK  A[LOOP:1: B:56:0x00a5->B:59:0x00b1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public static final InetAddress m(String str, int i2, int i3) {
        int i4;
        ?? r14;
        int i5;
        char cCharAt;
        int i6;
        int i7;
        int i8;
        int iQ;
        int i9 = 16;
        byte[] bArr = new byte[16];
        boolean z2 = false;
        int i10 = i2;
        int i11 = 0;
        int i12 = -1;
        int i13 = -1;
        while (true) {
            if (i10 >= i3) {
                i4 = i9;
                break;
            }
            if (i11 == i9) {
                return null;
            }
            int i14 = i10 + 2;
            if (i14 <= i3 && wi0.j0(str, "::", i10, z2)) {
                if (i12 != -1) {
                    return null;
                }
                i11 += 2;
                if (i14 == i3) {
                    i4 = i9;
                    i12 = i11;
                    break;
                }
                i12 = i11;
                i13 = i14;
                i10 = i13;
                i7 = 0;
                while (i10 < i3) {
                    iQ = wn0.q(str.charAt(i10));
                    if (iQ != -1) {
                        break;
                        break;
                    }
                    i7 = (i7 << 4) + iQ;
                    i10++;
                }
                i8 = i10 - i13;
                if (i8 != 0) {
                }
                return null;
            }
            if (i11 != 0) {
                if (!wi0.j0(str, ":", i10, z2)) {
                    if (wi0.j0(str, ".", i10, z2)) {
                        int i15 = i11 - 2;
                        int i16 = i15;
                        while (i13 < i3) {
                            if (i16 != i9) {
                                if (i16 == i15) {
                                    r14 = z2;
                                    i5 = i13;
                                    while (i5 < i3) {
                                        cCharAt = str.charAt(i5);
                                        if (yn0.q(cCharAt, 48) < 0 || yn0.q(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((r14 != 0 || i13 == i5) && (i6 = ((r14 * 10) + cCharAt) - 48) <= 255) {
                                            i5++;
                                            r14 = i6;
                                        }
                                    }
                                    if (i5 - i13 == 0) {
                                        bArr[i16] = (byte) r14;
                                        i16++;
                                        i13 = i5;
                                        i9 = 16;
                                        z2 = false;
                                    }
                                } else if (str.charAt(i13) == '.') {
                                    i13++;
                                    r14 = z2;
                                    i5 = i13;
                                    while (i5 < i3) {
                                        cCharAt = str.charAt(i5);
                                        if (yn0.q(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i5 - i13 == 0) {
                                        bArr[i16] = (byte) r14;
                                        i16++;
                                        i13 = i5;
                                        i9 = 16;
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        if (i16 == i11 + 2) {
                            i11 += 2;
                            i4 = 16;
                            break;
                        }
                    }
                    return null;
                }
                i10++;
            }
            i13 = i10;
            i10 = i13;
            i7 = 0;
            while (i10 < i3) {
                iQ = wn0.q(str.charAt(i10));
                if (iQ != -1) {
                    break;
                }
                i7 = (i7 << 4) + iQ;
                i10++;
            }
            i8 = i10 - i13;
            if (i8 != 0 || i8 > 4) {
                return null;
            }
            int i17 = i11 + 1;
            bArr[i11] = (byte) ((i7 >>> 8) & 255);
            i11 += 2;
            bArr[i17] = (byte) (i7 & 255);
            i9 = 16;
            z2 = false;
        }
        if (i11 != i4) {
            if (i12 == -1) {
                return null;
            }
            int i18 = i11 - i12;
            System.arraycopy(bArr, i12, bArr, 16 - i18, i18);
            Arrays.fill(bArr, i12, (16 - i11) + i12, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static x30[] n(x30[] x30VarArr) {
        x30[] x30VarArr2 = new x30[x30VarArr.length];
        for (int i2 = 0; i2 < x30VarArr.length; i2++) {
            x30VarArr2[i2] = new x30(x30VarArr[i2]);
        }
        return x30VarArr2;
    }

    public static void o(t8 t8Var, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4 += 2) {
            int i5 = i2 - i4;
            int i6 = i5;
            while (true) {
                int i7 = i2 + i4;
                if (i6 <= i7) {
                    t8Var.b(i6, i5);
                    t8Var.b(i6, i7);
                    t8Var.b(i5, i6);
                    t8Var.b(i7, i6);
                    i6++;
                }
            }
        }
        int i8 = i2 - i3;
        t8Var.b(i8, i8);
        int i9 = i8 + 1;
        t8Var.b(i9, i8);
        t8Var.b(i8, i9);
        int i10 = i2 + i3;
        t8Var.b(i10, i8);
        t8Var.b(i10, i9);
        t8Var.b(i10, i10 - 1);
    }

    public static String[] p(String str, String str2) {
        String[] strArr = {"rapido", "ola", "porter", "uber"};
        String[][] strArr2 = {n, o, p, q};
        ArrayList arrayList = new ArrayList(8);
        for (int i2 = 0; i2 < 4; i2++) {
            if (F(str, str2, strArr[i2])) {
                Collections.addAll(arrayList, strArr2[i2]);
            }
        }
        if (F(str, str2, "nammayatri")) {
            arrayList.add("in.juspay.nammayatripartner");
        }
        if (arrayList.isEmpty()) {
            for (int i3 = 0; i3 < 4; i3++) {
                Collections.addAll(arrayList, strArr2[i3]);
            }
        }
        Collections.addAll(arrayList, r);
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static s8 q(s8 s8Var, int i2, int i3) {
        lp lpVar;
        int i4 = s8Var.g / i3;
        if (i3 == 4) {
            lpVar = lp.j;
        } else if (i3 == 6) {
            lpVar = lp.i;
        } else if (i3 == 8) {
            lpVar = lp.l;
        } else if (i3 == 10) {
            lpVar = lp.h;
        } else {
            if (i3 != 12) {
                throw new IllegalArgumentException(th0.f("Unsupported word size ", i3));
            }
            lpVar = lp.g;
        }
        z4 z4Var = new z4(lpVar);
        int i5 = i2 / i3;
        int[] iArr = new int[i5];
        int i6 = s8Var.g / i3;
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i3; i9++) {
                i8 |= s8Var.d((i7 * i3) + i9) ? 1 << ((i3 - i9) - 1) : 0;
            }
            iArr[i7] = i8;
        }
        z4Var.u(iArr, i5 - i4);
        s8 s8Var2 = new s8();
        s8Var2.b(0, i2 % i3);
        for (int i10 = 0; i10 < i5; i10++) {
            s8Var2.b(iArr[i10], i3);
        }
        return s8Var2;
    }

    public static ColorStateList r(Context context, int i2) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        hb0 hb0Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ib0 ib0Var = new ib0(resources, theme);
        synchronized (lb0.c) {
            try {
                SparseArray sparseArray = (SparseArray) lb0.b.get(ib0Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (hb0Var = (hb0) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (hb0Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || hb0Var.c != 0) {
                            if (theme == null || hb0Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = hb0Var.a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = lb0.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = gc.a(resources, resources.getXml(i2), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i2, theme);
        }
        synchronized (lb0.c) {
            try {
                WeakHashMap weakHashMap = lb0.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ib0Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ib0Var, sparseArray2);
                }
                sparseArray2.append(i2, new hb0(colorStateListA, ib0Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Set s() {
        try {
            Object objInvoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke == null) {
                return Collections.emptySet();
            }
            Set set = (Set) objInvoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static jc t(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i2) {
        jc jcVarB;
        if (x(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i2, typedValue);
            int i3 = typedValue.type;
            if (i3 >= 28 && i3 <= 31) {
                return new jc(null, null, typedValue.data);
            }
            try {
                jcVarB = jc.b(typedArray.getResources(), typedArray.getResourceId(i2, 0), theme);
            } catch (Exception unused) {
                jcVarB = null;
            }
            if (jcVarB != null) {
                return jcVarB;
            }
        }
        return new jc(null, null, 0);
    }

    public static Intent u(Activity activity) {
        Intent parentActivityIntent = activity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strW = w(activity, activity.getComponentName());
            if (strW == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(activity, strW);
            try {
                return w(activity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static Intent v(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strW = w(context, componentName);
        if (strW == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strW);
        return w(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String w(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static boolean x(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static boolean y(String str, String str2) {
        String strF = f(str2);
        if (A(strF) && str != null && !str.trim().isEmpty()) {
            for (String str3 : str.split(",")) {
                if (strF.equals(f(str3))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int z(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z2 = f5 > 0.008856452f;
        float f6 = z2 ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z2) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = k;
        return hc.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }
}
