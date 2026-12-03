package x;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import com.google.android.material.switchmaterial.SwitchMaterial;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class al implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ al(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(final SharedPreferences sharedPreferences, String str) {
        Runnable runnable;
        pw pwVar;
        switch (this.a) {
            case 0:
                ml mlVar = (ml) this.b;
                mlVar.getClass();
                if ("floatBubbleOn".equals(str) || "autoAccept".equals(str) || "loggedIn".equals(str) || "rideHistoryJson".equals(str)) {
                    ml.A.post(new bl(mlVar, 1));
                }
                break;
            case 1:
                final MainActivity mainActivity = (MainActivity) this.b;
                int i = MainActivity.Q3;
                mainActivity.getClass();
                if ("fastModeAllowedAccount".equals(str) || "userId".equals(str) || "loggedIn".equals(str)) {
                    mainActivity.runOnUiThread(new pw(mainActivity, 9));
                }
                if (!"todayRides".equals(str)) {
                    if ("rideHistoryJson".equals(str)) {
                        pwVar = new pw(mainActivity, 10);
                    } else if ("autoAccept".equals(str)) {
                        final int i2 = 1;
                        runnable = new Runnable() { // from class: x.fv
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i3 = i2;
                                SharedPreferences sharedPreferences2 = sharedPreferences;
                                MainActivity mainActivity2 = mainActivity;
                                switch (i3) {
                                    case 0:
                                        int i4 = MainActivity.Q3;
                                        mainActivity2.B2();
                                        View view = mainActivity2.B1;
                                        if (view != null && view.getVisibility() == 0) {
                                            mainActivity2.y2(false);
                                        }
                                        sharedPreferences2.getFloat("lastFare", -1.0f);
                                        sharedPreferences2.getString("lastDrop", "");
                                        sharedPreferences2.getFloat("lastDist", -1.0f);
                                        sharedPreferences2.getString("lastRideApp", "FastClicker");
                                        FrameLayout frameLayout = mainActivity2.D0;
                                        if (frameLayout != null) {
                                            frameLayout.setVisibility(8);
                                        }
                                        mainActivity2.B2();
                                        return;
                                    case 1:
                                        int i5 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        boolean z = sharedPreferences2.getBoolean("autoAccept", false);
                                        SwitchMaterial switchMaterial = mainActivity2.V0;
                                        if (switchMaterial != null && switchMaterial.isChecked() != z) {
                                            mainActivity2.v3 = true;
                                            try {
                                                mainActivity2.V0.setChecked(z);
                                                mainActivity2.v3 = false;
                                            } catch (Throwable th) {
                                                mainActivity2.v3 = false;
                                                throw th;
                                            }
                                        }
                                        mainActivity2.E2(z);
                                        return;
                                    case 2:
                                        LinearLayout linearLayout = mainActivity2.H0;
                                        if (linearLayout == null || linearLayout.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.z2();
                                        mainActivity2.E2(sharedPreferences2.getBoolean("autoAccept", false));
                                        mainActivity2.o2();
                                        mainActivity2.p2();
                                        View view2 = mainActivity2.y1;
                                        if (view2 != null && view2.getVisibility() == 0) {
                                            mainActivity2.l1();
                                        }
                                        View view3 = mainActivity2.z1;
                                        if (view3 != null && view3.getVisibility() == 0) {
                                            mainActivity2.n1();
                                            mainActivity2.runOnUiThread(new qv(mainActivity2, 8));
                                        }
                                        View view4 = mainActivity2.A1;
                                        if (view4 == null || view4.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                    default:
                                        int i6 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        int i7 = sharedPreferences2.getInt("referralLastRewardDays", 0);
                                        if (i7 > 0) {
                                            mainActivity2.a2(i7);
                                        }
                                        View view5 = mainActivity2.A1;
                                        if (view5 == null || view5.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                }
                            }
                        };
                    } else if ("planExpiry".equals(str) || "planType".equals(str) || "planCategory".equals(str) || "category".equals(str) || "appOnline".equals(str) || "isTrial".equals(str) || "trialMode".equals(str) || "trialRidesLeft".equals(str) || "rejectModeAllowed".equals(str) || "visiblePlanTypes".equals(str) || (str != null && str.startsWith("rejectModeEnabled."))) {
                        final int i3 = 2;
                        runnable = new Runnable() { // from class: x.fv
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4 = i3;
                                SharedPreferences sharedPreferences2 = sharedPreferences;
                                MainActivity mainActivity2 = mainActivity;
                                switch (i4) {
                                    case 0:
                                        int i5 = MainActivity.Q3;
                                        mainActivity2.B2();
                                        View view = mainActivity2.B1;
                                        if (view != null && view.getVisibility() == 0) {
                                            mainActivity2.y2(false);
                                        }
                                        sharedPreferences2.getFloat("lastFare", -1.0f);
                                        sharedPreferences2.getString("lastDrop", "");
                                        sharedPreferences2.getFloat("lastDist", -1.0f);
                                        sharedPreferences2.getString("lastRideApp", "FastClicker");
                                        FrameLayout frameLayout = mainActivity2.D0;
                                        if (frameLayout != null) {
                                            frameLayout.setVisibility(8);
                                        }
                                        mainActivity2.B2();
                                        return;
                                    case 1:
                                        int i6 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        boolean z = sharedPreferences2.getBoolean("autoAccept", false);
                                        SwitchMaterial switchMaterial = mainActivity2.V0;
                                        if (switchMaterial != null && switchMaterial.isChecked() != z) {
                                            mainActivity2.v3 = true;
                                            try {
                                                mainActivity2.V0.setChecked(z);
                                                mainActivity2.v3 = false;
                                            } catch (Throwable th) {
                                                mainActivity2.v3 = false;
                                                throw th;
                                            }
                                        }
                                        mainActivity2.E2(z);
                                        return;
                                    case 2:
                                        LinearLayout linearLayout = mainActivity2.H0;
                                        if (linearLayout == null || linearLayout.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.z2();
                                        mainActivity2.E2(sharedPreferences2.getBoolean("autoAccept", false));
                                        mainActivity2.o2();
                                        mainActivity2.p2();
                                        View view2 = mainActivity2.y1;
                                        if (view2 != null && view2.getVisibility() == 0) {
                                            mainActivity2.l1();
                                        }
                                        View view3 = mainActivity2.z1;
                                        if (view3 != null && view3.getVisibility() == 0) {
                                            mainActivity2.n1();
                                            mainActivity2.runOnUiThread(new qv(mainActivity2, 8));
                                        }
                                        View view4 = mainActivity2.A1;
                                        if (view4 == null || view4.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                    default:
                                        int i7 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        int i8 = sharedPreferences2.getInt("referralLastRewardDays", 0);
                                        if (i8 > 0) {
                                            mainActivity2.a2(i8);
                                        }
                                        View view5 = mainActivity2.A1;
                                        if (view5 == null || view5.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                }
                            }
                        };
                    } else if ("mandatoryUpdateConfig".equals(str)) {
                        pwVar = new pw(mainActivity, 11);
                    } else if ("proUpgradeJson".equals(str)) {
                        pwVar = new pw(mainActivity, 12);
                    } else if ("serverAdsJson".equals(str)) {
                        pwVar = new pw(mainActivity, 13);
                    } else if ("referralEarnedDays".equals(str)) {
                        final int i4 = 3;
                        runnable = new Runnable() { // from class: x.fv
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i5 = i4;
                                SharedPreferences sharedPreferences2 = sharedPreferences;
                                MainActivity mainActivity2 = mainActivity;
                                switch (i5) {
                                    case 0:
                                        int i6 = MainActivity.Q3;
                                        mainActivity2.B2();
                                        View view = mainActivity2.B1;
                                        if (view != null && view.getVisibility() == 0) {
                                            mainActivity2.y2(false);
                                        }
                                        sharedPreferences2.getFloat("lastFare", -1.0f);
                                        sharedPreferences2.getString("lastDrop", "");
                                        sharedPreferences2.getFloat("lastDist", -1.0f);
                                        sharedPreferences2.getString("lastRideApp", "FastClicker");
                                        FrameLayout frameLayout = mainActivity2.D0;
                                        if (frameLayout != null) {
                                            frameLayout.setVisibility(8);
                                        }
                                        mainActivity2.B2();
                                        return;
                                    case 1:
                                        int i7 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        boolean z = sharedPreferences2.getBoolean("autoAccept", false);
                                        SwitchMaterial switchMaterial = mainActivity2.V0;
                                        if (switchMaterial != null && switchMaterial.isChecked() != z) {
                                            mainActivity2.v3 = true;
                                            try {
                                                mainActivity2.V0.setChecked(z);
                                                mainActivity2.v3 = false;
                                            } catch (Throwable th) {
                                                mainActivity2.v3 = false;
                                                throw th;
                                            }
                                        }
                                        mainActivity2.E2(z);
                                        return;
                                    case 2:
                                        LinearLayout linearLayout = mainActivity2.H0;
                                        if (linearLayout == null || linearLayout.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.z2();
                                        mainActivity2.E2(sharedPreferences2.getBoolean("autoAccept", false));
                                        mainActivity2.o2();
                                        mainActivity2.p2();
                                        View view2 = mainActivity2.y1;
                                        if (view2 != null && view2.getVisibility() == 0) {
                                            mainActivity2.l1();
                                        }
                                        View view3 = mainActivity2.z1;
                                        if (view3 != null && view3.getVisibility() == 0) {
                                            mainActivity2.n1();
                                            mainActivity2.runOnUiThread(new qv(mainActivity2, 8));
                                        }
                                        View view4 = mainActivity2.A1;
                                        if (view4 == null || view4.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                    default:
                                        int i8 = MainActivity.Q3;
                                        mainActivity2.getClass();
                                        int i9 = sharedPreferences2.getInt("referralLastRewardDays", 0);
                                        if (i9 > 0) {
                                            mainActivity2.a2(i9);
                                        }
                                        View view5 = mainActivity2.A1;
                                        if (view5 == null || view5.getVisibility() != 0) {
                                            return;
                                        }
                                        mainActivity2.A2();
                                        return;
                                }
                            }
                        };
                    }
                    mainActivity.runOnUiThread(pwVar);
                } else {
                    final int i5 = 0;
                    runnable = new Runnable() { // from class: x.fv
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i6 = i5;
                            SharedPreferences sharedPreferences2 = sharedPreferences;
                            MainActivity mainActivity2 = mainActivity;
                            switch (i6) {
                                case 0:
                                    int i7 = MainActivity.Q3;
                                    mainActivity2.B2();
                                    View view = mainActivity2.B1;
                                    if (view != null && view.getVisibility() == 0) {
                                        mainActivity2.y2(false);
                                    }
                                    sharedPreferences2.getFloat("lastFare", -1.0f);
                                    sharedPreferences2.getString("lastDrop", "");
                                    sharedPreferences2.getFloat("lastDist", -1.0f);
                                    sharedPreferences2.getString("lastRideApp", "FastClicker");
                                    FrameLayout frameLayout = mainActivity2.D0;
                                    if (frameLayout != null) {
                                        frameLayout.setVisibility(8);
                                    }
                                    mainActivity2.B2();
                                    return;
                                case 1:
                                    int i8 = MainActivity.Q3;
                                    mainActivity2.getClass();
                                    boolean z = sharedPreferences2.getBoolean("autoAccept", false);
                                    SwitchMaterial switchMaterial = mainActivity2.V0;
                                    if (switchMaterial != null && switchMaterial.isChecked() != z) {
                                        mainActivity2.v3 = true;
                                        try {
                                            mainActivity2.V0.setChecked(z);
                                            mainActivity2.v3 = false;
                                        } catch (Throwable th) {
                                            mainActivity2.v3 = false;
                                            throw th;
                                        }
                                    }
                                    mainActivity2.E2(z);
                                    return;
                                case 2:
                                    LinearLayout linearLayout = mainActivity2.H0;
                                    if (linearLayout == null || linearLayout.getVisibility() != 0) {
                                        return;
                                    }
                                    mainActivity2.z2();
                                    mainActivity2.E2(sharedPreferences2.getBoolean("autoAccept", false));
                                    mainActivity2.o2();
                                    mainActivity2.p2();
                                    View view2 = mainActivity2.y1;
                                    if (view2 != null && view2.getVisibility() == 0) {
                                        mainActivity2.l1();
                                    }
                                    View view3 = mainActivity2.z1;
                                    if (view3 != null && view3.getVisibility() == 0) {
                                        mainActivity2.n1();
                                        mainActivity2.runOnUiThread(new qv(mainActivity2, 8));
                                    }
                                    View view4 = mainActivity2.A1;
                                    if (view4 == null || view4.getVisibility() != 0) {
                                        return;
                                    }
                                    mainActivity2.A2();
                                    return;
                                default:
                                    int i9 = MainActivity.Q3;
                                    mainActivity2.getClass();
                                    int i10 = sharedPreferences2.getInt("referralLastRewardDays", 0);
                                    if (i10 > 0) {
                                        mainActivity2.a2(i10);
                                    }
                                    View view5 = mainActivity2.A1;
                                    if (view5 == null || view5.getVisibility() != 0) {
                                        return;
                                    }
                                    mainActivity2.A2();
                                    return;
                            }
                        }
                    };
                }
                mainActivity.runOnUiThread(runnable);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.b;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                if ("fastModeEnabled".equals(str)) {
                    rideAutoAcceptService.k1 = sharedPreferences.getBoolean("fastModeEnabled", false);
                    rideAutoAcceptService.N();
                    rideAutoAcceptService.D2.set(null);
                    rideAutoAcceptService.C2.incrementAndGet();
                }
                if (str != null) {
                    switch (str) {
                        case "planVerifiedAt":
                        case "lastDist":
                        case "lastDrop":
                        case "lastFare":
                        case "lastServerRideLogAt":
                        case "lastRideApp":
                        case "lastServerRideLogKey":
                        case "pendingRideLogsJson":
                        case "serviceHeartbeatAt":
                        case "rideHistoryJson":
                        case "lastRideAt":
                            break;
                        default:
                            rideAutoAcceptService.y2.incrementAndGet();
                            rideAutoAcceptService.z2.incrementAndGet();
                            rideAutoAcceptService.O3.incrementAndGet();
                            rideAutoAcceptService.f0.incrementAndGet();
                            break;
                    }
                } else {
                    rideAutoAcceptService.y2.incrementAndGet();
                    rideAutoAcceptService.z2.incrementAndGet();
                    rideAutoAcceptService.O3.incrementAndGet();
                    rideAutoAcceptService.f0.incrementAndGet();
                }
                if ("planExpiry".equals(str) || "planVerifiedAt".equals(str) || "userId".equals(str) || "planId".equals(str) || "deviceId".equals(str) || "isTrial".equals(str) || "trialMode".equals(str) || "trialRidesLeft".equals(str) || "loggedIn".equals(str) || "autoAccept".equals(str) || "appOnline".equals(str) || "autoAcceptAllowed".equals(str) || "category".equals(str) || "planCategory".equals(str) || "planPlatforms".equals(str)) {
                    rideAutoAcceptService.f.post(new ub0(rideAutoAcceptService, 16));
                }
                if ("rapidoClickControl".equals(str) || "olaClickControl".equals(str) || "porterAcceptMode".equals(str)) {
                    rideAutoAcceptService.f.post(new ub0(rideAutoAcceptService, 17));
                }
                break;
        }
    }
}
