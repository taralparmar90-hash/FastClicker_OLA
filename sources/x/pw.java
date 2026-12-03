package x;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ pw(MainActivity mainActivity, int i) {
        this.f = i;
        this.g = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        AlertDialog alertDialog;
        boolean z;
        int i = this.f;
        char c = 3;
        int i2 = 0;
        char c2 = 1;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                mainActivity.x0.setEnabled(true);
                mainActivity.I = 1;
                mainActivity.t1(1);
                return;
            case 1:
                mainActivity.x0.setEnabled(true);
                mainActivity.I = 2;
                mainActivity.t1(2);
                return;
            case 2:
                int i3 = MainActivity.Q3;
                if (mainActivity.isFinishing() || mainActivity.q0.getVisibility() != 0) {
                    return;
                }
                pw pwVar = new pw(mainActivity, 17);
                pw pwVar2 = new pw(mainActivity, 18);
                if (mainActivity.isFinishing()) {
                    return;
                }
                try {
                    Dialog dialog = new Dialog(mainActivity);
                    dialog.requestWindowFeature(1);
                    dialog.setCancelable(false);
                    LinearLayout linearLayout3 = new LinearLayout(mainActivity);
                    linearLayout3.setOrientation(1);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(mainActivity.getColor(R.color.colorSurface));
                    gradientDrawable.setCornerRadius(o6.r(mainActivity, 26.0f));
                    linearLayout3.setBackground(gradientDrawable);
                    linearLayout3.setClipToOutline(true);
                    LinearLayout linearLayout4 = new LinearLayout(mainActivity);
                    linearLayout4.setOrientation(1);
                    linearLayout4.setGravity(1);
                    linearLayout4.setPadding(o6.r(mainActivity, 22.0f), o6.r(mainActivity, 24.0f), o6.r(mainActivity, 22.0f), o6.r(mainActivity, 20.0f));
                    linearLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{mainActivity.getColor(R.color.colorHeroStart), mainActivity.getColor(R.color.colorHeroMid), mainActivity.getColor(R.color.colorHeroEnd)}));
                    linearLayout4.addView(o6.O(mainActivity, "⚡", 34.0f, Color.parseColor("#F5C451"), true));
                    TextView textViewO = o6.O(mainActivity, "LET FASTCLICKER DO IT FOR YOU", 10.5f, Color.parseColor("#F5C451"), true);
                    textViewO.setLetterSpacing(0.22f);
                    textViewO.setPadding(0, o6.r(mainActivity, 6.0f), 0, 0);
                    linearLayout4.addView(textViewO);
                    TextView textViewO2 = o6.O(mainActivity, "Smart Setup", 24.0f, -1, true);
                    textViewO2.setPadding(0, o6.r(mainActivity, 4.0f), 0, 0);
                    linearLayout4.addView(textViewO2);
                    MediaPlayer[] mediaPlayerArr = {null};
                    TextView textViewO3 = o6.O(mainActivity, "🔊  Voice on", 12.0f, Color.parseColor("#C7CEFF"), true);
                    textViewO3.setPadding(o6.r(mainActivity, 12.0f), o6.r(mainActivity, 12.0f), o6.r(mainActivity, 12.0f), 0);
                    textViewO3.setOnClickListener(new u0(textViewO3, mediaPlayerArr));
                    linearLayout4.addView(textViewO3);
                    linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(-1, -2));
                    LinearLayout linearLayout5 = new LinearLayout(mainActivity);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setPadding(o6.r(mainActivity, 22.0f), o6.r(mainActivity, 18.0f), o6.r(mainActivity, 22.0f), o6.r(mainActivity, 8.0f));
                    linearLayout5.addView(o6.f(mainActivity, "You allow Accessibility once. That is all"));
                    linearLayout5.addView(o6.f(mainActivity, "FastClicker then sets up everything by itself"));
                    linearLayout5.addView(o6.f(mainActivity, "Every permission is given automatically"));
                    linearLayout5.addView(o6.f(mainActivity, "Takes about a minute, then reconnects by itself"));
                    linearLayout3.addView(linearLayout5);
                    LinearLayout linearLayout6 = new LinearLayout(mainActivity);
                    linearLayout6.setOrientation(1);
                    linearLayout6.setPadding(o6.r(mainActivity, 22.0f), o6.r(mainActivity, 8.0f), o6.r(mainActivity, 22.0f), o6.r(mainActivity, 20.0f));
                    TextView textViewO4 = o6.O(mainActivity, "Allow Accessibility & Start", 15.5f, -1, true);
                    textViewO4.setGravity(17);
                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{mainActivity.getColor(R.color.colorPrimaryDark), mainActivity.getColor(R.color.colorPrimary), mainActivity.getColor(R.color.colorViolet)});
                    gradientDrawable2.setCornerRadius(o6.r(mainActivity, 16.0f));
                    gradientDrawable2.setStroke(o6.r(mainActivity, 1.0f), Color.parseColor("#99F5C451"));
                    textViewO4.setBackground(gradientDrawable2);
                    textViewO4.setOnClickListener(new a60(dialog, pwVar, 0));
                    linearLayout6.addView(textViewO4, new LinearLayout.LayoutParams(-1, o6.r(mainActivity, 52.0f)));
                    TextView textViewO5 = o6.O(mainActivity, "I’ll do it myself", 14.0f, mainActivity.getColor(R.color.colorOnSurfaceMuted), true);
                    textViewO5.setGravity(17);
                    textViewO5.setPadding(0, o6.r(mainActivity, 14.0f), 0, o6.r(mainActivity, 4.0f));
                    textViewO5.setOnClickListener(new a60(dialog, pwVar2, 1));
                    linearLayout6.addView(textViewO5);
                    TextView textViewO6 = o6.O(mainActivity, "You can start Smart Setup anytime from Profile.", 11.5f, mainActivity.getColor(R.color.colorOnSurfaceMuted), false);
                    textViewO6.setGravity(17);
                    linearLayout6.addView(textViewO6);
                    linearLayout3.addView(linearLayout6);
                    dialog.setContentView(linearLayout3);
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        dialog.getWindow().setLayout((int) (mainActivity.getResources().getDisplayMetrics().widthPixels * 0.9f), -2);
                    }
                    dialog.show();
                    try {
                        MediaPlayer mediaPlayerCreate = MediaPlayer.create(mainActivity, R.raw.voice_smart_setup);
                        mediaPlayerArr[0] = mediaPlayerCreate;
                        if (mediaPlayerCreate != null) {
                            mediaPlayerCreate.start();
                        }
                        break;
                    } catch (Throwable unused) {
                    }
                    dialog.setOnDismissListener(new wg(1, mediaPlayerArr));
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case LinkWire.F_EXIT /* 3 */:
                int i4 = MainActivity.Q3;
                mainActivity.o1();
                return;
            case LinkWire.F_ERROR /* 4 */:
                int i5 = MainActivity.Q3;
                if (mainActivity.F3 == null || mainActivity.isFinishing()) {
                    return;
                }
                mainActivity.F3.a(mainActivity.findViewById(android.R.id.content), R.id.rideAcceptOverlay, R.id.rideOverlayCard);
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                o6.C(mainActivity, mainActivity.J);
                mainActivity.runOnUiThread(new pw(mainActivity, 16));
                return;
            case LinkWire.F_DESTROY /* 6 */:
                int i6 = MainActivity.Q3;
                mainActivity.L();
                return;
            case 7:
                int i7 = MainActivity.Q3;
                if (mainActivity.isFinishing() || (linearLayout = mainActivity.H0) == null || linearLayout.getVisibility() != 0) {
                    return;
                }
                mainActivity.k1();
                mainActivity.N(false);
                mainActivity.e2();
                uw uwVar = mainActivity.M;
                if (uwVar != null) {
                    mainActivity.K.removeCallbacks(uwVar);
                }
                uw uwVar2 = new uw(mainActivity, 1);
                mainActivity.M = uwVar2;
                mainActivity.K.postDelayed(uwVar2, 1000L);
                return;
            case 8:
                AtomicBoolean atomicBoolean = mainActivity.U;
                try {
                    if (oo0.q1(mainActivity, mainActivity.J, false) != null) {
                        mainActivity.runOnUiThread(new qv(mainActivity, 7));
                        break;
                    }
                    return;
                } finally {
                    atomicBoolean.set(false);
                }
            case 9:
                int i8 = MainActivity.Q3;
                mainActivity.L1();
                return;
            case LinkWire.IN_TAP /* 10 */:
                View view = mainActivity.B1;
                if (view == null || view.getVisibility() != 0) {
                    return;
                }
                mainActivity.y2(false);
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                int i9 = MainActivity.Q3;
                mainActivity.X1();
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                va0.p(mainActivity, mainActivity.O1, mainActivity.J, mainActivity.k2());
                return;
            case LinkWire.IN_PING /* 13 */:
                if (og0.d(mainActivity.J) && (alertDialog = mainActivity.B3) != null) {
                    alertDialog.dismiss();
                }
                if (mainActivity.isFinishing() || (linearLayout2 = mainActivity.H0) == null || linearLayout2.getVisibility() != 0) {
                    return;
                }
                og0.e(mainActivity, mainActivity.J, mainActivity.findViewById(R.id.pageHome), "home");
                og0.e(mainActivity, mainActivity.J, mainActivity.findViewById(R.id.pagePlan), "plan");
                og0.f(mainActivity, mainActivity.J);
                return;
            case 14:
                int i10 = MainActivity.Q3;
                y10.i(mainActivity.getPackageName());
                return;
            case 15:
                int i11 = MainActivity.Q3;
                if (mainActivity.isFinishing() || mainActivity.q0.getVisibility() != 0) {
                    return;
                }
                mainActivity.t1(mainActivity.I);
                return;
            case 16:
                int i12 = MainActivity.Q3;
                mainActivity.X1();
                return;
            case 17:
                mainActivity.J.edit().putBoolean("powerLinkOfferSeen", true).apply();
                if (RideAutoAcceptService.M2()) {
                    RideAutoAcceptService.b7();
                    Toast.makeText(mainActivity, "Smart Setup is starting. Please don't touch the phone", 1).show();
                    return;
                } else {
                    v50.I(mainActivity, true);
                    Toast.makeText(mainActivity, "Turn on FastClicker, then come back. Smart Setup starts by itself.\nSwitch greyed out? App info → ⋮ → Allow restricted settings", 1).show();
                    mainActivity.K0();
                    return;
                }
            case 18:
                th0.k(mainActivity.J, "powerLinkOfferSeen", true);
                return;
            case 19:
                int i13 = MainActivity.Q3;
                mainActivity.F2(true);
                Toast.makeText(mainActivity, "✅ Payment successful. Plan activated.", 1).show();
                mainActivity.m1(true);
                mainActivity.k1();
                mainActivity.e2();
                return;
            case 20:
                int i14 = MainActivity.Q3;
                mainActivity.getClass();
                Toast.makeText(mainActivity, "⚠ Payment verify failed. Try again.", 1).show();
                return;
            case 21:
                int i15 = MainActivity.Q3;
                mainActivity.m1(true);
                return;
            case 22:
                int i16 = MainActivity.Q3;
                if (mainActivity.F3 != null && !mainActivity.isFinishing()) {
                    mainActivity.F3.a(mainActivity.findViewById(android.R.id.content), R.id.rideAcceptOverlay, R.id.rideOverlayCard);
                }
                mainActivity.F3.getClass();
                return;
            case 23:
                int i17 = MainActivity.Q3;
                if (mainActivity.isFinishing() || mainActivity.H0.getVisibility() != 0) {
                    z = false;
                } else {
                    mainActivity.k1();
                    mainActivity.m1(true);
                    mainActivity.g0(true);
                    mainActivity.e2();
                    uw uwVar3 = mainActivity.M;
                    if (uwVar3 != null) {
                        mainActivity.K.removeCallbacks(uwVar3);
                    }
                    uw uwVar4 = new uw(mainActivity, 1);
                    mainActivity.M = uwVar4;
                    mainActivity.K.postDelayed(uwVar4, 1000L);
                    z = false;
                    if (mainActivity.J.getBoolean("loggedIn", false)) {
                        if (mainActivity.J.getBoolean("socialOnboardingCompleteV1", false)) {
                            mainActivity.b2();
                        } else {
                            mainActivity.K.postDelayed(new qv(mainActivity, 4), 450L);
                        }
                    }
                    mainActivity.z3 = true;
                }
                mainActivity.A3 = z;
                return;
            case 24:
                int i18 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api/fc/settings"));
                    httpURLConnectionA.setRequestMethod("GET");
                    httpURLConnectionA.setConnectTimeout(8000);
                    httpURLConnectionA.setReadTimeout(10000);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream(), StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            if (httpURLConnectionA.getResponseCode() >= 400) {
                                throw new Exception(sb.toString());
                            }
                            JSONObject jSONObject = new JSONObject(sb.toString());
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("proUpgrade");
                            mainActivity.J.edit().putString("proUpgradeJson", jSONObjectOptJSONObject == null ? "{}" : jSONObjectOptJSONObject.toString()).apply();
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("planPrices");
                            if (jSONObjectOptJSONObject2 == null) {
                                return;
                            }
                            SharedPreferences.Editor editorEdit = mainActivity.J.edit();
                            editorEdit.putBoolean("newUserComboTrialEnabled", jSONObject.optBoolean("newUserComboTrialEnabled", false));
                            String strReplaceAll = jSONObject.optString("whatsappNumber", "").replaceAll("[^0-9]", "");
                            if (strReplaceAll.length() >= 10) {
                                editorEdit.putString("supportWhatsapp", strReplaceAll);
                            }
                            int i19 = 5;
                            String[] strArr = {"rapido", "ola", "porter", "uber", "combo"};
                            int i20 = 0;
                            while (i20 < i19) {
                                String str = strArr[i20];
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(str);
                                if (jSONObjectOptJSONObject3 != null) {
                                    String[] strArr2 = new String[4];
                                    strArr2[i2] = "day";
                                    strArr2[c2] = "weekly";
                                    strArr2[2] = "15days";
                                    strArr2[c] = "monthly";
                                    while (i2 < 4) {
                                        String str2 = strArr2[i2];
                                        if (jSONObjectOptJSONObject3.has(str2)) {
                                            editorEdit.putInt("planPrice." + str + "." + str2, jSONObjectOptJSONObject3.optInt(str2, mainActivity.Y0(str, str2)));
                                        }
                                        i2++;
                                    }
                                }
                                i20++;
                                i19 = 5;
                                c = 3;
                                i2 = 0;
                                c2 = 1;
                            }
                            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("comboMonthlyTierPrices");
                            if (jSONObjectOptJSONObject4 != null) {
                                int i21 = 2;
                                while (i21 <= 4) {
                                    int i22 = i21 == 2 ? 499 : i21 == 3 ? 699 : 799;
                                    int iOptInt = jSONObjectOptJSONObject4.optInt(String.valueOf(i21), i22);
                                    String str3 = "comboMonthlyTier." + i21;
                                    if (iOptInt > 0) {
                                        i22 = iOptInt;
                                    }
                                    editorEdit.putInt(str3, i22);
                                    i21++;
                                }
                            }
                            editorEdit.apply();
                            mainActivity.runOnUiThread(new qv(mainActivity, 15));
                            return;
                        }
                        sb.append(line);
                    }
                } catch (Exception unused3) {
                    mainActivity.runOnUiThread(new qv(mainActivity, 16));
                    return;
                }
                break;
            case 25:
                int i23 = MainActivity.Q3;
                mainActivity.Z();
                return;
            case 26:
                mainActivity.x3 = true;
                return;
            case 27:
                mainActivity.x3 = true;
                return;
            case 28:
                mainActivity.y3 = true;
                return;
            default:
                mainActivity.y3 = true;
                return;
        }
    }
}
