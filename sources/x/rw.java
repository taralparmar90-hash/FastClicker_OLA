package x;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rw implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ rw(MainActivity mainActivity, int i) {
        this.f = i;
        this.g = mainActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        Integer num;
        boolean z;
        int i;
        boolean z2;
        String str;
        Toast toastMakeText;
        int i2 = this.f;
        final MainActivity mainActivity = this.g;
        switch (i2) {
            case 0:
                int i3 = MainActivity.Q3;
                mainActivity.K0();
                return;
            case 1:
                int i4 = MainActivity.Q3;
                mainActivity.L0();
                return;
            case 2:
                int i5 = MainActivity.Q3;
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 33) {
                    mainActivity.L();
                    return;
                }
                mainActivity.getClass();
                String[] strArr = {"android.permission.POST_NOTIFICATIONS"};
                HashSet hashSet = new HashSet();
                if (TextUtils.isEmpty(strArr[0])) {
                    throw new IllegalArgumentException(th0.j(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                }
                if (i6 >= 33 || !TextUtils.equals(strArr[0], "android.permission.POST_NOTIFICATIONS")) {
                    num = 0;
                } else {
                    num = 0;
                    hashSet.add(null);
                }
                int size = hashSet.size();
                String[] strArr2 = size > 0 ? new String[1 - size] : strArr;
                if (size > 0) {
                    if (size == 1) {
                        return;
                    }
                    if (!hashSet.contains(num)) {
                        strArr2[0] = strArr[0];
                    }
                }
                mainActivity.requestPermissions(strArr, 1001);
                return;
            case LinkWire.F_EXIT /* 3 */:
                int i7 = MainActivity.Q3;
                mainActivity.N0();
                return;
            case LinkWire.F_ERROR /* 4 */:
                boolean z3 = !mainActivity.J.getBoolean("darkMode", false);
                th0.k(mainActivity.J, "darkMode", z3);
                mainActivity.h1.setText(z3 ? "☀" : "☾");
                f4.i(z3 ? 2 : 1);
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                int i8 = MainActivity.Q3;
                mainActivity.A1(false);
                return;
            case LinkWire.F_DESTROY /* 6 */:
                int i9 = MainActivity.Q3;
                mainActivity.K0();
                return;
            case 7:
                int i10 = MainActivity.Q3;
                mainActivity.getClass();
                new AlertDialog.Builder(mainActivity).setTitle("🔒 Logout").setMessage("Auto-accept will stop after logout. Continue?").setPositiveButton("Logout", new pv(mainActivity, 0)).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 8:
                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J) || !mainActivity.B0()) {
                    if (RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        mainActivity.S1(mainActivity.J.getString("category", "rapido"));
                        return;
                    } else {
                        mainActivity.Y1();
                        return;
                    }
                }
                float fT0 = MainActivity.T0(mainActivity.j1.getText().toString().trim());
                float fT1 = MainActivity.T0(mainActivity.k1.getText().toString().trim());
                if (!oo0.n1(fT0, fT1)) {
                    mainActivity.k1.setError("Maximum fare must be at least the minimum fare");
                    mainActivity.k1.requestFocus();
                    return;
                }
                SeekBar seekBar = mainActivity.l1;
                float progress = seekBar != null ? seekBar.getProgress() : 0.0f;
                SeekBar seekBar2 = mainActivity.m1;
                float progress2 = seekBar2 != null ? seekBar2.getProgress() : 0.0f;
                String strX1 = mainActivity.x1();
                if (progress <= 0.0f) {
                    int i11 = (progress2 > 0.0f ? 1 : (progress2 == 0.0f ? 0 : -1));
                }
                mainActivity.J.edit().putFloat("minFare", fT0).putFloat("maxFare", fT1).putFloat("maxPickupKm", progress).putFloat("minDropKm", progress2).putFloat(mainActivity.K("minFare"), fT0).putFloat(mainActivity.K("maxFare"), fT1).putFloat(mainActivity.K("maxPickupKm"), progress).putFloat(mainActivity.K("minDropKm"), progress2).putString("filterMode", strX1).putString(mainActivity.K("filterMode"), strX1).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                mainActivity.x3 = false;
                mainActivity.R();
                mainActivity.T = mainActivity.i0().concat(" preset saved");
                mainActivity.v2();
                if (mainActivity.y0() && mainActivity.J.getBoolean("comboSharedFilters", true)) {
                    mainActivity.l2();
                } else {
                    mainActivity.m2(mainActivity.h0());
                }
                Toast.makeText(mainActivity, "🎯 " + mainActivity.i0() + " filters saved", 0).show();
                return;
            case 9:
                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J) || !mainActivity.B0()) {
                    if (RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                        mainActivity.S1(mainActivity.J.getString("category", "rapido"));
                        return;
                    } else {
                        mainActivity.Y1();
                        return;
                    }
                }
                mainActivity.J.edit().putFloat("minFare", 0.0f).putFloat("maxFare", 0.0f).putFloat("maxPickupKm", 0.0f).putFloat("minDropKm", 0.0f).putFloat(mainActivity.K("minFare"), 0.0f).putFloat(mainActivity.K("maxFare"), 0.0f).putFloat(mainActivity.K("maxPickupKm"), 0.0f).putFloat(mainActivity.K("minDropKm"), 0.0f).putString("filterMode", "fare").putString(mainActivity.K("filterMode"), "fare").putString("dropKeywords", "").putString(mainActivity.K("dropKeywords"), "").putBoolean("scheduleEnabled", false).putBoolean(mainActivity.K("scheduleEnabled"), false).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                mainActivity.x3 = false;
                mainActivity.y3 = false;
                mainActivity.T = mainActivity.i0().concat(" filters cleared");
                mainActivity.R();
                mainActivity.S();
                mainActivity.w3 = true;
                try {
                    mainActivity.j1.setText("");
                    mainActivity.k1.setText("");
                    SeekBar seekBar3 = mainActivity.l1;
                    if (seekBar3 != null) {
                        z = false;
                        i = 0;
                        try {
                            seekBar3.setProgress(0);
                        } catch (Throwable th) {
                            th = th;
                            mainActivity.s3 = z;
                            mainActivity.r3 = z;
                            mainActivity.w3 = z;
                            throw th;
                        }
                    } else {
                        i = 0;
                    }
                    SeekBar seekBar4 = mainActivity.m1;
                    if (seekBar4 != null) {
                        seekBar4.setProgress(i);
                    }
                    mainActivity.s2();
                    EditText editText = mainActivity.j3;
                    if (editText != null) {
                        editText.setText("");
                    }
                    mainActivity.r3 = true;
                    RadioGroup radioGroup = mainActivity.b1;
                    if (radioGroup != null) {
                        radioGroup.check(R.id.rbFilterFare);
                    }
                    mainActivity.s3 = true;
                    SwitchMaterial switchMaterial = mainActivity.a3;
                    if (switchMaterial != null) {
                        z2 = false;
                        z = false;
                        switchMaterial.setChecked(false);
                        break;
                    } else {
                        z2 = false;
                    }
                    mainActivity.s3 = z2;
                    mainActivity.r3 = z2;
                    mainActivity.w3 = z2;
                    mainActivity.v2();
                    mainActivity.C2();
                    mainActivity.l2();
                    Toast.makeText(mainActivity, "✅ " + mainActivity.i0() + " All Rides mode ready", 0).show();
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
                break;
            case LinkWire.IN_TAP /* 10 */:
                if (!RideAutoAcceptService.t2(mainActivity, mainActivity.J)) {
                    mainActivity.Y1();
                    return;
                }
                if (mainActivity.y0()) {
                    float fT2 = MainActivity.T0(mainActivity.j1.getText().toString().trim());
                    float fT3 = MainActivity.T0(mainActivity.k1.getText().toString().trim());
                    if (!oo0.n1(fT2, fT3)) {
                        mainActivity.k1.setError("Maximum fare must be at least the minimum fare");
                        mainActivity.k1.requestFocus();
                        return;
                    }
                    SeekBar seekBar5 = mainActivity.l1;
                    float progress3 = seekBar5 != null ? seekBar5.getProgress() : 0.0f;
                    SeekBar seekBar6 = mainActivity.m1;
                    float progress4 = seekBar6 != null ? seekBar6.getProgress() : 0.0f;
                    String strX2 = mainActivity.x1();
                    if (progress3 <= 0.0f) {
                        int i12 = (progress4 > 0.0f ? 1 : (progress4 == 0.0f ? 0 : -1));
                    }
                    SwitchMaterial switchMaterial2 = mainActivity.a3;
                    boolean z4 = switchMaterial2 != null && switchMaterial2.isChecked();
                    EditText editText2 = mainActivity.h3;
                    String strI0 = MainActivity.I0(editText2 != null ? th0.e(editText2) : "06:00", "06:00");
                    EditText editText3 = mainActivity.i3;
                    String strI1 = MainActivity.I0(editText3 != null ? th0.e(editText3) : "23:00", "23:00");
                    EditText editText4 = mainActivity.j3;
                    String strE = editText4 != null ? th0.e(editText4) : "";
                    SwitchMaterial switchMaterial3 = mainActivity.b3;
                    boolean z5 = switchMaterial3 != null && switchMaterial3.isChecked();
                    SwitchMaterial switchMaterial4 = mainActivity.W0;
                    boolean z6 = switchMaterial4 != null && switchMaterial4.isChecked();
                    ArrayList arrayListV = mainActivity.v();
                    if (arrayListV.isEmpty()) {
                        toastMakeText = Toast.makeText(mainActivity, "⚠️ No combo platforms are currently active", 0);
                    } else {
                        boolean z7 = z6;
                        boolean z8 = z5;
                        boolean z9 = z4;
                        String str2 = "scheduleEnabled";
                        String str3 = "dropKeywords";
                        String str4 = strE;
                        SharedPreferences.Editor editorPutString = mainActivity.J.edit().putFloat("minFare", fT2).putFloat("maxFare", fT3).putFloat("maxPickupKm", progress3).putFloat("minDropKm", progress4).putString("filterMode", strX2).putString("dropKeywords", strE).putBoolean("includeBonusInFare", z5).putBoolean("scheduleEnabled", z4).putString("scheduleStart", strI0).putString("scheduleEnd", strI1).putBoolean("rejectModeEnabled", z7).putFloat(mainActivity.K("minFare"), fT2).putFloat(mainActivity.K("maxFare"), fT3).putFloat(mainActivity.K("maxPickupKm"), progress3).putFloat(mainActivity.K("minDropKm"), progress4).putString(mainActivity.K("filterMode"), strX2).putString(mainActivity.K("dropKeywords"), str4).putBoolean(mainActivity.K("includeBonusInFare"), z8).putBoolean(mainActivity.K(str2), z9).putString(mainActivity.K("scheduleStart"), strI0).putString(mainActivity.K("scheduleEnd"), strI1);
                        String strK = mainActivity.K("rejectModeEnabled");
                        boolean z10 = z7;
                        SharedPreferences.Editor editorPutBoolean = editorPutString.putBoolean(strK, z10);
                        Iterator it = arrayListV.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            boolean z11 = z10;
                            String strQ = th0.q(".", (String) it.next());
                            float f = fT2;
                            SharedPreferences.Editor editorPutString2 = editorPutBoolean.putFloat("minFare" + strQ, fT2).putFloat("maxFare" + strQ, fT3).putFloat("maxPickupKm" + strQ, progress3).putFloat("minDropKm" + strQ, progress4).putString("filterMode" + strQ, strX2);
                            float f2 = fT3;
                            String str5 = str3;
                            String str6 = str4;
                            SharedPreferences.Editor editorPutBoolean2 = editorPutString2.putString(str5 + strQ, str4).putBoolean("includeBonusInFare" + strQ, z8);
                            String str7 = str2;
                            editorPutBoolean2.putBoolean(str7 + strQ, z9).putString("scheduleStart" + strQ, strI0).putString("scheduleEnd" + strQ, strI1).putBoolean("rejectModeEnabled" + strQ, z11);
                            z10 = z11;
                            it = it2;
                            progress3 = progress3;
                            fT2 = f;
                            str2 = str7;
                            str4 = str6;
                            str3 = str5;
                            fT3 = f2;
                        }
                        editorPutBoolean.putLong("localFilterSavedAt", System.currentTimeMillis());
                        editorPutBoolean.apply();
                        Iterator it3 = arrayListV.iterator();
                        while (it3.hasNext()) {
                            mainActivity.m2((String) it3.next());
                        }
                        StringBuilder sb = new StringBuilder("Copied current ");
                        sb.append(mainActivity.i0());
                        sb.append(" filters to ");
                        sb.append(arrayListV.size());
                        sb.append(" combo platform");
                        sb.append(arrayListV.size() == 1 ? "" : "s");
                        mainActivity.T = sb.toString();
                        mainActivity.D0();
                        mainActivity.v2();
                        TextView textView = mainActivity.d2;
                        if (textView != null) {
                            StringBuilder sb2 = new StringBuilder("Copied filters to ");
                            sb2.append(arrayListV.size());
                            sb2.append(" combo platform");
                            sb2.append(arrayListV.size() == 1 ? "" : "s");
                            str = "";
                            sb2.append(str);
                            textView.setText(sb2.toString());
                        } else {
                            str = "";
                        }
                        StringBuilder sb3 = new StringBuilder("✨ Filters applied to ");
                        sb3.append(arrayListV.size());
                        sb3.append(" combo platform");
                        sb3.append(arrayListV.size() == 1 ? str : "s");
                        sb3.append(str);
                        toastMakeText = Toast.makeText(mainActivity, sb3.toString(), 1);
                    }
                } else {
                    toastMakeText = Toast.makeText(mainActivity, "⚠️ This feature only works with Combo plans", 0);
                }
                toastMakeText.show();
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                int i13 = MainActivity.Q3;
                mainActivity.G("day", true);
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                int i14 = MainActivity.Q3;
                mainActivity.G("weekly", false);
                return;
            case LinkWire.IN_PING /* 13 */:
                int i15 = MainActivity.Q3;
                mainActivity.G("15days", false);
                return;
            case 14:
                int i16 = MainActivity.Q3;
                mainActivity.A1(true);
                return;
            case 15:
                int i17 = MainActivity.Q3;
                mainActivity.G("monthly", false);
                return;
            case 16:
                int i18 = MainActivity.Q3;
                mainActivity.H("rapido");
                return;
            case 17:
                int i19 = MainActivity.Q3;
                mainActivity.H("ola");
                return;
            case 18:
                int i20 = MainActivity.Q3;
                mainActivity.H("porter");
                return;
            case 19:
                int i21 = MainActivity.Q3;
                mainActivity.H("uber");
                return;
            case 20:
                int i22 = MainActivity.Q3;
                mainActivity.w1("rapido", true);
                return;
            case 21:
                int i23 = MainActivity.Q3;
                mainActivity.w1("ola", true);
                return;
            case 22:
                int i24 = MainActivity.Q3;
                mainActivity.w1("porter", true);
                return;
            case 23:
                int i25 = MainActivity.Q3;
                mainActivity.w1("uber", true);
                return;
            case 24:
                String string = mainActivity.J.getString("purchaseCategory", "rapido");
                mainActivity.w1("combo".equals(string) ? "rapido" : string, false);
                return;
            case 25:
                int i26 = MainActivity.Q3;
                mainActivity.getClass();
                LinearLayout linearLayout = new LinearLayout(mainActivity);
                linearLayout.setOrientation(1);
                int i27 = (int) (mainActivity.getResources().getDisplayMetrics().density * 18.0f);
                linearLayout.setPadding(i27, 8, i27, 0);
                final EditText editText5 = new EditText(mainActivity);
                editText5.setHint("Phone or email");
                editText5.setSingleLine(true);
                EditText editText6 = mainActivity.a0;
                editText5.setText(editText6 != null ? th0.e(editText6) : "");
                final EditText editText7 = new EditText(mainActivity);
                editText7.setHint("New password");
                editText7.setSingleLine(true);
                editText7.setInputType(129);
                linearLayout.addView(editText5);
                linearLayout.addView(editText7);
                new AlertDialog.Builder(mainActivity).setTitle("🔑 Reset password").setMessage("Password reset is locked to this phone when the account is already device-linked.").setView(linearLayout).setPositiveButton("Update", new DialogInterface.OnClickListener() { // from class: x.wv
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i28) {
                        Toast toastMakeText2;
                        int i29 = MainActivity.Q3;
                        MainActivity mainActivity2 = mainActivity;
                        mainActivity2.getClass();
                        String strE2 = th0.e(editText5);
                        String strE3 = th0.e(editText7);
                        if (TextUtils.isEmpty(strE2) || strE3.length() < 6) {
                            toastMakeText2 = Toast.makeText(mainActivity2, "🔐 Enter phone/email and 6+ character password", 0);
                        } else {
                            String strH0 = null;
                            if (strE2 != null) {
                                String strTrim = strE2.trim();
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
                                Toast.makeText(mainActivity2, "🔄 Updating password...", 0).show();
                                new Thread(new sv(1, mainActivity2, strH0, strE3)).start();
                                return;
                            }
                            toastMakeText2 = Toast.makeText(mainActivity2, "📱 Use a valid Gmail/email or 10 digit mobile number", 1);
                        }
                        toastMakeText2.show();
                    }
                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            case 26:
                int i28 = MainActivity.Q3;
                mainActivity.w1("combo", false);
                return;
            case 27:
                int i29 = MainActivity.Q3;
                mainActivity.A();
                return;
            case 28:
                int i30 = MainActivity.Q3;
                mainActivity.v0(false);
                EditText editText8 = mainActivity.A2;
                if (editText8 != null) {
                    editText8.setText("");
                }
                TextView textView2 = mainActivity.a2;
                if (textView2 != null) {
                    textView2.setTextColor(mainActivity.getColor(R.color.colorOnSurfaceMuted));
                    mainActivity.a2.setText("Apply an admin offer before payment.");
                }
                mainActivity.l1();
                Toast.makeText(mainActivity, "🎁 Offer cleared", 0).show();
                return;
            default:
                int i31 = MainActivity.Q3;
                mainActivity.G(mainActivity.y1(), false);
                return;
        }
    }
}
