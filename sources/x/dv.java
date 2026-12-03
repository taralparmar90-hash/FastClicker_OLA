package x;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dv implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ dv(MainActivity mainActivity, int i) {
        this.f = i;
        this.g = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Toast toastMakeText;
        String str;
        String str2;
        String strConcat;
        Handler handler;
        qv qvVar;
        String strH0 = null;
        strH0 = null;
        int i = 0;
        switch (this.f) {
            case 0:
                int i2 = MainActivity.Q3;
                this.g.W0("day");
                break;
            case 1:
                int i3 = MainActivity.Q3;
                this.g.W0("weekly");
                break;
            case 2:
                int i4 = MainActivity.Q3;
                this.g.W0("15days");
                break;
            case LinkWire.F_EXIT /* 3 */:
                int i5 = MainActivity.Q3;
                this.g.W0("monthly");
                break;
            case LinkWire.F_ERROR /* 4 */:
                int i6 = MainActivity.Q3;
                this.g.P0();
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                int i7 = MainActivity.Q3;
                this.g.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                break;
            case LinkWire.F_DESTROY /* 6 */:
                MainActivity mainActivity = this.g;
                if (!mainActivity.j0) {
                    String strE = th0.e(mainActivity.a0);
                    String strE2 = th0.e(mainActivity.b0);
                    if (TextUtils.isEmpty(strE) || TextUtils.isEmpty(strE2)) {
                        toastMakeText = Toast.makeText(mainActivity, "🔐 Enter phone/email and password", 0);
                    } else {
                        if (strE != null) {
                            String strTrim = strE.trim();
                            if (strTrim.contains("@")) {
                                String lowerCase = strTrim.trim().toLowerCase(Locale.ROOT);
                                if (lowerCase.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                                    strH0 = lowerCase;
                                }
                            } else {
                                strH0 = MainActivity.H0(strTrim);
                            }
                        }
                        if (strH0 != null) {
                            mainActivity.g0.setEnabled(false);
                            mainActivity.g0.setText("⚡  Logging in...");
                            new Thread(new sv(i, mainActivity, strH0, strE2)).start();
                        } else {
                            toastMakeText = Toast.makeText(mainActivity, "📱 Use a valid Gmail/email or 10 digit mobile number", 1);
                        }
                    }
                    toastMakeText.show();
                } else {
                    mainActivity.Z();
                }
                break;
            case 7:
                int i8 = MainActivity.Q3;
                MainActivity mainActivity2 = this.g;
                mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/91".concat(mainActivity2.k2()))));
                break;
            case 8:
                int i9 = MainActivity.Q3;
                this.g.M(true);
                break;
            case 9:
                MainActivity mainActivity3 = this.g;
                if (!RideAutoAcceptService.t2(mainActivity3, mainActivity3.J)) {
                    mainActivity3.Y1();
                } else if (!y40.h()) {
                    String[] strArr = v50.a;
                    int i10 = 0;
                    while (true) {
                        if (i10 < 2) {
                            str = strArr[i10];
                            try {
                                mainActivity3.getPackageManager().getApplicationInfo(str, 0);
                            } catch (PackageManager.NameNotFoundException unused) {
                                i10++;
                            }
                        } else {
                            str = null;
                        }
                    }
                    Intent launchIntentForPackage = str != null ? mainActivity3.getPackageManager().getLaunchIntentForPackage(str) : null;
                    if (launchIntentForPackage == null) {
                        Toast.makeText(mainActivity3, "Install/start Shizuku first. Built-in Power Link setup is on Profile.", 1).show();
                    } else {
                        Toast.makeText(mainActivity3, "Shizuku is installed but not running. Start it there, then come back: FastClicker links by itself.", 1).show();
                        mainActivity3.startActivity(launchIntentForPackage.addFlags(268435456));
                    }
                } else {
                    y10.w(new lv(mainActivity3, 1), true);
                }
                break;
            case LinkWire.IN_TAP /* 10 */:
                SwitchMaterial switchMaterial = this.g.e3;
                if (switchMaterial != null) {
                    switchMaterial.setChecked(!switchMaterial.isChecked());
                }
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                int i11 = MainActivity.Q3;
                this.g.W();
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                MainActivity mainActivity4 = this.g;
                if (mainActivity4.g3 == null) {
                    jm0 jm0Var = new jm0(mainActivity4);
                    mainActivity4.g3 = jm0Var;
                    jm0Var.e();
                }
                String string = mainActivity4.J.getString("voiceTtsLang", "hi");
                we0 we0Var = new we0();
                we0Var.f = 185.0f;
                we0Var.g = 1.2f;
                we0Var.h = 6.5f;
                we0Var.i = "MG Road Metro Station";
                we0Var.j = "City Mall, Sector 21";
                mainActivity4.g3.b(we0Var, "Test", string);
                Toast.makeText(mainActivity4, "en".equals(string) ? "Playing English sample…" : "Hindi sample baj raha hai…", 0).show();
                break;
            case LinkWire.IN_PING /* 13 */:
                MainActivity mainActivity5 = this.g;
                if (RideAutoAcceptService.t2(mainActivity5, mainActivity5.J) && mainActivity5.B0()) {
                    EditText editText = mainActivity5.h3;
                    String strE3 = editText != null ? th0.e(editText) : "06:00";
                    EditText editText2 = mainActivity5.i3;
                    String strE4 = editText2 != null ? th0.e(editText2) : "23:00";
                    if (!strE3.matches("\\d{1,2}:\\d{2}")) {
                        str2 = "Format: HH:MM (e.g. 06:30)";
                    } else if (strE4.matches("\\d{1,2}:\\d{2}")) {
                        mainActivity5.J.edit().putString("scheduleStart", strE3).putString("scheduleEnd", strE4).putString(mainActivity5.K("scheduleStart"), strE3).putString(mainActivity5.K("scheduleEnd"), strE4).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                        mainActivity5.y3 = false;
                        mainActivity5.S();
                        mainActivity5.C2();
                        mainActivity5.l2();
                        str2 = "⏱ Schedule saved: " + strE3 + " - " + strE4;
                    } else {
                        str2 = "Format: HH:MM (e.g. 23:00)";
                    }
                    Toast.makeText(mainActivity5, str2, 0).show();
                } else if (!RideAutoAcceptService.t2(mainActivity5, mainActivity5.J)) {
                    mainActivity5.Y1();
                } else {
                    mainActivity5.S1(mainActivity5.J.getString("category", "rapido"));
                }
                break;
            case 14:
                int i12 = MainActivity.Q3;
                this.g.v1();
                break;
            case 15:
                int i13 = MainActivity.Q3;
                MainActivity mainActivity6 = this.g;
                BottomNavigationView bottomNavigationView = mainActivity6.w1;
                if (bottomNavigationView == null) {
                    mainActivity6.Z1(R.id.navPlan);
                } else {
                    bottomNavigationView.setSelectedItemId(R.id.navPlan);
                }
                break;
            case 16:
                MainActivity mainActivity7 = this.g;
                mainActivity7.J.edit().remove("rideHistoryJson").apply();
                mainActivity7.y2(false);
                Toast.makeText(mainActivity7, "Ride log cleared", 0).show();
                break;
            case 17:
                int i14 = MainActivity.Q3;
                this.g.y2(true);
                break;
            case 18:
                MainActivity mainActivity8 = this.g;
                String upperCase = mainActivity8.J.getString("referralCode", "").trim().toUpperCase(Locale.ROOT);
                if (upperCase.isEmpty()) {
                    strConcat = "Referral code will appear soon.";
                } else {
                    ClipboardManager clipboardManager = (ClipboardManager) mainActivity8.getSystemService("clipboard");
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("FastClicker referral code", upperCase));
                        strConcat = "💎 Referral code copied: ".concat(upperCase);
                    }
                }
                Toast.makeText(mainActivity8, strConcat, 0).show();
                break;
            case 19:
                int i15 = MainActivity.Q3;
                this.g.K0();
                break;
            case 20:
                MainActivity mainActivity9 = this.g;
                int i16 = MainActivity.Q3;
                mainActivity9.getClass();
                String[] strArr2 = v50.a;
                if (!hf.c && v50.s(mainActivity9)) {
                    v50.J(mainActivity9);
                }
                mainActivity9.O0();
                break;
            case 21:
                int i17 = MainActivity.Q3;
                MainActivity mainActivity10 = this.g;
                mainActivity10.getClass();
                boolean zJ = y10.j();
                if (zJ) {
                    if (zJ) {
                        y10.s(mainActivity10.getPackageName(), true);
                        Toast.makeText(mainActivity10, "Fixing via Power Link…", 0).show();
                    }
                    if (!Settings.canDrawOverlays(mainActivity10)) {
                        mainActivity10.N0();
                    } else if (!KeepaliveReceiver.a(mainActivity10)) {
                        mainActivity10.K0();
                    } else if (mainActivity10.w0()) {
                        Toast.makeText(mainActivity10, "All permissions already granted ✔", 0).show();
                    } else {
                        mainActivity10.L0();
                    }
                    handler = mainActivity10.K;
                    if (handler != null) {
                        qvVar = new qv(mainActivity10, 24);
                    }
                } else {
                    if (RideAutoAcceptService.t2(mainActivity10, mainActivity10.J)) {
                        try {
                            if (y40.n()) {
                                y10.w(new lv(mainActivity10, 2), false);
                            } else {
                                Toast.makeText(mainActivity10, "Finish Power Link setup first, then tap Link again.", 1).show();
                                mainActivity10.O0();
                            }
                        } catch (Throwable unused2) {
                        }
                    } else {
                        mainActivity10.Y1();
                    }
                    handler = mainActivity10.K;
                    if (handler != null) {
                        qvVar = new qv(mainActivity10, 23);
                    }
                }
                handler.postDelayed(qvVar, 1500L);
                break;
            case 22:
                int i18 = MainActivity.Q3;
                this.g.R1();
                break;
            case 23:
                int i19 = MainActivity.Q3;
                this.g.U1();
                break;
            case 24:
                int i20 = MainActivity.Q3;
                MainActivity mainActivity11 = this.g;
                ClipboardManager clipboardManager2 = (ClipboardManager) mainActivity11.getSystemService("clipboard");
                if (clipboardManager2 != null) {
                    clipboardManager2.setPrimaryClip(ClipData.newPlainText("UPI ID", "9235761192@superyes"));
                    Toast.makeText(mainActivity11, "UPI ID copied", 0).show();
                }
                break;
            default:
                int i21 = MainActivity.Q3;
                this.g.Y();
                break;
        }
    }
}
