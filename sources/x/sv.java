package x;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sv implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;

    public /* synthetic */ sv(int i, MainActivity mainActivity, String str, String str2) {
        this.f = i;
        this.g = mainActivity;
        this.h = str;
        this.i = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        MainActivity mainActivity;
        String str;
        final String str2;
        final String str3;
        final String str4;
        final String str5;
        final boolean z;
        final int i;
        final int iOptInt;
        final long jV0;
        int i2 = this.f;
        int i3 = 3;
        String str6 = "";
        String str7 = this.i;
        String str8 = this.h;
        final MainActivity mainActivity2 = this.g;
        switch (i2) {
            case 0:
                int i4 = MainActivity.Q3;
                mainActivity2.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity2, new URL("https://api.fastclicker.online/api/fc/auth/login"));
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setConnectTimeout(8000);
                    httpURLConnectionA.setReadTimeout(8000);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str8.contains("@") ? "email" : "phone", str8);
                    jSONObject.put("password", str7);
                    jSONObject.put("deviceId", o6.M(mainActivity2));
                    jSONObject.put("legacyDeviceId", o6.B(mainActivity2));
                    MainActivity.e1(jSONObject);
                    String string = jSONObject.toString();
                    OutputStream outputStream = httpURLConnectionA.getOutputStream();
                    outputStream.write(string.getBytes(StandardCharsets.UTF_8));
                    outputStream.close();
                    int responseCode = httpURLConnectionA.getResponseCode();
                    String strF1 = MainActivity.f1(httpURLConnectionA, responseCode);
                    try {
                        if (responseCode == 200) {
                            JSONObject jSONObjectR0 = MainActivity.R0(strF1, "Login response invalid. Please retry.");
                            final String strOptString = jSONObjectR0.optString("sessionToken", "");
                            if (strOptString.isEmpty()) {
                                throw new Exception("Secure login token missing. Please try again.");
                            }
                            JSONObject jSONObject2 = jSONObjectR0.getJSONObject("user");
                            final String string2 = jSONObject2.getString("id");
                            final String strOptString2 = jSONObject2.optString("name", "Driver");
                            String strOptString3 = jSONObject2.optString("phone", str8);
                            if (strOptString3 == null || strOptString3.isEmpty()) {
                                strOptString3 = jSONObject2.optString("email", str8);
                            }
                            final String str9 = strOptString3;
                            final String strOptString4 = jSONObject2.optString("category", "rapido");
                            final String strOptString5 = jSONObject2.optString("referralCode", "");
                            final String strOptString6 = jSONObject2.optString("createdAt", jSONObject2.optString("created_at", ""));
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("referralStats");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = jSONObjectR0.optJSONObject("referralStats");
                            }
                            final int iQ0 = MainActivity.Q0(jSONObject2, jSONObjectOptJSONObject, "referralTotal", "total", "totalReferrals", "referredCount");
                            final int iQ1 = MainActivity.Q0(jSONObject2, jSONObjectOptJSONObject, "referralPending", "pending", "pendingReferrals", "pendingCount");
                            final int iQ2 = MainActivity.Q0(jSONObject2, jSONObjectOptJSONObject, "referralComplete", "complete", "completed", "completedReferrals", "completeCount");
                            final int iQ3 = MainActivity.Q0(jSONObject2, jSONObjectOptJSONObject, "referralEarnedDays", "earnedDays", "rewardDaysTotal", "totalRewardDays");
                            final int iQ4 = MainActivity.Q0(jSONObject2, jSONObjectOptJSONObject, "referralLastRewardDays", "lastRewardDays", "newRewardDays");
                            final float fOptDouble = (float) jSONObject2.optDouble("filterMinFare", 0.0d);
                            final float fOptDouble2 = (float) jSONObject2.optDouble("filterMaxPickupKm", 0.0d);
                            final float fOptDouble3 = (float) jSONObject2.optDouble("filterMinDropKm", 0.0d);
                            final String strOptString7 = jSONObject2.optString("filterMode", "fare");
                            final String strOptString8 = jSONObject2.optString("dropKeywords", "");
                            final boolean zOptBoolean = jSONObject2.optBoolean("includeBonus", true);
                            final boolean zOptBoolean2 = jSONObject2.optBoolean("scheduleEnabled", false);
                            final String strOptString9 = jSONObject2.optString("scheduleStart", "06:00");
                            final String strOptString10 = jSONObject2.optString("scheduleEnd", "23:00");
                            final JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("categoryFilters");
                            final boolean zOptBoolean3 = jSONObject2.optBoolean("rejectModeAllowed", false);
                            final boolean zOptBoolean4 = jSONObject2.optBoolean("adminAppEnabled", false);
                            final boolean zHas = jSONObject2.has("adminAppEnabled");
                            boolean zOptBoolean5 = jSONObject2.has("adminAutoAcceptEnabled") ? jSONObject2.optBoolean("adminAutoAcceptEnabled", true) : true;
                            final String strZ0 = MainActivity.Z0(jSONObject2.optJSONArray("visiblePlanTypes"));
                            if (!jSONObjectR0.has("activePlan") || jSONObjectR0.isNull("activePlan")) {
                                str = "";
                                str2 = str;
                                str3 = str2;
                                str4 = str3;
                                str5 = str4;
                                z = false;
                                i = 0;
                                iOptInt = 0;
                                jV0 = 0;
                            } else {
                                JSONObject jSONObject3 = jSONObjectR0.getJSONObject("activePlan");
                                String strOptString11 = jSONObject3.optString("id", jSONObject3.optString("planId", ""));
                                String strOptString12 = jSONObject3.optString("type", "");
                                String strOptString13 = jSONObject3.optString("category", "");
                                String strA1 = MainActivity.a1(jSONObject3.optJSONArray("platforms"));
                                if (vt.A(strOptString13)) {
                                    strA1 = strOptString13;
                                }
                                jV0 = MainActivity.V0(jSONObject3.optString("expiryDate", ""));
                                str = strOptString11;
                                boolean zOptBoolean6 = jSONObject3.optBoolean("isTrial", false);
                                String strOptString14 = jSONObject3.optString("trialMode", "");
                                int iOptInt2 = jSONObject3.optInt("rideLimit", 0);
                                iOptInt = jSONObject3.optInt("remainingRides", Math.max(0, iOptInt2 - jSONObject3.optInt("ridesUsed", 0)));
                                i = iOptInt2;
                                z = zOptBoolean6;
                                str5 = strOptString14;
                                str3 = strOptString13;
                                str4 = strA1;
                                str2 = strOptString12;
                            }
                            final String str10 = str;
                            final boolean z2 = zOptBoolean5;
                            mainActivity2.runOnUiThread(new Runnable() { // from class: x.hw
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean z3;
                                    int i5 = MainActivity.Q3;
                                    MainActivity mainActivity3 = mainActivity2;
                                    mainActivity3.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j = jV0;
                                    String str11 = str10;
                                    boolean z4 = (j <= jCurrentTimeMillis || str11 == null || str11.trim().isEmpty()) ? false : true;
                                    boolean z5 = zHas;
                                    boolean z6 = z2;
                                    if (z5) {
                                        z3 = zOptBoolean4;
                                    } else {
                                        z3 = z4 && z6;
                                    }
                                    oo0.S0(mainActivity3, strOptString);
                                    int i6 = mainActivity3.J.getInt("referralEarnedDays", 0);
                                    SharedPreferences.Editor editorPutInt = mainActivity3.J.edit().putString("userId", string2).putString("deviceId", o6.M(mainActivity3)).putString("userName", strOptString2).putString("userLogin", str9).putString("referralCode", strOptString5).putInt("referralTotal", Math.max(0, iQ0)).putInt("referralPending", Math.max(0, iQ1)).putInt("referralComplete", Math.max(0, iQ2));
                                    int i7 = iQ3;
                                    SharedPreferences.Editor editorPutInt2 = editorPutInt.putInt("referralEarnedDays", Math.max(0, i7));
                                    int i8 = iQ4;
                                    SharedPreferences.Editor editorPutBoolean = editorPutInt2.putInt("referralLastRewardDays", Math.max(0, i8)).putString("userCreatedAt", strOptString6).putString("category", strOptString4).putString("planId", str11).putLong("planExpiry", j).putString("planType", str2).putString("planCategory", str3).putString("planPlatforms", str4).putBoolean("isTrial", z).putString("trialMode", str5).putInt("trialRideLimit", i).putInt("trialRidesLeft", iOptInt).putFloat("minFare", fOptDouble).putFloat("maxPickupKm", fOptDouble2).putFloat("minDropKm", fOptDouble3).putString("filterMode", oo0.C0(strOptString7)).putString("dropKeywords", strOptString8).putBoolean("includeBonusInFare", zOptBoolean).putBoolean("scheduleEnabled", zOptBoolean2).putString("scheduleStart", MainActivity.I0(strOptString9, "06:00")).putString("scheduleEnd", MainActivity.I0(strOptString10, "23:00")).putBoolean("rejectModeAllowed", zOptBoolean3).putBoolean("appOnline", z3).putBoolean("autoAcceptAllowed", z6).putLong("planVerifiedAt", System.currentTimeMillis()).putString("visiblePlanTypes", strZ0).putBoolean("loggedIn", true);
                                    JSONObject jSONObject4 = jSONObjectOptJSONObject2;
                                    if (jSONObject4 != null) {
                                        MainActivity.H2(editorPutBoolean, "rapido", jSONObject4.optJSONObject("rapido"));
                                        MainActivity.H2(editorPutBoolean, "ola", jSONObject4.optJSONObject("ola"));
                                    }
                                    editorPutBoolean.apply();
                                    Toast.makeText(mainActivity3, "✅ Login successful", 0).show();
                                    int iMax = Math.max(i8, Math.max(0, i7 - i6));
                                    if (iMax > 0) {
                                        mainActivity3.a2(iMax);
                                    }
                                    if (mainActivity3.G0()) {
                                        mainActivity3.c2();
                                    } else {
                                        mainActivity3.W1();
                                    }
                                }
                            });
                            mainActivity.runOnUiThread(new cw(mainActivity, e, 2));
                            return;
                        }
                        mainActivity2.runOnUiThread(new jv(mainActivity2, MainActivity.e0(responseCode, strF1, "Login failed"), 4));
                        httpURLConnectionA.disconnect();
                        return;
                    } catch (Exception e) {
                        e = e;
                        mainActivity = str6;
                    }
                } catch (Exception e2) {
                    e = e2;
                    mainActivity = mainActivity2;
                }
                break;
            case 1:
                int i5 = MainActivity.Q3;
                mainActivity2.getClass();
                try {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(str8.contains("@") ? "email" : "phone", str8);
                    jSONObject4.put("newPassword", str7);
                    jSONObject4.put("deviceId", o6.M(mainActivity2));
                    JSONObject jSONObjectB1 = mainActivity2.b1("/fc/auth/forgot-password", jSONObject4);
                    if (!jSONObjectB1.optBoolean("ok", false)) {
                        throw new Exception(jSONObjectB1.optString("error", "Password reset failed"));
                    }
                    mainActivity2.runOnUiThread(new jv(mainActivity2, str8, 6));
                    return;
                } catch (Exception e3) {
                    mainActivity2.runOnUiThread(new cw(mainActivity2, e3, i3));
                    return;
                }
            default:
                int i6 = MainActivity.Q3;
                if (mainActivity2.isFinishing()) {
                    return;
                }
                String strTrim = str6;
                if (str8 != null) {
                    try {
                        strTrim = str8.trim();
                    } catch (Exception unused) {
                        if (mainActivity2.isFinishing()) {
                            return;
                        }
                        new AlertDialog.Builder(mainActivity2).setTitle("Update could not be installed").setMessage("Invalid update link. Please contact FastClicker support.").setPositiveButton("OK", (DialogInterface.OnClickListener) null).show();
                        return;
                    }
                }
                Uri uri = Uri.parse(strTrim);
                if (!"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null) {
                    throw new IllegalArgumentException("Only secure HTTPS updates are allowed");
                }
                new AlertDialog.Builder(mainActivity2).setTitle((str7 == null || str7.trim().isEmpty()) ? "FastClicker update" : "FastClicker ".concat(str7)).setMessage("The update will open from the official FastClicker download link. Download it, then tap the downloaded APK to install.").setPositiveButton("Open Download", new t6(0, mainActivity2, uri)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
        }
    }
}
