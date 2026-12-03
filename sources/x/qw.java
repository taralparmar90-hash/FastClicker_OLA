package x;

import android.content.ContextWrapper;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw implements Runnable {
    public final /* synthetic */ int f = 2;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ ContextWrapper i;
    public final /* synthetic */ Object j;

    public /* synthetic */ qw(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityNodeInfo accessibilityNodeInfo2, RideAutoAcceptService rideAutoAcceptService, boolean z) {
        this.i = rideAutoAcceptService;
        this.h = accessibilityNodeInfo;
        this.g = z;
        this.j = accessibilityNodeInfo2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01c6  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strTrim;
        boolean zV5;
        int i = this.f;
        boolean z = this.g;
        Object obj = this.j;
        Object obj2 = this.h;
        ContextWrapper contextWrapper = this.i;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) contextWrapper;
                String str = (String) obj2;
                String str2 = (String) obj;
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api".concat(str.startsWith("order_") ? "/fc/payments/razorpay/status" : "/fc/payments/cashfree/verify")));
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                    String strL = oo0.L(mainActivity);
                    if (!strL.isEmpty()) {
                        httpURLConnectionA.setRequestProperty("x-session-token", strL);
                    }
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setConnectTimeout(10000);
                    httpURLConnectionA.setReadTimeout(15000);
                    String str3 = "{\"orderId\":\"" + str + "\",\"userId\":\"" + str2 + "\",\"deviceId\":\"" + o6.M(mainActivity) + "\"}";
                    OutputStream outputStream = httpURLConnectionA.getOutputStream();
                    Charset charset = StandardCharsets.UTF_8;
                    outputStream.write(str3.getBytes(charset));
                    outputStream.close();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream(), charset));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                        } else {
                            bufferedReader.close();
                            try {
                                if (httpURLConnectionA.getResponseCode() >= 400) {
                                    throw new Exception(sb.toString());
                                }
                                JSONObject jSONObject = new JSONObject(sb.toString());
                                boolean zOptBoolean = jSONObject.optBoolean("paid", false);
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("plan");
                                if (!zOptBoolean || jSONObjectOptJSONObject == null) {
                                    if (z) {
                                        mainActivity.runOnUiThread(new jv(mainActivity, jSONObject.optString("status", "pending"), 0));
                                        return;
                                    }
                                    return;
                                }
                                long jU0 = MainActivity.U0(jSONObjectOptJSONObject.optString("expiryDate", ""));
                                String strOptString = jSONObjectOptJSONObject.optString("id", jSONObjectOptJSONObject.optString("planId", ""));
                                String strOptString2 = jSONObjectOptJSONObject.optString("category", "");
                                String strOptString3 = jSONObjectOptJSONObject.optString("type", mainActivity.J.getString("planType", ""));
                                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("isTrial", false);
                                String strOptString4 = jSONObjectOptJSONObject.optString("accessMode", "");
                                String strA1 = MainActivity.a1(jSONObjectOptJSONObject.optJSONArray("platforms"));
                                if ("combo".equals(strOptString2) && strA1.trim().isEmpty()) {
                                    strTrim = mainActivity.J.getString("purchasePlatforms", "").trim();
                                    if (strTrim.isEmpty()) {
                                        strTrim = strA1;
                                    }
                                } else if (vt.A(strOptString2)) {
                                    strTrim = strOptString2;
                                } else {
                                    strTrim = strA1;
                                }
                                mainActivity.J.edit().remove("pendingCashfreeOrderId").remove("pendingCashfreeStartedAt").putString("planId", strOptString).remove("consumedTrialPlanId").putLong("planExpiry", jU0).putString("planType", strOptString3).putString("planCategory", strOptString2).putString("planPlatforms", strTrim).putBoolean("isTrial", zOptBoolean2).putString("trialMode", strOptString4).putInt("trialRideLimit", 0).putInt("trialRidesLeft", 0).putString("category", strOptString2).putBoolean("newUserComboTrialUsed", mainActivity.J.getBoolean("newUserComboTrialUsed", false) || (zOptBoolean2 && "day".equals(strOptString3))).apply();
                                mainActivity.runOnUiThread(new pw(mainActivity, 19));
                                return;
                            } catch (Exception unused) {
                            }
                        }
                        if (z) {
                            mainActivity.runOnUiThread(new pw(mainActivity, 20));
                            return;
                        }
                        return;
                    }
                } catch (Exception unused2) {
                }
                break;
            case 1:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) contextWrapper;
                String str4 = (String) obj2;
                we0 we0Var = (we0) obj;
                if (z) {
                    RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                } else if (rideAutoAcceptService.E.get() || rideAutoAcceptService.F.get()) {
                    return;
                }
                we0 we0VarK1 = rideAutoAcceptService.k1(we0Var, str4);
                if (RideAutoAcceptService.y2(we0VarK1)) {
                    rideAutoAcceptService.O5(we0VarK1, str4);
                    String strL2 = RideAutoAcceptService.l(str4);
                    synchronized (rideAutoAcceptService) {
                        zV5 = rideAutoAcceptService.V5(strL2, we0Var, we0VarK1, z, false);
                    }
                    if (zV5) {
                        rideAutoAcceptService.d8(we0VarK1, RideAutoAcceptService.l(str4));
                        if (z) {
                            rideAutoAcceptService.H5(we0VarK1, RideAutoAcceptService.l(str4));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                ((RideAutoAcceptService) contextWrapper).m2((AccessibilityNodeInfo) obj2, z, accessibilityNodeInfo, null, null);
                return;
        }
    }

    public /* synthetic */ qw(MainActivity mainActivity, String str, String str2, boolean z) {
        this.i = mainActivity;
        this.h = str;
        this.j = str2;
        this.g = z;
    }

    public /* synthetic */ qw(RideAutoAcceptService rideAutoAcceptService, boolean z, String str, we0 we0Var) {
        this.i = rideAutoAcceptService;
        this.g = z;
        this.h = str;
        this.j = we0Var;
    }
}
