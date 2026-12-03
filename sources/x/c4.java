package x;

import android.accessibilityservice.AccessibilityService;
import android.animation.AnimatorSet;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.CompanionPairActivity;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c4 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ c4(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ml mlVar;
        Toast toastMakeText;
        Object obj;
        boolean z = false;
        boolean z2 = false;
        switch (this.f) {
            case 0:
                d4 d4Var = (d4) this.g;
                Runnable runnable = (Runnable) this.h;
                d4Var.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    d4Var.a();
                }
            case 1:
                ((va0) this.g).a0((Typeface) this.h);
                return;
            case 2:
            default:
                ((RideAutoAcceptService) this.g).V.d((c20) this.h);
                return;
            case LinkWire.F_EXIT /* 3 */:
                wq0 wq0Var = (wq0) this.h;
                pn pnVar = qn.a;
                yn0.m(wq0Var, "$violation");
                throw wq0Var;
            case LinkWire.F_ERROR /* 4 */:
                ((CompanionPairActivity) this.g).lambda$onCreate$0((JSONObject) this.h);
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                ((CompanionPairActivity) this.g).lambda$pair$4((String) this.h);
                return;
            case LinkWire.F_DESTROY /* 6 */:
                ((CompanionPairActivity) this.g).lambda$pair$5((Exception) this.h);
                return;
            case 7:
                SharedPreferences sharedPreferences = (SharedPreferences) this.g;
                String str = (String) this.h;
                Handler handler = ml.A;
                if (!sharedPreferences.getBoolean("floatBubbleOn", false) || sharedPreferences.getBoolean("autoAccept", false) || (mlVar = ml.B) == null || mlVar.b != sharedPreferences) {
                    return;
                }
                mlVar.v = false;
                mlVar.w = true;
                mlVar.p();
                if ("Uber".equalsIgnoreCase(str)) {
                    ml.B.d();
                    return;
                } else {
                    ml.B.n();
                    return;
                }
            case 8:
                AccessibilityService accessibilityService = (AccessibilityService) this.g;
                SharedPreferences sharedPreferences2 = (SharedPreferences) this.h;
                ml mlVar2 = ml.B;
                ml.B = null;
                if (mlVar2 != null) {
                    mlVar2.b.unregisterOnSharedPreferenceChangeListener(mlVar2.f32x);
                    mlVar2.l();
                }
                ml mlVar3 = new ml(accessibilityService, sharedPreferences2);
                ml.B = mlVar3;
                sharedPreferences2.registerOnSharedPreferenceChangeListener(mlVar3.f32x);
                ml.B.p();
                return;
            case 9:
                ml mlVar4 = (ml) this.g;
                FrameLayout frameLayout = (FrameLayout) this.h;
                Handler handler2 = ml.A;
                mlVar4.r(frameLayout, false);
                return;
            case LinkWire.IN_TAP /* 10 */:
                ml mlVar5 = (ml) this.g;
                LinearLayout linearLayout = (LinearLayout) this.h;
                Handler handler3 = ml.A;
                mlVar5.r(linearLayout, true);
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                ml mlVar6 = (ml) this.g;
                Boolean bool = (Boolean) this.h;
                if (ml.B != mlVar6) {
                    mlVar6.getClass();
                    return;
                }
                mlVar6.v = false;
                if (Boolean.FALSE.equals(bool) || !mlVar6.j()) {
                    Toast.makeText(mlVar6.a, "Could not start. Check your internet, or open FastClicker", 1).show();
                    mlVar6.p();
                    return;
                } else {
                    mlVar6.b.edit().putBoolean("autoAccept", true).apply();
                    mlVar6.d();
                    mlVar6.p();
                    return;
                }
            case LinkWire.IN_SWIPE /* 12 */:
                Context context = (Context) this.g;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.h;
                int i = KeepaliveReceiver.a;
                try {
                    try {
                        boolean zB = j0.b(context, 8000L);
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (!zB) {
                            new KeepaliveReceiver();
                            KeepaliveReceiver.c(context, true);
                        } else if (notificationManager != null) {
                            notificationManager.cancel(3001);
                        }
                    } catch (Throwable unused) {
                        new KeepaliveReceiver();
                    }
                } catch (Throwable unused2) {
                }
                pendingResult.finish();
                return;
            case LinkWire.IN_PING /* 13 */:
                MainActivity mainActivity = (MainActivity) this.g;
                EditText editText = (EditText) this.h;
                if (editText == null) {
                    int i2 = MainActivity.Q3;
                    mainActivity.getClass();
                    return;
                }
                if (mainActivity.j3 == null) {
                    return;
                }
                String strE = editText.getText() == null ? "" : th0.e(editText);
                if (strE.length() < 2) {
                    Toast.makeText(mainActivity, "Enter a drop area", 0).show();
                    return;
                }
                ArrayList arrayListS0 = MainActivity.S0(mainActivity.j3.getText().toString());
                Iterator it = arrayListS0.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).equalsIgnoreCase(strE)) {
                        Toast.makeText(mainActivity, "Already added", 0).show();
                        editText.setText("");
                        return;
                    }
                }
                arrayListS0.add(strE);
                mainActivity.j3.setText(TextUtils.join(", ", arrayListS0));
                editText.setText("");
                mainActivity.v1();
                mainActivity.r1();
                return;
            case 14:
                MainActivity mainActivity2 = (MainActivity) this.g;
                View view = (View) this.h;
                mainActivity2.F3.getClass();
                if (view == null) {
                    return;
                }
                view.setAlpha(1.0f);
                return;
            case 15:
                MainActivity mainActivity3 = (MainActivity) this.g;
                CompoundButton compoundButton = (CompoundButton) this.h;
                mainActivity3.O3 = true;
                compoundButton.setChecked(false);
                mainActivity3.O3 = false;
                return;
            case 16:
                MainActivity mainActivity4 = (MainActivity) this.g;
                Runnable runnable2 = (Runnable) this.h;
                if (RideAutoAcceptService.s1(mainActivity4.J)) {
                    mainActivity4.J.edit().putBoolean("fastModeEnabled", true).apply();
                    runnable2.run();
                    return;
                }
                return;
            case 17:
                MainActivity mainActivity5 = (MainActivity) this.g;
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) this.h;
                int i3 = MainActivity.Q3;
                mainActivity5.getClass();
                AnimatorSet animatorSet = animatorSetArr[0];
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                th0.k(mainActivity5.J, "socialOnboardingCompleteV1", true);
                AlertDialog alertDialog = mainActivity5.C3;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            case 18:
                MainActivity mainActivity6 = (MainActivity) this.g;
                Boolean bool2 = (Boolean) this.h;
                int i4 = MainActivity.Q3;
                mainActivity6.d0();
                mainActivity6.z2();
                if (o6.E(mainActivity6.J)) {
                    mainActivity6.X1();
                    return;
                }
                if (!Boolean.FALSE.equals(bool2) && mainActivity6.I()) {
                    if (!mainActivity6.B0()) {
                        mainActivity6.S1(mainActivity6.J.getString("category", "rapido"));
                        mainActivity6.G1(mainActivity6.f0());
                        return;
                    }
                    mainActivity6.v3 = true;
                    try {
                        SwitchMaterial switchMaterial = mainActivity6.V0;
                        if (switchMaterial != null) {
                            switchMaterial.setChecked(true);
                        }
                        mainActivity6.v3 = false;
                        mainActivity6.J.edit().putBoolean("autoAccept", true).apply();
                        mainActivity6.E2(true);
                        mainActivity6.l2();
                        mainActivity6.F2(true);
                        toastMakeText = Toast.makeText(mainActivity6, "✅ Auto-accept is ON.", 0);
                    } catch (Throwable th) {
                        mainActivity6.v3 = false;
                        throw th;
                    }
                    break;
                } else {
                    if (!mainActivity6.u0()) {
                        mainActivity6.Y1();
                        return;
                    }
                    toastMakeText = Toast.makeText(mainActivity6, "🔐 Please login again once to refresh your account.", 1);
                }
                toastMakeText.show();
                return;
            case 19:
                ((TextView) this.g).setVisibility(((ScrollView) this.h).canScrollVertically(1) ? 0 : 8);
                return;
            case 20:
                String str2 = (String) this.g;
                String str3 = (String) this.h;
                String[] strArr = y10.a;
                try {
                    y10.y(new String[]{"sh", "-c", "p=$(cat /data/local/tmp/fc_revive_wd.pid 2>/dev/null); if [ -n \"$p\" ] && grep -q FC_REVIVE_WD /proc/$p/cmdline 2>/dev/null; then kill $p 2>/dev/null; fi; nohup sh -c '" + ("# FC_REVIVE_WD\necho $$ > /data/local/tmp/fc_revive_wd.pid; HB=/sdcard/Android/data/" + str3 + "/files/fc_echo; last=0; lastk=0; thr=0; i=0; dead=0; lastb=0; while true; do " + ("if [ -x /system/bin/pidof ]; then nw2=$(date +%s); if [ -z \"$(pidof " + str3 + " 2>/dev/null)\" ]; then dead=$((dead+1)); else dead=0; fi; if [ $dead -ge 2 ] && [ $((nw2-lastb)) -gt 20 ]; then am broadcast --include-stopped-packages -a android.intent.action.USER_PRESENT -n " + str3 + "/com.fastclicker.BootReceiver >/dev/null 2>&1; lastb=$nw2; fi; fi; ") + "i=$((i+1)); if [ $((i%12)) -eq 2 ]; then r=$(" + LinkWire.permissionKeeper(str3) + "); [ -n \"$r\" ] && echo \"$(date +%m-%d_%H:%M:%S) $r\" >> /data/local/tmp/fc_guard.log; s=$(settings list global 2>/dev/null); for k in window_animation_scale transition_animation_scale animator_duration_scale; do l=$(echo \"$s\" | grep \"^$k=\"); if [ \"$l\" != \"$k=0\" ] && [ \"$l\" != \"$k=0.0\" ]; then settings put global $k 0; fi; done; failed=0; for k in window_animation_scale transition_animation_scale animator_duration_scale; do v=$(settings get global $k 2>/dev/null); case \"$v\" in 0|0.0) ;; *) failed=1 ;; esac; done; exit $failed; fi; if [ $((i%12)) -eq 1 ]; then pm grant " + str3 + " android.permission.WRITE_SECURE_SETTINGS >/dev/null 2>&1; for q in com.rapido.rider com.rapido.captain com.olacabs.oladriver; do cmd deviceidle whitelist +$q >/dev/null 2>&1; cmd appops set $q RUN_ANY_IN_BACKGROUND allow >/dev/null 2>&1; am set-standby-bucket $q active >/dev/null 2>&1; done; " + y10.K(str3, Process.myUid()) + "av=$(grep MemAvailable /proc/meminfo | tr -s \" \" | cut -d\" \" -f2); nk=$(date +%s); if [ -n \"$av\" ] && [ \"$av\" -lt 1300000 ] && [ $((nk-lastk)) -gt 900 ]; then if dumpsys power 2>/dev/null | grep -q mWakefulness=Awake; then cmd activity kill-all >/dev/null 2>&1; lastk=$nk; fi; fi; fi; if [ $((i%3)) -eq 1 ]; then b=$(dumpsys battery 2>/dev/null); t=$(echo \"$b\" | grep -m1 temperature | tr -dc 0-9); pw=$(echo \"$b\" | grep -c \"powered: true\"); if [ \"$pw\" -gt 0 ]; then cmd deviceidle disable >/dev/null 2>&1; else cmd deviceidle enable >/dev/null 2>&1; fi; if [ $thr -eq 0 ] && [ -f \"$HB\" ] && [ -n \"$t\" ] && [ \"$pw\" -gt 0 ] && [ \"$t\" -lt 350 ]; then cmd thermalservice override-status 0 >/dev/null 2>&1; thr=1; fi; if [ $thr -eq 1 ]; then if [ \"$pw\" -eq 0 ] || [ ! -f \"$HB\" ] || { [ -n \"$t\" ] && [ \"$t\" -ge 380 ]; }; then cmd thermalservice reset >/dev/null 2>&1; thr=0; fi; fi; e=$(settings get secure enabled_accessibility_services 2>/dev/null); rc=$?; if [ $rc -eq 0 ]; then case \"$e\" in *" + str2 + "*) : ;; \"\"|null) settings put secure enabled_accessibility_services " + str2 + "; settings put secure accessibility_enabled 1 ;; *) settings put secure enabled_accessibility_services \"$e:" + str2 + "\"; settings put secure accessibility_enabled 1 ;; esac; fi; if [ $((i%6)) -eq 1 ]; then if dumpsys accessibility 2>/dev/null | grep -i crashed | grep -q " + str3 + "; then e=$(settings get secure enabled_accessibility_services 2>/dev/null); n=$(echo \"$e\" | sed \"s#" + str2 + "##g; s#::#:#g; s#^:##; s#:\\$##\"); settings put secure enabled_accessibility_services \"$n\"; sleep 1; case \"$n\" in \"\"|null) settings put secure enabled_accessibility_services " + str2 + " ;; *) settings put secure enabled_accessibility_services \"$n:" + str2 + "\" ;; esac; settings put secure accessibility_enabled 1; fi; fi; if [ $((i%12)) -eq 1 ]; then cmd deviceidle whitelist +" + str3 + " >/dev/null 2>&1; cmd appops set " + str3 + " RUN_ANY_IN_BACKGROUND allow >/dev/null 2>&1; am set-standby-bucket " + str3 + " active >/dev/null 2>&1; fi; fi; sleep 5; done") + "' >/dev/null 2>&1 &"});
                    return;
                } catch (Throwable unused3) {
                    return;
                }
            case 21:
                AtomicInteger atomicInteger = (AtomicInteger) this.g;
                Process process = (Process) this.h;
                String[] strArr2 = y10.a;
                if (atomicInteger.compareAndSet(0, 2)) {
                    y10.p = SystemClock.uptimeMillis() + 30000;
                    if (process != null) {
                        try {
                            process.destroy();
                            return;
                        } catch (Throwable unused4) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 22:
                u10 u10Var = (u10) this.g;
                String str4 = (String) this.h;
                if (u10Var != null) {
                    String[] strArr3 = y10.a;
                    if (!u10Var.a()) {
                        return;
                    }
                }
                if (y10.T(str4)) {
                    return;
                }
                if (u10Var == null || u10Var.a()) {
                    y10.y(new String[]{"sh", "-c", str4});
                    return;
                }
                return;
            case 23:
                p20 p20Var = (p20) this.g;
                Process process2 = (Process) this.h;
                AtomicInteger atomicInteger2 = p20.l;
                p20Var.getClass();
                try {
                    p20.g(process2);
                    break;
                } catch (InterruptedException unused5) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (RuntimeException unused6) {
                }
                p20.f(process2);
                p20Var.k.remove(process2);
                return;
            case 24:
                Runnable runnable3 = (Runnable) this.h;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.g;
                try {
                    runnable3.run();
                    return;
                } finally {
                    atomicBoolean.set(false);
                }
            case 25:
                RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.g;
                AccessibilityEvent accessibilityEvent = (AccessibilityEvent) this.h;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                rideAutoAcceptService.getClass();
                try {
                    rideAutoAcceptService.p6(accessibilityEvent);
                    if (obj != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    accessibilityEvent.recycle();
                    rideAutoAcceptService.p3 = -1;
                    rideAutoAcceptService.o3.set(false);
                    if (rideAutoAcceptService.S1.get() != null) {
                        rideAutoAcceptService.Y5("event:prepared-next");
                    }
                }
            case 26:
                RideAutoAcceptService rideAutoAcceptService3 = (RideAutoAcceptService) this.g;
                we0 we0Var = (we0) this.h;
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                rideAutoAcceptService3.O5(we0Var, "com.olacabs.oladriver");
                if (rideAutoAcceptService3.m(we0Var, "Ola", "accepting", "Filter matched; waiting for the live Accept button.")) {
                    rideAutoAcceptService3.d8(we0Var, "Ola");
                    return;
                }
                return;
            case 27:
                RideAutoAcceptService rideAutoAcceptService5 = (RideAutoAcceptService) this.g;
                Runnable runnable4 = (Runnable) this.h;
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService5.B3() || rideAutoAcceptService5.Y2.get() || rideAutoAcceptService5.c2.get()) {
                    return;
                }
                runnable4.run();
                return;
        }
    }

    public /* synthetic */ c4(o10 o10Var, AtomicBoolean atomicBoolean) {
        this.f = 24;
        this.h = o10Var;
        this.g = atomicBoolean;
    }
}
