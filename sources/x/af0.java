package x;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.icu.text.DecimalFormatSymbols;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EdgeEffect;
import android.widget.TextView;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.core.LinkWire;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class af0 {
    public static final Object[] a = new Object[0];
    public static final String[] b = {"Build number", "बिल्ड नंबर", "বিল্ড নম্বর", "பதிப்பு எண்", "బిల్డ్ నంబర్", "બિલ્ડ નંબર", "ಬಿಲ್ಡ್ ಸಂಖ್ಯೆ", "ബിൽഡ് നമ്പർ", "ਬਿਲਡ ਨੰਬਰ", "ବିଲ୍ଡ ନମ୍ବର", "بلڈ نمبر"};
    public static final String[] c = {"Developer options", "डेवलपर के लिए सेटिंग और टूल", "ডেভেলপার বিকল্প", "டெவெலப்பர் விருப்பங்கள்", "డెవలపర్ ఆప్షన్లు", "डेव्हलपर पर्याय", "ડેવલપરના વિકલ્પો", "ಡೆವಲಪರ್ ಆಯ್ಕೆಗಳು", "ഡെവലപ്പർ ഓപ്ഷനുകൾ", "ਵਿਕਾਸਕਾਰ ਵਿਕਲਪ", "ଡେଭଲପରଙ୍କ ପାଇଁ ବିକଳ୍ପଗୁଡ଼ିକ", "ڈویلپر کے اختیارات"};
    public static final String[] d = {"USB debugging", "यूएसबी डीबग करना", "USB ডিবাগিং", "USB பிழைதிருத்தம்", "USB డీబగ్గింగ్", "USB डीबग करणे", "USB ડિબગીંગ", "USB ಡೀಬಗ್ ಮಾಡುವಿಕೆ", "USB ഡീബഗ്ഗിംഗ്", "USB ਡੀਬੱਗਿੰਗ", "USB ଡିବଗିଂ", "\u200fUSB ڈیبگنگ"};
    public static final String[] e = {"Wireless debugging", "वॉयरलेस डीबगिंग", "ওয়্যারলেস ডিবাগিং", "வைஃபை பிழைதிருத்தம்", "వైర్లెస్ డీబగ్గింగ్", "वायरलेस डीबगिंग", "વાયરલેસ ડિબગીંગ", "ವೈರ್ಲೆಸ್ ಡೀಬಗಿಂಗ್", "വയർലെസ് ഡീബഗ്ഗിംഗ്", "ਵਾਇਰਲੈੱਸ ਡੀਬੱਗਿੰਗ", "ୱାୟାରଲେସ୍ ଡିବଗିଂ", "وائرلیس ڈیبگنگ"};
    public static final String[] f = {"Pair device with pairing code", "जोड़ने का कोड इस्तेमाल करके, डिवाइस जोड़ें", "পেয়ারিং কোড ব্যবহার করে ডিভাইসের সাথে পেয়ার করুন", "இணைத்தல் குறியீட்டின் மூலம் சாதனத்தை இணைத்தல்", "పెయిరింగ్ కోడ్తో పరికరాన్ని పెయిర్ చేయండి", "पेअरिंग कोडसह डिव्हाइस जोडा", "જોડાણ કરવાના કોડ વડે ડિવાઇસનું જોડાણ બનાવો", "ಜೋಡಿಸುವ ಕೋಡ್ ಬಳಸಿ ಸಾಧನವನ್ನು ಜೋಡಿಸಿ", "ജോടിയാക്കൽ കോഡ് ഉപയോഗിച്ച് ഉപകരണം ജോടിയാക്കുക", "ਜੋੜਾਬੱਧਕਰਨ ਕੋਡ ਨਾਲ ਡੀਵਾਈਸ ਨੂੰ ਜੋੜਾਬੱਧ ਕਰੋ", "ପେୟାରିଂ କୋଡରେ ଡିଭାଇସକୁ ପେୟାର୍ କରନ୍ତୁ", "جوڑا بنانے کے کوڈ کے ذریعے آلہ کا جوڑا بنائیں"};
    public static final String[] g = {"Disable adb authorization timeout", "adb अनुमतियों के लिए टाइम आउट बंद करें", "adb অনুমোদন টাইম-আউট বন্ধ করুন", "adb அங்கீகரிப்பு நேர முடிவை முடக்குதல்", "adb ప్రామాణీకరణ గడువు ముగింపును డిజేబుల్ చేయండి", "adb ऑथोरायझेशन टाइमआउट बंद करा", "adb અધિકરણ સમયસમાપ્તિને બંધ કરો", "adb ದೃಢೀಕರಣ ಅವಧಿ ಮೀರುವಿಕೆಯನ್ನು ನಿಷ್ಕ್ರಿಯಗೊಳಿಸಿ", "adb അംഗീകരിക്കൽ ടൈംഔട്ട് പ്രവർത്തനരഹിതമാക്കുക", "ADB ਇਖਤਿਆਰੀਕਰਨ ਸਮਾਂ ਸਮਾਪਤੀ ਵਿਸ਼ੇਸ਼ਤਾ ਨੂੰ ਬੰਦ ਕਰੋ", "adb ଅଧିକାର ସମାପ୍ତ ହେବା ଅକ୍ଷମ କରନ୍ତୁ", "\u200fadb اجازت دہندگی کے ٹائم آؤٹ کو غیر فعال کریں"};
    public static final String[] h = {"Allow USB debugging?", "USB डीबगिंग करने दें?", "USB ডিবাগিং মঞ্জুর করবেন?", "USB பிழைதிருத்தத்தை அனுமதிக்கவா?", "USB డీబగ్గింగ్ను అనుమతించాలా?", "USB डीबग करण्यास अनुमती द्यायची?", "USB ડિબગિંગને મંજૂરી આપીએ?", "USB ಡೀಬಗ್ ಮಾಡುವಿಕೆಯನ್ನು ಅನುಮತಿಸುವುದೇ?", "USB ഡീബഗ്ഗിംഗ് അനുവദിക്കണോ?", "ਕੀ USB ਡੀਬਗਿੰਗ ਦੀ ਆਗਿਆ ਦੇਣੀ ਹੈ?", "USB ଡିବଗିଙ୍ଗ କରିବେ?", "\u200fUSB ڈیبگ کرنے کی اجازت دیں؟"};
    public static final String[] i = {"Allow", "अनुमति दें", "অনুমতি দিন", "அனுமதி", "అనుమతించండి", "अनुमती द्या", "મંજૂરી આપો", "ಅನುಮತಿಸಿ", "അനുവദിക്കുക", "ਕਰਨ ਦਿਓ", "ଅନୁମତି ଦିଅନ୍ତୁ", "اجازت دیں"};
    public static final String[] j = {"OK", "ठीक है", "ঠিক আছে", "சரி", "సరే", "ठीक", "ઓકે", "ಸರಿ", "ശരി", "ਠੀਕ ਹੈ", "ଠିକ ଅଛି", "ٹھیک ہے"};
    public static final String[] k = {"Software information", "Version info", "Version information", "Version", "Software version", "About device", "About phone", "About this phone", "About tablet", "Device information", "Phone information", "Device info", "Phone info", "realme UI", "ColorOS", "OxygenOS", "Version up to date", "Detailed info and specs", "All specs", "Detailed info", "Nothing OS"};
    public static final String[] l = {"Build number", "Version number", "Version No.", "Version No", "Build No.", "Build No", "Software version number", "OS version", "MIUI version", "HyperOS version"};
    public static final String[] m = {"Disable permission monitoring", "permission monitoring", "Disable system optimization"};
    public static final String[] n = {"USB debugging (Security settings)", "USB debugging (ADB secure", "USB debugging (ADB security", "ADB security", "USB debugging (Secure", "Install via USB", "Disable permission monitoring", "Allow ADB debugging in charge only mode", "Allow ADB debugging in charge-only mode"};
    public static final String[] o = {"OK", "Ok", "Enable", "Allow", "Turn on", "Confirm", "Yes", "Continue"};
    public static final long[] p = {0, 600, 250, 600, 250, 900};
    public static final int[][] q = {new int[]{0, 1, 2}, new int[]{1, 0, 2}, new int[]{2, 0, 1}};
    public static final wm0 r = new BooleanSupplier() { // from class: x.wm0
        @Override // java.util.function.BooleanSupplier
        public final boolean getAsBoolean() {
            return false;
        }
    };

    public static long A(InputStream inputStream, int i2) throws IOException {
        byte[] bArrW = w(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += ((long) (bArrW[i3] & 255)) << (i3 * 8);
        }
        return j2;
    }

    public static void B(TextView textView, int i2) {
        eq.g(i2);
        if (Build.VERSION.SDK_INT >= 28) {
            ig.l(textView, i2);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), i2 + i3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void C(TextView textView, int i2) {
        eq.g(i2);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i3 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i2 > Math.abs(i3)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i2 - i3);
        }
    }

    public static void D(TextView textView, int i2) {
        eq.g(i2);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i2 != fontMetricsInt) {
            textView.setLineSpacing(i2 - fontMetricsInt, 1.0f);
        }
    }

    public static int E(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static final Object[] F(Collection collection) {
        yn0.m(collection, "collection");
        int size = collection.size();
        Object[] objArr = a;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                yn0.l(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                yn0.l(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static final Object[] G(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        yn0.m(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArrCopyOf = objArr;
        } else {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            yn0.k(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf = (Object[]) objNewInstance;
        }
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                yn0.l(objArrCopyOf, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArrCopyOf == objArr) {
                    objArr[i3] = null;
                    return objArr;
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i3);
                yn0.l(objArrCopyOf2, "copyOf(result, size)");
                return objArrCopyOf2;
            }
            i2 = i3;
        }
    }

    public static ActionMode.Callback I(ActionMode.Callback callback) {
        return (!(callback instanceof lk0) || Build.VERSION.SDK_INT < 26) ? callback : ((lk0) callback).a;
    }

    public static ActionMode.Callback J(ActionMode.Callback callback, TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 26 || i2 > 27 || (callback instanceof lk0) || callback == null) ? callback : new lk0(callback, textView);
    }

    public static void K(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void L(ByteArrayOutputStream byteArrayOutputStream, int i2) throws IOException {
        K(byteArrayOutputStream, i2, 2);
    }

    public static void a(ArrayList arrayList, CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        String strTrim = charSequence.toString().trim();
        if (strTrim.isEmpty()) {
            return;
        }
        if (arrayList.isEmpty() || !((String) arrayList.get(arrayList.size() - 1)).equals(strTrim)) {
            arrayList.add(strTrim);
        }
    }

    public static Rect b(AccessibilityNodeInfo accessibilityNodeInfo) {
        Rect rect = new Rect();
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.getBoundsInScreen(rect);
        }
        return rect;
    }

    public static byte[] e(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static int f(ja0 ja0Var, n30 n30Var, View view, View view2, x90 x90Var, boolean z) {
        if (x90Var.v() == 0 || ja0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(x90.H(view) - x90.H(view2)) + 1;
        }
        return Math.min(n30Var.g(), n30Var.b(view2) - n30Var.d(view));
    }

    public static int g(ja0 ja0Var, n30 n30Var, View view, View view2, x90 x90Var, boolean z, boolean z2) {
        if (x90Var.v() == 0 || ja0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (ja0Var.b() - Math.max(x90.H(view), x90.H(view2))) - 1) : Math.max(0, Math.min(x90.H(view), x90.H(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(n30Var.b(view2) - n30Var.d(view)) / (Math.abs(x90.H(view) - x90.H(view2)) + 1))) + (n30Var.f() - n30Var.d(view)));
        }
        return iMax;
    }

    public static int h(ja0 ja0Var, n30 n30Var, View view, View view2, x90 x90Var, boolean z) {
        if (x90Var.v() == 0 || ja0Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return ja0Var.b();
        }
        return (int) (((n30Var.b(view2) - n30Var.d(view)) / (Math.abs(x90.H(view) - x90.H(view2)) + 1)) * ja0Var.b());
    }

    public static float i(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ki.b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    public static m60 j(TextView textView) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            return new m60(ig.i(textView));
        }
        TextPaint textPaint = new TextPaint(textView.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = textView.getBreakStrategy();
        int hyphenationFrequency = textView.getHyphenationFrequency();
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i2 < 28 || (textView.getInputType() & 15) != 3) {
                boolean z = textView.getLayoutDirection() == 1;
                switch (textView.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case LinkWire.F_EXIT /* 3 */:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case LinkWire.F_ERROR /* 4 */:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case LinkWire.F_DESTROY /* 6 */:
                        break;
                    default:
                        if (z) {
                        }
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(ig.a(DecimalFormatSymbols.getInstance(textView.getTextLocale()))[0].codePointAt(0));
                if (directionality == 1 || directionality == 2) {
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                } else {
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                }
            }
        }
        return new m60(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static void m(Context context) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager == null) {
                return;
            }
            int i2 = Build.VERSION.SDK_INT;
            long[] jArr = p;
            if (i2 >= 26) {
                Uri defaultUri = RingtoneManager.getDefaultUri(4);
                if (defaultUri == null) {
                    defaultUri = RingtoneManager.getDefaultUri(2);
                }
                x.e();
                NotificationChannel notificationChannelB = x.B();
                notificationChannelB.setDescription("Sounds when Power Link gets disconnected");
                notificationChannelB.enableVibration(true);
                notificationChannelB.setVibrationPattern(jArr);
                notificationChannelB.setSound(defaultUri, new AudioAttributes.Builder().setUsage(4).setContentType(4).build());
                notificationManager.createNotificationChannel(notificationChannelB);
            }
            PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) PowerLinkActivity.class).addFlags(268435456), 201326592);
            k00 k00Var = new k00(context, "fc_link_alarm");
            k00Var.q.icon = R.drawable.ic_dialog_alert;
            k00Var.m = -1750963;
            k00Var.e = k00.c("Power Link disconnected");
            k00Var.f = k00.c("Reconnecting now. Keep Wi-Fi on.");
            i00 i00Var = new i00();
            i00Var.b = k00.c("Fast accepts are slower until Power Link is back. FastClicker is reconnecting by itself. Keep Wi-Fi on, or tap to reconnect now.");
            k00Var.e(i00Var);
            k00Var.k = "alarm";
            k00Var.h = 2;
            Uri defaultUri2 = RingtoneManager.getDefaultUri(4);
            Notification notification = k00Var.q;
            notification.sound = defaultUri2;
            notification.audioStreamType = 4;
            notification.audioAttributes = j00.a(j00.d(j00.c(j00.b(), 4), 4));
            k00Var.q.vibrate = jArr;
            k00Var.d(8, true);
            k00Var.d(16, true);
            k00Var.g = activity;
            k00Var.a(0, "Reconnect", activity);
            notificationManager.notify(7303, k00Var.b());
            Vibrator vibrator = (Vibrator) context.getSystemService("vibrator");
            if (vibrator != null && vibrator.hasVibrator()) {
                if (i2 >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                } else {
                    vibrator.vibrate(jArr, -1);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static float p(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return ki.c(edgeEffect, f2, f3);
        }
        ji.a(edgeEffect, f2, f3);
        return f2;
    }

    public static void u(String str) {
        if ("com.olacabs.oladriver".equals(str) || va0.N(str) || oo0.g0(str)) {
            return;
        }
        "com.theporter.android.driverapp".equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:22:0x0060, B:24:0x0066, B:26:0x006c, B:34:0x008a, B:37:0x009e, B:65:0x00ed, B:74:0x0105, B:84:0x0129, B:85:0x012c, B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:100:0x0060, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[Catch: all -> 0x00a3, TRY_LEAVE, TryCatch #0 {all -> 0x00a3, blocks: (B:22:0x0060, B:24:0x0066, B:26:0x006c, B:34:0x008a, B:37:0x009e, B:65:0x00ed, B:74:0x0105, B:84:0x0129, B:85:0x012c, B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:100:0x0060, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[LOOP:4: B:30:0x0077->B:32:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008a A[Catch: all -> 0x00a3, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a3, blocks: (B:22:0x0060, B:24:0x0066, B:26:0x006c, B:34:0x008a, B:37:0x009e, B:65:0x00ed, B:74:0x0105, B:84:0x0129, B:85:0x012c, B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:100:0x0060, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6 A[Catch: all -> 0x00b7, TRY_ENTER, TryCatch #1 {all -> 0x00b7, blocks: (B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:101:0x0090, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:101:0x0090, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:101:0x0090, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e4 A[Catch: all -> 0x00b7, TryCatch #1 {all -> 0x00b7, blocks: (B:35:0x0090, B:41:0x00a6, B:43:0x00b0, B:51:0x00c2, B:55:0x00cc, B:57:0x00d2, B:59:0x00d8, B:62:0x00e4, B:63:0x00e7, B:68:0x00f2, B:70:0x00f9, B:72:0x00ff, B:80:0x011d, B:82:0x0123, B:49:0x00bc), top: B:101:0x0090, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f1  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:69:0x00f7
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public static x.mn0 v(android.view.accessibility.AccessibilityNodeInfo r10, int r11, int r12, boolean r13, x.qc0 r14) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.af0.v(android.view.accessibility.AccessibilityNodeInfo, int, int, boolean, x.qc0):x.mn0");
    }

    public static byte[] w(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                throw new IllegalStateException(th0.f("Not enough bytes to read: ", i2));
            }
            i3 += i4;
        }
        return bArr;
    }

    public static mn0 x(AccessibilityNodeInfo accessibilityNodeInfo, int i2, int i3, boolean z, BooleanSupplier booleanSupplier) throws Throwable {
        AccessibilityNodeInfo parent;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo);
        int i4 = 0;
        while (true) {
            if (i4 >= 3) {
                CharSequence className = accessibilityNodeInfoObtain.getClassName();
                String string = className == null ? "" : className.toString();
                if (!string.contains("CardView") && !string.contains("ViewGroup")) {
                    accessibilityNodeInfoObtain.recycle();
                    accessibilityNodeInfo.recycle();
                    return null;
                }
                Rect rectB = b(accessibilityNodeInfoObtain);
                Rect rectB2 = b(accessibilityNodeInfo);
                Rect rect = new Rect(0, 0, i2, i3);
                if (!rectB.isEmpty() && !rectB2.isEmpty() && rectB.contains(rectB2) && Rect.intersects(rect, rectB) && rect.contains(rectB2.centerX(), rectB2.centerY())) {
                    List listZ = z(accessibilityNodeInfoObtain, accessibilityNodeInfo.getWindowId(), rectB, booleanSupplier);
                    if (!listZ.isEmpty() && hn0.a(listZ) > 0.0f) {
                        if (z && !listZ.stream().anyMatch(new h20(9))) {
                            accessibilityNodeInfoObtain.recycle();
                            accessibilityNodeInfo.recycle();
                            return null;
                        }
                        mn0 mn0Var = new mn0(accessibilityNodeInfoObtain, accessibilityNodeInfo, rectB, rectB2, listZ);
                        accessibilityNodeInfoObtain.recycle();
                        accessibilityNodeInfo.recycle();
                        return mn0Var;
                    }
                    accessibilityNodeInfoObtain.recycle();
                    accessibilityNodeInfo.recycle();
                    return null;
                }
                accessibilityNodeInfoObtain.recycle();
                accessibilityNodeInfo.recycle();
                return null;
            }
            try {
                if (!booleanSupplier.getAsBoolean()) {
                    parent = accessibilityNodeInfoObtain.getParent();
                    accessibilityNodeInfoObtain.recycle();
                    if (parent == null) {
                        break;
                    }
                    try {
                        if (!oo0.B(accessibilityNodeInfo.getWindowId(), parent.getWindowId(), parent.getPackageName())) {
                            break;
                        }
                        i4++;
                        accessibilityNodeInfoObtain = parent;
                    } catch (RuntimeException unused) {
                        accessibilityNodeInfoObtain = parent;
                        if (accessibilityNodeInfoObtain != null) {
                            accessibilityNodeInfoObtain.recycle();
                        }
                        accessibilityNodeInfo.recycle();
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        accessibilityNodeInfoObtain = parent;
                        if (accessibilityNodeInfoObtain != null) {
                            accessibilityNodeInfoObtain.recycle();
                        }
                        accessibilityNodeInfo.recycle();
                        throw th;
                    }
                } else {
                    if (accessibilityNodeInfoObtain != null) {
                        accessibilityNodeInfoObtain.recycle();
                    }
                    accessibilityNodeInfo.recycle();
                    return null;
                }
            } catch (RuntimeException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        if (parent != null) {
            parent.recycle();
        }
        accessibilityNodeInfo.recycle();
        return null;
    }

    public static byte[] y(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int i5 = fileInputStream.read(bArr2);
                if (i5 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, i5);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i3 - iInflate);
                    i4 += i5;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i4 == i2) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static List z(AccessibilityNodeInfo accessibilityNodeInfo, int i2, Rect rect, BooleanSupplier booleanSupplier) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        arrayDeque.add(AccessibilityNodeInfo.obtain(accessibilityNodeInfo));
        int i3 = 0;
        while (!arrayDeque.isEmpty()) {
            try {
                int i4 = i3 + 1;
                if (i3 >= 512) {
                    break;
                }
                if (booleanSupplier.getAsBoolean()) {
                    List listEmptyList = Collections.emptyList();
                    while (!arrayDeque.isEmpty()) {
                        ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                    }
                    return listEmptyList;
                }
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) arrayDeque.removeFirst();
                try {
                    if (oo0.B(i2, accessibilityNodeInfo2.getWindowId(), accessibilityNodeInfo2.getPackageName())) {
                        Rect rectB = b(accessibilityNodeInfo2);
                        if (accessibilityNodeInfo2.isVisibleToUser() && !rectB.isEmpty() && Rect.intersects(rect, rectB)) {
                            a(arrayList, accessibilityNodeInfo2.getText());
                            a(arrayList, accessibilityNodeInfo2.getContentDescription());
                        }
                        int childCount = accessibilityNodeInfo2.getChildCount();
                        for (int i5 = 0; i5 < childCount && arrayDeque.size() < 512; i5++) {
                            if (booleanSupplier.getAsBoolean()) {
                                List listEmptyList2 = Collections.emptyList();
                                accessibilityNodeInfo2.recycle();
                                while (!arrayDeque.isEmpty()) {
                                    ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                                }
                                return listEmptyList2;
                            }
                            AccessibilityNodeInfo child = accessibilityNodeInfo2.getChild(i5);
                            if (child != null) {
                                arrayDeque.addLast(child);
                            }
                        }
                    }
                    accessibilityNodeInfo2.recycle();
                    i3 = i4;
                } catch (Throwable th) {
                    accessibilityNodeInfo2.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                while (!arrayDeque.isEmpty()) {
                    ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
                }
                throw th2;
            }
        }
        while (!arrayDeque.isEmpty()) {
            ((AccessibilityNodeInfo) arrayDeque.removeFirst()).recycle();
        }
        return arrayList;
    }

    public abstract boolean H(View view, int i2);

    public abstract int c(View view, int i2);

    public abstract int d(View view, int i2);

    public int k(View view) {
        return 0;
    }

    public int l() {
        return 0;
    }

    public abstract void n(Throwable th);

    public abstract void o(aj0 aj0Var);

    public void q(View view, int i2) {
    }

    public abstract void r(int i2);

    public abstract void s(View view, int i2, int i3);

    public abstract void t(View view, float f2, float f3);
}
