package x;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import android.widget.TextView;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ov implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ov(Object obj, Activity activity, String str, String str2, gv gvVar, Object obj2, int i) {
        this.f = i;
        this.g = obj;
        this.j = activity;
        this.h = str;
        this.i = str2;
        this.k = gvVar;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = 1;
        JSONObject jSONObjectE = null;
        Object obj = this.l;
        Object obj2 = this.k;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.j;
        Object obj6 = this.g;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj6;
                String str = (String) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj5;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", str);
                    jSONObject.put("email", str2);
                    jSONObject.put("phone", str3);
                    jSONObject.put("password", str4);
                    if (!TextUtils.isEmpty(str5)) {
                        jSONObject.put("referralCode", str5);
                    }
                    jSONObject.put("deviceId", o6.M(mainActivity));
                    jSONObject.put("legacyDeviceId", o6.B(mainActivity));
                    MainActivity.e1(jSONObject);
                    JSONObject jSONObjectB1 = mainActivity.b1("/fc/auth/register", jSONObject);
                    if (!jSONObjectB1.optBoolean("ok", false)) {
                        throw new Exception(jSONObjectB1.optString("error", "Registration failed"));
                    }
                    mainActivity.runOnUiThread(new jv(mainActivity, str3, 3));
                    return;
                } catch (Exception e) {
                    mainActivity.runOnUiThread(new cw(mainActivity, e, i2));
                    return;
                }
            case 1:
                MainActivity mainActivity2 = (MainActivity) obj6;
                SwitchMaterial switchMaterial = (SwitchMaterial) obj4;
                View view = (View) obj3;
                boolean[] zArr = (boolean[]) obj5;
                TextView textView = (TextView) obj2;
                View view2 = (View) obj;
                boolean zS1 = RideAutoAcceptService.s1(mainActivity2.J);
                boolean z = zS1 && mainActivity2.J.getBoolean("fastModeEnabled", false);
                if ((switchMaterial.getParent() instanceof View) && view == null) {
                    switchMaterial.setEnabled(zS1);
                }
                if (view != null) {
                    view.setVisibility(zS1 ? 0 : 8);
                }
                switchMaterial.setVisibility(zS1 ? 0 : 8);
                zArr[0] = true;
                switchMaterial.setChecked(z);
                zArr[0] = false;
                if (textView != null) {
                    textView.setText(z ? "Maximum speed · ride details disabled" : "Detailed ride logs enabled");
                }
                if (view2 != null) {
                    view2.setVisibility(z ? 0 : 8);
                }
                ScrollView scrollView = mainActivity2.E1;
                if (scrollView != null) {
                    scrollView.setVisibility(z ? 8 : 0);
                    return;
                }
                return;
            case 2:
                a80 a80Var = (a80) obj6;
                String str6 = (String) obj4;
                CompletableFuture completableFuture = (CompletableFuture) obj3;
                we0 we0Var = (we0) obj5;
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                RideAutoAcceptService rideAutoAcceptService = a80Var.a;
                try {
                    if (str6.equals(rideAutoAcceptService.g1())) {
                        rideAutoAcceptService.O6("rapido");
                        rideAutoAcceptService.V0(we0Var);
                        if (we0Var.f < 0.0f || !o6.j(we0Var.g, we0Var.h, we0Var.i, we0Var.j)) {
                            completableFuture.complete(a80Var.F(accessibilityNodeInfo, accessibilityNodeInfo2, we0Var));
                        } else {
                            completableFuture.complete(we0Var);
                        }
                        if (accessibilityNodeInfo2 == null) {
                            return;
                        }
                    } else {
                        completableFuture.complete(null);
                        if (accessibilityNodeInfo2 == null) {
                            return;
                        }
                    }
                } catch (RuntimeException unused) {
                    completableFuture.complete(we0Var);
                    if (accessibilityNodeInfo2 == null) {
                        return;
                    }
                } finally {
                    accessibilityNodeInfo.recycle();
                    if (accessibilityNodeInfo2 != null) {
                        accessibilityNodeInfo2.recycle();
                    }
                }
                return;
            case LinkWire.F_EXIT /* 3 */:
                RideAutoAcceptService rideAutoAcceptService2 = (RideAutoAcceptService) obj6;
                we0 we0Var2 = (we0) obj4;
                int[] iArr = (int[]) obj3;
                long[] jArr = (long[]) obj5;
                Handler handler = (Handler) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService2.N6() && rideAutoAcceptService2.A4()) {
                    AccessibilityNodeInfo accessibilityNodeInfoH2 = rideAutoAcceptService2.h2(null);
                    if (accessibilityNodeInfoH2 != null) {
                        try {
                            boolean zQ2 = rideAutoAcceptService2.Q2(accessibilityNodeInfoH2);
                            try {
                                accessibilityNodeInfoH2.recycle();
                                break;
                            } catch (Throwable unused2) {
                            }
                            if (zQ2) {
                                rideAutoAcceptService2.X(we0Var2);
                                return;
                            }
                        } catch (Throwable th) {
                            try {
                                accessibilityNodeInfoH2.recycle();
                                throw th;
                            } catch (Throwable unused3) {
                                throw th;
                            }
                        }
                    }
                    int i4 = iArr[0] + 1;
                    iArr[0] = i4;
                    if (i4 < jArr.length) {
                        handler.postDelayed(runnableArr[0], jArr[i4]);
                        return;
                    } else {
                        rideAutoAcceptService2.A5(we0Var2, "missed", "Uber started matching but no trip screen appeared (the ride most likely went to another driver).");
                        return;
                    }
                }
                return;
            case LinkWire.F_ERROR /* 4 */:
                Activity activity = (Activity) obj6;
                int[] iArr2 = (int[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                Runnable runnable = (Runnable) obj5;
                Handler handler2 = (Handler) obj2;
                Runnable[] runnableArr2 = (Runnable[]) obj;
                AlertDialog alertDialog = og0.c;
                if (alertDialog == null || !alertDialog.isShowing() || activity.isFinishing()) {
                    return;
                }
                iArr2[0] = (iArr2[0] + 1) % jSONArray.length();
                runnable.run();
                handler2.postDelayed(runnableArr2[0], 5000L);
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                gm0 gm0Var = (gm0) obj6;
                Activity activity2 = (Activity) obj5;
                String str7 = (String) obj4;
                String str8 = (String) obj3;
                BooleanSupplier booleanSupplier = (BooleanSupplier) obj2;
                Runnable runnable2 = (Runnable) obj;
                gm0Var.getClass();
                try {
                    jSONObjectE = gm0.e(activity2, new JSONObject().put("userId", str7).put("deviceId", str8));
                    break;
                } catch (Exception unused4) {
                }
                activity2.runOnUiThread(new hg0(gm0Var, activity2, booleanSupplier, jSONObjectE, str7, str8, runnable2, 1));
                return;
            default:
                jr0 jr0Var = (jr0) obj6;
                Activity activity3 = (Activity) obj5;
                String str9 = (String) obj4;
                String str10 = (String) obj3;
                BooleanSupplier booleanSupplier2 = (BooleanSupplier) obj2;
                hv hvVar = (hv) obj;
                jr0Var.getClass();
                try {
                    jSONObjectE = jr0.b(activity3, str9, str10, false);
                    break;
                } catch (Exception unused5) {
                }
                activity3.runOnUiThread(new hg0(jr0Var, activity3, booleanSupplier2, jSONObjectE, hvVar, str9, str10, 3));
                return;
        }
    }

    public /* synthetic */ ov(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
        this.k = obj5;
        this.l = obj6;
    }
}
