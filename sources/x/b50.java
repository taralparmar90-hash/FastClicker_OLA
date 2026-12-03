package x;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.DoctorActivity;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.PowerLinkKeeperService;
import com.fastclicker.link.core.LinkWire;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class b50 implements PopupMenu.OnMenuItemClickListener {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ PowerLinkActivity c;

    public b50(PowerLinkActivity powerLinkActivity, boolean z, boolean z2) {
        this.c = powerLinkActivity;
        this.a = z;
        this.b = z2;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        PowerLinkActivity powerLinkActivity;
        String str;
        String strD;
        boolean z = false;
        try {
            switch (menuItem.getItemId()) {
                case 1:
                    if (!this.a) {
                        if (!this.b) {
                            v50.I(this.c, true);
                            Toast.makeText(this.c, "Turn on FastClicker, then come back. Smart Setup starts by itself", 1).show();
                            this.c.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
                        } else if (RideAutoAcceptService.b7()) {
                            powerLinkActivity = this.c;
                            str = "Smart Setup is starting. Please don't touch the phone";
                            Toast.makeText(powerLinkActivity, str, 1).show();
                        }
                        break;
                    } else {
                        h50.u(this.c, "stopped by the user");
                    }
                    PowerLinkActivity powerLinkActivity2 = this.c;
                    int i = PowerLinkActivity.v;
                    powerLinkActivity2.f();
                    return true;
                case 2:
                    PowerLinkActivity powerLinkActivity3 = this.c;
                    int i2 = PowerLinkActivity.v;
                    powerLinkActivity3.getClass();
                    Dialog dialog = new Dialog(powerLinkActivity3);
                    dialog.requestWindowFeature(1);
                    LinearLayout linearLayout = new LinearLayout(powerLinkActivity3);
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(powerLinkActivity3.c(22.0f), powerLinkActivity3.c(22.0f), powerLinkActivity3.c(22.0f), powerLinkActivity3.c(18.0f));
                    linearLayout.setBackground(powerLinkActivity3.b(24.0f, powerLinkActivity3.getColor(R.color.colorSurface), 0, 0));
                    linearLayout.addView(powerLinkActivity3.i("Enter code manually", 19.0f, powerLinkActivity3.getColor(R.color.colorOnSurface), true));
                    TextView textViewI = powerLinkActivity3.i("Open \"Pair device with pairing code\" on your phone and keep that screen open (split screen or a floating window works best). It shows an address like 192.168.1.5:37215 and a 6-digit code. Type the last number (the port) and the code.", 12.5f, powerLinkActivity3.getColor(R.color.colorOnSurfaceMuted), false);
                    textViewI.setLineSpacing(0.0f, 1.15f);
                    textViewI.setPadding(0, powerLinkActivity3.c(8.0f), 0, powerLinkActivity3.c(12.0f));
                    linearLayout.addView(textViewI);
                    EditText editTextD = powerLinkActivity3.d("Port, for example 37215", 5);
                    EditText editTextD2 = powerLinkActivity3.d("6-digit code", 6);
                    linearLayout.addView(editTextD);
                    linearLayout.addView(editTextD2);
                    LinearLayout linearLayout2 = new LinearLayout(powerLinkActivity3);
                    linearLayout2.setGravity(8388613);
                    linearLayout2.setPadding(0, powerLinkActivity3.c(16.0f), 0, 0);
                    TextView textViewI2 = powerLinkActivity3.i("Cancel", 14.0f, powerLinkActivity3.getColor(R.color.colorOnSurfaceMuted), true);
                    textViewI2.setPadding(powerLinkActivity3.c(16.0f), powerLinkActivity3.c(10.0f), powerLinkActivity3.c(16.0f), powerLinkActivity3.c(10.0f));
                    textViewI2.setOnClickListener(new u0(powerLinkActivity3, dialog, 4));
                    TextView textViewI3 = powerLinkActivity3.i("Pair", 14.5f, -1, true);
                    textViewI3.setPadding(powerLinkActivity3.c(24.0f), powerLinkActivity3.c(11.0f), powerLinkActivity3.c(24.0f), powerLinkActivity3.c(11.0f));
                    textViewI3.setBackground(powerLinkActivity3.b(14.0f, PowerLinkActivity.w, 0, 0));
                    textViewI3.setOnClickListener(new l6(powerLinkActivity3, editTextD, editTextD2, dialog));
                    linearLayout2.addView(textViewI2);
                    linearLayout2.addView(textViewI3);
                    linearLayout.addView(linearLayout2);
                    dialog.setContentView(linearLayout);
                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(0));
                        dialog.getWindow().setLayout((int) (powerLinkActivity3.getResources().getDisplayMetrics().widthPixels * 0.92f), -2);
                    }
                    dialog.show();
                    PowerLinkActivity powerLinkActivity4 = this.c;
                    int i3 = PowerLinkActivity.v;
                    powerLinkActivity4.f();
                    return true;
                case LinkWire.F_EXIT /* 3 */:
                    PowerLinkActivity powerLinkActivity5 = this.c;
                    int i4 = PowerLinkActivity.v;
                    powerLinkActivity5.getClass();
                    Toast.makeText(powerLinkActivity5, "Turn on \"Wireless debugging\" and, if asked, tap Allow. FastClicker connects by itself.", 1).show();
                    PowerLinkKeeperService.a(powerLinkActivity5);
                    v50.w(powerLinkActivity5);
                    PowerLinkActivity powerLinkActivity6 = this.c;
                    int i5 = PowerLinkActivity.v;
                    powerLinkActivity6.f();
                    return true;
                case LinkWire.F_ERROR /* 4 */:
                    RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                    if (rideAutoAcceptService != null) {
                        Handler handler = z50.a;
                        rideAutoAcceptService.getSharedPreferences("fc_link_engine", 0).edit().putBoolean("oemAutopilotV1", false).apply();
                        synchronized (z50.class) {
                            if (!z50.e && !rideAutoAcceptService.getSharedPreferences("fc_link_engine", 0).getBoolean("oemAutopilotV1", false)) {
                                z50.e = true;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                z50.f = jElapsedRealtime;
                                z50.g = 0L;
                                z50.h = jElapsedRealtime;
                                z50.i = 0;
                                z50.j = 0;
                                z50.l = true;
                                z50.m = false;
                                z50.k.clear();
                                wt.a(rideAutoAcceptService, "keep-alive autopilot starts");
                                new Thread(new e50(rideAutoAcceptService, 3), "fc-link-autopilot").start();
                                z = true;
                            }
                        }
                    }
                    powerLinkActivity = this.c;
                    str = z ? "Setting it up for you. This takes a few seconds" : "Turn on FastClicker's Accessibility first";
                    Toast.makeText(powerLinkActivity, str, 1).show();
                    PowerLinkActivity powerLinkActivity7 = this.c;
                    int i6 = PowerLinkActivity.v;
                    powerLinkActivity7.f();
                    return true;
                case LinkWire.F_STDIN_CLOSE /* 5 */:
                    this.c.startActivity(new Intent(this.c, (Class<?>) DoctorActivity.class));
                    PowerLinkActivity powerLinkActivity8 = this.c;
                    int i7 = PowerLinkActivity.v;
                    powerLinkActivity8.f();
                    return true;
                case LinkWire.F_DESTROY /* 6 */:
                    PowerLinkActivity powerLinkActivity9 = this.c;
                    int i8 = PowerLinkActivity.v;
                    powerLinkActivity9.getClass();
                    Object obj = wt.a;
                    try {
                        File file = new File(powerLinkActivity9.getApplicationContext().getFilesDir(), "powerlink.log");
                        synchronized (wt.a) {
                            try {
                                strD = file.exists() ? wt.d(file, 40960) : "";
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                    } catch (Throwable unused) {
                        strD = "";
                    }
                    if (strD.isEmpty()) {
                        strD = "(no Power Link activity recorded yet)";
                    }
                    StringBuilder sb = new StringBuilder("FastClicker Power Link log\n");
                    sb.append(Build.MANUFACTURER);
                    sb.append(" ");
                    sb.append(Build.MODEL);
                    sb.append(", Android ");
                    sb.append(Build.VERSION.RELEASE);
                    sb.append("\nconnected=");
                    String[] strArr = v50.a;
                    sb.append(hf.c);
                    sb.append(" paired=");
                    sb.append(v50.s(powerLinkActivity9));
                    sb.append("\n\n");
                    String string = sb.toString();
                    try {
                        ((ClipboardManager) powerLinkActivity9.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Power Link log", string + strD));
                        Toast.makeText(powerLinkActivity9, "Log copied", 0).show();
                        break;
                    } catch (Throwable unused2) {
                    }
                    powerLinkActivity9.startActivity(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", string + strD), "Share log"));
                    PowerLinkActivity powerLinkActivity10 = this.c;
                    int i9 = PowerLinkActivity.v;
                    powerLinkActivity10.f();
                    return true;
                case 7:
                    ((ClipboardManager) this.c.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Power Link token", v50.c(this.c)));
                    Toast.makeText(this.c, "Token copied. Send com.fastclicker.link.START or .STOP to this app with the extra auth = the token", 1).show();
                    PowerLinkActivity powerLinkActivity11 = this.c;
                    int i10 = PowerLinkActivity.v;
                    powerLinkActivity11.f();
                    return true;
                default:
                    return false;
            }
        } catch (Throwable unused3) {
        }
    }
}
