package com.fastclicker;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import android.speech.tts.TextToSpeech;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.text.method.TextKeyListener;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.TimeZone;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import x.al;
import x.bg0;
import x.bv;
import x.c4;
import x.cp0;
import x.dv;
import x.dw;
import x.f4;
import x.gm0;
import x.gv;
import x.hf;
import x.hv;
import x.iv;
import x.jm0;
import x.jr0;
import x.jv;
import x.kj0;
import x.kv;
import x.kw;
import x.li;
import x.lp0;
import x.lv;
import x.mv;
import x.nh;
import x.nv;
import x.o6;
import x.o60;
import x.og0;
import x.oo0;
import x.ov;
import x.p00;
import x.p3;
import x.ps0;
import x.pv;
import x.pw;
import x.q3;
import x.q7;
import x.qs0;
import x.qv;
import x.qw;
import x.r3;
import x.r7;
import x.rs0;
import x.rw;
import x.s2;
import x.s7;
import x.sg;
import x.ss0;
import x.sw;
import x.th0;
import x.tw;
import x.ub0;
import x.uw;
import x.v50;
import x.va0;
import x.vi;
import x.vs;
import x.vt;
import x.vv;
import x.vw;
import x.w2;
import x.x;
import x.y10;
import x.zg;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends r3 {
    public static final long P3 = TimeUnit.HOURS.toMillis(5);
    public static final /* synthetic */ int Q3 = 0;
    public View A0;
    public View A1;
    public EditText A2;
    public boolean A3;
    public View B0;
    public View B1;
    public Button B2;
    public AlertDialog B3;
    public LinearLayout C0;
    public View C1;
    public Button C2;
    public AlertDialog C3;
    public boolean D;
    public FrameLayout D0;
    public View D1;
    public Button D2;
    public int D3;
    public final jr0 E;
    public View E0;
    public ScrollView E1;
    public Button E2;
    public boolean E3;
    public final gm0 F;
    public LinearLayout F0;
    public LinearLayout F1;
    public Button F2;
    public o60 F3;
    public SwitchMaterial G;
    public al G0;
    public TextView G1;
    public Button G2;
    public int G3;
    public boolean H;
    public LinearLayout H0;
    public TextView H1;
    public Button H2;
    public Boolean H3;
    public int I;
    public LinearLayout I0;
    public TextView I1;
    public Button I2;
    public boolean I3;
    public SharedPreferences J;
    public Button J0;
    public TextView J1;
    public Button J2;
    public final pw J3;
    public Handler K;
    public TextView K0;
    public TextView K1;
    public Button K2;
    public TextView K3;
    public uw L;
    public TextView L0;
    public TextView L1;
    public Button L2;
    public LinearLayout L3;
    public uw M;
    public TextView M0;
    public Button M1;
    public Button M2;
    public TextView M3;
    public uw N;
    public TextView N0;
    public Button N1;
    public Button N2;
    public int N3;
    public String O;
    public TextView O0;
    public TextView O1;
    public Button O2;
    public boolean O3;
    public sg P;
    public AlertDialog P0;
    public TextView P1;
    public Button P2;
    public long Q;
    public boolean Q0;
    public TextView Q1;
    public SwitchMaterial Q2;
    public long R;
    public boolean R0;
    public TextView R1;
    public TextView R2;
    public long S;
    public TextView S0;
    public TextView S1;
    public Button S2;
    public String T;
    public TextView T0;
    public TextView T1;
    public SeekBar T2;
    public final AtomicBoolean U;
    public TextView U0;
    public TextView U1;
    public SeekBar U2;
    public ScrollView V;
    public SwitchMaterial V0;
    public TextView V1;
    public TextView V2;
    public View W;
    public SwitchMaterial W0;
    public TextView W1;
    public TextView W2;
    public View X;
    public TextView X0;
    public TextView X1;
    public LinearLayout X2;
    public EditText Y;
    public RadioGroup Y0;
    public TextView Y1;
    public LinearLayout Y2;
    public EditText Z;
    public RadioGroup Z0;
    public TextView Z1;
    public SwitchMaterial Z2;
    public EditText a0;
    public RadioGroup a1;
    public TextView a2;
    public SwitchMaterial a3;
    public EditText b0;
    public RadioGroup b1;
    public TextView b2;
    public SwitchMaterial b3;
    public EditText c0;
    public RadioGroup c1;
    public TextView c2;
    public SwitchMaterial c3;
    public TextView d0;
    public Button d1;
    public TextView d2;
    public SwitchMaterial d3;
    public TextView e0;
    public Button e1;
    public LinearLayout e2;
    public SwitchMaterial e3;
    public TextView f0;
    public Button f1;
    public TextView f2;
    public Button f3;
    public Button g0;
    public Button g1;
    public TextView g2;
    public jm0 g3;
    public Button h0;
    public Button h1;
    public TextView h2;
    public EditText h3;
    public Button i0;
    public Button i1;
    public TextView i2;
    public EditText i3;
    public boolean j0;
    public EditText j1;
    public TextView j2;
    public EditText j3;
    public s7 k0;
    public EditText k1;
    public TextView k2;
    public TextView k3;
    public TextView l0;
    public SeekBar l1;
    public TextView l2;
    public TextView l3;
    public TextView m0;
    public SeekBar m1;
    public TextView m2;
    public TextView m3;
    public TextView n0;
    public TextView n1;
    public View n2;
    public TextView n3;
    public TextView o0;
    public TextView o1;
    public View o2;
    public uw o3;
    public View p0;
    public TextView p1;
    public View p2;
    public boolean p3;
    public View q0;
    public TextView q1;
    public View q2;
    public boolean q3;
    public TextView r0;
    public boolean r1;
    public View r2;
    public boolean r3;
    public TextView s0;
    public boolean s1;
    public View s2;
    public boolean s3;
    public TextView t0;
    public int t1;
    public View t2;
    public boolean t3;
    public TextView u0;
    public int u1;
    public View u2;
    public boolean u3;
    public TextView v0;
    public LinearLayout v1;
    public View v2;
    public boolean v3;
    public Button w0;
    public BottomNavigationView w1;
    public CheckBox w2;
    public boolean w3;
    public Button x0;
    public View x1;
    public CheckBox x2;
    public boolean x3;
    public View y0;
    public View y1;
    public CheckBox y2;
    public boolean y3;
    public View z0;
    public View z1;
    public CheckBox z2;
    public boolean z3;

    public MainActivity() {
        this.j.b.b("androidx:appcompat", new p3(this));
        l(new q3(this));
        jr0 jr0Var = new jr0();
        jr0Var.b = "";
        jr0Var.c = -60000L;
        this.E = jr0Var;
        gm0 gm0Var = new gm0();
        gm0Var.b = -30000L;
        gm0Var.c = "";
        this.F = gm0Var;
        this.I = 0;
        this.O = "";
        this.Q = 0L;
        this.R = 0L;
        this.S = 0L;
        this.T = "";
        this.U = new AtomicBoolean(false);
        this.j0 = false;
        this.r1 = false;
        this.s1 = false;
        this.t1 = -1;
        this.u1 = -1;
        this.p3 = false;
        this.q3 = false;
        this.r3 = false;
        this.s3 = false;
        this.t3 = false;
        this.u3 = false;
        this.v3 = false;
        this.w3 = false;
        this.x3 = false;
        this.y3 = false;
        this.z3 = false;
        this.A3 = false;
        this.D3 = 0;
        this.E3 = false;
        this.G3 = -1;
        this.H3 = null;
        this.J3 = new pw(this, 3);
        this.N3 = 0;
        this.O3 = false;
    }

    public static void C1(View view, boolean z) {
        view.setEnabled(z);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                C1(viewGroup.getChildAt(i), z);
            }
        }
    }

    public static String H0(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        String strReplaceAll = str.replaceAll("\\D", "");
        if (strReplaceAll.length() == 10) {
            str2 = "+91";
        } else {
            if (strReplaceAll.length() != 12 || !strReplaceAll.startsWith("91")) {
                return null;
            }
            str2 = "+";
        }
        return str2.concat(strReplaceAll);
    }

    public static void H2(SharedPreferences.Editor editor, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strConcat = ".".concat(str);
        editor.putFloat(th0.q("minFare", strConcat), (float) jSONObject.optDouble("minFare", 0.0d));
        if (jSONObject.has("maxFare")) {
            editor.putFloat(th0.q("maxFare", strConcat), (float) jSONObject.optDouble("maxFare", 0.0d));
        }
        editor.putFloat(th0.q("maxPickupKm", strConcat), (float) jSONObject.optDouble("maxPickupKm", 0.0d));
        editor.putFloat("minDropKm" + strConcat, (float) jSONObject.optDouble("minDropKm", 0.0d));
        if (jSONObject.has("filterMode")) {
            editor.putString(th0.q("filterMode", strConcat), oo0.C0(jSONObject.optString("filterMode", "fare")));
        }
        editor.putString(th0.q("dropKeywords", strConcat), jSONObject.optString("dropKeywords", ""));
        editor.putBoolean(th0.q("includeBonusInFare", strConcat), jSONObject.optBoolean("includeBonus", true));
        editor.putBoolean(th0.q("scheduleEnabled", strConcat), jSONObject.optBoolean("scheduleEnabled", false));
        editor.putString(th0.q("scheduleStart", strConcat), I0(jSONObject.optString("scheduleStart", "06:00"), "06:00"));
        editor.putString("scheduleEnd" + strConcat, I0(jSONObject.optString("scheduleEnd", "23:00"), "23:00"));
        editor.putBoolean("rejectModeEnabled" + strConcat, jSONObject.optBoolean("rejectModeEnabled", false));
    }

    public static String I0(String str, String str2) {
        return (str == null || !str.matches("\\d{1,2}:\\d{2}")) ? str2 : str;
    }

    public static String J(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static String Q(String str, String str2) {
        if (str == null) {
            return str2;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return str2;
        }
        return strTrim.length() > 180 ? strTrim.substring(0, 180) : strTrim;
    }

    public static int Q0(JSONObject jSONObject, JSONObject jSONObject2, String... strArr) {
        int iOptInt;
        for (String str : strArr) {
            if (jSONObject2 != null && jSONObject2.has(str)) {
                iOptInt = jSONObject2.optInt(str, 0);
            } else if (jSONObject.has(str)) {
                iOptInt = jSONObject.optInt(str, 0);
            }
            return Math.max(0, iOptInt);
        }
        return 0;
    }

    public static JSONObject R0(String str, String str2) throws Exception {
        String strTrim = str == null ? "" : str.trim();
        if (strTrim.isEmpty()) {
            return new JSONObject();
        }
        if (strTrim.startsWith("{")) {
            return new JSONObject(strTrim);
        }
        throw new Exception(str2);
    }

    public static ArrayList S0(String str) {
        ArrayList arrayList = new ArrayList();
        if (str == null) {
            return arrayList;
        }
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            String str2 = strArrSplit[i];
            String strTrim = str2 == null ? "" : str2.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return arrayList;
    }

    public static boolean T(View view) {
        if ((view instanceof TextView) && ((TextView) view).getText().toString().contains("Premium Status")) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (T(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float T0(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0.0f;
            }
            return Float.parseFloat(str);
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static long U0(String str) {
        long j = 0;
        if (str != null && !str.trim().isEmpty()) {
            String strReplace = str.trim().replace("+00:00", "Z");
            String[] strArr = {"yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss.SSS", "yyyy-MM-dd'T'HH:mm:ss"};
            for (int i = 0; i < 4; i++) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strArr[i], Locale.US);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                    Date date = simpleDateFormat.parse(strReplace);
                    if (date != null) {
                        return date.getTime();
                    }
                    continue;
                } catch (Exception unused) {
                }
            }
        }
        return j;
    }

    public static String V(String str, String str2, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.trim().toUpperCase(Locale.US));
        sb.append("|monthly|");
        sb.append(str2);
        sb.append("|");
        if ("combo".equals(str2)) {
            str2 = TextUtils.join(",", arrayList);
        }
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0066  */
    public static long V0(String str) {
        StringBuilder sb;
        String strSubstring;
        String[] strArr;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        String strTrim = str.trim();
        if (!strTrim.endsWith("Z")) {
            if (strTrim.matches(".*[+-]\\d{2}:\\d{2}$")) {
                sb = new StringBuilder();
                sb.append(strTrim.substring(0, strTrim.length() - 3));
                strSubstring = strTrim.substring(strTrim.length() - 2);
            }
            strArr = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ssZ", "yyyy-MM-dd HH:mm:ss.SSSZ", "yyyy-MM-dd HH:mm:ssZ"};
            for (int i = 0; i < 4; i++) {
                try {
                    return new SimpleDateFormat(strArr[i], Locale.US).parse(strTrim).getTime();
                } catch (Exception unused) {
                }
            }
            return 0L;
        }
        sb = new StringBuilder();
        sb.append(strTrim.substring(0, strTrim.length() - 1));
        strSubstring = "+0000";
        sb.append(strSubstring);
        strTrim = sb.toString();
        strArr = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ssZ", "yyyy-MM-dd HH:mm:ss.SSSZ", "yyyy-MM-dd HH:mm:ssZ"};
        while (i < 4) {
            return new SimpleDateFormat(strArr[i], Locale.US).parse(strTrim).getTime();
        }
        return 0L;
    }

    public static String Z0(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "monthly";
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            String strOptString = jSONArray.optString(i, "");
            if ("day".equals(strOptString) || "weekly".equals(strOptString) || "15days".equals(strOptString)) {
                linkedHashSet.add(strOptString);
            }
        }
        linkedHashSet.add("monthly");
        return TextUtils.join(",", linkedHashSet);
    }

    public static String a1(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            String lowerCase = jSONArray.optString(i, "").trim().toLowerCase(Locale.US);
            if ("rapido".equals(lowerCase) || "ola".equals(lowerCase) || "porter".equals(lowerCase) || "uber".equals(lowerCase)) {
                linkedHashSet.add(lowerCase);
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public static String b0(String str) {
        if ("day".equals(str)) {
            return "1 Day";
        }
        if ("weekly".equals(str)) {
            return "Weekly";
        }
        return "15days".equals(str) ? "15 Days" : "1 Month";
    }

    public static String e0(int i, String str, String str2) {
        String strTrim = str == null ? "" : str.trim();
        if (i >= 500) {
            str2 = "Server is temporarily unavailable. Please retry.";
        }
        if (strTrim.isEmpty()) {
            return str2;
        }
        if (strTrim.startsWith("{")) {
            try {
                JSONObject jSONObject = new JSONObject(strTrim);
                return Q(jSONObject.optString("error", jSONObject.optString("message", str2)), str2);
            } catch (Exception unused) {
                return str2;
            }
        }
        if (strTrim.startsWith("\"") && strTrim.endsWith("\"") && strTrim.length() >= 2) {
            return Q(strTrim.substring(1, strTrim.length() - 1), str2);
        }
        return strTrim.startsWith("<") ? str2 : Q(strTrim, str2);
    }

    public static void e1(JSONObject jSONObject) {
        try {
            jSONObject.put("deviceName", o6.l());
            String str = Build.MANUFACTURER;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("deviceManufacturer", str);
            String str3 = Build.MODEL;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("deviceModel", str3);
            String str4 = Build.VERSION.RELEASE;
            if (str4 != null) {
                str2 = str4;
            }
            jSONObject.put("androidVersion", str2);
        } catch (Exception unused) {
        }
    }

    public static String f1(HttpURLConnection httpURLConnection, int i) throws IOException {
        InputStream errorStream = i >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        if (errorStream == null) {
            return "";
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }

    public static String l0(float f) {
        long j = (long) f;
        return f == ((float) j) ? String.valueOf(j) : String.format(Locale.getDefault(), "%.1f", Float.valueOf(f));
    }

    public static String m0(double d) {
        if (d < 0.0d) {
            return "--";
        }
        if (d >= 1.0d) {
            return String.format(Locale.US, "%.1f km", Double.valueOf(d));
        }
        return Math.round(d * 1000.0d) + " m";
    }

    public static String n0(long j) {
        return new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date(j));
    }

    public static boolean s0(EditText editText) {
        return editText != null && editText.hasFocus();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public static void t(MainActivity mainActivity, SeekBar seekBar, int i) {
        if (seekBar == null) {
            mainActivity.getClass();
            return;
        }
        boolean z = false;
        if (seekBar == mainActivity.l1) {
            int i2 = mainActivity.t1;
            mainActivity.t1 = i;
            if (i <= 1 || i > 15 || (i2 != -1 && ((i2 <= 1 && i > 1) || (i2 > 15 && i <= 15)))) {
                z = true;
            }
        } else if (seekBar == mainActivity.m1) {
            int i3 = mainActivity.u1;
            mainActivity.u1 = i;
            if (i > 15 || (i3 != -1 && ((i3 <= 10 && i > 10) || (i3 <= 15 && i > 15)))) {
                z = true;
            }
        }
        try {
            Vibrator vibrator = (Vibrator) mainActivity.getSystemService("vibrator");
            if (vibrator != null && vibrator.hasVibrator()) {
                long[] jArr = z ? new long[]{0, 30, 25, 30, 25, 45} : new long[]{0, 18};
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                } else {
                    vibrator.vibrate(jArr, -1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void u(MainActivity mainActivity, View view, TextView textView) {
        mainActivity.getClass();
        if (view != null) {
            view.animate().cancel();
            view.setScaleY(1.06f);
            view.animate().scaleY(1.0f).setDuration(140L).start();
        }
        if (textView != null) {
            textView.animate().cancel();
            textView.setScaleX(1.08f);
            textView.setScaleY(1.08f);
            textView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        }
    }

    public final void A() {
        EditText editText = this.A2;
        if (editText == null) {
            return;
        }
        String upperCase = th0.e(editText).toUpperCase(Locale.US);
        if (upperCase.isEmpty()) {
            Toast.makeText(this, "🎁 Enter offer code", 0).show();
            return;
        }
        String string = this.J.getString("purchaseCategory", "rapido");
        ArrayList arrayListZ1 = z1();
        if ("combo".equals(string) && arrayListZ1.size() < 2) {
            this.J.edit().putString("selectedOfferCode", upperCase).apply();
            new Thread(new jv(this, upperCase, 1), "fc-offer-previews").start();
            TextView textView = this.a2;
            if (textView != null) {
                textView.setText("Offer saved. Select 2 or more Combo apps to see the final discounted total, or choose a Single plan.");
                return;
            }
            return;
        }
        TextView textView2 = this.a2;
        if (textView2 != null) {
            textView2.setTextColor(getColor(R.color.colorOnSurfaceMuted));
            this.a2.setText("Validating " + upperCase + " securely...");
        }
        new Thread(new nv(this, upperCase, string, arrayListZ1, 0)).start();
    }

    public final boolean A0(String str) {
        if ("monthly".equals(str)) {
            return true;
        }
        String string = this.J.getString("visiblePlanTypes", "monthly");
        if (string == null) {
            return false;
        }
        for (String str2 : string.split(",")) {
            if (str.equals(str2.trim())) {
                return true;
            }
        }
        return false;
    }

    public final void A1(boolean z) {
        this.j0 = z;
        TextView textView = (TextView) findViewById(R.id.tvAuthLoginIdentifierLabel);
        if (textView != null) {
            textView.setText(z ? "📱 MOBILE NUMBER" : "📱 EMAIL / MOBILE NUMBER");
        }
        EditText editText = this.a0;
        if (editText != null) {
            if (z) {
                if (editText.getText().toString().contains("@")) {
                    this.a0.setText("");
                }
                this.a0.setInputType(3);
                this.a0.setKeyListener(DigitsKeyListener.getInstance("0123456789+"));
            } else {
                editText.setKeyListener(TextKeyListener.getInstance());
                this.a0.setInputType(33);
            }
            EditText editText2 = this.a0;
            InputFilter[] inputFilterArr = new InputFilter[1];
            inputFilterArr[0] = new InputFilter.LengthFilter(z ? 13 : 254);
            editText2.setFilters(inputFilterArr);
            this.a0.setSingleLine(true);
            this.a0.setHint(z ? "Enter 10-digit mobile number" : "Enter email or mobile number");
        }
        s7 s7Var = this.k0;
        if (s7Var != null) {
            s7Var.getClass();
        }
        View view = this.X;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
        TextView textView2 = this.U1;
        if (textView2 != null) {
            textView2.setVisibility(z ? 0 : 8);
        }
        EditText editText3 = this.c0;
        if (editText3 != null) {
            editText3.setVisibility(z ? 0 : 8);
            if (!z) {
                this.c0.setText("");
            }
        }
        TextView textView3 = this.d0;
        if (textView3 != null) {
            textView3.setText(z ? "⚡ Create premium account" : "⚡ Secure driver access");
        }
        TextView textView4 = this.e0;
        if (textView4 != null) {
            textView4.setText(z ? "🛡 Register once. Your account locks to this phone." : "🔄 Live plan, filters, and device lock sync instantly.");
        }
        Button button = this.g0;
        if (button != null) {
            button.setText(z ? "⚡  Register" : "⚡  Login");
        }
        TextView textView5 = this.f0;
        if (textView5 != null) {
            textView5.setVisibility(z ? 8 : 0);
        }
        Button button2 = this.h0;
        int i = R.drawable.premium_button_bg;
        int i2 = R.color.white;
        if (button2 != null) {
            button2.setTextColor(getColor(z ? R.color.colorOnSurface : R.color.white));
            this.h0.setBackgroundResource(z ? 17170445 : R.drawable.premium_button_bg);
        }
        Button button3 = this.i0;
        if (button3 != null) {
            if (!z) {
                i2 = R.color.colorOnSurface;
            }
            button3.setTextColor(getColor(i2));
            Button button4 = this.i0;
            if (!z) {
                i = 17170445;
            }
            button4.setBackgroundResource(i);
        }
        View view2 = this.W;
        if (view2 != null) {
            view2.setAlpha(0.92f);
            this.W.animate().alpha(1.0f).setDuration(180L).start();
        }
    }

    public final void A2() {
        String str;
        String str2;
        String str3;
        va0.p(this, this.O1, this.J, k2());
        String string = this.J.getString("userName", "Driver");
        String string2 = this.J.getString("userLogin", "");
        TextView textView = this.O1;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = this.P1;
        if (textView2 != null) {
            if (string2.isEmpty()) {
                string2 = "Device locked account";
            }
            textView2.setText(string2);
        }
        TextView textView3 = this.Q1;
        if (textView3 != null) {
            if (RideAutoAcceptService.t2(this, this.J)) {
                str3 = "💎 " + x() + " Premium Active";
            } else {
                str3 = "🔒 No active premium plan";
            }
            textView3.setText(str3);
        }
        String upperCase = this.J.getString("referralCode", "").trim().toUpperCase(Locale.ROOT);
        TextView textView4 = this.S1;
        if (textView4 != null) {
            textView4.setText(upperCase.isEmpty() ? "COMING SOON" : upperCase);
        }
        if (this.T1 != null) {
            int i = this.J.getInt("referralComplete", 0);
            int i2 = this.J.getInt("referralEarnedDays", 0);
            TextView textView5 = this.T1;
            if (upperCase.isEmpty()) {
                str2 = "🎁 Your referral code will appear here after account refresh.";
            } else {
                str2 = "🎁 Share your code. Friend buys first paid plan → you get +3 days. Completed: " + i + " • Earned: " + i2 + " days.";
            }
            textView5.setText(str2);
        }
        TextView textView6 = this.V1;
        if (textView6 != null) {
            textView6.setText("👥 " + this.J.getInt("referralTotal", 0) + "\nReferred");
        }
        TextView textView7 = this.W1;
        if (textView7 != null) {
            textView7.setText("⏳ " + this.J.getInt("referralPending", 0) + "\nPending");
        }
        TextView textView8 = this.X1;
        if (textView8 != null) {
            textView8.setText("✅ " + this.J.getInt("referralComplete", 0) + "\nComplete");
        }
        TextView textView9 = this.Y1;
        if (textView9 != null) {
            textView9.setText("💎 Earned bonus: " + this.J.getInt("referralEarnedDays", 0) + " days");
        }
        TextView textView10 = this.R1;
        if (textView10 != null) {
            StringBuilder sb = new StringBuilder("⚡ Version ");
            try {
                str = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            } catch (Exception unused) {
                str = "unknown";
            }
            sb.append(str);
            textView10.setText(sb.toString());
        }
    }

    public final void B(int i) {
        if (this.C1 == null) {
            return;
        }
        boolean zT0 = t0();
        if (zT0 && !RideAutoAcceptService.t2(this, this.J)) {
            m1(false);
        }
        if (zT0 || i == R.id.navPlan || i == R.id.navProfile) {
            if (this.C1.getVisibility() == 0) {
                View view = this.D1;
                if (view != null) {
                    view.setScaleX(1.0f);
                    this.D1.setScaleY(1.0f);
                }
                this.C1.animate().cancel();
                this.C1.setVisibility(8);
                return;
            }
            return;
        }
        if (this.C1.getVisibility() != 0) {
            this.C1.setVisibility(0);
            this.C1.setAlpha(0.0f);
            this.C1.animate().alpha(1.0f).setDuration(220L).start();
        }
        try {
            this.C1.setTranslationZ(a0(60));
        } catch (Throwable unused) {
        }
        this.C1.bringToFront();
        if (this.C1.getParent() instanceof View) {
            ((View) this.C1.getParent()).invalidate();
        }
        View view2 = this.D1;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            this.D1.setScaleY(1.0f);
        }
    }

    public final boolean B0() {
        return x0(this.J.getString("category", "rapido"));
    }

    public final void B1(int i, boolean z) {
        RadioGroup radioGroup = this.c1;
        View viewFindViewById = radioGroup == null ? null : radioGroup.findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
    }

    public final void B2() {
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        if (!str.equals(this.J.getString("todayDate", ""))) {
            this.J.edit().putInt("todayRides", 0).putString("todayDate", str).apply();
        }
        this.S0.setText(String.valueOf(this.J.getInt("todayRides", 0)));
        this.T0.setText(String.valueOf(this.J.getInt("totalRides", 0)));
    }

    public final void C() {
        G2(this.j1, new pw(this, 26));
        G2(this.k1, new pw(this, 27));
        SeekBar seekBar = this.l1;
        if (seekBar != null) {
            seekBar.setOnSeekBarChangeListener(new tw(this, 2));
        }
        SeekBar seekBar2 = this.m1;
        if (seekBar2 != null) {
            seekBar2.setOnSeekBarChangeListener(new tw(this, 3));
        }
        G2(this.h3, new pw(this, 28));
        G2(this.i3, new pw(this, 29));
        G2(this.j3, new qv(this, 0));
    }

    public final ArrayList C0() {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = this.J.getString("blockedAreas", "").split("\\n");
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            String str = strArrSplit[i];
            String strTrim = str == null ? "" : str.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return arrayList;
    }

    public final void C2() {
        TextView textView;
        int i;
        if (this.n3 == null) {
            return;
        }
        if (this.J.getBoolean(K("scheduleEnabled"), this.J.getBoolean("scheduleEnabled", false))) {
            String strQ0 = q0("scheduleStart", "06:00");
            String strQ1 = q0("scheduleEnd", "23:00");
            this.n3.setText("⏱ Active: " + strQ0 + " - " + strQ1);
            textView = this.n3;
            i = R.color.colorGreen;
        } else {
            this.n3.setText("⏸ Schedule OFF - always active");
            textView = this.n3;
            i = R.color.colorOnSurfaceMuted;
        }
        textView.setTextColor(getColor(i));
    }

    public final void D(int i, CheckBox checkBox) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null || checkBox == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new q7(2, checkBox));
    }

    public final void D0() {
        n1();
        i1();
        if (this.x3 || s0(this.j1) || s0(this.k1)) {
            return;
        }
        float fO0 = o0("minFare");
        float fO1 = o0("maxPickupKm");
        float fO2 = o0("minDropKm");
        this.w3 = true;
        this.r1 = true;
        try {
            this.j1.setText(fO0 > 0.0f ? l0(fO0) : "");
            float fO3 = o0("maxFare");
            this.k1.setText(fO3 > 0.0f ? l0(fO3) : "");
            SeekBar seekBar = this.l1;
            if (seekBar != null) {
                seekBar.setProgress(Math.min(20, Math.round(fO1)));
            }
            SeekBar seekBar2 = this.m1;
            if (seekBar2 != null) {
                seekBar2.setProgress(Math.min(100, Math.round(fO2)));
            }
            s2();
            if (this.b1 != null) {
                String strC0 = oo0.C0(q0("filterMode", ""));
                this.r3 = true;
                if ("fare".equals(strC0)) {
                    this.b1.check(R.id.rbFilterFare);
                } else if ("fare_distance".equals(strC0)) {
                    this.b1.check(R.id.rbFilterBoth);
                } else {
                    this.b1.check(R.id.rbFilterDistance);
                }
                this.r3 = false;
                u2();
            }
        } finally {
            this.r3 = false;
            this.w3 = false;
        }
    }

    public final void D1(TextView textView, String str, boolean z) {
        if (textView == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "✅ " : "⚠️ ");
        sb.append(str);
        sb.append("  —  ");
        sb.append(z ? "OK" : "Tap Fix All");
        textView.setText(sb.toString());
        textView.setTextColor(getColor(z ? R.color.colorOnSurface : R.color.colorRed));
    }

    public final void D2(TextView textView, int i) {
        String str;
        String str2;
        if (textView == null) {
            return;
        }
        int iV0 = oo0.V0(i);
        StringBuilder sb = new StringBuilder();
        if (iV0 == 0) {
            str = "🐢";
        } else if (iV0 == 1) {
            str = "⚙️";
        } else if (iV0 == 2) {
            str = "⚡";
        } else if (iV0 == 3) {
            str = "🔥";
        } else if (iV0 != 4) {
            str = iV0 != 5 ? "👑" : "💎";
        } else {
            str = "🚀";
        }
        sb.append(str);
        sb.append(" ");
        switch (oo0.q(i)) {
            case 0:
                str2 = "Slow";
                break;
            case 1:
                str2 = "Default";
                break;
            case 2:
                str2 = "Fast";
                break;
            case LinkWire.F_EXIT /* 3 */:
                str2 = "Super Fast";
                break;
            case LinkWire.F_ERROR /* 4 */:
                str2 = "Max";
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
            default:
                str2 = "F";
                break;
            case LinkWire.F_DESTROY /* 6 */:
                str2 = "D";
                break;
            case 7:
                str2 = "R";
                break;
            case 8:
                str2 = "Ultra";
                break;
            case 9:
                str2 = "Device Max";
                break;
        }
        sb.append(str2);
        textView.setText(sb.toString());
        if (textView.getParent() instanceof View) {
            ViewParent parent = ((View) textView.getParent()).getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.getChildCount() < 3 || !(viewGroup.getChildAt(2) instanceof ViewGroup)) {
                    return;
                }
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(2);
                int color = getColor(R.color.colorPrimary);
                int color2 = getColor(R.color.colorOnSurfaceMuted);
                int i2 = 0;
                while (i2 < viewGroup2.getChildCount()) {
                    if (viewGroup2.getChildAt(i2) instanceof TextView) {
                        TextView textView2 = (TextView) viewGroup2.getChildAt(i2);
                        boolean z = i2 == iV0;
                        textView2.setTextColor(z ? color : color2);
                        textView2.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                        textView2.setTextSize(z ? 10.5f : 9.5f);
                        textView2.setAlpha(z ? 1.0f : 0.75f);
                    }
                    i2++;
                }
            }
        }
    }

    public final void E() {
        s7 s7Var;
        int i;
        SwitchMaterial switchMaterial;
        this.V = (ScrollView) findViewById(R.id.loginWizardScroll);
        this.W = findViewById(R.id.loginLayout);
        this.X = findViewById(R.id.registerFields);
        this.Y = (EditText) findViewById(R.id.etName);
        this.Z = (EditText) findViewById(R.id.etEmail);
        this.c0 = (EditText) findViewById(R.id.etReferralCode);
        this.U1 = (TextView) findViewById(R.id.tvReferralInputLabel);
        this.a0 = (EditText) findViewById(R.id.etPhone);
        this.b0 = (EditText) findViewById(R.id.etPassword);
        this.d0 = (TextView) findViewById(R.id.tvAuthTitle);
        this.e0 = (TextView) findViewById(R.id.tvAuthSubtitle);
        this.h0 = (Button) findViewById(R.id.btnAuthLogin);
        this.i0 = (Button) findViewById(R.id.btnAuthRegister);
        this.f0 = (TextView) findViewById(R.id.btnForgotPassword);
        this.g0 = (Button) findViewById(R.id.btnLogin);
        y();
        View viewFindViewById = findViewById(R.id.cardReferral);
        int i2 = 13;
        final int i3 = 1;
        final int i4 = 0;
        if (viewFindViewById != null && (viewFindViewById.getParent() instanceof LinearLayout)) {
            LinearLayout linearLayout = (LinearLayout) viewFindViewById.getParent();
            if (linearLayout.findViewWithTag("floatBubbleCard") == null) {
                LinearLayout linearLayout2 = new LinearLayout(this);
                linearLayout2.setTag("floatBubbleCard");
                linearLayout2.setGravity(16);
                linearLayout2.setPadding(a0(16), a0(14), a0(14), a0(14));
                linearLayout2.setBackgroundResource(R.drawable.card_bg_adaptive);
                LinearLayout linearLayout3 = new LinearLayout(this);
                linearLayout3.setOrientation(1);
                TextView textView = new TextView(this);
                textView.setText("Floating Play / Pause");
                textView.setTextSize(15.5f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                textView.setTextColor(getColor(R.color.colorOnSurface));
                linearLayout3.addView(textView);
                TextView textView2 = new TextView(this);
                textView2.setText("Bubble over ride apps. Pauses after a ride is accepted; tap Play when your trip is done.");
                textView2.setTextSize(12.0f);
                textView2.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                textView2.setPadding(0, a0(4), a0(10), 0);
                linearLayout3.addView(textView2);
                linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(0, -2, 1.0f));
                kj0 kj0Var = new kj0(this, null);
                kj0Var.setChecked(this.J.getBoolean("floatBubbleOn", false));
                kj0Var.setContentDescription("Floating Play / Pause");
                kj0Var.setOnCheckedChangeListener(new bv(this, i2));
                linearLayout2.addView(kj0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, 0, 0, a0(14));
                linearLayout.addView(linearLayout2, linearLayout.indexOfChild(viewFindViewById) + 1, layoutParams);
            }
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.loginLayout);
        vs vsVar = new vs(29, this);
        try {
            s7Var = new s7(this);
            s7.a(this, viewGroup, vsVar);
            viewGroup.post(new vi(s7Var, viewGroup, this, i3));
        } catch (Throwable unused) {
            s7Var = null;
        }
        this.k0 = s7Var;
        final int i5 = 5;
        th0.m(this, 5, this.h0);
        th0.m(this, 14, this.i0);
        this.f0.setOnClickListener(new rw(this, 25));
        this.g0.setOnClickListener(new dv(this, 6));
        this.q0 = findViewById(R.id.wizardLayout);
        this.r0 = (TextView) findViewById(R.id.tvWizardSubtitle);
        this.s0 = (TextView) findViewById(R.id.tvWizardIcon);
        this.t0 = (TextView) findViewById(R.id.tvWizardStepTitle);
        this.u0 = (TextView) findViewById(R.id.tvWizardStepDesc);
        this.v0 = (TextView) findViewById(R.id.tvWizardStatus);
        this.w0 = (Button) findViewById(R.id.btnWizardAction);
        this.x0 = (Button) findViewById(R.id.btnWizardSkip);
        this.y0 = findViewById(R.id.dot1);
        this.z0 = findViewById(R.id.dot2);
        this.A0 = findViewById(R.id.dot3);
        this.B0 = findViewById(R.id.dot4);
        this.C0 = (LinearLayout) findViewById(R.id.llWizardCompletedSteps);
        this.D0 = (FrameLayout) findViewById(R.id.rideAcceptOverlay);
        this.E0 = findViewById(R.id.rideOverlayFlash);
        this.F0 = (LinearLayout) findViewById(R.id.rideOverlayCard);
        FrameLayout frameLayout = this.D0;
        int i6 = 11;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new dv(this, i6));
        }
        O1();
        LinearLayout linearLayout4 = (LinearLayout) findViewById(R.id.mainLayout);
        this.H0 = linearLayout4;
        nh.b(this, linearLayout4);
        this.I0 = (LinearLayout) findViewById(R.id.bannerAccessibility);
        this.J0 = (Button) findViewById(R.id.btnFixAccessibility);
        this.K0 = (TextView) findViewById(R.id.tvWelcome);
        this.L0 = (TextView) findViewById(R.id.tvStatus);
        this.M0 = (TextView) findViewById(R.id.tvPlanTimer);
        this.N0 = (TextView) findViewById(R.id.tvPlanInfo);
        this.O0 = (TextView) findViewById(R.id.tvPlanBadge);
        this.S0 = (TextView) findViewById(R.id.tvTodayRides);
        this.T0 = (TextView) findViewById(R.id.tvTotalRides);
        this.U0 = (TextView) findViewById(R.id.tvFilterStatus);
        this.V0 = (SwitchMaterial) findViewById(R.id.switchAutoAccept);
        this.W0 = (SwitchMaterial) findViewById(R.id.switchRejectMode);
        this.X0 = (TextView) findViewById(R.id.tvRejectModeStatus);
        this.Y0 = (RadioGroup) findViewById(R.id.rgCategory);
        this.Z0 = (RadioGroup) findViewById(R.id.rgPlanCategory);
        this.a1 = (RadioGroup) findViewById(R.id.rgPlanCategoryMore);
        this.b2 = (TextView) findViewById(R.id.tvHomePlanPremium);
        this.c2 = (TextView) findViewById(R.id.tvComboLiveTotal);
        this.d2 = (TextView) findViewById(R.id.tvComboFilterEditLabel);
        this.v2 = findViewById(R.id.llCustomComboPlatforms);
        this.w2 = (CheckBox) findViewById(R.id.cbComboRapido);
        this.x2 = (CheckBox) findViewById(R.id.cbComboOla);
        this.y2 = (CheckBox) findViewById(R.id.cbComboPorter);
        this.z2 = (CheckBox) findViewById(R.id.cbComboUber);
        this.d1 = (Button) findViewById(R.id.btnOpenAccessibility);
        this.e1 = (Button) findViewById(R.id.btnLogout);
        this.f1 = (Button) findViewById(R.id.btnSaveFilters);
        this.g1 = (Button) findViewById(R.id.btnClearFilters);
        this.j1 = (EditText) findViewById(R.id.etMinFare);
        this.k1 = (EditText) findViewById(android.R.id.content).findViewWithTag("maxFareInput");
        this.l1 = (SeekBar) findViewById(R.id.seekMaxPickupKm);
        this.m1 = (SeekBar) findViewById(R.id.seekMinDropKm);
        this.n1 = (TextView) findViewById(R.id.tvPickupValue);
        this.o1 = (TextView) findViewById(R.id.tvDropValue);
        this.p1 = (TextView) findViewById(R.id.tvPickupWarning);
        this.q1 = (TextView) findViewById(R.id.tvDropWarning);
        this.v1 = (LinearLayout) findViewById(R.id.llComboFilterPlatform);
        this.c1 = (RadioGroup) findViewById(R.id.rgComboFilterPlatform);
        this.i1 = (Button) findViewById(R.id.btnApplyToAllCombo);
        this.G = (SwitchMaterial) findViewById(R.id.switchComboSharedFilters);
        this.b2 = (TextView) findViewById(R.id.tvHomePlanPremium);
        this.e2 = (LinearLayout) findViewById(R.id.llComboPlanCard);
        this.f2 = (TextView) findViewById(R.id.tvComboPlanTitle);
        this.g2 = (TextView) findViewById(R.id.tvComboPlanExpiry);
        this.h2 = (TextView) findViewById(R.id.tvComboPlanTimeLeft);
        this.i2 = (TextView) findViewById(R.id.tvComboPlanStatus);
        this.w1 = (BottomNavigationView) findViewById(R.id.bottomNav);
        this.x1 = findViewById(R.id.pageHome);
        this.y1 = findViewById(R.id.pagePlan);
        this.z1 = findViewById(R.id.pageSettings);
        this.A1 = findViewById(R.id.pageProfile);
        this.B1 = findViewById(R.id.pageLog);
        this.C1 = findViewById(R.id.planLockOverlay);
        this.D1 = findViewById(R.id.planLockBadge);
        Button button = (Button) findViewById(R.id.btnPlanLockRenew);
        int i7 = 15;
        if (button != null) {
            button.setOnClickListener(new dv(this, i7));
        }
        this.E1 = (ScrollView) findViewById(R.id.logScrollView);
        this.F1 = (LinearLayout) findViewById(R.id.llLogItems);
        this.G1 = (TextView) findViewById(R.id.tvLogEmpty);
        this.H1 = (TextView) findViewById(R.id.tvLogLiveStatus);
        this.I1 = (TextView) findViewById(R.id.tvLogCount);
        this.J1 = (TextView) findViewById(R.id.tvLogAccepted);
        this.K1 = (TextView) findViewById(R.id.tvLogMissed);
        this.L1 = (TextView) findViewById(R.id.tvLogFiltered);
        this.M1 = (Button) findViewById(R.id.btnLogClear);
        this.N1 = (Button) findViewById(R.id.btnLogRefresh);
        this.M1.setOnClickListener(new dv(this, 16));
        this.N1.setOnClickListener(new dv(this, 17));
        TextView textView3 = this.L1;
        int i8 = 8;
        if (textView3 != null && (textView3.getParent() instanceof View)) {
            ((View) this.L1.getParent()).setVisibility(8);
        }
        this.h1 = (Button) findViewById(R.id.btnThemeToggle);
        this.O1 = (TextView) findViewById(R.id.tvProfileName);
        this.P1 = (TextView) findViewById(R.id.tvProfilePhone);
        this.Q1 = (TextView) findViewById(R.id.tvProfileCategory);
        this.S1 = (TextView) findViewById(R.id.tvReferralCode);
        this.T1 = (TextView) findViewById(R.id.tvReferralSub);
        this.V1 = (TextView) findViewById(R.id.tvReferralTotal);
        this.W1 = (TextView) findViewById(R.id.tvReferralPending);
        this.X1 = (TextView) findViewById(R.id.tvReferralComplete);
        this.Y1 = (TextView) findViewById(R.id.tvReferralReward);
        Button button2 = (Button) findViewById(R.id.btnCopyReferral);
        int i9 = 18;
        if (button2 != null) {
            button2.setOnClickListener(new dv(this, i9));
        }
        this.R1 = (TextView) findViewById(R.id.tvAppVersion);
        this.Z1 = (TextView) findViewById(R.id.tvPlanCategoryTitle);
        this.a2 = (TextView) findViewById(R.id.tvOfferStatus);
        this.j2 = (TextView) findViewById(R.id.tvPremiumRapidoPrice);
        this.k2 = (TextView) findViewById(R.id.tvPremiumOlaPrice);
        this.l2 = (TextView) findViewById(R.id.tvPremiumPorterPrice);
        this.m2 = (TextView) findViewById(R.id.tvPremiumUberPrice);
        this.n2 = findViewById(R.id.cardPlanDay);
        this.o2 = findViewById(R.id.cardPlanWeekly);
        this.p2 = findViewById(R.id.cardPlan15Days);
        this.q2 = findViewById(R.id.cardPlanMonthly);
        this.r2 = findViewById(R.id.cardPremiumRapido);
        this.s2 = findViewById(R.id.cardPremiumOla);
        this.t2 = findViewById(R.id.cardPremiumPorter);
        this.u2 = findViewById(R.id.cardPremiumUber);
        this.A2 = (EditText) findViewById(R.id.etOfferCode);
        this.B2 = (Button) findViewById(R.id.btnWhatsAppAdmin);
        this.C2 = (Button) findViewById(R.id.btnBuyWeekly);
        this.D2 = (Button) findViewById(R.id.btnBuy15Days);
        this.E2 = (Button) findViewById(R.id.btnBuyMonthly);
        this.G2 = (Button) findViewById(R.id.btnPremiumBuyRapido);
        this.H2 = (Button) findViewById(R.id.btnPremiumBuyOla);
        this.I2 = (Button) findViewById(R.id.btnPremiumBuyPorter);
        this.J2 = (Button) findViewById(R.id.btnPremiumBuyUber);
        this.F2 = (Button) findViewById(R.id.btnBuyCombo);
        this.l0 = (TextView) findViewById(R.id.tvDurDay);
        this.m0 = (TextView) findViewById(R.id.tvDurWeekly);
        this.n0 = (TextView) findViewById(R.id.tvDur15);
        this.o0 = (TextView) findViewById(R.id.tvDurMonthly);
        TextView textView4 = this.m0;
        this.p0 = (textView4 == null || !(textView4.getParent() instanceof View)) ? null : (View) this.m0.getParent();
        this.O2 = (Button) findViewById(R.id.btnApplyOffer);
        this.P2 = (Button) findViewById(R.id.btnClearOffer);
        this.K2 = (Button) findViewById(R.id.btnSupportTelegram);
        this.L2 = (Button) findViewById(R.id.btnSupportYouTube);
        this.M2 = (Button) findViewById(R.id.btnSupportWhatsApp);
        this.N2 = (Button) findViewById(R.id.btnCheckUpdate);
        this.Q2 = (SwitchMaterial) findViewById(R.id.switchDarkMode);
        this.R2 = (TextView) findViewById(R.id.tvShizukuStatus);
        this.S2 = (Button) findViewById(R.id.btnLinkShizuku);
        this.T2 = (SeekBar) findViewById(R.id.seekRapidoSpeed);
        this.U2 = (SeekBar) findViewById(R.id.seekOlaSpeed);
        this.V2 = (TextView) findViewById(R.id.tvRapidoSpeedLabel);
        this.W2 = (TextView) findViewById(R.id.tvOlaSpeedLabel);
        this.X2 = (LinearLayout) findViewById(R.id.llRapidoSpeedRow);
        this.Y2 = (LinearLayout) findViewById(R.id.llOlaSpeedRow);
        this.Z2 = (SwitchMaterial) findViewById(R.id.switchHideDevOptions);
        Button button3 = this.d1;
        int i10 = 19;
        if (button3 != null) {
            button3.setOnClickListener(new dv(this, i10));
        }
        th0.m(this, 6, this.J0);
        int i11 = 7;
        th0.m(this, 7, this.e1);
        th0.m(this, 8, this.f1);
        int i12 = 9;
        th0.m(this, 9, this.g1);
        Button button4 = this.i1;
        if (button4 != null) {
            th0.m(this, 10, button4);
        }
        SwitchMaterial switchMaterial2 = this.G;
        if (switchMaterial2 != null) {
            switchMaterial2.setOnCheckedChangeListener(new bv(this, i4));
        }
        RadioGroup radioGroup = this.c1;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i13) {
                    int i14 = i4;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i14) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i13 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i13 != R.id.rbComboFilterPorter) {
                                            str = i13 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i13 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i15 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i13 == R.id.rbPorterSafe ? "safe" : i13 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i16 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i13 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i13 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i13 != R.id.rbCombo) {
                                        str2 = i13 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i13 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i13 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i13 != -1) {
                                mainActivity.w1(i13 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        Button button5 = this.B2;
        if (button5 != null) {
            th0.m(this, 11, button5);
        }
        Button button6 = this.C2;
        int i13 = 12;
        if (button6 != null) {
            th0.m(this, 12, button6);
        }
        Button button7 = this.D2;
        if (button7 != null) {
            th0.m(this, 13, button7);
        }
        Button button8 = this.E2;
        if (button8 != null) {
            th0.m(this, 15, button8);
        }
        Button button9 = this.G2;
        if (button9 != null) {
            th0.m(this, 16, button9);
        }
        Button button10 = this.H2;
        if (button10 != null) {
            th0.m(this, 17, button10);
        }
        Button button11 = this.I2;
        if (button11 != null) {
            th0.m(this, 18, button11);
        }
        Button button12 = this.J2;
        if (button12 != null) {
            th0.m(this, 19, button12);
        }
        View view = this.r2;
        if (view != null) {
            view.setOnClickListener(new rw(this, 20));
        }
        View view2 = this.s2;
        if (view2 != null) {
            view2.setOnClickListener(new rw(this, 21));
        }
        View view3 = this.t2;
        if (view3 != null) {
            view3.setOnClickListener(new rw(this, 22));
        }
        View view4 = this.u2;
        if (view4 != null) {
            view4.setOnClickListener(new rw(this, 23));
        }
        View viewFindViewById2 = findViewById(R.id.btnPlanTabSingle);
        View viewFindViewById3 = findViewById(R.id.btnPlanTabCombo);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new rw(this, 24));
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(new rw(this, 26));
        }
        Button button13 = this.O2;
        if (button13 != null) {
            th0.m(this, 27, button13);
        }
        Button button14 = this.P2;
        if (button14 != null) {
            th0.m(this, 28, button14);
        }
        Button button15 = this.F2;
        if (button15 != null) {
            th0.m(this, 29, button15);
        }
        TextView textView5 = this.l0;
        if (textView5 != null) {
            textView5.setOnClickListener(new dv(this, i4));
        }
        TextView textView6 = this.m0;
        if (textView6 != null) {
            textView6.setOnClickListener(new dv(this, i3));
        }
        TextView textView7 = this.n0;
        int i14 = 2;
        if (textView7 != null) {
            textView7.setOnClickListener(new dv(this, i14));
        }
        TextView textView8 = this.o0;
        final int i15 = 3;
        if (textView8 != null) {
            textView8.setOnClickListener(new dv(this, i15));
        }
        Button button16 = this.K2;
        if (button16 != null) {
            button16.setOnClickListener(new dv(this, 4));
        }
        Button button17 = this.L2;
        if (button17 != null) {
            button17.setOnClickListener(new dv(this, i5));
        }
        Button button18 = this.M2;
        if (button18 != null) {
            button18.setOnClickListener(new dv(this, i11));
        }
        Button button19 = this.N2;
        if (button19 != null) {
            button19.setOnClickListener(new dv(this, i8));
        }
        if (this.Q2 != null) {
            this.Q2.setChecked(this.J.getBoolean("darkMode", false));
            this.Q2.setOnCheckedChangeListener(new bv(this, i3));
        }
        View viewFindViewById4 = findViewById(R.id.btnUberOcrPrivacy);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(8);
        }
        runOnUiThread(new qv(this, i8));
        Button button20 = this.S2;
        if (button20 != null) {
            button20.setOnClickListener(new dv(this, i12));
        }
        if (this.Z2 != null) {
            n2(v50.p(this));
            this.Z2.setOnCheckedChangeListener(new bv(this, i14));
        }
        this.a3 = (SwitchMaterial) findViewById(R.id.switchSchedule);
        this.b3 = (SwitchMaterial) findViewById(R.id.switchIncludeBonus);
        this.c3 = (SwitchMaterial) findViewById(R.id.switchVoiceMode);
        this.d3 = (SwitchMaterial) findViewById(R.id.switchVoiceMiss);
        this.b1 = (RadioGroup) findViewById(R.id.rgFilterMode);
        this.h3 = (EditText) findViewById(R.id.etScheduleStart);
        this.i3 = (EditText) findViewById(R.id.etScheduleEnd);
        this.j3 = (EditText) findViewById(R.id.etDropKeywords);
        this.e3 = (SwitchMaterial) findViewById(R.id.switchDropArea);
        this.f3 = (Button) findViewById(R.id.btnDropAreaGoHome);
        this.k3 = (TextView) findViewById(R.id.tvDailyEarnings);
        this.l3 = (TextView) findViewById(R.id.tvDailyEarningsLabel);
        this.m3 = (TextView) findViewById(R.id.tvDailyEarningsSub);
        this.n3 = (TextView) findViewById(R.id.tvScheduleStatus);
        Button button21 = (Button) findViewById(R.id.btnSaveSchedule);
        Button button22 = (Button) findViewById(R.id.btnSaveKeywords);
        C();
        P1();
        I1();
        J1(R.id.speedHeader, R.id.speedContent, R.id.speedChevron, "ui_speed_expanded");
        J1(R.id.scheduleHeader, R.id.scheduleContent, R.id.scheduleChevron, "ui_schedule_expanded");
        K1();
        M1();
        L1();
        N1();
        SwitchMaterial switchMaterial3 = this.a3;
        if (switchMaterial3 != null) {
            switchMaterial3.setChecked(this.J.getBoolean(K("scheduleEnabled"), this.J.getBoolean("scheduleEnabled", false)));
            E0();
            p1();
            this.a3.setOnCheckedChangeListener(new bv(this, i15));
        }
        SwitchMaterial switchMaterial4 = this.e3;
        if (switchMaterial4 != null) {
            switchMaterial4.setChecked(this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false)));
            this.e3.setOnCheckedChangeListener(new bv(this, 4));
        }
        Button button23 = this.f3;
        if (button23 != null) {
            button23.setOnClickListener(new dv(this, 10));
            Button button24 = this.f3;
            if (button24 != null && (switchMaterial = this.e3) != null) {
                button24.setText(switchMaterial.isChecked() ? "Drop Filter ON — tap to disable" : "Use Drop Filter");
            }
        }
        SwitchMaterial switchMaterial5 = this.b3;
        if (switchMaterial5 != null) {
            switchMaterial5.setChecked(this.J.getBoolean(K("includeBonusInFare"), this.J.getBoolean("includeBonusInFare", true)));
            this.b3.setOnCheckedChangeListener(new bv(this, i5));
        }
        SwitchMaterial switchMaterial6 = this.c3;
        if (switchMaterial6 != null) {
            switchMaterial6.setChecked(this.J.getBoolean("voiceTtsMode", false));
            this.c3.setOnCheckedChangeListener(new bv(this, 6));
        }
        SwitchMaterial switchMaterial7 = this.d3;
        if (switchMaterial7 != null) {
            switchMaterial7.setChecked(this.J.getBoolean("voiceMissAlert", false));
            this.d3.setOnCheckedChangeListener(new bv(this, i11));
        }
        SwitchMaterial switchMaterial8 = (SwitchMaterial) findViewById(R.id.switchAcceptedPopup);
        if (switchMaterial8 != null) {
            switchMaterial8.setChecked(this.J.getBoolean("popupEnabled", true));
            switchMaterial8.setOnCheckedChangeListener(new bv(this, i8));
        }
        SwitchMaterial switchMaterial9 = (SwitchMaterial) findViewById(R.id.switchAcceptedNotif);
        if (switchMaterial9 != null) {
            switchMaterial9.setChecked(this.J.getBoolean("rideNotifEnabled", true));
            switchMaterial9.setOnCheckedChangeListener(new bv(this, i12));
        }
        RadioGroup radioGroup2 = (RadioGroup) findViewById(R.id.rgVoiceLang);
        if (radioGroup2 != null) {
            radioGroup2.check("en".equals(this.J.getString("voiceTtsLang", "hi")) ? R.id.rbVoiceEnglish : R.id.rbVoiceHindi);
            radioGroup2.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup3, int i16) {
                    int i17 = i3;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i17) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i16 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i16 != R.id.rbComboFilterPorter) {
                                            str = i16 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i16 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i18 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i16 == R.id.rbPorterSafe ? "safe" : i16 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i19 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i16 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i16 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i16 != R.id.rbCombo) {
                                        str2 = i16 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i16 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i16 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i16 != -1) {
                                mainActivity.w1(i16 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        Button button25 = (Button) findViewById(R.id.btnVoiceTest);
        if (button25 != null) {
            button25.setOnClickListener(new dv(this, i13));
        }
        RadioGroup radioGroup3 = (RadioGroup) findViewById(R.id.rgPorterMode);
        if (radioGroup3 != null) {
            String string = this.J.getString("porterAcceptMode", "aggressive");
            if ("safe".equals(string)) {
                i = R.id.rbPorterSafe;
            } else {
                i = "aggressive".equals(string) ? R.id.rbPorterAggressive : R.id.rbPorterFast;
            }
            radioGroup3.check(i);
            final int i16 = 2;
            radioGroup3.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup4, int i17) {
                    int i18 = i16;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i18) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i17 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i17 != R.id.rbComboFilterPorter) {
                                            str = i17 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i17 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i19 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i17 == R.id.rbPorterSafe ? "safe" : i17 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i110 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i17 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i17 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i17 != R.id.rbCombo) {
                                        str2 = i17 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i17 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i17 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i17 != -1) {
                                mainActivity.w1(i17 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        RadioGroup radioGroup4 = this.b1;
        if (radioGroup4 != null) {
            radioGroup4.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup5, int i17) {
                    int i18 = i15;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i18) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i17 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i17 != R.id.rbComboFilterPorter) {
                                            str = i17 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i17 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i19 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i17 == R.id.rbPorterSafe ? "safe" : i17 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i110 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i17 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i17 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i17 != R.id.rbCombo) {
                                        str2 = i17 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i17 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i17 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i17 != -1) {
                                mainActivity.w1(i17 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        if (button21 != null) {
            button21.setOnClickListener(new dv(this, 13));
        }
        if (button22 != null) {
            button22.setOnClickListener(new dv(this, 14));
        }
        this.V0.setOnCheckedChangeListener(new bv(this, 10));
        final int i17 = 4;
        this.Y0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup5, int i18) {
                int i19 = i17;
                String str = "porter";
                String str2 = "combo";
                MainActivity mainActivity = this.b;
                switch (i19) {
                    case 0:
                        if (!mainActivity.q3) {
                            if (mainActivity.y0()) {
                                if (mainActivity.x3 || mainActivity.y3) {
                                    Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                } else {
                                    if (i18 == R.id.rbComboFilterOla) {
                                        str = "ola";
                                    } else if (i18 != R.id.rbComboFilterPorter) {
                                        str = i18 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                    }
                                    if (mainActivity.w(str)) {
                                        mainActivity.R();
                                        mainActivity.S();
                                        mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                        mainActivity.D0();
                                        mainActivity.E0();
                                        mainActivity.h1();
                                        mainActivity.n1();
                                        mainActivity.v2();
                                        mainActivity.C2();
                                    } else {
                                        mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                    }
                                }
                            }
                            mainActivity.i1();
                            break;
                        }
                        break;
                    case 1:
                        mainActivity.J.edit().putString("voiceTtsLang", i18 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                        break;
                    case 2:
                        int i110 = MainActivity.Q3;
                        mainActivity.getClass();
                        mainActivity.J.edit().putString("porterAcceptMode", i18 == R.id.rbPorterSafe ? "safe" : i18 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                        break;
                    case LinkWire.F_EXIT /* 3 */:
                        int i111 = MainActivity.Q3;
                        mainActivity.u2();
                        if (!mainActivity.r3) {
                            if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                mainActivity.Y1();
                                mainActivity.D0();
                            } else {
                                String strX1 = mainActivity.x1();
                                mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                mainActivity.v2();
                                mainActivity.l2();
                            }
                            break;
                        }
                        break;
                    case LinkWire.F_ERROR /* 4 */:
                        if (!mainActivity.p3 && i18 != -1) {
                            if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                mainActivity.Y1();
                                mainActivity.o2();
                            } else {
                                if (i18 == R.id.rbOla) {
                                    str2 = "ola";
                                } else if (i18 != R.id.rbCombo) {
                                    str2 = i18 == R.id.rbUber ? "uber" : "rapido";
                                }
                                if (!mainActivity.x0(str2)) {
                                    mainActivity.S1(str2);
                                    mainActivity.G1(mainActivity.f0());
                                } else {
                                    mainActivity.G1(str2);
                                }
                            }
                            break;
                        }
                        break;
                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                        if (!mainActivity.p3) {
                            if (i18 == R.id.rbPlanOla) {
                                str = "ola";
                            } else if (i18 != R.id.rbPlanPorter) {
                                str = "rapido";
                            }
                            mainActivity.w1(str, true);
                            break;
                        }
                        break;
                    default:
                        if (!mainActivity.p3 && i18 != -1) {
                            mainActivity.w1(i18 != R.id.rbPlanCombo ? "uber" : "combo", true);
                            break;
                        }
                        break;
                }
            }
        });
        if (this.W0 != null) {
            n1();
            this.W0.setOnCheckedChangeListener(new bv(this, 11));
        }
        RadioGroup radioGroup5 = this.Z0;
        if (radioGroup5 != null) {
            radioGroup5.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup6, int i18) {
                    int i19 = i5;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i19) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i18 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i18 != R.id.rbComboFilterPorter) {
                                            str = i18 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i18 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i110 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i18 == R.id.rbPorterSafe ? "safe" : i18 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i111 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i18 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i18 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i18 != R.id.rbCombo) {
                                        str2 = i18 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i18 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i18 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i18 != -1) {
                                mainActivity.w1(i18 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        RadioGroup radioGroup6 = this.a1;
        if (radioGroup6 != null) {
            final int i18 = 6;
            radioGroup6.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(this) { // from class: x.cv
                public final /* synthetic */ MainActivity b;

                {
                    this.b = this;
                }

                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup7, int i19) {
                    int i110 = i18;
                    String str = "porter";
                    String str2 = "combo";
                    MainActivity mainActivity = this.b;
                    switch (i110) {
                        case 0:
                            if (!mainActivity.q3) {
                                if (mainActivity.y0()) {
                                    if (mainActivity.x3 || mainActivity.y3) {
                                        Toast.makeText(mainActivity, "Save current filters before switching panel", 0).show();
                                    } else {
                                        if (i19 == R.id.rbComboFilterOla) {
                                            str = "ola";
                                        } else if (i19 != R.id.rbComboFilterPorter) {
                                            str = i19 == R.id.rbComboFilterUber ? "uber" : "rapido";
                                        }
                                        if (mainActivity.w(str)) {
                                            mainActivity.R();
                                            mainActivity.S();
                                            mainActivity.J.edit().putString("comboFilterEditCategory", str).apply();
                                            mainActivity.D0();
                                            mainActivity.E0();
                                            mainActivity.h1();
                                            mainActivity.n1();
                                            mainActivity.v2();
                                            mainActivity.C2();
                                        } else {
                                            mainActivity.J.edit().putString("comboFilterEditCategory", mainActivity.k0()).apply();
                                        }
                                    }
                                }
                                mainActivity.i1();
                                break;
                            }
                            break;
                        case 1:
                            mainActivity.J.edit().putString("voiceTtsLang", i19 == R.id.rbVoiceEnglish ? "en" : "hi").apply();
                            break;
                        case 2:
                            int i111 = MainActivity.Q3;
                            mainActivity.getClass();
                            mainActivity.J.edit().putString("porterAcceptMode", i19 == R.id.rbPorterSafe ? "safe" : i19 == R.id.rbPorterAggressive ? "aggressive" : "fast").apply();
                            break;
                        case LinkWire.F_EXIT /* 3 */:
                            int i112 = MainActivity.Q3;
                            mainActivity.u2();
                            if (!mainActivity.r3) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.D0();
                                } else {
                                    String strX1 = mainActivity.x1();
                                    mainActivity.J.edit().putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                                    mainActivity.v2();
                                    mainActivity.l2();
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_ERROR /* 4 */:
                            if (!mainActivity.p3 && i19 != -1) {
                                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                                    mainActivity.Y1();
                                    mainActivity.o2();
                                } else {
                                    if (i19 == R.id.rbOla) {
                                        str2 = "ola";
                                    } else if (i19 != R.id.rbCombo) {
                                        str2 = i19 == R.id.rbUber ? "uber" : "rapido";
                                    }
                                    if (!mainActivity.x0(str2)) {
                                        mainActivity.S1(str2);
                                        mainActivity.G1(mainActivity.f0());
                                    } else {
                                        mainActivity.G1(str2);
                                    }
                                }
                                break;
                            }
                            break;
                        case LinkWire.F_STDIN_CLOSE /* 5 */:
                            if (!mainActivity.p3) {
                                if (i19 == R.id.rbPlanOla) {
                                    str = "ola";
                                } else if (i19 != R.id.rbPlanPorter) {
                                    str = "rapido";
                                }
                                mainActivity.w1(str, true);
                                break;
                            }
                            break;
                        default:
                            if (!mainActivity.p3 && i19 != -1) {
                                mainActivity.w1(i19 != R.id.rbPlanCombo ? "uber" : "combo", true);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        d2();
        bv bvVar = new bv(this, i13);
        CheckBox checkBox = this.w2;
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(bvVar);
        }
        CheckBox checkBox2 = this.x2;
        if (checkBox2 != null) {
            checkBox2.setOnCheckedChangeListener(bvVar);
        }
        CheckBox checkBox3 = this.y2;
        if (checkBox3 != null) {
            checkBox3.setOnCheckedChangeListener(bvVar);
        }
        CheckBox checkBox4 = this.z2;
        if (checkBox4 != null) {
            checkBox4.setOnCheckedChangeListener(bvVar);
        }
        D(R.id.comboRowRapido, this.w2);
        D(R.id.comboRowOla, this.x2);
        D(R.id.comboRowPorter, this.y2);
        D(R.id.comboRowUber, this.z2);
        l1();
    }

    public final void E0() {
        if (this.y3 || s0(this.h3) || s0(this.i3) || s0(this.j3)) {
            return;
        }
        this.w3 = true;
        try {
            EditText editText = this.h3;
            if (editText != null) {
                editText.setText(q0("scheduleStart", "06:00"));
            }
            EditText editText2 = this.i3;
            if (editText2 != null) {
                editText2.setText(q0("scheduleEnd", "23:00"));
            }
            SwitchMaterial switchMaterial = this.e3;
            if (switchMaterial != null) {
                switchMaterial.setChecked(this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false)));
            }
            EditText editText3 = this.j3;
            if (editText3 != null) {
                editText3.setText(q0("dropKeywords", ""));
            }
            r1();
            SwitchMaterial switchMaterial2 = (SwitchMaterial) findViewById(R.id.switchGoHome);
            if (switchMaterial2 != null) {
                this.O3 = true;
                switchMaterial2.setChecked(this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false)));
                this.O3 = false;
            }
            w2();
        } finally {
            this.w3 = false;
        }
    }

    public final void E1(boolean z) {
        SwitchMaterial switchMaterial = this.V0;
        if (switchMaterial != null) {
            switchMaterial.setEnabled(z);
        }
        RadioGroup radioGroup = this.Y0;
        if (radioGroup != null) {
            C1(radioGroup, z);
        }
        RadioGroup radioGroup2 = this.b1;
        if (radioGroup2 != null) {
            C1(radioGroup2, z);
        }
        Button button = this.f1;
        if (button != null) {
            button.setEnabled(z);
        }
        Button button2 = this.g1;
        if (button2 != null) {
            button2.setEnabled(z);
        }
        SwitchMaterial switchMaterial2 = this.b3;
        if (switchMaterial2 != null) {
            switchMaterial2.setEnabled(z);
        }
        SwitchMaterial switchMaterial3 = this.a3;
        if (switchMaterial3 != null) {
            switchMaterial3.setEnabled(z);
        }
        EditText editText = this.j1;
        if (editText != null) {
            editText.setEnabled(z);
        }
        EditText editText2 = this.k1;
        if (editText2 != null) {
            editText2.setEnabled(z);
        }
        SeekBar seekBar = this.l1;
        if (seekBar != null) {
            seekBar.setEnabled(z);
        }
        SeekBar seekBar2 = this.m1;
        if (seekBar2 != null) {
            seekBar2.setEnabled(z);
        }
        EditText editText3 = this.h3;
        if (editText3 != null) {
            editText3.setEnabled(z);
        }
        EditText editText4 = this.i3;
        if (editText4 != null) {
            editText4.setEnabled(z);
        }
        View viewFindViewById = findViewById(R.id.btnSaveSchedule);
        if (viewFindViewById != null) {
            viewFindViewById.setEnabled(z);
        }
        EditText editText5 = this.j3;
        if (editText5 != null) {
            editText5.setEnabled(z);
        }
        View viewFindViewById2 = findViewById(R.id.btnSaveKeywords);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setEnabled(z);
        }
    }

    public final void E2(boolean z) {
        boolean z2 = z && RideAutoAcceptService.t2(this, this.J);
        if (z && !z2 && t0()) {
            this.L0.setText("Checking plan…");
            this.L0.setTextColor(getColor(R.color.colorPremiumText));
        } else {
            this.L0.setText(z2 ? "⚡ Active - Monitoring" : "⏸ Paused");
            this.L0.setTextColor(getColor(z2 ? R.color.colorGreen : R.color.colorRed));
        }
    }

    public final LinearLayout F(String str, String str2, String str3) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a0(14), a0(12), a0(14), a0(14));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#141A3C"));
        gradientDrawable.setCornerRadius(a0(16));
        gradientDrawable.setStroke(a0(1), Color.parseColor("#33" + str3.substring(1)));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(Color.parseColor(str3));
        textView.setTextSize(12.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setPadding(0, 0, 0, a0(6));
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText(str2);
        textView2.setTextColor(Color.parseColor("#E3E8FF"));
        textView2.setTextSize(14.0f);
        textView2.setLineSpacing(a0(3), 1.0f);
        linearLayout.addView(textView2);
        return linearLayout;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00e6 A[SYNTHETIC] */
    public final void F0(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", str);
        } catch (Exception unused) {
        }
        String[] strArr = {"rapido", "ola", "porter", "uber"};
        for (int i = 0; i < 4; i++) {
            String str2 = strArr[i];
            HttpURLConnection httpURLConnectionA = null;
            try {
                httpURLConnectionA = bg0.a(this, new URL("https://api.fastclicker.online/api/fc/offers/apply"));
                httpURLConnectionA.setRequestMethod("POST");
                httpURLConnectionA.setDoOutput(true);
                httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                httpURLConnectionA.setConnectTimeout(5000);
                httpURLConnectionA.setReadTimeout(5000);
                JSONObject jSONObjectPut = new JSONObject().put("code", str).put("planType", "monthly").put("category", str2).put("userId", this.J.getString("userId", "")).put("deviceId", o6.M(this));
                OutputStream outputStream = httpURLConnectionA.getOutputStream();
                try {
                    String string = jSONObjectPut.toString();
                    Charset charset = StandardCharsets.UTF_8;
                    outputStream.write(string.getBytes(charset));
                    outputStream.close();
                    if (httpURLConnectionA.getResponseCode() == 200) {
                        StringBuilder sb = new StringBuilder();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getInputStream(), charset));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null || sb.length() >= 65536) {
                                    break;
                                } else {
                                    sb.append(line);
                                }
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                            if (httpURLConnectionA != null) {
                            }
                        }
                        bufferedReader.close();
                        jSONObject.put(str2, new JSONObject(sb.toString()));
                    }
                    httpURLConnectionA.disconnect();
                } catch (Throwable th3) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Exception unused2) {
                if (httpURLConnectionA != null) {
                }
            } catch (Throwable th5) {
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                throw th5;
            }
        }
        if (str.equals(this.J.getString("selectedOfferCode", ""))) {
            this.J.edit().putString("singleOfferQuotes", jSONObject.toString()).apply();
            runOnUiThread(new qv(this, 17));
        }
    }

    public final void F1(SeekBar seekBar, int i) {
        if (seekBar == null) {
            return;
        }
        seekBar.setProgressTintList(ColorStateList.valueOf(i));
        seekBar.setThumbTintList(ColorStateList.valueOf(i));
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(getColor(R.color.colorSliderTrackBg)));
        seekBar.setSecondaryProgressTintList(ColorStateList.valueOf(getColor(R.color.colorPremiumAccent)));
    }

    public final void F2(boolean z) {
        try {
            Vibrator vibrator = (Vibrator) getSystemService("vibrator");
            if (vibrator != null && vibrator.hasVibrator()) {
                long[] jArr = z ? new long[]{0, 70, 60, 130} : new long[]{0, 180};
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                } else {
                    vibrator.vibrate(jArr, -1);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void G(final String str, final boolean z) {
        final String string = this.J.getString("userId", "");
        if (string.isEmpty()) {
            Toast.makeText(this, "Please login first", 0).show();
            return;
        }
        if (z) {
            if (!q2()) {
                Toast.makeText(this, "₹50 Combo trial is only for new users in the first 24 hours, when it is switched on.", 1).show();
                l1();
                return;
            }
        } else if (!A0(str)) {
            Toast.makeText(this, "This plan is not enabled for your account.", 1).show();
            l1();
            return;
        }
        final String string2 = z ? "combo" : this.J.getString("purchaseCategory", "rapido");
        final ArrayList arrayList = z ? new ArrayList(Arrays.asList("rapido", "ola")) : z1();
        if ("combo".equals(string2) && arrayList.size() < 2) {
            Toast.makeText(this, "Pick at least 2 platforms for your combo.", 1).show();
            return;
        }
        int iY0 = z ? 50 : Y0(string2, str);
        if ("monthly".equals(str) && U().equals(this.J.getString("offerQuoteSignature", ""))) {
            iY0 = this.J.getInt("offerFinalPrice", iY0);
        }
        final int i = iY0;
        final String str2 = d1(string2) + " • " + str;
        Toast.makeText(this, "🔐 Opening secure payment...", 0).show();
        new Thread(new Runnable() { // from class: x.yv
            @Override // java.lang.Runnable
            public final void run() {
                String strQ;
                String str3 = string2;
                String str4 = string;
                String str5 = str;
                ArrayList arrayList2 = arrayList;
                int i2 = MainActivity.Q3;
                MainActivity mainActivity = this.f;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api/fc/payments/razorpay/order"));
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                    String strL = oo0.L(mainActivity);
                    if (!strL.isEmpty()) {
                        httpURLConnectionA.setRequestProperty("x-session-token", strL);
                    }
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setConnectTimeout(10000);
                    httpURLConnectionA.setReadTimeout(15000);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("userId", str4);
                    jSONObject.put("deviceId", o6.M(mainActivity));
                    jSONObject.put("type", str5);
                    if (z) {
                        jSONObject.put("trial", true);
                    }
                    jSONObject.put("category", str3);
                    if ("combo".equals(str3)) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            jSONArray.put((String) it.next());
                        }
                        jSONObject.put("platforms", jSONArray);
                    }
                    String upperCase = mainActivity.U().equals(mainActivity.J.getString("offerQuoteSignature", "")) ? mainActivity.J.getString("selectedOfferCode", "").trim().toUpperCase(Locale.US) : "";
                    if (!upperCase.isEmpty()) {
                        jSONObject.put("offerCode", upperCase);
                    }
                    String string3 = jSONObject.toString();
                    OutputStream outputStream = httpURLConnectionA.getOutputStream();
                    Charset charset = StandardCharsets.UTF_8;
                    outputStream.write(string3.getBytes(charset));
                    outputStream.close();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream(), charset));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb.append(line);
                        }
                    }
                    bufferedReader.close();
                    if (httpURLConnectionA.getResponseCode() >= 400) {
                        throw new Exception(sb.toString());
                    }
                    JSONObject jSONObject2 = new JSONObject(sb.toString());
                    String strOptString = jSONObject2.optString("checkoutUrl", "");
                    String strOptString2 = jSONObject2.optString("orderId", "");
                    if (strOptString.isEmpty()) {
                        throw new Exception("Checkout URL missing");
                    }
                    mainActivity.N3 = 0;
                    if (!strOptString2.isEmpty()) {
                        mainActivity.J.edit().putString("pendingCashfreeOrderId", strOptString2).putLong("pendingCashfreeStartedAt", System.currentTimeMillis()).apply();
                    }
                    mainActivity.runOnUiThread(new jv(mainActivity, strOptString, 5));
                } catch (Exception e) {
                    String message = e.getMessage() == null ? "" : e.getMessage();
                    if (message.trim().isEmpty()) {
                        strQ = "Payment could not open. Try again.";
                    } else {
                        try {
                            String strOptString3 = new JSONObject(message).optString("error", "");
                            if (strOptString3.isEmpty()) {
                                if (message.length() > 90) {
                                    message = message.substring(0, 90) + "...";
                                }
                                strQ = th0.q("Payment failed: ", message);
                            } else {
                                strQ = "Payment failed: ".concat(strOptString3);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    mainActivity.runOnUiThread(new gd0(i, mainActivity, str2, strQ));
                }
            }
        }).start();
    }

    public final boolean G0() {
        return (KeepaliveReceiver.a(this) && w0() && z0() && Settings.canDrawOverlays(this) && this.J.getBoolean("wizardDone", false)) ? false : true;
    }

    public final void G1(String str) {
        if (!"ola".equals(str) && !"combo".equals(str) && !"porter".equals(str) && !"uber".equals(str)) {
            str = "rapido";
        }
        if (RideAutoAcceptService.t2(this, this.J) && !x0(str)) {
            str = f0();
        }
        this.J.getString("category", "rapido");
        this.J.edit().putString("category", str).apply();
        this.x3 = false;
        this.y3 = false;
        R();
        S();
        o2();
        p2();
        View view = this.z1;
        if (view != null && view.getVisibility() == 0) {
            i1();
            D0();
            E0();
            h1();
            n1();
            v2();
            C2();
        }
        View view2 = this.y1;
        if (view2 != null && view2.getVisibility() == 0) {
            l1();
        }
        View view3 = this.A1;
        if (view3 == null || view3.getVisibility() != 0) {
            return;
        }
        A2();
    }

    public final void G2(EditText editText, Runnable runnable) {
        if (editText == null) {
            return;
        }
        editText.addTextChangedListener(new vw(this, runnable));
    }

    public final void H(String str) {
        w1(str, !str.equals(this.J.getString("purchaseCategory", "rapido")));
        G(y1(), false);
    }

    public final void H1(String str, String str2, boolean z) {
        TextView textView = this.v0;
        if (!z) {
            str = str2;
        }
        textView.setText(str);
        this.v0.setTextColor(getColor(z ? R.color.colorGreen : R.color.colorAmber));
        Object parent = this.v0.getParent();
        if (parent instanceof View) {
            ((View) parent).setBackgroundResource(z ? R.drawable.badge_active_bg : R.drawable.badge_pending_bg);
        }
    }

    public final boolean I() {
        return (o6.E(this.J) || va0.i == null || !oo0.c1(this, this.J)) ? false : true;
    }

    public final void I1() {
        SwitchMaterial switchMaterial = (SwitchMaterial) findViewById(R.id.switchAreaBlock);
        View viewFindViewById = findViewById(R.id.cardAreaBlock);
        if (switchMaterial != null) {
            switchMaterial.setChecked(this.J.getBoolean("areaBlockEnabled", false));
            switchMaterial.setOnCheckedChangeListener(new bv(this, 14));
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new dv(this, 22));
        }
        r2();
    }

    public final TextView J0(String str, float f, int i, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    public final void J1(int i, int i2, int i3, String str) {
        View viewFindViewById = findViewById(i);
        View viewFindViewById2 = findViewById(i2);
        View viewFindViewById3 = findViewById(i3);
        if (viewFindViewById == null || viewFindViewById2 == null) {
            return;
        }
        boolean z = this.J.getBoolean(str, false);
        viewFindViewById2.setVisibility(z ? 0 : 8);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setRotation(z ? 180.0f : 0.0f);
        }
        viewFindViewById.setOnClickListener(new vv(this, viewFindViewById2, viewFindViewById3, str));
    }

    public final String K(String str) {
        return str + "." + h0();
    }

    public final void K0() {
        startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456));
        Toast.makeText(this, "Find FastClicker and turn it ON", 1).show();
    }

    public final void K1() {
        EditText editText = (EditText) findViewById(R.id.etDropAddInput);
        View viewFindViewById = findViewById(R.id.btnDropAddKeyword);
        c4 c4Var = new c4(this, 13, editText);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new r7(1, c4Var));
        }
        if (editText != null) {
            editText.setOnEditorActionListener(new mv(0, c4Var));
        }
        r1();
    }

    public final void L() {
        int i = 1;
        if (!this.I3 && y10.j()) {
            this.I3 = true;
            new Thread(new pw(this, 14), "fc-grant-now").start();
            y10.s(getPackageName(), true);
            for (int i2 = 1; i2 <= 45; i2++) {
                this.K.postDelayed(new pw(this, 15), ((long) i2) * 1000);
            }
        }
        int i3 = this.I;
        int i4 = 0;
        if (i3 == 0) {
            if (KeepaliveReceiver.a(this)) {
                H1("✓  Accessibility is on", "", true);
                this.w0.setText("✓  Done");
                this.x0.setEnabled(false);
                this.K.postDelayed(new pw(this, i4), 200L);
                return;
            }
            H1("", "Still off  •  turn it on to continue", false);
            this.v0.setTextColor(getColor(R.color.colorRed));
            Object parent = this.v0.getParent();
            if (parent instanceof View) {
                ((View) parent).setBackgroundResource(R.drawable.badge_inactive_bg);
                return;
            }
            return;
        }
        if (i3 != 1) {
            i = 2;
            if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                if (Settings.canDrawOverlays(this)) {
                    j0();
                    return;
                }
            } else if (z0()) {
                this.I = 3;
            }
            t1(3);
            return;
        }
        if (w0()) {
            H1("✓  Battery is unrestricted", "", true);
            this.w0.setText("✓  Done");
            this.x0.setEnabled(false);
            this.K.postDelayed(new pw(this, i), 200L);
            return;
        }
        t1(i);
    }

    public final void L0() {
        try {
            startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", Uri.parse("package:" + getPackageName())));
        } catch (Exception unused) {
            startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
        }
    }

    public final void L1() {
        View viewFindViewById = findViewById(android.R.id.content);
        SwitchMaterial switchMaterial = (SwitchMaterial) viewFindViewById.findViewWithTag("fastModeSwitch");
        View viewFindViewWithTag = viewFindViewById.findViewWithTag("fastModeCard");
        TextView textView = (TextView) viewFindViewById.findViewWithTag("fastModeStatus");
        View viewFindViewWithTag2 = viewFindViewById.findViewWithTag("fastModeAlertPanel");
        View viewFindViewWithTag3 = viewFindViewById.findViewWithTag("fastModeExit");
        if (switchMaterial == null) {
            return;
        }
        int i = 1;
        final boolean[] zArr = {false};
        final ov ovVar = new ov(this, switchMaterial, viewFindViewWithTag, zArr, textView, viewFindViewWithTag2, 1);
        switchMaterial.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: x.uv
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Runnable runnable = ovVar;
                int i2 = MainActivity.Q3;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                if (RideAutoAcceptService.s1(mainActivity.J)) {
                    if (z) {
                        if (RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                            mainActivity.T1("⚡", "Fast Mode", "#A78BFA", "Fast Mode accepts rides faster by reading only the fields required by your active filters. Fare, Distance, Go to Home and Area Block will all keep working. Ride addresses, full ride details, detailed logs and premium ride-detail notifications will NOT be saved.", "Fast Mode ride ko zyada tezi se accept karega. Fare, Distance, Go to Home aur Area Block sab filters pehle ki tarah kaam karenge. Pickup/drop address, poori ride details, detailed log aur premium ride-detail notification save NAHI honge.", new c4(mainActivity, 16, runnable), runnable);
                            return;
                        }
                        zArr2[0] = true;
                        compoundButton.setChecked(false);
                        zArr2[0] = false;
                        mainActivity.Y1();
                        return;
                    }
                    mainActivity.J.edit().putBoolean("fastModeEnabled", false).apply();
                }
                runnable.run();
            }
        });
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setOnClickListener(new q7(i, switchMaterial));
        }
        if (viewFindViewWithTag3 != null) {
            viewFindViewWithTag3.setOnClickListener(new kv(1, this, ovVar));
        }
        ovVar.run();
    }

    public final void M(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.S >= TimeUnit.HOURS.toMillis(6L)) {
            if (!z) {
                this.S = jCurrentTimeMillis;
            }
            int i = 0;
            if (z) {
                Toast.makeText(this, "🔄 Checking for update...", 0).show();
            }
            new Thread(new iv(this, z, i)).start();
        }
    }

    public final void M0(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception unused) {
            Toast.makeText(this, "Unable to open link. Please try again.", 1).show();
        }
    }

    public final void M1() {
        SwitchMaterial switchMaterial = (SwitchMaterial) findViewById(R.id.switchGoHome);
        View viewFindViewById = findViewById(R.id.cardGoHome);
        if (switchMaterial != null) {
            switchMaterial.setChecked(this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false)));
            switchMaterial.setOnCheckedChangeListener(new bv(this, 15));
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new dv(this, 23));
        }
        w2();
    }

    public final void N(boolean z) {
        String string = this.J.getString("pendingCashfreeOrderId", "");
        String string2 = this.J.getString("userId", "");
        if (string.isEmpty() || string2.isEmpty()) {
            return;
        }
        long j = this.J.getLong("pendingCashfreeStartedAt", 0L);
        if (j > 0 && System.currentTimeMillis() - j > TimeUnit.HOURS.toMillis(2L)) {
            this.J.edit().remove("pendingCashfreeOrderId").remove("pendingCashfreeStartedAt").apply();
            return;
        }
        if (z) {
            Toast.makeText(this, "🔄 Verifying payment...", 0).show();
        }
        new Thread(new qw(this, string, string2, z)).start();
    }

    public final void N0() {
        try {
            try {
                startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + getPackageName())).addFlags(268435456));
                Toast.makeText(this, "Allow 'Display over other apps' for FastClicker", 1).show();
            } catch (Exception unused) {
                startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION").addFlags(268435456));
            }
        } catch (Exception unused2) {
            Toast.makeText(this, "Open Settings → Apps → FastClicker → Display over other apps", 1).show();
        }
    }

    public final void N1() {
        View viewFindViewById = findViewById(R.id.btnHealthFixAll);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new dv(this, 21));
        }
        x2();
    }

    public final void O() {
        SharedPreferences sharedPreferences = this.J;
        gm0 gm0Var = this.F;
        if (sharedPreferences == null || !sharedPreferences.getBoolean("loggedIn", false) || t0()) {
            gm0Var.a();
            return;
        }
        String string = this.J.getString("userId", "");
        String strM = o6.M(this);
        gv gvVar = new gv(this, string, 1);
        pw pwVar = new pw(this, 21);
        if (gm0Var.a || isFinishing() || !gvVar.getAsBoolean() || SystemClock.elapsedRealtime() - gm0Var.b < 30000) {
            return;
        }
        gm0Var.a = true;
        gm0Var.b = SystemClock.elapsedRealtime();
        new Thread(new ov((Object) gm0Var, (Activity) this, string, strM, gvVar, (Object) pwVar, 5), "fc-trial-status").start();
    }

    public final void O0() {
        try {
            startActivity(new Intent(this, (Class<?>) PowerLinkActivity.class));
        } catch (RuntimeException unused) {
        }
    }

    public final void O1() {
        LinearLayout linearLayout = this.F0;
        if (linearLayout == null) {
            return;
        }
        final float[] fArr = new float[1];
        final float[] fArr2 = new float[1];
        final float[] fArr3 = new float[1];
        final float[] fArr4 = new float[1];
        final boolean[] zArr = new boolean[1];
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: x.xv
            /* JADX WARN: Code duplicated, block: B:16:0x0077  */
            /* JADX WARN: Code duplicated, block: B:18:0x0095  */
            /* JADX WARN: Code duplicated, block: B:20:0x0099  */
            /* JADX WARN: Code duplicated, block: B:22:0x00a5  */
            /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
            /* JADX WARN: Code duplicated, block: B:26:0x00c5  */
            /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
            /* JADX WARN: Code duplicated, block: B:32:0x00dd  */
            /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
            /* JADX WARN: Code duplicated, block: B:35:0x00e5  */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                float rawX;
                float rawY;
                int iA0;
                int i;
                int i2 = MainActivity.Q3;
                MainActivity mainActivity = this.f;
                mainActivity.getClass();
                int actionMasked = motionEvent.getActionMasked();
                float[] fArr5 = fArr;
                float[] fArr6 = fArr2;
                float[] fArr7 = fArr3;
                float[] fArr8 = fArr4;
                boolean[] zArr2 = zArr;
                if (actionMasked == 0) {
                    view.animate().cancel();
                    fArr5[0] = motionEvent.getRawX();
                    fArr6[0] = motionEvent.getRawY();
                    fArr7[0] = view.getTranslationX();
                    fArr8[0] = view.getTranslationY();
                    zArr2[0] = false;
                } else if (actionMasked == 1) {
                    rawX = motionEvent.getRawX() - fArr5[0];
                    rawY = motionEvent.getRawY() - fArr6[0];
                    if (Math.abs(rawX) > mainActivity.a0(90)) {
                        if (rawX > 0.0f) {
                            i = mainActivity.getResources().getDisplayMetrics().widthPixels;
                        } else {
                            i = -mainActivity.getResources().getDisplayMetrics().widthPixels;
                        }
                        mainActivity.X(i, 0.0f);
                    } else if (Math.abs(rawY) > mainActivity.a0(170)) {
                        if (rawY > 0.0f) {
                            iA0 = mainActivity.a0(900);
                        } else {
                            iA0 = -mainActivity.a0(360);
                        }
                        mainActivity.X(0.0f, iA0);
                    } else if (zArr2[0]) {
                        view.animate().translationX(0.0f).translationY(0.0f).rotation(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(0.9f)).start();
                    } else {
                        mainActivity.W();
                    }
                } else if (actionMasked == 2) {
                    float rawX2 = motionEvent.getRawX() - fArr5[0];
                    float rawY2 = motionEvent.getRawY() - fArr6[0];
                    if (Math.abs(rawX2) > mainActivity.a0(5) || Math.abs(rawY2) > mainActivity.a0(5)) {
                        zArr2[0] = true;
                    }
                    view.setTranslationX(fArr7[0] + rawX2);
                    view.setTranslationY(fArr8[0] + rawY2);
                    view.setRotation(Math.max(-5.0f, Math.min(5.0f, rawX2 / 38.0f)));
                    view.setScaleX(0.995f);
                    view.setScaleY(0.995f);
                } else if (actionMasked == 3) {
                    rawX = motionEvent.getRawX() - fArr5[0];
                    rawY = motionEvent.getRawY() - fArr6[0];
                    if (Math.abs(rawX) > mainActivity.a0(90)) {
                        if (rawX > 0.0f) {
                            i = mainActivity.getResources().getDisplayMetrics().widthPixels;
                        } else {
                            i = -mainActivity.getResources().getDisplayMetrics().widthPixels;
                        }
                        mainActivity.X(i, 0.0f);
                    } else if (Math.abs(rawY) > mainActivity.a0(170)) {
                        if (rawY > 0.0f) {
                            iA0 = mainActivity.a0(900);
                        } else {
                            iA0 = -mainActivity.a0(360);
                        }
                        mainActivity.X(0.0f, iA0);
                    } else if (zArr2[0]) {
                        mainActivity.W();
                    } else {
                        view.animate().translationX(0.0f).translationY(0.0f).rotation(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(new OvershootInterpolator(0.9f)).start();
                    }
                }
                return true;
            }
        });
    }

    public final void P() {
        SharedPreferences sharedPreferences = this.J;
        if (sharedPreferences == null || !sharedPreferences.getBoolean("loggedIn", false)) {
            return;
        }
        String string = this.J.getString("userId", "");
        String strM = o6.M(this);
        gv gvVar = new gv(this, string, 0);
        hv hvVar = new hv(this, string);
        jr0 jr0Var = this.E;
        if (jr0Var.a || string.isEmpty() || isFinishing() || SystemClock.elapsedRealtime() - jr0Var.c < 60000) {
            return;
        }
        jr0Var.a = true;
        jr0Var.c = SystemClock.elapsedRealtime();
        new Thread(new ov((Object) jr0Var, (Activity) this, string, strM, gvVar, (Object) hvVar, 6), "fc-welcome-offer").start();
    }

    public final void P0() {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("tg://resolve?domain=fastclickerofficial")));
        } catch (Exception unused) {
            M0("https://t.me/fastclickerofficial");
        }
    }

    public final void P1() {
        if (this.T2 != null) {
            int iQ = oo0.q(this.J.getInt("rapidoClickControl", 9));
            this.T2.setMax(6);
            this.T2.setProgress(oo0.V0(iQ));
            D2(this.V2, iQ);
            this.T2.setOnSeekBarChangeListener(new tw(this, 0));
        }
        if (this.U2 != null) {
            int iQ2 = oo0.q(this.J.getInt("olaClickControl", 9));
            this.U2.setMax(6);
            this.U2.setProgress(oo0.V0(iQ2));
            D2(this.W2, iQ2);
            this.U2.setOnSeekBarChangeListener(new tw(this, 1));
        }
    }

    public final String Q1(String str) {
        return o6.F(str, this.J.getBoolean("comboSharedFilters", true), this.J.getString("planCategory", ""), this.J.getString("planPlatforms", ""), h0());
    }

    public final void R() {
        EditText editText = this.j1;
        if (editText != null) {
            editText.clearFocus();
        }
        EditText editText2 = this.k1;
        if (editText2 != null) {
            editText2.clearFocus();
        }
        SeekBar seekBar = this.l1;
        if (seekBar != null) {
            seekBar.clearFocus();
        }
        SeekBar seekBar2 = this.m1;
        if (seekBar2 != null) {
            seekBar2.clearFocus();
        }
    }

    public final void R1() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a0(20), a0(20), a0(20), a0(10));
        TextView textView = new TextView(this);
        textView.setText("📍 Blocked Areas");
        textView.setTextColor(getColor(R.color.colorOnSurface));
        textView.setTextSize(19.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("Rides whose pickup or drop matches any of these are never accepted.");
        textView2.setTextColor(getColor(R.color.colorOnSurfaceMuted));
        textView2.setTextSize(12.5f);
        textView2.setPadding(0, a0(4), 0, a0(14));
        linearLayout.addView(textView2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        EditText editText = new EditText(this);
        editText.setHint("Add area or address");
        editText.setBackgroundResource(R.drawable.input_bg);
        editText.setPadding(a0(14), a0(10), a0(14), a0(10));
        editText.setTextColor(getColor(R.color.colorOnSurface));
        editText.setHintTextColor(getColor(R.color.colorOnSurfaceMuted));
        editText.setTextSize(14.0f);
        editText.setMaxLines(1);
        editText.setInputType(8192);
        linearLayout2.addView(editText, new LinearLayout.LayoutParams(0, a0(48), 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("Add");
        textView3.setGravity(17);
        textView3.setTextColor(getColor(R.color.white));
        textView3.setTextSize(14.0f);
        textView3.setTypeface(typeface);
        textView3.setBackgroundResource(R.drawable.premium_button_bg);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a0(64), a0(48));
        layoutParams.leftMargin = a0(10);
        linearLayout2.addView(textView3, layoutParams);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        TextView textView4 = new TextView(this);
        textView4.setText("No blocked areas yet.");
        textView4.setTextColor(getColor(R.color.colorOnSurfaceMuted));
        textView4.setTextSize(12.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, a0(14), 0, a0(6));
        ScrollView scrollView = new ScrollView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a0(300));
        layoutParams2.topMargin = a0(12);
        scrollView.setLayoutParams(layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.addView(textView4);
        linearLayout4.addView(linearLayout3);
        scrollView.addView(linearLayout4);
        linearLayout.addView(scrollView);
        q1(linearLayout3, textView4, false);
        dw dwVar = new dw(this, editText, linearLayout3, textView4, scrollView, 1);
        textView3.setOnClickListener(new r7(6, dwVar));
        editText.setOnEditorActionListener(new mv(2, dwVar));
        w2 w2Var = new w2(this);
        Object obj = w2Var.h;
        ((s2) obj).l = linearLayout;
        s2 s2Var = (s2) obj;
        s2Var.f = "Done";
        s2Var.g = null;
        w2Var.d().show();
    }

    public final void S() {
        EditText editText = this.h3;
        if (editText != null) {
            editText.clearFocus();
        }
        EditText editText2 = this.i3;
        if (editText2 != null) {
            editText2.clearFocus();
        }
        EditText editText3 = this.j3;
        if (editText3 != null) {
            editText3.clearFocus();
        }
    }

    public final void S1(String str) {
        String strJ = J(vt.f(str));
        String strX = x();
        if (strJ.isEmpty()) {
            strJ = "Selected platform";
        }
        if (strX.isEmpty()) {
            strX = "No active plan";
        }
        Toast.makeText(this, "🔒 " + strJ + " locked. Current plan: " + strX, 1).show();
    }

    public final void T1(String str, String str2, String str3, String str4, String str5, final Runnable runnable, final Runnable runnable2) {
        int iA0 = a0(22);
        LinearLayout linearLayout = new LinearLayout(this);
        final int i = 1;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(iA0, iA0, iA0, iA0);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor("#0A1330"), Color.parseColor("#17123C")});
        gradientDrawable.setCornerRadius(a0(26));
        gradientDrawable.setStroke(a0(1), Color.parseColor("#55" + str3.substring(1)));
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(32.0f);
        textView.setGravity(17);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.parseColor("#22" + str3.substring(1)));
        gradientDrawable2.setStroke(a0(2), Color.parseColor("#66" + str3.substring(1)));
        textView.setBackground(gradientDrawable2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a0(68), a0(68));
        layoutParams.gravity = 1;
        layoutParams.bottomMargin = a0(12);
        textView.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("HOW IT WORKS");
        textView2.setTextColor(Color.parseColor("#8A93C2"));
        textView2.setTextSize(11.0f);
        textView2.setLetterSpacing(0.18f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView2.setTypeface(typeface);
        textView2.setGravity(17);
        linearLayout.addView(textView2);
        TextView textView3 = new TextView(this);
        textView3.setText(str2);
        textView3.setTextColor(Color.parseColor(str3));
        textView3.setTextSize(22.0f);
        textView3.setTypeface(typeface);
        textView3.setGravity(17);
        final int i2 = 0;
        textView3.setPadding(0, a0(3), 0, a0(16));
        linearLayout.addView(textView3);
        linearLayout.addView(F("🇬🇧  ENGLISH", str4, str3));
        TextView textView4 = new TextView(this);
        textView4.setHeight(a0(10));
        linearLayout.addView(textView4);
        linearLayout.addView(F("🇮🇳  हिंदी", str5, str3));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(0, a0(18), 0, 0);
        Button button = new Button(this);
        button.setText("Cancel");
        j2(button, "#232B4E", "#232B4E", "#C7CEF5");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMargins(0, 0, a0(6), 0);
        button.setLayoutParams(layoutParams2);
        Button button2 = new Button(this);
        button2.setText("✓ Turn On");
        j2(button2, "#4F54FF", "#8B5CF6", "#FFFFFF");
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams3.setMargins(a0(6), 0, 0, 0);
        button2.setLayoutParams(layoutParams3);
        linearLayout2.addView(button);
        linearLayout2.addView(button2);
        linearLayout.addView(linearLayout2);
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        final boolean[] zArr = {false};
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setView(scrollView).create();
        button2.setOnClickListener(new View.OnClickListener() { // from class: x.zv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                Runnable runnable3 = runnable;
                AlertDialog alertDialog = alertDialogCreate;
                boolean[] zArr2 = zArr;
                switch (i3) {
                    case 0:
                        int i4 = MainActivity.Q3;
                        zArr2[0] = true;
                        alertDialog.dismiss();
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                        break;
                    default:
                        int i5 = MainActivity.Q3;
                        zArr2[0] = true;
                        alertDialog.dismiss();
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                        break;
                }
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: x.zv
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                Runnable runnable3 = runnable2;
                AlertDialog alertDialog = alertDialogCreate;
                boolean[] zArr2 = zArr;
                switch (i3) {
                    case 0:
                        int i4 = MainActivity.Q3;
                        zArr2[0] = true;
                        alertDialog.dismiss();
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                        break;
                    default:
                        int i5 = MainActivity.Q3;
                        zArr2[0] = true;
                        alertDialog.dismiss();
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                        break;
                }
            }
        });
        alertDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: x.aw
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                Runnable runnable3;
                int i3 = MainActivity.Q3;
                if (zArr[0] || (runnable3 = runnable2) == null) {
                    return;
                }
                runnable3.run();
            }
        });
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: x.bw
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i3 = MainActivity.Q3;
                MainActivity mainActivity = this.a;
                mainActivity.getClass();
                AlertDialog alertDialog = alertDialogCreate;
                if (alertDialog.getWindow() != null) {
                    alertDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                    alertDialog.getWindow().setLayout((int) (mainActivity.getResources().getDisplayMetrics().widthPixels * 0.93f), -2);
                }
            }
        });
        alertDialogCreate.show();
    }

    public final String U() {
        return V(this.J.getString("selectedOfferCode", ""), this.J.getString("purchaseCategory", "rapido"), z1());
    }

    public final void U1() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(a0(20), a0(20), a0(20), a0(10));
        TextView textView = new TextView(this);
        textView.setText("🏠 Go to Home");
        textView.setTextColor(getColor(R.color.colorOnSurface));
        textView.setTextSize(19.0f);
        Typeface typeface = Typeface.DEFAULT_BOLD;
        textView.setTypeface(typeface);
        linearLayout.addView(textView);
        TextView textView2 = new TextView(this);
        textView2.setText("When ON, only rides dropping in these home areas are accepted.");
        textView2.setTextColor(getColor(R.color.colorOnSurfaceMuted));
        textView2.setTextSize(12.5f);
        textView2.setPadding(0, a0(4), 0, a0(14));
        linearLayout.addView(textView2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        EditText editText = new EditText(this);
        editText.setHint("Add home area or address");
        editText.setBackgroundResource(R.drawable.input_bg);
        editText.setPadding(a0(14), a0(10), a0(14), a0(10));
        editText.setTextColor(getColor(R.color.colorOnSurface));
        editText.setHintTextColor(getColor(R.color.colorOnSurfaceMuted));
        editText.setTextSize(14.0f);
        editText.setMaxLines(1);
        editText.setInputType(8192);
        linearLayout2.addView(editText, new LinearLayout.LayoutParams(0, a0(48), 1.0f));
        TextView textView3 = new TextView(this);
        textView3.setText("Add");
        textView3.setGravity(17);
        textView3.setTextColor(getColor(R.color.white));
        textView3.setTextSize(14.0f);
        textView3.setTypeface(typeface);
        textView3.setBackgroundResource(R.drawable.premium_button_bg);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a0(64), a0(48));
        layoutParams.leftMargin = a0(10);
        linearLayout2.addView(textView3, layoutParams);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(1);
        TextView textView4 = new TextView(this);
        textView4.setText("No home areas yet.");
        textView4.setTextColor(getColor(R.color.colorOnSurfaceMuted));
        textView4.setTextSize(12.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, a0(14), 0, a0(6));
        ScrollView scrollView = new ScrollView(this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a0(300));
        layoutParams2.topMargin = a0(12);
        scrollView.setLayoutParams(layoutParams2);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setOrientation(1);
        linearLayout4.addView(textView4);
        linearLayout4.addView(linearLayout3);
        scrollView.addView(linearLayout4);
        linearLayout.addView(scrollView);
        s1(linearLayout3, textView4);
        dw dwVar = new dw(this, editText, linearLayout3, textView4, scrollView, 0);
        textView3.setOnClickListener(new r7(2, dwVar));
        editText.setOnEditorActionListener(new mv(1, dwVar));
        w2 w2Var = new w2(this);
        Object obj = w2Var.h;
        ((s2) obj).l = linearLayout;
        s2 s2Var = (s2) obj;
        s2Var.f = "Done";
        s2Var.g = null;
        w2Var.d().show();
    }

    public final void V1() {
        th0.k(this.J, "autoAccept", false);
        this.V.setVisibility(0);
        this.W.setVisibility(0);
        this.q0.setVisibility(8);
        this.H0.setVisibility(8);
        A1(false);
        this.W.setAlpha(0.0f);
        this.W.setTranslationY(24.0f);
        this.W.animate().alpha(1.0f).translationY(0.0f).setDuration(320L).start();
    }

    public final void W() {
        FrameLayout frameLayout = this.D0;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            return;
        }
        this.E0.animate().alpha(0.0f).setDuration(200L).start();
        this.F0.animate().translationX(0.0f).translationY(900.0f).rotation(0.0f).alpha(0.0f).setDuration(300L).withEndAction(new qv(this, 5)).start();
        this.K.postDelayed(new qv(this, 6), 350L);
    }

    public final void W0(String str) {
        if ("monthly".equals(str) || A0(str)) {
            this.J.edit().putString("purchaseDuration", str).apply();
            l1();
        }
    }

    public final void W1() {
        this.V.setVisibility(8);
        j1();
        int i = 0;
        boolean z = this.J.getBoolean("autoAccept", false) && t0() && !o6.E(this.J);
        this.v3 = true;
        try {
            this.V0.setChecked(z);
            this.v3 = false;
            E2(z);
            this.H0.setVisibility(0);
            this.w1.setOnItemSelectedListener(new lv(this, i));
            BottomNavigationView bottomNavigationView = this.w1;
            int i2 = R.id.navHome;
            int selectedItemId = bottomNavigationView != null ? bottomNavigationView.getSelectedItemId() : R.id.navHome;
            if (selectedItemId == R.id.navHome || selectedItemId == R.id.navPlan || selectedItemId == R.id.navLog || selectedItemId == R.id.navSettings || selectedItemId == R.id.navProfile) {
                i2 = selectedItemId;
            }
            Z1(i2);
            P();
            if (this.F3 != null) {
                this.H0.post(new pw(this, 22));
            }
            if (this.A3 || this.z3) {
                return;
            }
            this.A3 = true;
            this.H0.postDelayed(new pw(this, 23), 650L);
        } catch (Throwable th) {
            this.v3 = false;
            throw th;
        }
    }

    public final void X(float f, float f2) {
        FrameLayout frameLayout = this.D0;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            return;
        }
        this.E0.animate().alpha(0.0f).setDuration(180L).start();
        this.F0.animate().translationX(f).translationY(f2).rotation(f > 0.0f ? 8.0f : -8.0f).alpha(0.0f).setDuration(220L).withEndAction(new qv(this, 21)).start();
    }

    public final CharSequence X0(String str, String str2, String str3) {
        int iOptInt;
        JSONObject jSONObjectOptJSONObject;
        if (!c1(str, str2)) {
            return "Loading price…";
        }
        int iY0 = Y0(str, str2);
        try {
            JSONObject jSONObject = new JSONObject(this.J.getString("singleOfferQuotes", "{}"));
            iOptInt = ("monthly".equals(str2) && !this.J.getString("selectedOfferCode", "").isEmpty() && this.J.getString("selectedOfferCode", "").equals(jSONObject.optString("code")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) != null && jSONObjectOptJSONObject.optInt("basePrice", -1) == iY0) ? jSONObjectOptJSONObject.optInt("finalPrice", iY0) : iY0;
        } catch (Exception unused) {
        }
        return g1(str3, iY0, iOptInt, false);
    }

    public final void X1() {
        AlertDialog alertDialogJ = null;
        if (!o6.E(this.J)) {
            AlertDialog alertDialog = this.P0;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
            this.P0 = null;
            return;
        }
        AlertDialog alertDialog2 = this.P0;
        if (alertDialog2 == null || !alertDialog2.isShowing()) {
            SharedPreferences sharedPreferences = this.J;
            if (o6.E(sharedPreferences) && !isFinishing()) {
                try {
                    alertDialogJ = o6.J(this, new JSONObject(sharedPreferences.getString("mandatoryUpdateConfig", "{}")), true, null);
                } catch (Exception unused) {
                }
            }
            this.P0 = alertDialogJ;
        }
    }

    public final void Y() {
        this.J.edit().putLong("startupNoticeLastShownAt", System.currentTimeMillis()).apply();
        h2();
        AlertDialog alertDialog = this.B3;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.B3 = null;
    }

    public final int Y0(String str, String str2) {
        int i;
        int i2 = 499;
        if ("combo".equals(str)) {
            if ("day".equals(str2)) {
                i = 50;
            } else if ("weekly".equals(str2)) {
                i = 299;
            } else {
                i = "15days".equals(str2) ? 499 : 899;
            }
        } else if ("day".equals(str2)) {
            i = 49;
        } else if ("weekly".equals(str2)) {
            i = 199;
        } else {
            i = "15days".equals(str2) ? 349 : 599;
        }
        if ("combo".equals(str) && "monthly".equals(str2)) {
            int iMax = Math.max(2, Math.min(4, z1().size()));
            SharedPreferences sharedPreferences = this.J;
            String strF = th0.f("comboMonthlyTier.", iMax);
            if (iMax != 2) {
                i2 = iMax == 3 ? 699 : 799;
            }
            return sharedPreferences.getInt(strF, i2);
        }
        return this.J.getInt("planPrice." + str + "." + str2, i);
    }

    public final void Y1() {
        if (this.J.getBoolean("loggedIn", false)) {
            int i = 1;
            if (t0()) {
                m1(true);
                return;
            }
            BottomNavigationView bottomNavigationView = this.w1;
            if (bottomNavigationView != null) {
                bottomNavigationView.setSelectedItemId(R.id.navPlan);
            } else {
                Z1(R.id.navPlan);
            }
            new AlertDialog.Builder(this).setTitle("💎 No Active Plan").setMessage("A premium plan is required for auto-accept. Choose or renew a plan from the Plan tab.").setPositiveButton("💎 Choose Plan", new pv(this, i)).setNegativeButton("Later", (DialogInterface.OnClickListener) null).show();
        }
    }

    public final void Z() {
        EditText editText = this.Y;
        String strE = editText != null ? th0.e(editText) : "";
        EditText editText2 = this.Z;
        String strE2 = editText2 != null ? th0.e(editText2) : "";
        EditText editText3 = this.a0;
        String strE3 = editText3 != null ? th0.e(editText3) : "";
        EditText editText4 = this.b0;
        String strE4 = editText4 != null ? th0.e(editText4) : "";
        EditText editText5 = this.c0;
        String upperCase = editText5 != null ? th0.e(editText5).toUpperCase(Locale.ROOT) : "";
        if (TextUtils.isEmpty(strE) || TextUtils.isEmpty(strE2) || TextUtils.isEmpty(strE3) || TextUtils.isEmpty(strE4)) {
            Toast.makeText(this, "🔐 Enter name, email, phone and password", 0).show();
            return;
        }
        if (strE4.length() < 6) {
            Toast.makeText(this, "🔒 Password must be at least 6 characters", 0).show();
            return;
        }
        s7 s7Var = this.k0;
        if (s7Var != null && !s7Var.b.getBoolean("noticeAccepted", false)) {
            this.k0.h(new pw(this, 25));
            return;
        }
        String str = null;
        if (strE2 != null) {
            String lowerCase = strE2.trim().toLowerCase(Locale.ROOT);
            if (lowerCase.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                str = lowerCase;
            }
        }
        String str2 = str;
        String strH0 = H0(strE3);
        if (str2 == null) {
            Toast.makeText(this, "📧 Enter a valid email address", 1).show();
        } else {
            if (strH0 == null) {
                Toast.makeText(this, "📱 Enter a valid 10 digit Indian mobile number", 1).show();
                return;
            }
            this.g0.setEnabled(false);
            this.g0.setText("⚡  Creating...");
            new Thread(new ov(this, strE, str2, strH0, strE4, upperCase, 0)).start();
        }
    }

    public final void Z1(int i) {
        View view;
        if (this.F3 != null && i != this.G3) {
            if (i == R.id.navHome) {
                view = this.x1;
            } else if (i == R.id.navPlan) {
                view = this.y1;
            } else if (i == R.id.navLog) {
                view = this.B1;
            } else if (i == R.id.navSettings) {
                view = this.z1;
            } else {
                view = i == R.id.navProfile ? this.A1 : null;
            }
            if (view != null) {
                view.post(new c4(this, 14, view));
            }
        }
        this.G3 = i;
        this.x1.setVisibility(i == R.id.navHome ? 0 : 8);
        this.y1.setVisibility(i == R.id.navPlan ? 0 : 8);
        this.B1.setVisibility(i == R.id.navLog ? 0 : 8);
        this.z1.setVisibility(i == R.id.navSettings ? 0 : 8);
        this.A1.setVisibility(i == R.id.navProfile ? 0 : 8);
        if (i == R.id.navProfile) {
            A2();
            E0();
        }
        if (i == R.id.navPlan) {
            z2();
            l1();
            g0(false);
            if (!t0() || System.currentTimeMillis() - this.Q > 15000) {
                m1(true);
            }
        }
        if (i == R.id.navSettings) {
            i1();
            D0();
            E0();
            h1();
            n1();
            v2();
            C2();
        }
        if (i == R.id.navLog) {
            y2(false);
            g2();
            uw uwVar = new uw(this, 2);
            this.N = uwVar;
            this.K.postDelayed(uwVar, 5000L);
        } else {
            g2();
        }
        B(i);
    }

    public final int a0(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void a2(int i) {
        try {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setPadding(a0(22), a0(16), a0(22), a0(16));
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#059669"), Color.parseColor("#10B981"), Color.parseColor("#F59E0B")});
            gradientDrawable.setCornerRadius(a0(22));
            linearLayout.setBackground(gradientDrawable);
            TextView textView = new TextView(this);
            textView.setText("🎉 Referral Reward Unlocked!");
            textView.setTextColor(-1);
            textView.setTextSize(17.0f);
            textView.setTypeface(null, 1);
            textView.setGravity(17);
            linearLayout.addView(textView);
            TextView textView2 = new TextView(this);
            textView2.setText("💎 +" + i + " days premium added to your plan");
            textView2.setTextColor(-1);
            textView2.setTextSize(14.0f);
            textView2.setGravity(17);
            textView2.setPadding(0, a0(5), 0, 0);
            linearLayout.addView(textView2);
            linearLayout.setScaleX(0.78f);
            linearLayout.setScaleY(0.78f);
            linearLayout.setAlpha(0.0f);
            linearLayout.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(360L).start();
            Toast toast = new Toast(getApplicationContext());
            toast.setDuration(1);
            toast.setView(linearLayout);
            toast.show();
        } catch (Exception unused) {
            Toast.makeText(this, "🎉 Referral reward: +" + i + " days premium added", 1).show();
        }
    }

    public final JSONObject b1(String str, JSONObject jSONObject) throws ProtocolException {
        HttpURLConnection httpURLConnectionA = bg0.a(this, new URL("https://api.fastclicker.online/api".concat(str)));
        httpURLConnectionA.setRequestMethod("POST");
        httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
        String strL = oo0.L(this);
        if (!strL.isEmpty()) {
            httpURLConnectionA.setRequestProperty("x-session-token", strL);
        }
        httpURLConnectionA.setDoOutput(true);
        httpURLConnectionA.setConnectTimeout(10000);
        httpURLConnectionA.setReadTimeout(15000);
        try {
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            outputStream.close();
            int responseCode = httpURLConnectionA.getResponseCode();
            String strF1 = f1(httpURLConnectionA, responseCode);
            if (responseCode >= 400) {
                throw new Exception(e0(responseCode, strF1, "Server error"));
            }
            JSONObject jSONObjectR0 = R0(strF1, "Server response invalid. Please retry.");
            httpURLConnectionA.disconnect();
            return jSONObjectR0;
        } catch (Throwable th) {
            httpURLConnectionA.disconnect();
            throw th;
        }
    }

    public final void b2() {
        if (this.J.getBoolean("loggedIn", false)) {
            if (og0.d(this.J)) {
                og0.f(this, this.J);
                return;
            }
            if (System.currentTimeMillis() - this.J.getLong("startupNoticeLastShownAt", 0L) < P3) {
                return;
            }
            this.K.postDelayed(new qv(this, 14), 900L);
        }
    }

    public final void c0() {
        th0.k(this.J, "autoAccept", false);
        SwitchMaterial switchMaterial = this.V0;
        if (switchMaterial != null && switchMaterial.isChecked()) {
            this.V0.setChecked(false);
        }
        TextView textView = this.L0;
        if (textView != null) {
            textView.setText("🔒 Locked - choose a plan");
            this.L0.setTextColor(getColor(R.color.colorRed));
        }
        E1(false);
    }

    public final boolean c1(String str, String str2) {
        if ("combo".equals(str) && "monthly".equals(str2)) {
            int iMax = Math.max(2, Math.min(4, z1().size()));
            return this.J.contains("comboMonthlyTier." + iMax);
        }
        return this.J.contains("planPrice." + str + "." + str2);
    }

    public final void c2() {
        this.V.setVisibility(0);
        this.W.setVisibility(8);
        this.q0.setVisibility(0);
        this.H0.setVisibility(8);
        this.I = 0;
        t1(0);
        if (Build.VERSION.SDK_INT < 30 || this.J.getBoolean("powerLinkOfferSeen", false) || y10.j()) {
            return;
        }
        this.K.postDelayed(new pw(this, 2), 450L);
    }

    public final void d0() {
        if (RideAutoAcceptService.t2(this, this.J) && !x0(this.J.getString("category", "rapido"))) {
            G1(f0());
        }
    }

    public final String d1(String str) {
        if (!"combo".equals(str)) {
            return J(str);
        }
        ArrayList arrayListZ1 = z1();
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListZ1.iterator();
        while (it.hasNext()) {
            arrayList.add(J((String) it.next()));
        }
        return arrayList.isEmpty() ? "Pick Your Combo" : TextUtils.join(" + ", arrayList);
    }

    public final void d2() {
        Drawable drawable;
        int iRound = Math.round(getResources().getDisplayMetrics().density * 48.0f);
        int[] iArr = {R.id.rbPlanRapido, R.id.rbPlanOla, R.id.rbPlanPorter, R.id.rbPlanUber, R.id.rbPlanCombo};
        for (int i = 0; i < 5; i++) {
            RadioButton radioButton = (RadioButton) findViewById(iArr[i]);
            if (radioButton != null && (drawable = radioButton.getCompoundDrawables()[1]) != null) {
                drawable.setBounds(0, 0, iRound, iRound);
                radioButton.setCompoundDrawables(null, drawable, null, null);
            }
        }
    }

    public final void e2() {
        uw uwVar = this.L;
        if (uwVar != null) {
            this.K.removeCallbacks(uwVar);
        }
        uw uwVar2 = new uw(this, 0);
        this.L = uwVar2;
        this.K.post(uwVar2);
    }

    public final String f0() {
        String string = this.J.getString("planCategory", "");
        if ("ola".equals(string)) {
            return "ola";
        }
        if ("porter".equals(string)) {
            return "porter";
        }
        if ("uber".equals(string)) {
            return "uber";
        }
        return "combo".equals(string) ? "combo" : "rapido";
    }

    public final void f2(int i, Runnable runnable) {
        h2();
        if (this.E3) {
            return;
        }
        sg sgVar = new sg(i, 2, this, runnable);
        this.P = sgVar;
        this.K.postDelayed(sgVar, 5000L);
    }

    public final void g0(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z || jCurrentTimeMillis - this.R >= 10000) {
            this.R = jCurrentTimeMillis;
            new Thread(new pw(this, 24)).start();
        }
    }

    public final SpannableStringBuilder g1(String str, int i, int i2, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int iMax = Math.max(0, i - i2);
        if (iMax > 0) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "₹").append((CharSequence) String.valueOf(i));
            spannableStringBuilder.setSpan(new StrikethroughSpan(), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(z ? -855638017 : getColor(R.color.colorOnSurfaceMuted)), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ");
        }
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "₹").append((CharSequence) String.valueOf(i2));
        spannableStringBuilder.setSpan(new StyleSpan(1), length2, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(1.12f), length2, spannableStringBuilder.length(), 33);
        if (iMax > 0) {
            spannableStringBuilder.append((CharSequence) "  ");
            int length3 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "₹").append((CharSequence) String.valueOf(iMax)).append((CharSequence) " OFF");
            spannableStringBuilder.setSpan(new StyleSpan(1), length3, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(z ? -670639 : getColor(R.color.colorGreen)), length3, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.9f), length3, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public final void g2() {
        uw uwVar = this.N;
        if (uwVar != null) {
            this.K.removeCallbacks(uwVar);
            this.N = null;
        }
    }

    public final String h0() {
        String str = "uber";
        if (!y0()) {
            String string = this.J.getString("category", "rapido");
            if ("ola".equals(string)) {
                return "ola";
            }
            if ("porter".equals(string)) {
                return "porter";
            }
            return "uber".equals(string) ? "uber" : "rapido";
        }
        String string2 = this.J.getString("comboFilterEditCategory", "rapido");
        if ("ola".equals(string2)) {
            str = "ola";
        } else if ("porter".equals(string2)) {
            str = "porter";
        } else if (!"uber".equals(string2)) {
            str = "rapido";
        }
        if (w(str)) {
            return str;
        }
        String strK0 = k0();
        this.J.edit().putString("comboFilterEditCategory", strK0).apply();
        return strK0;
    }

    public final void h1() {
        SwitchMaterial switchMaterial = this.a3;
        if (switchMaterial != null) {
            this.s3 = true;
            try {
                switchMaterial.setChecked(this.J.getBoolean(K("scheduleEnabled"), this.J.getBoolean("scheduleEnabled", false)));
                this.s3 = false;
            } catch (Throwable th) {
                this.s3 = false;
                throw th;
            }
        }
        SwitchMaterial switchMaterial2 = this.b3;
        if (switchMaterial2 != null) {
            this.t3 = true;
            try {
                switchMaterial2.setChecked(this.J.getBoolean(K("includeBonusInFare"), this.J.getBoolean("includeBonusInFare", true)));
            } finally {
                this.t3 = false;
            }
        }
    }

    public final void h2() {
        Handler handler;
        sg sgVar = this.P;
        if (sgVar == null || (handler = this.K) == null) {
            return;
        }
        handler.removeCallbacks(sgVar);
        this.P = null;
    }

    public final String i0() {
        String strH0 = h0();
        if ("ola".equals(strH0)) {
            return "Ola";
        }
        if ("porter".equals(strH0)) {
            return "Porter";
        }
        return "uber".equals(strH0) ? "Uber" : "Rapido";
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021e  */
    public final void i1() {
        int i;
        String str;
        String str2;
        boolean zY0 = y0();
        boolean z = zY0 && this.J.getBoolean("comboSharedFilters", true);
        SwitchMaterial switchMaterial = this.G;
        if (switchMaterial != null) {
            this.H = true;
            switchMaterial.setChecked(this.J.getBoolean("comboSharedFilters", true));
            this.H = false;
        }
        View viewFindViewById = findViewById(R.id.comboFilterPlatformScroll);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility((!zY0 || z) ? 8 : 0);
        }
        int size = v().size();
        LinearLayout linearLayout = this.v1;
        if (linearLayout != null) {
            linearLayout.setVisibility(zY0 ? 0 : 8);
        }
        Button button = this.i1;
        String str3 = "Uber";
        if (button != null) {
            button.setVisibility(8);
            if (zY0) {
                String strH0 = h0();
                if ("rapido".equals(strH0)) {
                    str2 = "Rapido";
                } else if ("ola".equals(strH0)) {
                    str2 = "Ola";
                } else {
                    str2 = "porter".equals(strH0) ? "Porter" : "Uber";
                }
                if (size > 0) {
                    Button button2 = this.i1;
                    StringBuilder sb = new StringBuilder("💫 Copy current ");
                    sb.append(str2);
                    sb.append(" filters to ");
                    sb.append(size);
                    sb.append(" combo platform");
                    sb.append(size == 1 ? "" : "s");
                    button2.setText(sb.toString());
                    this.i1.setEnabled(true);
                } else {
                    this.i1.setText("⚠️ No active combo platforms");
                    this.i1.setEnabled(false);
                }
            }
        }
        if (this.c1 == null) {
            return;
        }
        B1(R.id.rbComboFilterRapido, w("rapido"));
        B1(R.id.rbComboFilterOla, w("ola"));
        B1(R.id.rbComboFilterPorter, w("porter"));
        B1(R.id.rbComboFilterUber, w("uber"));
        String strH1 = h0();
        if (zY0 && !w(strH1)) {
            String[] strArr = {"rapido", "ola", "porter", "uber"};
            for (int i2 = 0; i2 < 4; i2++) {
                String str4 = strArr[i2];
                if (w(str4)) {
                    this.J.edit().putString("comboFilterEditCategory", str4).apply();
                    strH1 = str4;
                    break;
                }
            }
        }
        if ("ola".equals(strH1)) {
            i = R.id.rbComboFilterOla;
        } else if ("porter".equals(strH1)) {
            i = R.id.rbComboFilterPorter;
        } else {
            i = "uber".equals(strH1) ? R.id.rbComboFilterUber : R.id.rbComboFilterRapido;
        }
        if (this.c1.getCheckedRadioButtonId() != i) {
            this.q3 = true;
            this.c1.check(i);
            this.q3 = false;
        }
        TextView textView = this.d2;
        if (textView != null) {
            if (!zY0) {
                textView.setVisibility(8);
                return;
            }
            if ("rapido".equals(strH1)) {
                str3 = "Rapido";
            } else if ("ola".equals(strH1)) {
                str3 = "Ola";
            } else if ("porter".equals(strH1)) {
                str3 = "Porter";
            }
            this.d2.setVisibility(0);
            if (strH1 == null) {
                str = " — set separate filters for this combo app";
            } else {
                String strConcat = ".".concat(strH1);
                if (!this.J.contains("minFare" + strConcat)) {
                    if (!this.J.contains("maxFare" + strConcat)) {
                        if (!this.J.contains("maxPickupKm" + strConcat)) {
                            if (!this.J.contains("minDropKm" + strConcat)) {
                                if (!this.J.contains("filterMode" + strConcat)) {
                                    if (!this.J.contains("dropKeywords" + strConcat)) {
                                        if (!this.J.contains("scheduleEnabled" + strConcat)) {
                                            str = " — set separate filters for this combo app";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                str = " — saved combo preset loaded";
            }
            this.d2.setText(z ? th0.g("One shared filter • All ", size, " purchased platforms") : th0.i("Editing filters for ", str3, str));
        }
    }

    public final void i2(TextView textView, String str, String str2) {
        String str3;
        if (textView == null) {
            return;
        }
        textView.setVisibility(("monthly".equals(str) || A0(str)) ? 0 : 8);
        boolean zEquals = str.equals(str2);
        if ("day".equals(str)) {
            str3 = "TRY IT";
        } else if ("weekly".equals(str)) {
            str3 = "STARTER";
        } else {
            str3 = "15days".equals(str) ? "POPULAR" : "BEST VALUE";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b0(str));
        spannableStringBuilder.append((CharSequence) "\n");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str3);
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.68f), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new StyleSpan(0), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(zEquals ? -2053842 : getColor(R.color.colorOnSurfaceMuted)), length, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setBackgroundResource(zEquals ? R.drawable.premium_button_bg : R.drawable.plan_card_luxe_bg);
        textView.setTextColor(getColor(zEquals ? R.color.white : R.color.colorOnSurface));
    }

    public final void j0() {
        int i = 1;
        if (KeepaliveReceiver.a(this) && w0() && z0() && Settings.canDrawOverlays(this)) {
            this.J.edit().putBoolean("wizardDone", true).apply();
            W1();
            return;
        }
        if (!KeepaliveReceiver.a(this)) {
            i = 0;
        } else if (w0()) {
            i = !z0() ? 2 : 3;
        }
        this.I = i;
        t1(i);
    }

    public final void j1() {
        int i;
        StringBuilder sb;
        TextView textView;
        String str;
        TextView textView2;
        StringBuilder sb2;
        String string;
        if (this.b2 == null) {
            return;
        }
        boolean z = this.J.getBoolean("loggedIn", false) && t0();
        String string2 = this.J.getString("planCategory", "");
        boolean z2 = "combo".equals(string2) && z;
        if (!z2) {
            TextView textView3 = this.f2;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = this.g2;
            if (textView4 != null) {
                textView4.setText("");
            }
            TextView textView5 = this.h2;
            if (textView5 != null) {
                textView5.setText("");
            }
            TextView textView6 = this.i2;
            if (textView6 != null) {
                textView6.setText("");
            }
        }
        LinearLayout linearLayout = this.e2;
        if (linearLayout != null) {
            linearLayout.setVisibility(z2 ? 0 : 8);
        }
        this.b2.setVisibility(z2 ? 8 : 0);
        String string3 = "⚠ Expired";
        if (!z2 || !z || this.e2 == null) {
            if ("ola".equals(string2)) {
                i = R.drawable.plan_ola;
            } else if ("porter".equals(string2)) {
                i = R.drawable.plan_porter;
            } else {
                i = "uber".equals(string2) ? R.drawable.plan_uber : R.drawable.plan_rapido;
            }
            Drawable drawable = getDrawable(i);
            int iRound = Math.round(getResources().getDisplayMetrics().density * 36.0f);
            if (drawable != null) {
                drawable.setBounds(0, 0, iRound, iRound);
            }
            this.b2.setCompoundDrawables(drawable, null, null, null);
            this.b2.setCompoundDrawablePadding(Math.round(getResources().getDisplayMetrics().density * 12.0f));
            if (!z) {
                this.b2.setCompoundDrawables(null, null, null, null);
                this.b2.setText("🔒 No active premium plan\nGo to Plans tab to unlock auto-accept");
                this.b2.setAlpha(0.72f);
                return;
            }
            long j = this.J.getLong("planExpiry", 0L);
            long jCurrentTimeMillis = j - System.currentTimeMillis();
            String str2 = "💎 " + x() + " Premium Active";
            String str3 = "📅 Valid until " + n0(j);
            if (jCurrentTimeMillis > 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long days = timeUnit.toDays(jCurrentTimeMillis);
                if (days >= 1) {
                    StringBuilder sb3 = new StringBuilder("⏱ ");
                    sb3.append(days);
                    sb3.append(" day");
                    string3 = th0.j(sb3, days != 1 ? "s" : "", " remaining");
                } else {
                    long hours = timeUnit.toHours(jCurrentTimeMillis);
                    long minutes = timeUnit.toMinutes(jCurrentTimeMillis) - (60 * hours);
                    if (hours > 0) {
                        sb = new StringBuilder("⏱ ");
                        sb.append(hours);
                        sb.append("h ");
                        sb.append(minutes);
                    } else {
                        sb = new StringBuilder("⏱ ");
                        sb.append(Math.max(1L, minutes));
                    }
                    sb.append("m remaining");
                    string3 = sb.toString();
                }
            }
            this.b2.setText(str2 + "\n" + str3 + "\n" + string3);
            this.b2.setAlpha(1.0f);
            return;
        }
        long j2 = this.J.getLong("planExpiry", 0L);
        long jCurrentTimeMillis2 = j2 - System.currentTimeMillis();
        TextView textView7 = this.f2;
        if (textView7 != null) {
            textView7.setText("💎 " + x() + " Premium Active");
        }
        TextView textView8 = this.g2;
        if (textView8 != null) {
            textView8.setText(n0(j2));
        }
        TextView textView9 = this.h2;
        if (textView9 != null) {
            if (jCurrentTimeMillis2 <= 0) {
                string = "Expired";
            } else {
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                long days2 = timeUnit2.toDays(jCurrentTimeMillis2);
                if (days2 >= 1) {
                    textView9 = this.h2;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(days2);
                    sb4.append(" day");
                    sb4.append(days2 != 1 ? "s" : "");
                    sb4.append(" remaining");
                    string = sb4.toString();
                } else {
                    long hours2 = timeUnit2.toHours(jCurrentTimeMillis2);
                    long minutes2 = timeUnit2.toMinutes(jCurrentTimeMillis2) - (60 * hours2);
                    if (hours2 > 0) {
                        textView2 = this.h2;
                        sb2 = new StringBuilder();
                        sb2.append(hours2);
                        sb2.append("h ");
                    } else {
                        textView2 = this.h2;
                        sb2 = new StringBuilder();
                        minutes2 = Math.max(1L, minutes2);
                    }
                    sb2.append(minutes2);
                    sb2.append("m remaining");
                    textView2.setText(sb2.toString());
                }
            }
            textView9.setText(string);
        }
        TextView textView10 = this.i2;
        if (textView10 != null) {
            if (jCurrentTimeMillis2 <= 0) {
                textView10.setText("⚠ Expired");
                textView = this.i2;
                str = "#E53935";
            } else if (jCurrentTimeMillis2 < TimeUnit.DAYS.toMillis(1L)) {
                this.i2.setText("⚠ Expiring soon");
                textView = this.i2;
                str = "#FFD700";
            } else {
                this.i2.setText("✓ Active");
                textView = this.i2;
                str = "#90EE90";
            }
            textView.setTextColor(Color.parseColor(str));
        }
    }

    public final void j2(Button button, String str, String str2, String str3) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor(str), Color.parseColor(str2)});
        gradientDrawable.setCornerRadius(a0(16));
        button.setBackground(gradientDrawable);
        button.setTextColor(Color.parseColor(str3));
        button.setTextSize(14.0f);
        button.setAllCaps(false);
        button.setTypeface(Typeface.DEFAULT_BOLD);
        button.setPadding(a0(12), a0(10), a0(12), a0(10));
    }

    public final String k0() {
        String[] strArr = {"rapido", "ola", "porter", "uber"};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (w(str)) {
                return str;
            }
        }
        return "rapido";
    }

    public final void k1() {
        String string = this.J.getString("userName", "Driver");
        this.K0.setText("👋 Welcome, " + string + "!");
        boolean zT2 = RideAutoAcceptService.t2(this, this.J);
        boolean zT0 = t0();
        boolean z = this.J.getBoolean("autoAccept", false) && (zT2 || zT0);
        if (!z && this.J.getBoolean("autoAccept", false)) {
            th0.k(this.J, "autoAccept", false);
        }
        this.v3 = true;
        try {
            this.V0.setChecked(z);
            this.v3 = false;
            E2(z);
            if (zT0 && !zT2) {
                m1(false);
            }
            o2();
            p2();
            B2();
            D0();
            E0();
            v2();
            z2();
            this.I0.setVisibility(KeepaliveReceiver.a(this) ? 8 : 0);
            t2();
            C2();
            long j = this.J.getLong("planExpiry", 0L);
            if (j != 0) {
                long jCurrentTimeMillis = j - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    new AlertDialog.Builder(this).setTitle("Plan Expired").setMessage("Your plan has expired. Auto-accept is off. Contact support to renew.").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                } else if (jCurrentTimeMillis < TimeUnit.HOURS.toMillis(24L)) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    Toast.makeText(this, "Plan expires in " + timeUnit.toHours(jCurrentTimeMillis) + "h " + (timeUnit.toMinutes(jCurrentTimeMillis) % 60) + "m", 1).show();
                }
            }
            M(false);
        } catch (Throwable th) {
            this.v3 = false;
            throw th;
        }
    }

    public final String k2() {
        SharedPreferences sharedPreferences = this.J;
        String string = sharedPreferences == null ? "" : sharedPreferences.getString("supportWhatsapp", "");
        String strReplaceAll = string != null ? string.replaceAll("[^0-9]", "") : "";
        if (strReplaceAll.length() >= 12 && strReplaceAll.startsWith("91")) {
            strReplaceAll = strReplaceAll.substring(2);
        }
        return strReplaceAll.length() == 10 ? strReplaceAll : "7707979611";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1() {
        String str;
        int i;
        String str2;
        int i2;
        StringBuilder sb;
        String strB0;
        String string;
        Boolean bool;
        String string2 = this.J.getString("purchaseCategory", "rapido");
        boolean zEquals = "combo".equals(string2);
        int i3 = zEquals ? 8 : 0;
        int i4 = zEquals ? 0 : 8;
        int[] iArr = {R.id.tvSinglePlanHeader, R.id.tvSinglePlanSub, R.id.cardPremiumRapido, R.id.cardPremiumOla, R.id.cardPremiumPorter, R.id.cardPremiumUber};
        for (int i5 = 0; i5 < 6; i5++) {
            View viewFindViewById = findViewById(iArr[i5]);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(i3);
            }
        }
        View viewFindViewWithTag = getWindow().getDecorView().findViewWithTag("single_upcoming_plans");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.setVisibility(i3);
        }
        View viewFindViewById2 = findViewById(R.id.llComboDivider);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(i4);
        }
        View viewFindViewById3 = findViewById(R.id.llComboPurchaseSection);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(i4);
        }
        TextView textView = (TextView) findViewById(R.id.btnPlanTabSingle);
        TextView textView2 = (TextView) findViewById(R.id.btnPlanTabCombo);
        int i6 = R.color.white;
        int i7 = R.drawable.premium_button_bg;
        if (textView != null) {
            textView.setBackgroundResource(zEquals ? R.drawable.plan_platform_tile_bg : R.drawable.premium_button_bg);
            textView.setTextColor(getColor(zEquals ? R.color.colorOnSurface : R.color.white));
        }
        if (textView2 != null) {
            if (!zEquals) {
                i7 = R.drawable.plan_platform_tile_bg;
            }
            textView2.setBackgroundResource(i7);
            if (!zEquals) {
                i6 = R.color.colorOnSurface;
            }
            textView2.setTextColor(getColor(i6));
        }
        if (this.F3 != null && (bool = this.H3) != null && bool.booleanValue() != zEquals) {
            o60 o60Var = this.F3;
            if (zEquals) {
                textView = textView2;
            }
            o60Var.getClass();
            if (textView != null) {
                textView.animate().cancel();
                textView.setScaleX(0.94f);
                textView.setScaleY(0.94f);
                textView.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(320L).setInterpolator(new OvershootInterpolator(2.0f)).start();
            }
            if (zEquals) {
                o60 o60Var2 = this.F3;
                findViewById(R.id.llComboDivider);
                findViewById(R.id.llComboPurchaseSection);
                o60Var2.getClass();
            } else {
                o60 o60Var3 = this.F3;
                findViewById(R.id.tvSinglePlanHeader);
                findViewById(R.id.tvSinglePlanSub);
                findViewById(R.id.cardPremiumRapido);
                findViewById(R.id.cardPremiumOla);
                findViewById(R.id.cardPremiumPorter);
                findViewById(R.id.cardPremiumUber);
                o60Var3.getClass();
            }
        }
        this.H3 = Boolean.valueOf(zEquals);
        String strY1 = y1();
        boolean z = A0("day") || A0("weekly") || A0("15days");
        View view = this.p0;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
        i2(this.l0, "day", strY1);
        i2(this.m0, "weekly", strY1);
        i2(this.n0, "15days", strY1);
        i2(this.o0, "monthly", strY1);
        View viewFindViewById4 = findViewById(R.id.tvSinglePlanSub);
        if (viewFindViewById4 instanceof TextView) {
            ((TextView) viewFindViewById4).setText("Choose a platform to see purchase options");
        }
        boolean zEquals2 = "monthly".equals(strY1);
        String strD1 = d1(string2);
        int iY0 = Y0(string2, strY1);
        boolean z2 = zEquals2 && U().equals(this.J.getString("offerQuoteSignature", ""));
        int i8 = z2 ? this.J.getInt("offerFinalPrice", iY0) : iY0;
        int i9 = z2 ? this.J.getInt("offerDiscountPercent", 0) : 0;
        int i10 = z2 ? this.J.getInt("offerDiscountAmount", 0) : 0;
        if ("day".equals(strY1)) {
            str = "1 Day";
        } else if ("weekly".equals(strY1)) {
            str = "7 Days";
        } else {
            str = "15days".equals(strY1) ? "15 Days" : "30 Days";
        }
        TextView textView3 = this.j2;
        if (textView3 != null) {
            textView3.setText(X0("rapido", strY1, str));
        }
        TextView textView4 = this.k2;
        if (textView4 != null) {
            textView4.setText(X0("ola", strY1, str));
        }
        TextView textView5 = this.l2;
        if (textView5 != null) {
            textView5.setText(X0("porter", strY1, str));
        }
        TextView textView6 = this.m2;
        if (textView6 != null) {
            textView6.setText(X0("uber", strY1, str));
        }
        Button button = this.G2;
        if (button != null) {
            button.setEnabled(c1("rapido", strY1));
        }
        Button button2 = this.H2;
        if (button2 != null) {
            button2.setEnabled(c1("ola", strY1));
        }
        Button button3 = this.I2;
        if (button3 != null) {
            button3.setEnabled(c1("porter", strY1));
        }
        Button button4 = this.J2;
        if (button4 != null) {
            button4.setEnabled(c1("uber", strY1));
        }
        TextView textView7 = (TextView) findViewById(R.id.tvComboRapidoPrice);
        TextView textView8 = (TextView) findViewById(R.id.tvComboOlaPrice);
        int i11 = i10;
        TextView textView9 = (TextView) findViewById(R.id.tvComboPorterPrice);
        boolean z3 = z2;
        TextView textView10 = (TextView) findViewById(R.id.tvComboUberPrice);
        if (textView7 != null) {
            textView7.setText(X0("rapido", strY1, str));
        }
        if (textView8 != null) {
            textView8.setText(X0("ola", strY1, str));
        }
        if (textView9 != null) {
            textView9.setText(X0("porter", strY1, str));
        }
        if (textView10 != null) {
            textView10.setText(X0("uber", strY1, str));
        }
        View view2 = this.v2;
        if (view2 != null) {
            view2.setVisibility(zEquals ? 0 : 8);
        }
        if (zEquals) {
            ArrayList arrayListZ1 = z1();
            this.s1 = true;
            try {
                CheckBox checkBox = this.w2;
                if (checkBox != null) {
                    checkBox.setChecked(arrayListZ1.contains("rapido"));
                }
                CheckBox checkBox2 = this.x2;
                if (checkBox2 != null) {
                    checkBox2.setChecked(arrayListZ1.contains("ola"));
                }
                CheckBox checkBox3 = this.y2;
                if (checkBox3 != null) {
                    checkBox3.setChecked(arrayListZ1.contains("porter"));
                }
                CheckBox checkBox4 = this.z2;
                if (checkBox4 != null) {
                    checkBox4.setChecked(arrayListZ1.contains("uber"));
                }
                i = 0;
                this.s1 = false;
            } catch (Throwable th) {
                this.s1 = false;
                throw th;
            }
        } else {
            i = 0;
        }
        int size = z1().size();
        boolean z4 = (!zEquals || size >= 2) ? 1 : i;
        TextView textView11 = this.Z1;
        if (textView11 != null) {
            if (zEquals) {
                if (size >= 2) {
                    sb = new StringBuilder("Combo ready: ");
                    sb.append(strD1);
                    sb.append(" • ");
                    strB0 = b0(strY1);
                } else {
                    string = "Pick 2 or more apps to unlock premium Combo pricing and platform-specific filter presets.";
                }
                textView11.setText(string);
            } else {
                sb = new StringBuilder("Selected: ");
                sb.append(strD1);
                sb.append(" • ");
                sb.append(b0(strY1));
                strB0 = ". Premium activates instantly after payment.";
            }
            sb.append(strB0);
            string = sb.toString();
            textView11.setText(string);
        }
        View view3 = this.n2;
        if (view3 != null) {
            view3.setVisibility(q2() ? i : 8);
        }
        View view4 = this.o2;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        View view5 = this.p2;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.q2;
        if (view6 != null) {
            view6.setVisibility(8);
        }
        Button button5 = this.E2;
        if (button5 != null) {
            button5.setText("BUY NOW • ₹" + i8);
            this.E2.setEnabled(z4);
        }
        Button button6 = this.F2;
        if (button6 != null) {
            button6.setText(z4 != 0 ? "BUY COMBO • ₹" + i8 + " / " + b0(strY1).toUpperCase(Locale.US) : "SELECT 2+ APPS TO CONTINUE");
            this.F2.setVisibility(zEquals ? i : 8);
            boolean z5 = (z4 == 0 || !c1("combo", strY1)) ? i : 1;
            this.F2.setEnabled(z5);
            this.F2.setAlpha(z5 != 0 ? 1.0f : 0.55f);
        }
        TextView textView12 = this.c2;
        if (textView12 == null) {
            str2 = "";
            i2 = iY0;
        } else {
            if (size < 2) {
                textView12.setText("💎 Pick 2 or more apps to build your combo");
            } else if (c1("combo", strY1)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) "💎 ").append((CharSequence) String.valueOf(size)).append((CharSequence) " apps • ").append((CharSequence) b0(strY1)).append((CharSequence) "\n");
                i2 = iY0;
                int i12 = 1;
                spannableStringBuilder.append((CharSequence) g1(str, i2, i8, true));
                int iY1 = i;
                for (String str3 : z1()) {
                    if (!c1(str3, strY1)) {
                        i12 = i;
                    }
                    iY1 += Y0(str3, strY1);
                }
                int i13 = i12 != 0 ? iY1 - i8 : i;
                if (i13 > 0) {
                    spannableStringBuilder.append((CharSequence) "\n✅ You save ₹").append((CharSequence) String.valueOf(i13)).append((CharSequence) " vs buying separately (₹").append((CharSequence) String.valueOf(iY1)).append((CharSequence) ")");
                }
                if (!z3 || i11 <= 0) {
                    str2 = "";
                } else {
                    str2 = "";
                    spannableStringBuilder.append((CharSequence) "\n🎉 ").append((CharSequence) this.J.getString("selectedOfferCode", str2)).append((CharSequence) " applied • extra ");
                    spannableStringBuilder.append((CharSequence) (i9 > 0 ? i9 + "% OFF" : th0.g("₹", i11, " OFF")));
                }
                this.c2.setText(spannableStringBuilder);
            } else {
                this.c2.setText("💎 Loading prices…");
            }
            str2 = "";
            i2 = iY0;
        }
        String string3 = this.J.getString("selectedOfferCode", str2);
        EditText editText = this.A2;
        if (editText != null && TextUtils.isEmpty(editText.getText().toString()) && !string3.isEmpty()) {
            this.A2.setText(string3);
        }
        TextView textView13 = this.a2;
        if (textView13 != null) {
            String str4 = "Promo codes work on the 1 Month plan.";
            String str5 = zEquals2 != 0 ? "Enter a promo code and tap APPLY." : "Promo codes work on the 1 Month plan.";
            if (string3.isEmpty()) {
                str4 = str5;
            } else if (zEquals2) {
                if (!z3) {
                    str4 = "Offer changed. Tap APPLY to validate it for this plan.";
                } else if (string3.startsWith("WBACK_")) {
                    str4 = "✅ Welcome Back applied — ₹" + i2 + " − ₹" + (i2 - i8) + " = ₹" + i8;
                } else {
                    str4 = "✅ " + string3 + " applied — pay ₹" + i8 + " only.";
                }
            }
            textView13.setText(str4);
        }
    }

    public final void l2() {
        if (!y0()) {
            m2(h0());
            return;
        }
        ArrayList arrayListV = v();
        if (arrayListV.isEmpty()) {
            m2("rapido");
            m2("ola");
        } else {
            Iterator it = arrayListV.iterator();
            while (it.hasNext()) {
                m2((String) it.next());
            }
        }
    }

    public final void m1(boolean z) {
        if (this.J.getBoolean("loggedIn", false)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((z || va0.i == null || jCurrentTimeMillis - this.Q >= 120000) && this.U.compareAndSet(false, true)) {
                this.Q = jCurrentTimeMillis;
                new Thread(new pw(this, 8)).start();
            }
        }
    }

    public final void m2(final String str) {
        final String string = this.J.getString("userId", "");
        if (string.isEmpty()) {
            return;
        }
        final float fP0 = p0("minFare", str);
        final float fP1 = p0("maxFare", str);
        final float fP2 = p0("maxPickupKm", str);
        final float fP3 = p0("minDropKm", str);
        final boolean z = this.J.getBoolean("autoAccept", false);
        final String strR0 = r0("filterMode", str, "fare");
        final String strR1 = r0("dropKeywords", str, "");
        final boolean z2 = this.J.getBoolean("includeBonusInFare." + Q1(str), this.J.getBoolean("includeBonusInFare", true));
        final boolean z3 = this.J.getBoolean("scheduleEnabled." + Q1(str), this.J.getBoolean("scheduleEnabled", false));
        final String strR2 = r0("scheduleStart", str, "06:00");
        final String strR3 = r0("scheduleEnd", str, "23:00");
        boolean z4 = false;
        if (this.J.getBoolean("rejectModeEnabled." + Q1(str), false) && this.J.getBoolean("rejectModeAllowed", false)) {
            z4 = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(Math.round(fP0 * 100.0f));
        sb.append("|");
        sb.append(Math.round(fP1 * 100.0f));
        sb.append("|");
        sb.append(Math.round(fP2 * 100.0f));
        sb.append("|");
        sb.append(Math.round(100.0f * fP3));
        sb.append("|");
        sb.append(oo0.C0(strR0));
        sb.append("|");
        sb.append(strR1 == null ? "" : strR1.trim());
        sb.append("|");
        sb.append(z2);
        sb.append("|");
        sb.append(z3);
        sb.append("|");
        sb.append(I0(strR2, "06:00"));
        sb.append("|");
        sb.append(I0(strR3, "23:00"));
        sb.append("|");
        sb.append(z4);
        this.J.edit().putBoolean("filterSyncPending", true).putString("filterSyncCategory", str).putString("filterSyncSignature", sb.toString()).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
        final boolean z5 = z4;
        new Thread(new Runnable() { // from class: x.ev
            @Override // java.lang.Runnable
            public final void run() {
                float f = fP0;
                float f2 = fP1;
                float f3 = fP2;
                float f4 = fP3;
                String str2 = strR0;
                String str3 = strR1;
                boolean z6 = z2;
                boolean z7 = z3;
                String str4 = strR2;
                String str5 = strR3;
                boolean z8 = z5;
                String str6 = string;
                boolean z9 = z;
                String str7 = str;
                int i = MainActivity.Q3;
                MainActivity mainActivity = this.f;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api/fc/auth/heartbeat"));
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                    String strL = oo0.L(mainActivity);
                    if (!strL.isEmpty()) {
                        httpURLConnectionA.setRequestProperty("x-session-token", strL);
                    }
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setConnectTimeout(6000);
                    httpURLConnectionA.setReadTimeout(6000);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("minFare", f);
                    jSONObject.put("maxFare", f2);
                    jSONObject.put("maxPickupKm", f3);
                    jSONObject.put("minDropKm", f4);
                    jSONObject.put("filterMode", str2);
                    jSONObject.put("dropKeywords", str3);
                    jSONObject.put("includeBonus", z6);
                    jSONObject.put("scheduleEnabled", z7);
                    jSONObject.put("scheduleStart", str4);
                    jSONObject.put("scheduleEnd", str5);
                    jSONObject.put("rejectModeEnabled", z8);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("userId", str6);
                    jSONObject2.put("deviceId", o6.M(mainActivity));
                    MainActivity.e1(jSONObject2);
                    long j = mainActivity.J.getLong("serviceHeartbeatAt", 0L);
                    jSONObject2.put("accessibilityOn", KeepaliveReceiver.a(mainActivity) && j > 0 && System.currentTimeMillis() - j < 120000);
                    jSONObject2.put("autoAcceptOn", z9);
                    String str8 = "rapido";
                    String string2 = mainActivity.J.getString("category", str8);
                    if ("ola".equals(string2)) {
                        jSONObject2.put("activeApp", "ola");
                    } else {
                        boolean zEquals = str8.equals(string2);
                        Object obj = str8;
                        if (!zEquals) {
                            obj = JSONObject.NULL;
                        }
                        jSONObject2.put("activeApp", obj);
                    }
                    jSONObject2.put("category", string2);
                    jSONObject2.put("filterCategory", str7);
                    jSONObject2.put("filters", jSONObject);
                    String string3 = jSONObject2.toString();
                    OutputStream outputStream = httpURLConnectionA.getOutputStream();
                    outputStream.write(string3.getBytes(StandardCharsets.UTF_8));
                    outputStream.close();
                    if (httpURLConnectionA.getResponseCode() >= 200) {
                    }
                    httpURLConnectionA.disconnect();
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }).start();
    }

    public final void n1() {
        String str;
        if (this.W0 == null) {
            return;
        }
        boolean z = this.J.getBoolean("rejectModeAllowed", false);
        boolean z2 = z && RideAutoAcceptService.t2(this, this.J) && this.J.getBoolean(K("rejectModeEnabled"), false);
        this.W0.setEnabled(z && RideAutoAcceptService.t2(this, this.J));
        if (this.W0.isChecked() != z2) {
            this.u3 = true;
            try {
                this.W0.setChecked(z2);
                this.u3 = false;
            } catch (Throwable th) {
                this.u3 = false;
                throw th;
            }
        }
        TextView textView = this.X0;
        if (textView != null) {
            if (!z) {
                str = "Locked - admin access required";
            } else if (RideAutoAcceptService.t2(this, this.J)) {
                str = z2 ? "ON - filter mismatch rides reject instantly" : "OFF - unmatched rides stay on screen";
            } else {
                str = "Activate a plan to use";
            }
            textView.setText(str);
        }
    }

    public final void n2(boolean z) {
        SwitchMaterial switchMaterial = this.Z2;
        if (switchMaterial == null) {
            return;
        }
        this.D = true;
        try {
            switchMaterial.setChecked(z);
        } finally {
            this.D = false;
        }
    }

    public final float o0(String str) {
        String strK = K(str);
        return this.J.contains(strK) ? this.J.getFloat(strK, 0.0f) : this.J.getFloat(str, 0.0f);
    }

    public final void o1() {
        String str;
        String str2;
        if (this.M3 == null || this.K3 == null) {
            return;
        }
        String[] strArr = v50.a;
        boolean z = hf.c;
        boolean zL = v50.l(this);
        TextView textView = this.M3;
        if (z) {
            str = "● Power Running";
        } else {
            str = zL ? "⚡ Connect" : "Power Setup";
        }
        textView.setText(str);
        TextView textView2 = this.K3;
        if (z) {
            str2 = "Connected and authorized for FastClicker";
        } else {
            str2 = zL ? "Offline. Tap to connect" : "Open built-in Power Link setup";
        }
        textView2.setText(str2);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        GradientDrawable gradientDrawable = z ? new GradientDrawable(orientation, new int[]{Color.parseColor("#0E9F6E"), Color.parseColor("#18B981")}) : new GradientDrawable(orientation, new int[]{getColor(R.color.colorPrimary), getColor(R.color.colorViolet)});
        gradientDrawable.setCornerRadius(a0(16));
        gradientDrawable.setStroke(a0(1), Color.parseColor(z ? "#667DFFB2" : "#99F5C451"));
        this.M3.setBackground(gradientDrawable);
        LinearLayout linearLayout = this.L3;
        if (linearLayout != null) {
            linearLayout.setClickable(true);
            this.L3.setEnabled(true);
        }
    }

    public final void o2() {
        int i;
        if (this.Y0 == null) {
            return;
        }
        String string = this.J.getString("category", "rapido");
        if ("combo".equals(string)) {
            i = R.id.rbCombo;
        } else if ("ola".equals(string)) {
            i = R.id.rbOla;
        } else if ("uber".equals(string)) {
            i = R.id.rbUber;
        } else {
            i = "rapido".equals(string) ? R.id.rbRapido : -1;
        }
        if (this.Y0.getCheckedRadioButtonId() != i) {
            this.p3 = true;
            try {
                if (i == -1) {
                    this.Y0.clearCheck();
                } else {
                    this.Y0.check(i);
                }
                this.p3 = false;
            } catch (Throwable th) {
                this.p3 = false;
                throw th;
            }
        }
    }

    @Override // x.um, androidx.activity.a, x.tc, android.app.Activity
    public final void onCreate(Bundle bundle) {
        li qs0Var;
        NotificationManager notificationManager;
        SystemClock.uptimeMillis();
        SharedPreferences sharedPreferences = getSharedPreferences("fc_prefs", 0);
        this.J = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("darkMode", false);
        f4.i(z ? 2 : 1);
        super.onCreate(bundle);
        oo0.c0(this);
        if (!"A9A7C1C519938B31C0EA15516A4CBC3F55780E5AB994CC3FD443F347352EC549".equals(o6.K(this))) {
            Toast.makeText(this, "FastClicker security check failed. Install the official APK.", 1).show();
            finish();
            return;
        }
        setContentView(R.layout.activity_main);
        this.F3 = new o60(findViewById(android.R.id.content));
        View viewFindViewById = findViewById(android.R.id.content);
        zg zgVar = new zg(7);
        WeakHashMap weakHashMap = lp0.a;
        cp0.l(viewFindViewById, zgVar);
        Window window = getWindow();
        vs vsVar = new vs(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            ss0 ss0Var = new ss0(window.getInsetsController(), vsVar);
            ss0Var.j = window;
            qs0Var = ss0Var;
        } else if (i >= 30) {
            rs0 rs0Var = new rs0(window.getInsetsController(), vsVar);
            rs0Var.j = window;
            qs0Var = rs0Var;
        } else {
            qs0Var = i >= 26 ? new qs0(window, vsVar) : new ps0(window, vsVar);
        }
        qs0Var.u(!z);
        this.K = new Handler(Looper.getMainLooper());
        E();
        View viewFindViewById2 = findViewById(R.id.rbOla);
        View viewFindViewById3 = findViewById(R.id.rbUber);
        View viewFindViewById4 = findViewById(R.id.rbCombo);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (viewFindViewById3 != null) {
            viewFindViewById3.setVisibility(0);
        }
        if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
        }
        o2();
        p2();
        l1();
        if (Build.VERSION.SDK_INT >= 26 && (notificationManager = (NotificationManager) getSystemService("notification")) != null) {
            NotificationChannel notificationChannelX = x.x();
            notificationChannelX.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannelX);
            notificationManager.createNotificationChannel(x.A());
        }
        this.h1.setText(z ? "☀" : "☾");
        int i2 = 4;
        th0.m(this, 4, this.h1);
        if (!this.J.getBoolean("loggedIn", false)) {
            V1();
        } else if (G0()) {
            c2();
        } else {
            W1();
        }
        if (getIntent() != null && "com.fastclicker.OPEN_WIZARD".equals(getIntent().getAction()) && this.J.getBoolean("loggedIn", false)) {
            c2();
        }
        if (getIntent() != null && "android.intent.action.VIEW".equals(getIntent().getAction()) && getIntent().getData() != null && "payment".equals(getIntent().getData().getHost()) && this.J.getBoolean("loggedIn", false)) {
            N(true);
        }
        getWindow().getDecorView().post(new pw(this, i2));
    }

    @Override // x.r3, x.um, android.app.Activity
    public final void onDestroy() {
        AlertDialog alertDialog = og0.c;
        if (alertDialog != null && alertDialog.getOwnerActivity() == this) {
            og0.c.dismiss();
        }
        jm0 jm0Var = this.g3;
        if (jm0Var != null) {
            try {
                TextToSpeech textToSpeech = jm0Var.b;
                if (textToSpeech != null) {
                    textToSpeech.stop();
                    jm0Var.b.shutdown();
                }
            } catch (Exception unused) {
            }
            try {
                jm0Var.b = null;
                jm0Var.c = false;
            } catch (Exception unused2) {
            }
            this.g3 = null;
        }
        Handler handler = this.K;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        try {
            AlertDialog alertDialog2 = this.B3;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            AlertDialog alertDialog3 = this.C3;
            if (alertDialog3 != null) {
                alertDialog3.dismiss();
            }
        } catch (Exception unused3) {
        }
        this.B3 = null;
        this.C3 = null;
        super.onDestroy();
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent != null && "com.fastclicker.OPEN_WIZARD".equals(intent.getAction()) && this.J.getBoolean("loggedIn", false)) {
            c2();
        }
        if (intent != null && "android.intent.action.VIEW".equals(intent.getAction()) && intent.getData() != null && "payment".equals(intent.getData().getHost()) && this.J.getBoolean("loggedIn", false)) {
            N(true);
        }
    }

    @Override // x.um, android.app.Activity
    public final void onPause() {
        v50.d.remove(this.J3);
        super.onPause();
        try {
            RideAutoAcceptService.P4 = false;
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        } catch (Exception unused) {
        }
        al alVar = this.G0;
        if (alVar != null) {
            this.J.unregisterOnSharedPreferenceChangeListener(alVar);
            this.G0 = null;
        }
        uw uwVar = this.L;
        if (uwVar != null) {
            this.K.removeCallbacks(uwVar);
        }
        uw uwVar2 = this.M;
        if (uwVar2 != null) {
            this.K.removeCallbacks(uwVar2);
        }
        g2();
        h2();
        o60 o60Var = this.F3;
        if (o60Var != null) {
            Iterator it = o60Var.b.iterator();
            if (it.hasNext()) {
                th0.n(it.next());
                throw null;
            }
            for (View view : o60Var.c) {
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
            }
        }
        uw uwVar3 = this.o3;
        if (uwVar3 != null) {
            this.K.removeCallbacks(uwVar3);
            this.o3 = null;
        }
    }

    @Override // x.um, androidx.activity.a, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1001) {
            L();
        }
        if (i == 1002) {
            L();
        }
    }

    @Override // x.um, android.app.Activity
    public final void onResume() {
        Handler handler;
        LinearLayout linearLayout;
        super.onResume();
        va0.S(this.J);
        int i = 0;
        int i2 = 1;
        if (this.J.getBoolean("loggedIn", false)) {
            if (this.J.getBoolean("autoAccept", false)) {
                oo0.c1(this, this.J);
            }
            m1(true);
        }
        P();
        o1();
        pw pwVar = this.J3;
        if (pwVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = v50.d;
            if (!copyOnWriteArrayList.contains(pwVar)) {
                copyOnWriteArrayList.add(pwVar);
            }
        } else {
            String[] strArr = v50.a;
        }
        v50.F(this, true);
        X1();
        if (this.J.getBoolean("loggedIn", false)) {
            new Thread(new pw(this, 5), "fc-update-resume").start();
        }
        if (this.F3 != null && (linearLayout = this.H0) != null && linearLayout.getVisibility() == 0) {
            this.F3.getClass();
        }
        try {
            x2();
        } catch (Exception unused) {
        }
        try {
            if (this.J.getBoolean("loggedIn", false) && this.J.getBoolean("autoAccept", false) && RideAutoAcceptService.O4 == null && KeepaliveReceiver.a(this)) {
                new Thread(new sw(getApplicationContext(), i), "fc-a11y-resume").start();
            }
        } catch (Throwable unused2) {
        }
        try {
            int i3 = this.G3;
            if (i3 == -1) {
                i3 = R.id.navHome;
            }
            B(i3);
        } catch (Exception unused3) {
        }
        try {
            RideAutoAcceptService.P4 = true;
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
            if (rideAutoAcceptService != null && (handler = rideAutoAcceptService.f) != null) {
                handler.post(new ub0(rideAutoAcceptService, i));
            }
        } catch (Exception unused4) {
        }
        if (this.J.getBoolean("loggedIn", false)) {
            al alVar = new al(i2, this);
            this.G0 = alVar;
            this.J.registerOnSharedPreferenceChangeListener(alVar);
            if (this.q0.getVisibility() == 0) {
                this.K.postDelayed(new pw(this, 6), 150L);
            } else if (this.H0.getVisibility() == 0 && this.z3) {
                this.H0.postDelayed(new pw(this, 7), 250L);
            }
        }
    }

    public final float p0(String str, String str2) {
        String str3 = str + "." + Q1(str2);
        return this.J.contains(str3) ? this.J.getFloat(str3, 0.0f) : this.J.getFloat(str, 0.0f);
    }

    public final void p1() {
        if (this.X2 == null || this.Y2 == null) {
            return;
        }
        String string = this.J.getString("category", "rapido");
        boolean z = !"ola".equals(string);
        boolean z2 = !"rapido".equals(string);
        this.X2.setVisibility(z ? 0 : 8);
        this.Y2.setVisibility(z2 ? 0 : 8);
    }

    public final void p2() {
        int i;
        RadioGroup radioGroup;
        if (this.Z0 == null || this.a1 == null) {
            return;
        }
        String string = this.J.getString("purchaseCategory", "rapido");
        if ("combo".equals(string)) {
            i = R.id.rbPlanCombo;
        } else if ("porter".equals(string)) {
            i = R.id.rbPlanPorter;
        } else if ("uber".equals(string)) {
            i = R.id.rbPlanUber;
        } else {
            i = "ola".equals(string) ? R.id.rbPlanOla : R.id.rbPlanRapido;
        }
        this.p3 = true;
        try {
            if ("uber".equals(string) || "combo".equals(string)) {
                this.Z0.clearCheck();
                if (this.a1.getCheckedRadioButtonId() != i) {
                    radioGroup = this.a1;
                    radioGroup.check(i);
                }
            } else {
                this.a1.clearCheck();
                if (this.Z0.getCheckedRadioButtonId() != i) {
                    radioGroup = this.Z0;
                    radioGroup.check(i);
                }
            }
            this.p3 = false;
            View view = this.v2;
            if (view != null) {
                view.setVisibility("combo".equals(string) ? 0 : 8);
            }
            z(i);
        } catch (Throwable th) {
            this.p3 = false;
            throw th;
        }
    }

    public final String q0(String str, String str2) {
        String strK = K(str);
        return this.J.contains(strK) ? this.J.getString(strK, str2) : this.J.getString(str, str2);
    }

    public final void q1(LinearLayout linearLayout, TextView textView, boolean z) {
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        ArrayList arrayListC0 = C0();
        int i = 8;
        int i2 = 0;
        if (textView != null) {
            textView.setVisibility(arrayListC0.isEmpty() ? 0 : 8);
        }
        int i3 = 0;
        while (i3 < arrayListC0.size()) {
            String str = (String) arrayListC0.get(i3);
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(i2);
            linearLayout2.setGravity(16);
            linearLayout2.setBackgroundResource(R.drawable.area_chip_bg);
            linearLayout2.setPadding(a0(14), a0(9), a0(10), a0(9));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = a0(i);
            linearLayout2.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(this);
            textView2.setText("📍");
            textView2.setTextSize(13.0f);
            textView2.setPadding(i2, i2, a0(i), i2);
            linearLayout2.addView(textView2);
            TextView textView3 = new TextView(this);
            textView3.setText(str);
            textView3.setTextColor(getColor(R.color.colorOnSurface));
            textView3.setTextSize(13.5f);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout2.addView(textView3, new LinearLayout.LayoutParams(i2, -2, 1.0f));
            TextView textView4 = new TextView(this);
            textView4.setText("×");
            textView4.setTextColor(getColor(R.color.colorRed));
            textView4.setTextSize(22.0f);
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
            textView4.setGravity(17);
            textView4.setMinWidth(a0(36));
            textView4.setOnClickListener(new kw(this, str, linearLayout, textView, 0));
            linearLayout2.addView(textView4);
            linearLayout.addView(linearLayout2);
            if (z && i3 == arrayListC0.size() - 1) {
                linearLayout2.setAlpha(0.0f);
                linearLayout2.setTranslationY(a0(10));
                linearLayout2.animate().alpha(1.0f).translationY(0.0f).setDuration(260L).start();
            }
            i3++;
            i = 8;
            i2 = 0;
        }
        r2();
    }

    public final boolean q2() {
        if (!this.J.getBoolean("newUserComboTrialEnabled", false) || !this.J.getBoolean("newUserComboTrialEnabled", false)) {
            return false;
        }
        long jV0 = V0(this.J.getString("userCreatedAt", ""));
        if (jV0 <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jV0;
        return jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= TimeUnit.DAYS.toMillis(1L) && !this.J.getBoolean("newUserComboTrialUsed", false);
    }

    public final String r0(String str, String str2, String str3) {
        String str4 = str + "." + Q1(str2);
        return this.J.contains(str4) ? this.J.getString(str4, str3) : this.J.getString(str, str3);
    }

    public final void r1() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llDropKeywordChips);
        TextView textView = (TextView) findViewById(R.id.tvDropKeywordsEmpty);
        if (linearLayout == null || this.j3 == null) {
            return;
        }
        linearLayout.removeAllViews();
        ArrayList<String> arrayListS0 = S0(this.j3.getText().toString());
        if (textView != null) {
            textView.setVisibility(arrayListS0.isEmpty() ? 0 : 8);
        }
        for (String str : arrayListS0) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setBackgroundResource(R.drawable.hero_glass_tile_bg);
            linearLayout2.setPadding(a0(14), a0(9), a0(10), a0(9));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = a0(8);
            linearLayout2.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(this);
            textView2.setText("📍");
            textView2.setTextSize(13.0f);
            textView2.setPadding(0, 0, a0(8), 0);
            linearLayout2.addView(textView2);
            TextView textView3 = new TextView(this);
            textView3.setText(str);
            textView3.setTextColor(-1);
            textView3.setTextSize(13.5f);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout2.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView4 = new TextView(this);
            textView4.setText("×");
            textView4.setTextColor(-1);
            textView4.setTextSize(22.0f);
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
            textView4.setGravity(17);
            textView4.setMinWidth(a0(36));
            textView4.setOnClickListener(new kv(0, this, str));
            linearLayout2.addView(textView4);
            linearLayout.addView(linearLayout2);
        }
    }

    public final void r2() {
        String str;
        TextView textView = (TextView) findViewById(R.id.tvAreaBlockStatus);
        if (textView == null) {
            return;
        }
        int size = C0().size();
        boolean z = this.J.getBoolean("areaBlockEnabled", false);
        if (size == 0) {
            str = "Off";
        } else if (z) {
            str = size + " areas";
        } else {
            str = "Paused";
        }
        textView.setText(str);
    }

    public final void s1(LinearLayout linearLayout, TextView textView) {
        if (linearLayout == null || this.j3 == null) {
            return;
        }
        linearLayout.removeAllViews();
        ArrayList<String> arrayListS0 = S0(this.j3.getText().toString());
        if (textView != null) {
            textView.setVisibility(arrayListS0.isEmpty() ? 0 : 8);
        }
        for (String str : arrayListS0) {
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(16);
            linearLayout2.setBackgroundResource(R.drawable.area_chip_bg);
            linearLayout2.setPadding(a0(14), a0(9), a0(10), a0(9));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = a0(8);
            linearLayout2.setLayoutParams(layoutParams);
            TextView textView2 = new TextView(this);
            textView2.setText("🏠");
            textView2.setTextSize(13.0f);
            textView2.setPadding(0, 0, a0(8), 0);
            linearLayout2.addView(textView2);
            TextView textView3 = new TextView(this);
            textView3.setText(str);
            textView3.setTextColor(getColor(R.color.colorOnSurface));
            textView3.setTextSize(13.5f);
            textView3.setMaxLines(1);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout2.addView(textView3, new LinearLayout.LayoutParams(0, -2, 1.0f));
            TextView textView4 = new TextView(this);
            textView4.setText("×");
            textView4.setTextColor(getColor(R.color.colorRed));
            textView4.setTextSize(22.0f);
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
            textView4.setGravity(17);
            textView4.setMinWidth(a0(36));
            textView4.setOnClickListener(new kw(this, str, linearLayout, textView, 1));
            linearLayout2.addView(textView4);
            linearLayout.addView(linearLayout2);
        }
    }

    public final void s2() {
        int color;
        int color2;
        String str;
        int color3;
        int color4;
        String str2;
        SeekBar seekBar = this.l1;
        if (seekBar != null && this.n1 != null && this.p1 != null) {
            int progress = seekBar.getProgress();
            this.n1.setText(progress + " km");
            if (progress == 0) {
                color3 = getColor(R.color.colorSliderAccent);
                color4 = getColor(R.color.colorSliderAccent);
                str2 = "No pickup distance limit";
            } else if (progress <= 1) {
                color3 = getColor(R.color.colorSliderAlert);
                color4 = getColor(R.color.colorRed);
                str2 = "Very low pickup radius - risk of missing rides";
            } else if (progress > 15) {
                color3 = getColor(R.color.colorSliderAlert);
                color4 = getColor(R.color.colorRed);
                str2 = "Very high pickup radius can reduce accepted rides";
            } else if (progress > 8) {
                color3 = getColor(R.color.colorSliderWarning);
                color4 = getColor(R.color.colorAmber);
                str2 = "High pickup radius may reduce ride quality";
            } else {
                color3 = getColor(R.color.colorSliderSafe);
                color4 = getColor(R.color.colorGreen);
                str2 = "Good pickup radius for most areas";
            }
            this.p1.setText(str2);
            this.p1.setTextColor(color4);
            F1(this.l1, color3);
        }
        SeekBar seekBar2 = this.m1;
        if (seekBar2 == null || this.o1 == null || this.q1 == null) {
            return;
        }
        int progress2 = seekBar2.getProgress();
        this.o1.setText(progress2 + " km");
        if (progress2 == 0) {
            color = getColor(R.color.colorSliderAccent);
            color2 = getColor(R.color.colorSliderAccent);
            str = "No drop minimum";
        } else if (progress2 > 15) {
            color = getColor(R.color.colorSliderAlert);
            color2 = getColor(R.color.colorRed);
            str = "Very high drop minimum may skip many rides";
        } else if (progress2 > 10) {
            color = getColor(R.color.colorSliderWarning);
            color2 = getColor(R.color.colorAmber);
            str = "Drop threshold entering high range";
        } else {
            color = getColor(R.color.colorSliderSafe);
            color2 = getColor(R.color.colorGreen);
            str = "Accepts rides with at least this drop distance";
        }
        this.q1.setText(str);
        this.q1.setTextColor(color2);
        F1(this.m1, color);
    }

    public final boolean t0() {
        if (this.J.getLong("planVerifiedAt", 0L) <= 0) {
            return false;
        }
        String strTrim = this.J.getString("deviceId", "").trim();
        if (!o6.y(this, strTrim)) {
            return false;
        }
        String string = this.J.getString("userId", "");
        String string2 = this.J.getString("planId", "");
        String string3 = this.J.getString("planCategory", "");
        long j = this.J.getLong("planExpiry", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.J.getBoolean("appOnline", false);
        this.J.getBoolean("autoAcceptAllowed", false);
        return oo0.e(true, true, string, strTrim, string2, string3, j, jCurrentTimeMillis, this.J.getBoolean("isTrial", false), this.J.getString("trialMode", ""), this.J.getInt("trialRidesLeft", 0));
    }

    public final void t1(int i) {
        Button button;
        int i2 = 1;
        if (i == 0 && KeepaliveReceiver.a(this)) {
            this.I = 1;
            t1(1);
            return;
        }
        if (i == 1 && w0()) {
            this.I = 2;
            t1(2);
            return;
        }
        if (i == 2 && z0()) {
            this.I = 3;
            t1(3);
            return;
        }
        if (i == 3 && Settings.canDrawOverlays(this)) {
            this.I = 4;
            j0();
            return;
        }
        int color = getColor(R.color.colorPrimary);
        int color2 = getColor(R.color.colorCardBorder);
        this.y0.setBackgroundColor(i >= 0 ? color : color2);
        this.z0.setBackgroundColor(i >= 1 ? color : color2);
        this.A0.setBackgroundColor(i >= 2 ? color : color2);
        View view = this.B0;
        if (i < 3) {
            color = color2;
        }
        view.setBackgroundColor(color);
        LinearLayout linearLayout = this.C0;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            LinearLayout linearLayout2 = this.C0;
            if (i <= 0) {
                linearLayout2.setVisibility(8);
            } else {
                linearLayout2.setVisibility(0);
                String[] strArr = {"🛡 Accessibility Service", "🔋 Battery Optimization", "🔔 Notifications"};
                int iMin = Math.min(i, 3);
                float f = getResources().getDisplayMetrics().density;
                int i3 = (int) (8.0f * f);
                int i4 = (int) (f * 12.0f);
                for (int i5 = 0; i5 < iMin; i5++) {
                    LinearLayout linearLayout3 = new LinearLayout(this);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(16);
                    linearLayout3.setBackgroundResource(R.drawable.badge_active_bg);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, 0, 0, i3);
                    linearLayout3.setLayoutParams(layoutParams);
                    linearLayout3.setPadding(i4, i4, i4, i4);
                    TextView textView = new TextView(this);
                    textView.setText("✅");
                    textView.setTextSize(18.0f);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.setMarginEnd(i4);
                    textView.setLayoutParams(layoutParams2);
                    linearLayout3.addView(textView);
                    TextView textView2 = new TextView(this);
                    textView2.setText(strArr[i5] + " — Done");
                    textView2.setTextColor(getColor(R.color.colorGreen));
                    textView2.setTextSize(13.0f);
                    textView2.setTypeface(null, 1);
                    linearLayout3.addView(textView2);
                    this.C0.addView(linearLayout3);
                }
            }
        }
        this.x0.setOnClickListener(null);
        this.x0.setVisibility(8);
        this.w0.setOnClickListener(null);
        if (i == 0) {
            this.r0.setText("Step 1 of 4  •  Accessibility");
            this.s0.setText("🛡");
            this.t0.setText("Turn on Accessibility");
            this.u0.setText("FastClicker reads ride requests on your screen and accepts them for you.\n\nOpen the list, tap FastClicker and switch it on.\n\nSwitch greyed out? Open App info, tap ⋮ and choose “Allow restricted settings”.");
            this.w0.setText("Open Accessibility");
            H1("✓  Turned on", "Required  •  not turned on yet", KeepaliveReceiver.a(this));
            th0.m(this, 0, this.w0);
            return;
        }
        if (i == 1) {
            this.r0.setText("Step 2 of 4  •  Battery");
            this.s0.setText("🔋");
            this.t0.setText("Set Battery to Unrestricted");
            this.u0.setText("So Android never puts FastClicker to sleep while you drive.\n\nOpen the page and choose “Unrestricted” (or “Don’t optimize”).");
            this.w0.setText("Open Battery Settings");
            H1("✓  Unrestricted", "Required  •  not set yet", w0());
            button = this.w0;
        } else {
            if (i == 2) {
                this.r0.setText("Step 3 of 4  •  Notifications");
                this.s0.setText("🔔");
                this.t0.setText("Allow Notifications");
                this.u0.setText("Accepted rides, a lost connection and plan reminders reach you instantly.");
                this.w0.setText("Allow Notifications");
                H1("✓  Allowed", "Required  •  not allowed yet", z0());
                th0.m(this, 2, this.w0);
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                j0();
                return;
            }
            this.r0.setText("Step 4 of 4  •  Display over other apps");
            this.s0.setText("🪟");
            this.t0.setText("Allow Display over other apps");
            this.u0.setText("So FastClicker can show its accepted-ride popup on top of your ride app.\n\nOpen the page and switch FastClicker on.");
            this.w0.setText("Open Display Settings");
            H1("✓  Allowed", "Required  •  not allowed yet", Settings.canDrawOverlays(this));
            button = this.w0;
            i2 = 3;
        }
        th0.m(this, i2, button);
    }

    public final void t2() {
        TextView textView;
        String str;
        if (this.k3 == null) {
            return;
        }
        float f = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()).equals(this.J.getString("earningsDate", "")) ? this.J.getFloat("dailyEarnings", 0.0f) : 0.0f;
        float f2 = this.J.getFloat("minFare", 0.0f);
        float f3 = this.J.getFloat("maxPickupKm", 0.0f);
        float f4 = this.J.getFloat("minDropKm", 0.0f);
        if (oo0.u(f2, this.J.getFloat("maxFare", 0.0f)) || (f3 <= 0.0f && f4 <= 0.0f)) {
            TextView textView2 = this.l3;
            if (textView2 != null) {
                textView2.setText("💰 TODAY EARNINGS");
            }
            this.k3.setText("Rs " + ((int) f));
            textView = this.m3;
            if (textView != null) {
                str = "🎯 Estimated from fare filter";
                textView.setText(str);
            }
        } else {
            TextView textView3 = this.l3;
            if (textView3 != null) {
                textView3.setText("🚕 TODAY RIDES");
            }
            this.k3.setText(String.valueOf(this.J.getInt("todayRides", 0)));
            textView = this.m3;
            if (textView != null) {
                str = "📍 Accepted by distance filter";
                textView.setText(str);
            }
        }
        if (this.o3 == null) {
            uw uwVar = new uw(this, 3);
            this.o3 = uwVar;
            this.K.postDelayed(uwVar, 30000L);
        }
    }

    public final boolean u0() {
        String strTrim = this.J.getString("planId", "").trim();
        String strTrim2 = this.J.getString("planType", "").trim();
        String strTrim3 = this.J.getString("planCategory", "").trim();
        return (strTrim.isEmpty() || strTrim2.isEmpty() || (!"rapido".equals(strTrim3) && !"ola".equals(strTrim3) && !"porter".equals(strTrim3) && !"uber".equals(strTrim3) && !"combo".equals(strTrim3)) || this.J.getLong("planExpiry", 0L) <= System.currentTimeMillis()) ? false : true;
    }

    public final void u1(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && !str.trim().isEmpty()) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(str.trim());
            }
        }
        this.J.edit().putString("blockedAreas", sb.toString()).apply();
    }

    public final void u2() {
        ViewGroup viewGroup;
        int iIndexOfChild;
        View viewFindViewById = findViewById(android.R.id.content);
        if (viewFindViewById == null) {
            return;
        }
        View viewFindViewWithTag = viewFindViewById.findViewWithTag("filterMinFareSection");
        RadioGroup radioGroup = this.b1;
        View view = radioGroup == null ? null : (View) radioGroup.getParent();
        if (viewFindViewWithTag != null && view != null && viewFindViewWithTag.getParent() == view.getParent() && (viewFindViewWithTag.getParent() instanceof ViewGroup) && viewGroup.indexOfChild(view) > (iIndexOfChild = (viewGroup = (ViewGroup) viewFindViewWithTag.getParent()).indexOfChild(viewFindViewWithTag))) {
            viewGroup.removeView(view);
            viewGroup.addView(view, iIndexOfChild);
        }
        String strX1 = x1();
        String[] strArr = {"filterMinFareSection", "filterMaxFareSection"};
        int i = 0;
        while (true) {
            if (i >= 2) {
                break;
            }
            View viewFindViewWithTag2 = viewFindViewById.findViewWithTag(strArr[i]);
            if (viewFindViewWithTag2 != null) {
                viewFindViewWithTag2.setVisibility(("fare".equals(strX1) || "fare_distance".equals(strX1)) ? 0 : 8);
            }
            i++;
        }
        String[] strArr2 = {"filterPickupSection", "filterDropSection"};
        for (int i2 = 0; i2 < 2; i2++) {
            View viewFindViewWithTag3 = viewFindViewById.findViewWithTag(strArr2[i2]);
            if (viewFindViewWithTag3 != null) {
                viewFindViewWithTag3.setVisibility("fare".equals(strX1) ^ true ? 0 : 8);
            }
        }
    }

    public final ArrayList v() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"rapido", "ola", "porter", "uber"};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (w(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final void v0(boolean z) {
        String string = this.J.getString("selectedOfferCode", "");
        SharedPreferences.Editor editorRemove = this.J.edit().remove("offerQuoteSignature").remove("offerBasePrice").remove("offerFinalPrice").remove("offerDiscountPercent").remove("offerDiscountAmount");
        if (!z) {
            editorRemove.remove("selectedOfferCode");
        }
        editorRemove.apply();
        if (!z || string.isEmpty() || this.K == null) {
            return;
        }
        EditText editText = this.A2;
        if (editText != null) {
            editText.setText(string);
        }
        this.K.postDelayed(new qv(this, 1), 120L);
    }

    public final void v1() {
        if (!RideAutoAcceptService.t2(this, this.J) || !B0()) {
            if (RideAutoAcceptService.t2(this, this.J)) {
                S1(this.J.getString("category", "rapido"));
                return;
            } else {
                Y1();
                return;
            }
        }
        EditText editText = this.j3;
        String strE = editText != null ? th0.e(editText) : "";
        this.J.edit().putString("dropKeywords", strE).putString(K("dropKeywords"), strE).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
        this.y3 = false;
        S();
        v2();
        l2();
        Toast.makeText(this, strE.isEmpty() ? "🧹 Keywords cleared" : "📍 Keywords saved: ".concat(strE), 0).show();
    }

    public final void v2() {
        String str;
        TextView textView;
        int i;
        float fO0 = o0("minFare");
        float fO1 = o0("maxFare");
        float fO2 = o0("maxPickupKm");
        float fO3 = o0("minDropKm");
        String strQ0 = q0("filterMode", "fare");
        String str2 = "";
        String strTrim = q0("dropKeywords", "").trim();
        boolean z = false;
        boolean z2 = this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false));
        boolean z3 = oo0.u(fO0, fO1) && ("fare".equals(strQ0) || "fare_distance".equals(strQ0));
        if ((fO2 > 0.0f || fO3 > 0.0f) && (!"fare".equals(strQ0))) {
            z = true;
        }
        if (z3 || z || (z2 && !strTrim.isEmpty())) {
            if (y0()) {
                str2 = "Combo edit: " + i0() + " filters - ";
            }
            StringBuilder sb = new StringBuilder("🎯 ");
            if (!TextUtils.isEmpty(this.T)) {
                sb.append(this.T);
                sb.append("  •  ");
            }
            sb.append(str2);
            sb.append("Active: ");
            if ("fare".equals(strQ0)) {
                str = "Fare only - ";
            } else {
                str = "fare_distance".equals(strQ0) ? "Fare + distance - " : "Distance only - ";
            }
            sb.append(str);
            if (z3) {
                sb.append("Fare >= Rs ");
                sb.append((int) fO0);
            }
            if (fO1 > 0.0f) {
                sb.append(" and <= Rs ");
                sb.append(l0(fO1));
            }
            if (z3 && z) {
                sb.append("  +  ");
            }
            if (z) {
                if (fO2 > 0.0f) {
                    sb.append("Pickup <= ");
                    sb.append(l0(fO2));
                    sb.append("km");
                }
                if (fO2 > 0.0f && fO3 > 0.0f) {
                    sb.append("  +  ");
                }
                if (fO3 > 0.0f) {
                    sb.append("Drop >= ");
                    sb.append(l0(fO3));
                    sb.append("km");
                }
            }
            if (!strTrim.isEmpty()) {
                if (z3 || z) {
                    sb.append("  +  ");
                }
                sb.append(z2 ? "Drop area: " : "Drop area keywords saved (filter OFF): ");
                sb.append(strTrim);
            }
            this.U0.setText(sb.toString());
            textView = this.U0;
            i = R.color.colorPrimary;
        } else {
            this.U0.setText("✅ No filter - all rides can be accepted");
            textView = this.U0;
            i = R.color.colorGreen;
        }
        textView.setTextColor(getColor(i));
    }

    public final boolean w(String str) {
        return vt.F(this.J.getString("planCategory", ""), this.J.getString("planPlatforms", ""), str);
    }

    public final boolean w0() {
        PowerManager powerManager = (PowerManager) getSystemService("power");
        return powerManager != null && powerManager.isIgnoringBatteryOptimizations(getPackageName());
    }

    public final void w1(String str, boolean z) {
        int i;
        this.p3 = true;
        try {
            (("uber".equals(str) || "combo".equals(str)) ? this.Z0 : this.a1).clearCheck();
            this.p3 = false;
            this.J.edit().putString("purchaseCategory", str).apply();
            if (this.v2 != null) {
                if ("combo".equals(str)) {
                    this.v2.setVisibility(0);
                    this.v2.setAlpha(0.0f);
                    this.v2.setTranslationY(-12.0f);
                    this.v2.animate().alpha(1.0f).translationY(0.0f).setDuration(220L).start();
                } else {
                    this.v2.setVisibility(8);
                }
            }
            if (z) {
                v0(true);
            }
            l1();
            if ("combo".equals(str)) {
                i = R.id.rbPlanCombo;
            } else if ("uber".equals(str)) {
                i = R.id.rbPlanUber;
            } else if ("porter".equals(str)) {
                i = R.id.rbPlanPorter;
            } else {
                i = "ola".equals(str) ? R.id.rbPlanOla : R.id.rbPlanRapido;
            }
            z(i);
        } catch (Throwable th) {
            this.p3 = false;
            throw th;
        }
    }

    public final void w2() {
        String str;
        TextView textView = (TextView) findViewById(R.id.tvGoHomeStatus);
        if (textView == null) {
            return;
        }
        int size = S0(this.J.getString(K("dropKeywords"), this.J.getString("dropKeywords", ""))).size();
        boolean z = this.J.getBoolean(K("dropFilterEnabled"), this.J.getBoolean("dropFilterEnabled", false));
        if (size == 0) {
            str = "Off";
        } else if (z) {
            str = size + " homes";
        } else {
            str = "Paused";
        }
        textView.setText(str);
    }

    public final String x() {
        String string = this.J.getString("planCategory", "");
        if (!"combo".equals(string)) {
            return J(string);
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"rapido", "ola", "porter", "uber"};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (w(str)) {
                arrayList.add(J(str));
            }
        }
        if (arrayList.isEmpty()) {
            return "Combo";
        }
        return TextUtils.join(" + ", arrayList) + " Combo";
    }

    public final boolean x0(String str) {
        if (RideAutoAcceptService.t2(this, this.J)) {
            return vt.g(str, this.J.getString("planCategory", ""), this.J.getString("planPlatforms", ""));
        }
        return false;
    }

    public final String x1() {
        int checkedRadioButtonId;
        RadioGroup radioGroup = this.b1;
        if (radioGroup == null || (checkedRadioButtonId = radioGroup.getCheckedRadioButtonId()) == R.id.rbFilterFare) {
            return "fare";
        }
        if (checkedRadioButtonId == R.id.rbFilterBoth) {
            return "fare_distance";
        }
        return checkedRadioButtonId == R.id.rbFilterDistance ? "distance" : "fare";
    }

    public final void x2() {
        String str;
        TextView textView = (TextView) findViewById(R.id.tvHealthAccessibility);
        if (textView == null) {
            return;
        }
        TextView textView2 = (TextView) findViewById(R.id.tvHealthShizuku);
        TextView textView3 = (TextView) findViewById(R.id.tvHealthOverlay);
        TextView textView4 = (TextView) findViewById(R.id.tvHealthBattery);
        TextView textView5 = (TextView) findViewById(R.id.tvHealthSummary);
        boolean zA = KeepaliveReceiver.a(this);
        boolean zJ = y10.j();
        boolean zCanDrawOverlays = Settings.canDrawOverlays(this);
        boolean zW0 = w0();
        D1(textView, "Accessibility service", zA);
        D1(textView2, "Power Link", zJ);
        D1(textView3, "Ride popup overlay", zCanDrawOverlays);
        D1(textView4, "Battery unrestricted", zW0);
        int i = (zA ? 1 : 0) + (zJ ? 1 : 0) + (zCanDrawOverlays ? 1 : 0) + (zW0 ? 1 : 0);
        if (textView5 != null) {
            if (i == 4) {
                str = "All systems ready ✔";
            } else {
                str = (4 - i) + " item(s) need attention";
            }
            textView5.setText(str);
        }
    }

    public final void y() {
        try {
            View viewFindViewById = findViewById(R.id.pageProfile);
            if (viewFindViewById instanceof ScrollView) {
                View childAt = ((ScrollView) viewFindViewById).getChildAt(0);
                if (childAt instanceof LinearLayout) {
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{getColor(R.color.colorHeroStart), getColor(R.color.colorHeroMid), getColor(R.color.colorHeroEnd)});
                    gradientDrawable.setCornerRadius(a0(22));
                    gradientDrawable.setStroke(a0(1), getColor(R.color.colorHeroStroke));
                    linearLayout.setBackground(gradientDrawable);
                    linearLayout.setPadding(a0(16), a0(16), a0(16), a0(16));
                    TextView textView = new TextView(this);
                    textView.setText("⚡");
                    textView.setTextSize(20.0f);
                    textView.setTextColor(Color.parseColor("#F5C451"));
                    textView.setGravity(17);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(1);
                    gradientDrawable2.setColor(Color.parseColor("#33FFFFFF"));
                    gradientDrawable2.setStroke(a0(1), Color.parseColor("#66F5C451"));
                    textView.setBackground(gradientDrawable2);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(a0(46), a0(46)));
                    LinearLayout linearLayout2 = new LinearLayout(this);
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(a0(14), 0, a0(10), 0);
                    TextView textView2 = new TextView(this);
                    textView2.setText("Power Link");
                    int i = -1;
                    textView2.setTextColor(-1);
                    textView2.setTextSize(16.5f);
                    textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
                    TextView textView3 = new TextView(this);
                    textView3.setTextColor(Color.parseColor("#D7DCFF"));
                    textView3.setTextSize(12.0f);
                    textView3.setLineSpacing(0.0f, 1.12f);
                    linearLayout2.addView(textView2);
                    linearLayout2.addView(textView3);
                    linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textView4 = new TextView(this);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(12.5f);
                    textView4.setGravity(17);
                    textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView4.setPadding(a0(14), a0(10), a0(14), a0(10));
                    linearLayout.addView(textView4, new LinearLayout.LayoutParams(-2, -2));
                    this.K3 = textView3;
                    this.M3 = textView4;
                    this.L3 = linearLayout;
                    o1();
                    linearLayout.setOnClickListener(new dv(this, 20));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, 0, 0, a0(14));
                    LinearLayout linearLayout3 = (LinearLayout) childAt;
                    for (int i2 = 0; i2 < linearLayout3.getChildCount(); i2++) {
                        if (T(linearLayout3.getChildAt(i2))) {
                            i = i2;
                            break;
                        }
                    }
                    linearLayout3.addView(linearLayout, i >= 0 ? i + 1 : Math.min(1, linearLayout3.getChildCount()), layoutParams);
                }
            }
        } catch (RuntimeException unused) {
        }
    }

    public final boolean y0() {
        return RideAutoAcceptService.t2(this, this.J) && "combo".equals(this.J.getString("planCategory", ""));
    }

    public final String y1() {
        String string = this.J.getString("purchaseDuration", "monthly");
        return (("day".equals(string) || "weekly".equals(string) || "15days".equals(string)) && A0(string)) ? string : "monthly";
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0261  */
    public final void y2(final boolean z) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        HashMap map;
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        final int i2;
        String str5;
        JSONArray jSONArray3;
        String str6;
        String str7;
        String str8;
        TextView textView;
        int i3;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        int i4;
        String str14;
        String str15;
        HashMap map2;
        JSONArray jSONArray4;
        String string = this.J.getString("rideHistoryJson", "[]");
        if (z || !string.equals(this.O)) {
            this.O = string;
            ScrollView scrollView = this.E1;
            int scrollY = scrollView != null ? scrollView.getScrollY() : 0;
            for (int childCount = this.F1.getChildCount() - 1; childCount >= 0; childCount--) {
                if (this.F1.getChildAt(childCount).getId() != R.id.tvLogEmpty) {
                    this.F1.removeViewAt(childCount);
                }
            }
            try {
                jSONArray = new JSONArray(string);
                while (true) {
                    str = "filter result is unknown";
                    str2 = "missed";
                    str3 = "rejected";
                    str4 = "filtered";
                    i2 = scrollY;
                    str5 = "accepted";
                    jSONArray3 = jSONArray2;
                    str6 = "app";
                    HashMap map3 = map;
                    str7 = "status";
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject == null) {
                        jSONArray4 = jSONArray3;
                        map2 = map3;
                    } else {
                        String strOptString = jSONObjectOptJSONObject.optString("status", "");
                        jSONObjectOptJSONObject.optString("app", "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("reason", "");
                        if (("accepted".equals(strOptString) || "missed".equals(strOptString) || "filtered".equals(strOptString) || "rejected".equals(strOptString)) && !("filtered".equals(strOptString) && strOptString2 != null && strOptString2.contains("filter result is unknown"))) {
                            String strOptString3 = jSONObjectOptJSONObject.optString("outcomeKey", "");
                            if (strOptString3.isEmpty()) {
                                StringBuilder sb = new StringBuilder();
                                String strOptString4 = jSONObjectOptJSONObject.optString("app", "");
                                Locale locale = Locale.ROOT;
                                sb.append(strOptString4.toLowerCase(locale));
                                sb.append("|");
                                sb.append(Math.round(jSONObjectOptJSONObject.optDouble("fare", -1.0d) * 10.0d));
                                sb.append("|");
                                sb.append(Math.round(jSONObjectOptJSONObject.optDouble("pickupKm", -1.0d) * 10.0d));
                                sb.append("|");
                                sb.append(Math.round(jSONObjectOptJSONObject.optDouble("dropKm", -1.0d) * 10.0d));
                                sb.append("|");
                                sb.append(jSONObjectOptJSONObject.optString("dropAddr", "").trim().toLowerCase(locale));
                                strOptString3 = sb.toString();
                            }
                            long jOptLong = jSONObjectOptJSONObject.optLong("time", 0L);
                            map2 = map3;
                            Long l = (Long) map2.get(strOptString3);
                            if (l == null || Math.abs(l.longValue() - jOptLong) >= 60000) {
                                map2.put(strOptString3, Long.valueOf(jOptLong));
                                jSONArray4 = jSONArray3;
                                jSONArray4.put(jSONObjectOptJSONObject);
                            } else {
                                jSONArray4 = jSONArray3;
                            }
                        } else {
                            jSONArray4 = jSONArray3;
                            map2 = map3;
                        }
                    }
                    i++;
                    jSONArray2 = jSONArray4;
                    map = map2;
                    scrollY = i2;
                }
            } catch (Exception unused) {
                jSONArray = new JSONArray();
            }
            jSONArray2 = new JSONArray();
            map = new HashMap();
            i = 0;
            JSONArray jSONArray5 = jSONArray3;
            String str16 = "time";
            String str17 = "dropKm";
            if (jSONArray5.length() == 0) {
                this.G1.setVisibility(0);
                this.I1.setText("0 rides");
                String string2 = this.J.getString("category", "rapido");
                TextView textView2 = this.H1;
                StringBuilder sb2 = new StringBuilder("Waiting for ");
                if ("combo".equals(string2)) {
                    str15 = "your combo platforms'";
                } else if ("ola".equals(string2)) {
                    str15 = "Ola";
                } else if ("uber".equals(string2)) {
                    str15 = "Uber";
                } else {
                    str15 = "porter".equals(string2) ? "Porter" : "Rapido";
                }
                sb2.append(str15);
                sb2.append(" ride history");
                textView2.setText(sb2.toString());
                this.H1.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                this.J1.setText("0");
                this.K1.setText("0");
                this.L1.setText("0");
                return;
            }
            this.G1.setVisibility(8);
            TextView textView3 = this.I1;
            StringBuilder sb3 = new StringBuilder();
            String str18 = "fare";
            sb3.append(jSONArray5.length());
            sb3.append(" rides");
            textView3.setText(sb3.toString());
            String str19 = "dropAddr";
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                str8 = str6;
                String str20 = str16;
                if (i5 >= jSONArray5.length()) {
                    break;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONArray5.optJSONObject(i5);
                JSONArray jSONArray6 = jSONArray5;
                if (jSONObjectOptJSONObject2 == null) {
                    str9 = str17;
                    str10 = str18;
                    str11 = str19;
                    str12 = str8;
                    str13 = str20;
                } else {
                    String strOptString5 = jSONObjectOptJSONObject2.optString(str7, "");
                    if (str5.equals(strOptString5)) {
                        i6++;
                    } else if (str2.equals(strOptString5)) {
                        i7++;
                    } else if (str4.equals(strOptString5) || str3.equals(strOptString5)) {
                        i8++;
                    } else if (!"accepting".equals(strOptString5)) {
                        str9 = str17;
                        str10 = str18;
                        str11 = str19;
                        str12 = str8;
                        str13 = str20;
                    }
                    LinearLayout linearLayout = this.F1;
                    String strOptString6 = jSONObjectOptJSONObject2.optString(str7, "");
                    boolean zEquals = str5.equals(strOptString6);
                    boolean zEquals2 = "accepting".equals(strOptString6);
                    boolean zEquals3 = str3.equals(strOptString6);
                    boolean zEquals4 = str4.equals(strOptString6);
                    int i9 = i6;
                    if (zEquals4) {
                        jSONObjectOptJSONObject2.optString("reason", "").contains(str);
                    }
                    if (zEquals2) {
                        i4 = R.color.colorPrimary;
                    } else if (zEquals) {
                        i4 = R.color.colorGreen;
                    } else {
                        i4 = (zEquals3 || zEquals4) ? R.color.colorAmber : R.color.colorRed;
                    }
                    int color = getColor(i4);
                    LinearLayout linearLayout2 = new LinearLayout(this);
                    int i10 = i7;
                    linearLayout2.setOrientation(1);
                    linearLayout2.setPadding(a0(14), a0(12), a0(14), a0(12));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(getColor(R.color.colorSurface));
                    gradientDrawable.setCornerRadius(a0(18));
                    gradientDrawable.setStroke(a0(1), (16777215 & color) | 1929379840);
                    linearLayout2.setBackground(gradientDrawable);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, 0, 0, a0(10));
                    linearLayout2.setLayoutParams(layoutParams);
                    LinearLayout linearLayout3 = new LinearLayout(this);
                    linearLayout3.setOrientation(0);
                    linearLayout3.setGravity(16);
                    TextView textView4 = new TextView(this);
                    str13 = str20;
                    long jOptLong2 = jSONObjectOptJSONObject2.optLong(str13, 0L);
                    textView4.setText(jOptLong2 <= 0 ? "--:--" : new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(jOptLong2)));
                    textView4.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                    textView4.setTextSize(11.0f);
                    linearLayout3.addView(textView4, new LinearLayout.LayoutParams(a0(44), -2));
                    TextView textView5 = new TextView(this);
                    String strOptString7 = jSONObjectOptJSONObject2.optString(str8, "Ride");
                    String strOptString8 = jSONObjectOptJSONObject2.optString("pickupAddr", "");
                    String str21 = str19;
                    String strOptString9 = jSONObjectOptJSONObject2.optString(str21, "");
                    String strT0 = oo0.t0(strOptString6);
                    if (zEquals2) {
                        str14 = "⏳ ";
                    } else if (zEquals) {
                        str14 = "✅ ";
                    } else {
                        str14 = (zEquals3 || zEquals4) ? "⚠️ " : "❌ ";
                    }
                    textView5.setText(str14 + strOptString7 + " - " + strT0);
                    textView5.setTextColor(getColor(R.color.colorOnSurface));
                    textView5.setTextSize(14.0f);
                    Typeface typeface = Typeface.DEFAULT_BOLD;
                    textView5.setTypeface(typeface);
                    textView5.setSingleLine(false);
                    textView5.setMaxLines(2);
                    str11 = str21;
                    linearLayout3.addView(textView5, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textView6 = new TextView(this);
                    str12 = str8;
                    str10 = str18;
                    String strV = va0.V(jSONObjectOptJSONObject2.optDouble(str10, -1.0d));
                    if (!"--".equals(strV)) {
                        strV = th0.q("Rs", strV);
                    }
                    textView6.setText(strV);
                    textView6.setTextColor(color);
                    textView6.setTextSize(15.0f);
                    textView6.setTypeface(typeface);
                    linearLayout3.addView(textView6);
                    linearLayout2.addView(linearLayout3);
                    TextView textView7 = new TextView(this);
                    str9 = str17;
                    textView7.setText("Pickup " + m0(jSONObjectOptJSONObject2.optDouble("pickupKm", -1.0d)) + " away  |  Drop " + m0(jSONObjectOptJSONObject2.optDouble(str9, -1.0d)));
                    textView7.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                    textView7.setTextSize(12.0f);
                    textView7.setPadding(a0(44), a0(6), 0, 0);
                    linearLayout2.addView(textView7);
                    jSONObjectOptJSONObject2.optString("reason", "");
                    jSONObjectOptJSONObject2.optString("confirmationBasis", "");
                    if (!strOptString8.isEmpty()) {
                        TextView textView8 = new TextView(this);
                        textView8.setText("Pickup address: ".concat(strOptString8));
                        textView8.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                        textView8.setTextSize(11.0f);
                        textView8.setPadding(a0(44), a0(4), 0, 0);
                        linearLayout2.addView(textView8);
                    }
                    if (!strOptString9.isEmpty()) {
                        TextView textView9 = new TextView(this);
                        textView9.setText("Drop address: ".concat(strOptString9));
                        textView9.setTextColor(getColor(R.color.colorOnSurfaceMuted));
                        textView9.setTextSize(11.0f);
                        textView9.setPadding(a0(44), a0(4), 0, 0);
                        linearLayout2.addView(textView9);
                    }
                    linearLayout.addView(linearLayout2);
                    i7 = i10;
                    i6 = i9;
                }
                str17 = str9;
                str18 = str10;
                str6 = str12;
                str7 = str7;
                jSONArray5 = jSONArray6;
                str2 = str2;
                str19 = str11;
                str = str;
                str4 = str4;
                str5 = str5;
                str16 = str13;
                i5++;
                str3 = str3;
            }
            String str22 = str3;
            String str23 = str4;
            String str24 = str5;
            String str25 = str7;
            this.J1.setText(String.valueOf(i6));
            this.K1.setText(String.valueOf(i7));
            this.L1.setText(String.valueOf(i8));
            JSONObject jSONObjectOptJSONObject3 = jSONArray5.optJSONObject(0);
            String strOptString10 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString(str25, "") : "";
            if ("accepting".equals(strOptString10)) {
                TextView textView10 = this.H1;
                String strOptString11 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString(str8, "Ride") : "Ride";
                StringBuilder sb4 = new StringBuilder();
                sb4.append((strOptString11 == null || strOptString11.trim().isEmpty()) ? "Ride" : strOptString11.trim());
                sb4.append(" accept sent - waiting for confirmation");
                textView10.setText(sb4.toString());
                textView = this.H1;
                i3 = R.color.colorPrimary;
            } else if (str24.equals(strOptString10)) {
                this.H1.setText("Accepted");
                textView = this.H1;
                i3 = R.color.colorGreen;
            } else if (str22.equals(strOptString10) || str23.equals(strOptString10)) {
                this.H1.setText(oo0.t0(strOptString10));
                textView = this.H1;
                i3 = R.color.colorAmber;
            } else {
                this.H1.setText("Missed");
                textView = this.H1;
                i3 = R.color.colorRed;
            }
            textView.setTextColor(getColor(i3));
            ScrollView scrollView2 = this.E1;
            if (scrollView2 != null) {
                scrollView2.post(new Runnable() { // from class: x.rv
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f.E1.scrollTo(0, z ? 0 : i2);
                    }
                });
            }
        }
    }

    public final void z(int i) {
        int[] iArr = {R.id.rbPlanRapido, R.id.rbPlanOla, R.id.rbPlanPorter, R.id.rbPlanUber, R.id.rbPlanCombo};
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            View viewFindViewById = findViewById(i3);
            if (viewFindViewById != null) {
                boolean z = i3 == i;
                viewFindViewById.animate().scaleX(z ? 1.025f : 1.0f).scaleY(z ? 1.025f : 1.0f).alpha(z ? 1.0f : 0.82f).setDuration(180L).start();
            }
        }
    }

    public final boolean z0() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            return true;
        }
        if (i >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.POST_NOTIFICATIONS")) {
            if (checkPermission("android.permission.POST_NOTIFICATIONS", Process.myPid(), Process.myUid()) == 0) {
                return true;
            }
        } else if (new p00(this).a.areNotificationsEnabled()) {
            return true;
        }
        return false;
    }

    public final ArrayList z1() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.J.getString("purchasePlatforms", "").split(",")) {
            String lowerCase = str.trim().toLowerCase(Locale.US);
            if (("rapido".equals(lowerCase) || "ola".equals(lowerCase) || "porter".equals(lowerCase) || "uber".equals(lowerCase)) && !arrayList.contains(lowerCase)) {
                arrayList.add(lowerCase);
            }
        }
        if (arrayList.isEmpty() && RideAutoAcceptService.t2(this, this.J) && "combo".equals(this.J.getString("planCategory", ""))) {
            for (String str2 : this.J.getString("planPlatforms", "").trim().split(",")) {
                String lowerCase2 = str2.trim().toLowerCase(Locale.US);
                if (("rapido".equals(lowerCase2) || "ola".equals(lowerCase2) || "porter".equals(lowerCase2) || "uber".equals(lowerCase2)) && !arrayList.contains(lowerCase2)) {
                    arrayList.add(lowerCase2);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.addAll(Arrays.asList("rapido", "ola", "porter", "uber"));
            }
        }
        return arrayList;
    }

    public final void z2() {
        String strJ;
        String str;
        String strJ2;
        O();
        j1();
        if (this.J.getBoolean("loggedIn", false)) {
            og0.e(this, this.J, findViewById(R.id.pageHome), "home");
            og0.e(this, this.J, findViewById(R.id.pagePlan), "plan");
            og0.f(this, this.J);
            long j = this.J.getLong("planExpiry", 0L);
            String string = this.J.getString("planType", "");
            String string2 = this.J.getString("planCategory", "");
            boolean z = this.J.getBoolean("isTrial", false);
            String string3 = this.J.getString("trialMode", "");
            int i = this.J.getInt("trialRidesLeft", 0);
            if (j == 0 || string.isEmpty() || (j > System.currentTimeMillis() && !t0())) {
                this.M0.setText("No active plan");
                this.N0.setText("🔒 Choose a premium plan to unlock auto-accept and filters.");
                this.O0.setText("INACTIVE");
                this.O0.setBackgroundResource(R.drawable.badge_inactive_bg);
                this.O0.setTextColor(getColor(R.color.colorPremiumText));
                if (j <= System.currentTimeMillis()) {
                    c0();
                    return;
                } else {
                    E1(false);
                    return;
                }
            }
            if (j < System.currentTimeMillis()) {
                this.M0.setText("Plan expired");
                this.N0.setText("⚠ Expired " + n0(j) + ". Renew to restart.");
                this.O0.setText("EXPIRED");
                this.O0.setBackgroundResource(R.drawable.badge_inactive_bg);
                this.O0.setTextColor(getColor(R.color.colorPremiumText));
                if (this.J.getBoolean("autoAccept", false)) {
                    th0.k(this.J, "autoAccept", false);
                    this.V0.setChecked(false);
                    E2(false);
                }
                c0();
                return;
            }
            d0();
            this.O0.setText(z ? "TRIAL" : "ACTIVE");
            this.O0.setBackgroundResource(R.drawable.badge_active_bg);
            this.O0.setTextColor(getColor(R.color.colorPremiumText));
            TextView textView = this.N0;
            if (z && "rides".equals(string3)) {
                StringBuilder sb = new StringBuilder("🎁 Confirmed ride trial - ");
                sb.append(i);
                sb.append(" ride");
                strJ2 = th0.j(sb, i != 1 ? "s" : "", " remaining");
            } else {
                if (string.isEmpty()) {
                    strJ = "Monthly";
                } else if ("day".equals(string)) {
                    strJ = "1-Day";
                } else if ("weekly".equals(string)) {
                    strJ = "7-Day";
                } else {
                    strJ = "15days".equals(string) ? "15-Day" : J(string);
                }
                if ("combo".equals(string2)) {
                    String string4 = this.J.getString("planPlatforms", "");
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : string4.split(",")) {
                        String strTrim = str2.trim();
                        if (!strTrim.isEmpty()) {
                            arrayList.add(J(strTrim));
                        }
                    }
                    str = arrayList.isEmpty() ? "Combo" : TextUtils.join(" + ", arrayList) + " Combo";
                } else if ("ola".equals(string2)) {
                    str = "Ola";
                } else if ("porter".equals(string2)) {
                    str = "Porter";
                } else {
                    str = "uber".equals(string2) ? "Uber" : "Rapido";
                }
                strJ2 = "💎 " + str + " " + strJ + " Premium active — valid until " + n0(j);
            }
            textView.setText(strJ2);
            if (z && "rides".equals(string3)) {
                this.M0.setText(i + " confirmed rides left");
            }
            E1(true);
        }
    }
}
