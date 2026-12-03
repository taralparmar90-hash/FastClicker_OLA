package x;

import android.app.Dialog;
import android.os.Build;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.BooleanSupplier;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nv implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ nv(RideAutoAcceptService rideAutoAcceptService, uc0 uc0Var, ze0 ze0Var, String str) {
        this.f = 2;
        this.h = rideAutoAcceptService;
        this.i = uc0Var;
        this.j = ze0Var;
        this.g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = 0;
        Object obj = this.j;
        Object obj2 = this.i;
        Object obj3 = this.g;
        Object obj4 = this.h;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                ArrayList arrayList = (ArrayList) obj;
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api/fc/offers/apply"));
                    httpURLConnectionA.setRequestMethod("POST");
                    httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                    String strL = oo0.L(mainActivity);
                    if (!strL.isEmpty()) {
                        httpURLConnectionA.setRequestProperty("x-session-token", strL);
                    }
                    httpURLConnectionA.setDoOutput(true);
                    httpURLConnectionA.setConnectTimeout(8000);
                    httpURLConnectionA.setReadTimeout(10000);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", str);
                    jSONObject.put("userId", mainActivity.J.getString("userId", ""));
                    jSONObject.put("deviceId", o6.M(mainActivity));
                    jSONObject.put("planType", "monthly");
                    jSONObject.put("category", str2);
                    if ("combo".equals(str2)) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put((String) it.next());
                        }
                        jSONObject.put("platforms", jSONArray);
                    }
                    OutputStream outputStream = httpURLConnectionA.getOutputStream();
                    try {
                        String string = jSONObject.toString();
                        Charset charset = StandardCharsets.UTF_8;
                        outputStream.write(string.getBytes(charset));
                        outputStream.close();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream(), charset));
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                JSONObject jSONObject2 = new JSONObject(sb.toString());
                                if (httpURLConnectionA.getResponseCode() >= 400) {
                                    throw new Exception(jSONObject2.optString("error", "Offer is not valid"));
                                }
                                mainActivity.J.edit().putString("selectedOfferCode", str).putString("offerQuoteSignature", MainActivity.V(str, str2, arrayList)).putInt("offerBasePrice", jSONObject2.optInt("basePrice", mainActivity.Y0(str2, "monthly"))).putInt("offerFinalPrice", jSONObject2.optInt("finalPrice", mainActivity.Y0(str2, "monthly"))).putInt("offerDiscountPercent", jSONObject2.optInt("discountPercent", 0)).putInt("offerDiscountAmount", jSONObject2.optInt("discountAmount", 0)).apply();
                                new Thread(new jv(mainActivity, str, 2), "fc-offer-previews").start();
                                mainActivity.runOnUiThread(new qv(mainActivity, 18));
                                return;
                            }
                            sb.append(line);
                        }
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            break;
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    mainActivity.runOnUiThread(new cw(mainActivity, e, i2));
                    return;
                }
                break;
            case 1:
                we0 we0Var = (we0) obj2;
                we0 we0Var2 = (we0) obj;
                RideAutoAcceptService rideAutoAcceptService = ((a80) obj4).a;
                if (((String) obj3).equals(rideAutoAcceptService.g1())) {
                    rideAutoAcceptService.i1("com.rapido.rider", we0Var, we0Var2);
                    return;
                }
                return;
            case 2:
                RideAutoAcceptService rideAutoAcceptService2 = (RideAutoAcceptService) obj4;
                ze0 ze0Var = (ze0) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                rideAutoAcceptService2.getClass();
                cd0 cd0Var = new cd0(rideAutoAcceptService2, (BooleanSupplier) obj2, ze0Var, (String) obj3);
                if (cd0Var.getAsBoolean()) {
                    int i4 = ze0Var.d;
                    AccessibilityNodeInfo rootInActiveWindow = null;
                    try {
                        rootInActiveWindow = Build.VERSION.SDK_INT >= 33 ? rideAutoAcceptService2.getRootInActiveWindow(0) : rideAutoAcceptService2.getRootInActiveWindow();
                        if (rootInActiveWindow != null && oo0.g0(rootInActiveWindow.getPackageName()) && !ml.g(rootInActiveWindow.getWindowId())) {
                            ArrayList arrayList2 = new ArrayList();
                            if (RideAutoAcceptService.S(rootInActiveWindow, rootInActiveWindow.getWindowId(), arrayList2, 0, new int[]{120}, cd0Var)) {
                                StringBuilder sb2 = new StringBuilder();
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    sb2.append((String) it2.next());
                                    sb2.append(' ');
                                }
                                String string2 = sb2.toString();
                                if (o6.v(string2) || (rootInActiveWindow.getWindowId() == i4 && va0.l0("rapido", "legacy", string2))) {
                                    i2 = 1;
                                }
                                rootInActiveWindow.recycle();
                                if (i2 != 0 && cd0Var.getAsBoolean() && rideAutoAcceptService2.W.a(ze0Var)) {
                                    rideAutoAcceptService2.f.post((Runnable) ze0Var.e);
                                    return;
                                }
                                return;
                            }
                        } else if (rootInActiveWindow == null) {
                            return;
                        }
                    } catch (RuntimeException unused) {
                        if (rootInActiveWindow == null) {
                            return;
                        }
                    } catch (Throwable th3) {
                        if (rootInActiveWindow != null) {
                            rootInActiveWindow.recycle();
                        }
                        throw th3;
                    }
                    rootInActiveWindow.recycle();
                    return;
                }
                return;
            default:
                hv hvVar = (hv) obj2;
                JSONObject jSONObject3 = (JSONObject) obj;
                ((Dialog) obj4).dismiss();
                if (((BooleanSupplier) obj3).getAsBoolean()) {
                    hvVar.a(jSONObject3.optString("code"), true);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ nv(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f = i;
        this.h = obj;
        this.g = obj2;
        this.i = obj3;
        this.j = obj4;
    }
}
