package x;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.Toast;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bv implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ bv(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String str;
        SwitchMaterial switchMaterial;
        int i = this.a;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                if (!mainActivity.H && mainActivity.y0()) {
                    if (mainActivity.x3 || mainActivity.y3) {
                        Toast.makeText(mainActivity, "Save current filters before changing filter mode", 0).show();
                        mainActivity.i1();
                    } else {
                        mainActivity.J.edit().putBoolean("comboSharedFilters", z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                        mainActivity.D0();
                        mainActivity.E0();
                        mainActivity.h1();
                        mainActivity.n1();
                        mainActivity.i1();
                        mainActivity.v2();
                        mainActivity.C2();
                        mainActivity.l2();
                    }
                    break;
                }
                break;
            case 1:
                th0.k(mainActivity.J, "darkMode", z);
                Button button = mainActivity.h1;
                if (button != null) {
                    button.setText(z ? "☀" : "☾");
                }
                f4.i(z ? 2 : 1);
                break;
            case 2:
                if (!mainActivity.D) {
                    if (z && !RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        mainActivity.n2(mainActivity.J.getBoolean("hideDevOptions", true));
                        mainActivity.Y1();
                    } else if (!y10.j()) {
                        if (v50.f(mainActivity)) {
                            mainActivity.J.edit().putBoolean("hideDevOptions", z).apply();
                            v50.q(mainActivity);
                            int i2 = !z ? 1 : 0;
                            v50.A(i2, mainActivity, "development_settings_enabled");
                            StringBuilder sb = new StringBuilder("developer options ");
                            sb.append(i2 != 0 ? "shown" : "hidden");
                            sb.append(" from the switch (link is down, written directly)");
                            wt.a(mainActivity, sb.toString());
                            str = z ? "Developer Options hidden." : "Developer Options restored.";
                        } else {
                            mainActivity.n2(mainActivity.J.getBoolean("hideDevOptions", true));
                            str = "Connect Power Link first to use this feature.";
                        }
                        Toast.makeText(mainActivity, str, 0).show();
                    } else {
                        mainActivity.J.edit().putBoolean("hideDevOptions", z).apply();
                        v50.q(mainActivity);
                        new Thread(new iv(mainActivity, z, 1)).start();
                    }
                    break;
                }
                break;
            case LinkWire.F_EXIT /* 3 */:
                if (!mainActivity.s3) {
                    if (z && !RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        compoundButton.setChecked(false);
                        mainActivity.Y1();
                    } else {
                        mainActivity.J.edit().putBoolean("scheduleEnabled", z).putBoolean(mainActivity.K("scheduleEnabled"), z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                        mainActivity.C2();
                        mainActivity.l2();
                    }
                    break;
                }
                break;
            case LinkWire.F_ERROR /* 4 */:
                if (z && !RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                    compoundButton.setChecked(false);
                    mainActivity.Y1();
                } else {
                    if (z) {
                        int i3 = MainActivity.Q3;
                        if (!mainActivity.B0()) {
                            compoundButton.setChecked(false);
                            mainActivity.S1(mainActivity.J.getString("category", "rapido"));
                            mainActivity.G1(mainActivity.f0());
                        }
                    }
                    mainActivity.J.edit().putBoolean("dropFilterEnabled", z).putBoolean(mainActivity.K("dropFilterEnabled"), z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                    mainActivity.l2();
                    Button button2 = mainActivity.f3;
                    if (button2 != null && (switchMaterial = mainActivity.e3) != null) {
                        button2.setText(switchMaterial.isChecked() ? "Drop Filter ON — tap to disable" : "Use Drop Filter");
                        break;
                    }
                }
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                if (!mainActivity.t3) {
                    if (z && !RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        compoundButton.setChecked(false);
                        mainActivity.Y1();
                    } else {
                        mainActivity.J.edit().putBoolean("includeBonusInFare", z).putBoolean(mainActivity.K("includeBonusInFare"), z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                        mainActivity.l2();
                    }
                    break;
                }
                break;
            case LinkWire.F_DESTROY /* 6 */:
                th0.k(mainActivity.J, "voiceTtsMode", z);
                break;
            case 7:
                th0.k(mainActivity.J, "voiceMissAlert", z);
                break;
            case 8:
                th0.k(mainActivity.J, "popupEnabled", z);
                break;
            case 9:
                th0.k(mainActivity.J, "rideNotifEnabled", z);
                break;
            case LinkWire.IN_TAP /* 10 */:
                if (!mainActivity.v3) {
                    if (!z || !o6.E(mainActivity.J)) {
                        if (!z || mainActivity.Q0 || mainActivity.I()) {
                            if (z) {
                                mainActivity.d0();
                            }
                            if (!z || mainActivity.I()) {
                                if (z && !mainActivity.B0()) {
                                    mainActivity.V0.setChecked(false);
                                    mainActivity.S1(mainActivity.J.getString("category", "rapido"));
                                    mainActivity.G1(mainActivity.f0());
                                } else {
                                    boolean z2 = mainActivity.J.getBoolean("autoAccept", false);
                                    mainActivity.J.edit().putBoolean("autoAccept", z).apply();
                                    mainActivity.E2(z);
                                    if (z) {
                                        mainActivity.m1(true);
                                    }
                                    if (z && RideAutoAcceptService.O4 == null && KeepaliveReceiver.a(mainActivity)) {
                                        new Thread(new sw(mainActivity.getApplicationContext(), 1), "fc-a11y-on").start();
                                    }
                                    mainActivity.l2();
                                    if (z2 != z) {
                                        mainActivity.F2(z);
                                    }
                                }
                                break;
                            } else {
                                mainActivity.V0.setChecked(false);
                                if (!mainActivity.u0()) {
                                    mainActivity.Y1();
                                    break;
                                } else if (mainActivity.U.compareAndSet(false, true)) {
                                    new Thread(new qv(mainActivity, 20), "FastClickerPlanSyncEnable").start();
                                    break;
                                }
                            }
                        } else {
                            mainActivity.V0.setChecked(false);
                            if (!mainActivity.R0) {
                                mainActivity.R0 = true;
                                new Thread(new qv(mainActivity, 13), "fc-update-online").start();
                                break;
                            }
                        }
                    } else {
                        mainActivity.V0.setChecked(false);
                        mainActivity.X1();
                        break;
                    }
                }
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                if (!mainActivity.u3) {
                    boolean z3 = mainActivity.J.getBoolean("rejectModeAllowed", false);
                    if (z && !(z3 && RideAutoAcceptService.t2(mainActivity, mainActivity.J))) {
                        compoundButton.setChecked(false);
                        Toast.makeText(mainActivity, z3 ? "Active plan required" : "Premium Reject Mode is locked. Contact admin.", 1).show();
                    } else {
                        boolean z4 = mainActivity.J.getBoolean(mainActivity.K("rejectModeEnabled"), false);
                        if (z && !z4) {
                            mainActivity.T1("🚫", "Premium Reject Mode", "#FF6B8A", "When ON, FastClicker automatically DECLINES every ride that does not fit your filter — it does not just skip it.\n\n💡 Example: your filter is ₹150+. A ₹60 ride comes → it is rejected right away. Only the rides you want reach you.", "ON karte hi, jo ride aapke filter pe fit nahi hoti use FastClicker khud DECLINE (reject) kar deta hai — sirf chhodta nahi.\n\n💡 Misaal: aapka filter ₹150+ hai. ₹60 ki ride aayi → turant reject. Sirf aapke kaam ki ride aati hai.", new qv(mainActivity, 2), new qv(mainActivity, 3));
                        } else {
                            mainActivity.J.edit().putBoolean(mainActivity.K("rejectModeEnabled"), z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                            mainActivity.n1();
                            mainActivity.l2();
                        }
                    }
                    break;
                }
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                if (!mainActivity.s1) {
                    if (!"combo".equals(mainActivity.J.getString("purchaseCategory", "rapido"))) {
                        mainActivity.w1("combo", false);
                    }
                    ArrayList arrayList = new ArrayList();
                    CheckBox checkBox = mainActivity.w2;
                    if (checkBox != null && checkBox.isChecked()) {
                        arrayList.add("rapido");
                    }
                    CheckBox checkBox2 = mainActivity.x2;
                    if (checkBox2 != null && checkBox2.isChecked()) {
                        arrayList.add("ola");
                    }
                    CheckBox checkBox3 = mainActivity.y2;
                    if (checkBox3 != null && checkBox3.isChecked()) {
                        arrayList.add("porter");
                    }
                    CheckBox checkBox4 = mainActivity.z2;
                    if (checkBox4 != null && checkBox4.isChecked()) {
                        arrayList.add("uber");
                    }
                    mainActivity.J.edit().putString("purchasePlatforms", TextUtils.join(",", arrayList)).apply();
                    mainActivity.v0(true);
                    mainActivity.l1();
                    break;
                }
                break;
            case LinkWire.IN_PING /* 13 */:
                th0.k(mainActivity.J, "floatBubbleOn", z);
                if (z && RideAutoAcceptService.O4 == null) {
                    Toast.makeText(mainActivity, "Turn on FastClicker Accessibility to see the bubble", 1).show();
                    break;
                }
                break;
            case 14:
                boolean z5 = mainActivity.J.getBoolean("areaBlockEnabled", false);
                if (z && !z5) {
                    mainActivity.T1("🚫", "Area Block", "#FFB84D", "Add the areas where you do NOT want to go. Any ride that DROPS in those areas is skipped automatically — even if the fare is good.\n\n💡 Example: block “Airport”. A ride dropping at the Airport will never be accepted.", "Jahan aap jaana NAHI chahte wo areas add karo. Jis ride ka DROP un areas me hoga wo apne aap skip ho jayegi — fare achha ho tab bhi.\n\n💡 Misaal: “Airport” block karo. Airport drop wali ride kabhi accept nahi hogi.", new qv(mainActivity, 22), new gl(1, compoundButton));
                } else {
                    SharedPreferences sharedPreferences = mainActivity.J;
                    if (z) {
                        sharedPreferences.edit().putBoolean("areaBlockEnabled", true).putBoolean("dropFilterEnabled", false).putBoolean(mainActivity.K("dropFilterEnabled"), false).apply();
                        SwitchMaterial switchMaterial2 = (SwitchMaterial) mainActivity.findViewById(R.id.switchGoHome);
                        if (switchMaterial2 != null) {
                            mainActivity.O3 = true;
                            switchMaterial2.setChecked(false);
                            mainActivity.O3 = false;
                        }
                        SwitchMaterial switchMaterial3 = mainActivity.e3;
                        if (switchMaterial3 != null) {
                            switchMaterial3.setChecked(false);
                        }
                    } else {
                        th0.k(sharedPreferences, "areaBlockEnabled", false);
                    }
                    mainActivity.r2();
                    mainActivity.w2();
                }
                break;
            default:
                if (!mainActivity.O3) {
                    if (z && !RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        compoundButton.setChecked(false);
                        mainActivity.Y1();
                    } else if (z && !mainActivity.B0()) {
                        compoundButton.setChecked(false);
                        mainActivity.S1(mainActivity.J.getString("category", "rapido"));
                        mainActivity.G1(mainActivity.f0());
                    } else {
                        if (z) {
                            mainActivity.J.edit().putBoolean("areaBlockEnabled", false).apply();
                            SwitchMaterial switchMaterial4 = (SwitchMaterial) mainActivity.findViewById(R.id.switchAreaBlock);
                            if (switchMaterial4 != null) {
                                switchMaterial4.setChecked(false);
                            }
                            mainActivity.r2();
                        }
                        boolean z6 = mainActivity.J.getBoolean(mainActivity.K("dropFilterEnabled"), mainActivity.J.getBoolean("dropFilterEnabled", false));
                        if (z && !z6) {
                            mainActivity.T1("🏠", "Go to Home Mode", "#7DFFB2", "Going home? Turn this ON and add your home area. FastClicker will accept ONLY rides that drop near your home — so your last ride takes you home.\n\n💡 Example: add “Rohini”. Only rides dropping in Rohini are accepted.", "Ghar jaa rahe ho? Ise ON karo aur apna home area add karo. FastClicker sirf wahi ride accept karega jiska drop ghar ke paas ho — aakhri ride aapko ghar pahuncha de.\n\n💡 Misaal: “Rohini” add karo. Sirf Rohini drop wali ride accept hogi.", new qv(mainActivity, 19), new c4(mainActivity, 15, compoundButton));
                        } else {
                            mainActivity.J.edit().putBoolean("dropFilterEnabled", z).putBoolean(mainActivity.K("dropFilterEnabled"), z).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                            SwitchMaterial switchMaterial5 = mainActivity.e3;
                            if (switchMaterial5 != null) {
                                switchMaterial5.setChecked(z);
                            }
                            mainActivity.l2();
                            mainActivity.w2();
                            if (z) {
                                mainActivity.U1();
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }
}
