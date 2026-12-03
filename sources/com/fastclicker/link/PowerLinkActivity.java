package com.fastclicker.link;

import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.R;
import com.fastclicker.link.core.LinkWire;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import x.a50;
import x.c50;
import x.d50;
import x.f60;
import x.h50;
import x.hf;
import x.oo0;
import x.th0;
import x.u0;
import x.v50;
import x.yn0;
import x.z40;

/* JADX INFO: loaded from: classes.dex */
public final class PowerLinkActivity extends Activity {
    public static final int v = Color.parseColor("#F5C451");
    public static final int w = Color.parseColor("#5A55FF");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f10x = Color.parseColor("#18B981");
    public static final int y = Color.parseColor("#F59E0B");
    public d50 i;
    public TextView j;
    public TextView k;
    public TextView l;
    public LinearLayout m;
    public LinearLayout n;
    public TextView o;
    public View p;
    public View q;
    public Runnable r;
    public TextView s;
    public boolean u;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final z40 g = new z40(this, 9);
    public final z40 h = new z40(this, 11);
    public String t = "";

    public final void a(int i, boolean z, String str, String str2, z40 z40Var) {
        int iQ;
        int iQ2;
        int iQ3;
        int[] iArr;
        String str3;
        String str4;
        boolean z2 = (z || this.u) ? false : true;
        if (z2) {
            this.u = true;
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setGravity(16);
        linearLayout.setPadding(c(14.0f), c(14.0f), c(12.0f), c(14.0f));
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
        if (z2) {
            iQ = yn0.Q(this, "#1A1760", "#EEF0FF");
            iQ2 = yn0.Q(this, "#0F1442", "#E1E5FF");
        } else {
            iQ = yn0.Q(this, "#0E1230", "#FFFFFF");
            iQ2 = yn0.Q(this, "#0B0F29", "#F8F9FF");
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{iQ, iQ2});
        gradientDrawable.setCornerRadius(c(18.0f));
        int iC = c((z2 || z) ? 2.0f : 1.0f);
        int i2 = f10x;
        if (z2) {
            iQ3 = yn0.Q(this, "#7A6CFF", "#5A55FF");
        } else {
            iQ3 = z ? i2 : yn0.Q(this, "#1C2152", "#E1E4F2");
        }
        gradientDrawable.setStroke(iC, iQ3);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(c(18.0f));
        linearLayout.setBackground(new LayerDrawable(new Drawable[]{gradientDrawable, new RippleDrawable(ColorStateList.valueOf(yn0.Q(this, "#335A55FF", "#225A55FF")), null, gradientDrawable2)}));
        TextView textViewI = i(z ? "✓" : String.valueOf(i), 14.0f, -1, true);
        textViewI.setGravity(17);
        if (z) {
            iArr = new int[]{Color.parseColor("#0E9F6E"), i2};
        } else {
            iArr = z2 ? new int[]{getColor(R.color.colorPrimaryDark), getColor(R.color.colorViolet)} : new int[]{yn0.Q(this, "#12173A", "#FFFFFF"), yn0.Q(this, "#12173A", "#FFFFFF")};
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable(orientation, iArr);
        gradientDrawable3.setShape(1);
        if (!z && !z2) {
            gradientDrawable3.setStroke(c(1.0f), yn0.Q(this, "#2A3170", "#C9CEE8"));
            textViewI.setTextColor(yn0.Q(this, "#8A93B8", "#6B7390"));
        }
        textViewI.setBackground(gradientDrawable3);
        linearLayout.addView(textViewI, new LinearLayout.LayoutParams(c(32.0f), c(32.0f)));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(c(14.0f), 0, c(8.0f), 0);
        linearLayout2.addView(i(str, 15.0f, z ? yn0.Q(this, "#7DFFB2", "#0B7A55") : getColor(R.color.colorPrimaryDark), true));
        if (z || z2) {
            str3 = "#9AA6CC";
            str4 = "#5B6478";
        } else {
            str3 = "#6F7AA3";
            str4 = "#8B93AE";
        }
        TextView textViewI2 = i(str2, 12.5f, yn0.Q(this, str3, str4), false);
        textViewI2.setLineSpacing(0.0f, 1.15f);
        textViewI2.setPadding(0, c(3.0f), 0, 0);
        linearLayout2.addView(textViewI2);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(i("›", 24.0f, z ? yn0.Q(this, "#7DFFB2", "#0B7A55") : getColor(R.color.colorOnSurfaceMuted), false));
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.setContentDescription((z ? "Done: " : "Open: ").concat(str));
        linearLayout.setOnTouchListener(new c50());
        linearLayout.setOnClickListener(new u0(this, z40Var, 3));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = c(10.0f);
        this.n.addView(linearLayout, layoutParams);
    }

    public final GradientDrawable b(float f, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(c(f));
        if (i3 > 0) {
            gradientDrawable.setStroke(c(i3), i2);
        }
        return gradientDrawable;
    }

    public final int c(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    public final EditText d(String str, int i) {
        EditText editText = new EditText(this);
        editText.setHint(str);
        editText.setSingleLine(true);
        editText.setInputType(2);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        editText.setTextSize(16.0f);
        editText.setTextColor(getColor(R.color.colorOnSurface));
        editText.setPadding(c(14.0f), c(12.0f), c(14.0f), c(12.0f));
        editText.setBackground(b(14.0f, getColor(R.color.colorInputBg), getColor(R.color.colorInputStroke), 1));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = c(8.0f);
        editText.setLayoutParams(layoutParams);
        return editText;
    }

    public final void e() {
        try {
            try {
                startActivity(new Intent("android.settings.panel.action.INTERNET_CONNECTIVITY"));
            } catch (Throwable unused) {
                startActivity(new Intent("android.settings.WIFI_SETTINGS"));
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:148:0x0220  */
    /* JADX WARN: Code duplicated, block: B:149:0x0223 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0225  */
    /* JADX WARN: Code duplicated, block: B:151:0x0228  */
    /* JADX WARN: Code duplicated, block: B:155:0x025d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0261  */
    /* JADX WARN: Code duplicated, block: B:158:0x0264  */
    /* JADX WARN: Code duplicated, block: B:161:0x026e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0271  */
    /* JADX WARN: Code duplicated, block: B:165:0x028d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:0x028e  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:169:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:172:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:173:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:176:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:177:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:180:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:181:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:185:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:188:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:192:0x0302  */
    /* JADX WARN: Code duplicated, block: B:193:0x0304  */
    /* JADX WARN: Code duplicated, block: B:196:0x030d  */
    /* JADX WARN: Code duplicated, block: B:197:0x030f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0318  */
    /* JADX WARN: Code duplicated, block: B:202:0x031c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0320  */
    /* JADX WARN: Code duplicated, block: B:205:0x0323  */
    /* JADX WARN: Code duplicated, block: B:206:0x0326  */
    /* JADX WARN: Code duplicated, block: B:207:0x0329  */
    /* JADX WARN: Code duplicated, block: B:208:0x032c  */
    /* JADX WARN: Code duplicated, block: B:209:0x032f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0332  */
    /* JADX WARN: Code duplicated, block: B:213:0x0343  */
    /* JADX WARN: Code duplicated, block: B:215:0x034c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0350  */
    /* JADX WARN: Code duplicated, block: B:220:0x035d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x035f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0363  */
    /* JADX WARN: Code duplicated, block: B:224:0x0366  */
    /* JADX WARN: Code duplicated, block: B:226:0x0379  */
    /* JADX WARN: Code duplicated, block: B:229:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:239:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void f() {
        int i;
        int i2;
        boolean[] zArr;
        int i3;
        int i4;
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        z40 z40Var;
        int i5;
        String str5;
        boolean z2;
        String str6;
        String str7;
        String str8;
        z40 z40Var2;
        int i6;
        int i7;
        String str9;
        int color;
        StringBuilder sb;
        int i8;
        char c;
        String strS0;
        int i9;
        String str10;
        int i10;
        String str11;
        int iU;
        String str12;
        char c2;
        String string;
        if (this.i == null) {
            return;
        }
        v50.b(this);
        boolean z3 = hf.c;
        int i11 = 0;
        int i12 = 1;
        boolean z4 = v50.s(this) || z3 || (!z3 && v50.f(this) && v50.m());
        int i13 = v50.H;
        boolean zR = v50.R(this);
        boolean z5 = v50.n(0, this, "development_settings_enabled") == 1;
        boolean zO = v50.O(this);
        boolean zT = v50.T(this);
        boolean zN = v50.N(this);
        boolean zG = v50.G();
        boolean z6 = v50.e() != 4;
        boolean[] zArr2 = new boolean[7];
        zArr2[0] = zR || z3;
        zArr2[1] = z5 || z3;
        zArr2[2] = !z6 || zG || z3;
        zArr2[3] = zO || z3;
        zArr2[4] = zT || z3;
        zArr2[5] = zN || z3;
        zArr2[6] = z4;
        int i14 = z6 ? 7 : 6;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            if ((z6 || i16 != 2) && zArr2[i16]) {
                i15++;
            }
        }
        z40 z40Var3 = new z40(this, i11);
        if (z3) {
            long j = getApplicationContext().getSharedPreferences("fc_link_engine", 0).getLong("lastOk", 0L);
            if (v50.f(this) || v50.s(this)) {
                StringBuilder sb2 = new StringBuilder("Power Link is active. Every permission is handled automatically.");
                sb2.append(j > 0 ? "\nLast connected: " + DateFormat.getTimeInstance(3).format(new Date(j)) : "");
                string = sb2.toString();
            } else {
                string = "A link was found on your phone. Tap \"Allow\" if you are asked, and FastClicker finishes the rest by itself.";
            }
            str7 = string;
            i5 = f10x;
            i = i14;
            str5 = "CONNECTED";
            z2 = false;
            str6 = "Setup Complete";
            i2 = 2;
            str8 = null;
            zArr = zArr2;
            z40Var2 = null;
        } else {
            i = i14;
            i2 = 2;
            zArr = zArr2;
            if (!h50.d) {
                if (i13 == 2) {
                    i5 = y;
                    str5 = "WI-FI";
                    z2 = true;
                    str6 = "Connect to Wi-Fi";
                    str7 = "That's all. Power Link reconnects by itself as soon as Wi-Fi is on.";
                    str8 = "OPEN WI-FI";
                    z40Var2 = new z40(this, i12);
                } else {
                    i3 = 3;
                    if (i13 == 3) {
                        i4 = w;
                        str = "...";
                        z = true;
                        str2 = "Connecting";
                        str3 = v50.b.isEmpty() ? "Just a moment" : v50.b;
                        str4 = null;
                        z40Var = null;
                    } else if (z4) {
                        boolean zM = v50.m();
                        str3 = (i13 != 5 || v50.b.isEmpty()) ? zM ? "Starts in a few seconds, even without Wi-Fi, any time until the phone restarts. FastClicker also starts it by itself." : "Your phone remembers FastClicker, so no code is needed again. Tap to reconnect, or wait: it also reconnects by itself." : v50.b;
                        i4 = zM ? w : y;
                        str = zM ? "READY" : "OFFLINE";
                        z = false;
                        str2 = zM ? "Ready to Start" : "Power Link is Offline";
                        str4 = zM ? "START POWER LINK" : "RECONNECT NOW";
                        z40Var = new z40(this, i2);
                    } else {
                        i4 = w;
                        str = "SETUP";
                        z = false;
                        str2 = "One-Time Setup";
                        str3 = "Tap each step below. It opens the exact setting, and the tick turns green by itself.";
                        str4 = null;
                        z40Var = null;
                    }
                    g(i4, str, z, str2, str3, str4, z40Var);
                }
                TextView textView = this.s;
                i6 = 8;
                if (!z3 || h50.d) {
                    i7 = 8;
                } else {
                    i7 = 0;
                }
                textView.setVisibility(i7);
                TextView textView2 = this.s;
                if (i13 == i3) {
                    str9 = "Connecting… tap to try again";
                } else if (i13 == i2) {
                    str9 = "Turn on Wi-Fi and connect";
                } else {
                    str9 = "⟳  Reconnect Power Link";
                }
                textView2.setText(str9);
                this.o.setText(i15 + "/" + i + " Completed");
                TextView textView3 = this.o;
                if (i15 == i) {
                    color = f10x;
                } else if (i15 == 0) {
                    color = y;
                } else {
                    color = getColor(R.color.colorPrimaryDark);
                }
                textView3.setTextColor(color);
                ((LinearLayout.LayoutParams) this.p.getLayoutParams()).weight = i15;
                ((LinearLayout.LayoutParams) this.q.getLayoutParams()).weight = Math.max(0, i - i15);
                this.p.requestLayout();
                sb = new StringBuilder();
                for (i8 = 0; i8 < 7; i8++) {
                    if (zArr[i8]) {
                        c2 = '1';
                    } else {
                        c2 = '0';
                    }
                    sb.append(c2);
                }
                if (z6) {
                    c = 'S';
                } else {
                    c = 'n';
                }
                sb.append(c);
                sb.append(th0.y(v50.e()));
                if (sb.toString().equals(this.t)) {
                    return;
                }
                this.t = sb.toString();
                this.n.removeAllViews();
                this.u = false;
                a(1, zArr[0], "Connect to Wi-Fi", "Connect your phone to a Wi-Fi network. Only needed for setup", new z40(this, i3));
                boolean z7 = zArr[1];
                strS0 = oo0.s0();
                switch (strS0.hashCode()) {
                    case -1320380160:
                        if (strS0.equals("oneplus")) {
                            i9 = 0;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case -934971466:
                        if (strS0.equals("realme")) {
                            i9 = 1;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case -759499589:
                        if (strS0.equals("xiaomi")) {
                            i9 = i2;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case 3003984:
                        if (strS0.equals("asus")) {
                            i9 = i3;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case 3418016:
                        if (strS0.equals("oppo")) {
                            i9 = 4;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case 3620012:
                        if (strS0.equals("vivo")) {
                            i9 = 5;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case 1053048157:
                        if (strS0.equals("transsion")) {
                            i9 = 6;
                        } else {
                            i9 = -1;
                        }
                        break;
                    case 1864941562:
                        if (strS0.equals("samsung")) {
                            i9 = 7;
                        } else {
                            i9 = -1;
                        }
                        break;
                    default:
                        i9 = -1;
                        break;
                }
                switch (i9) {
                    case 0:
                        str10 = "Settings → About device → Version → tap \"Build number\" 7 times";
                        break;
                    case 1:
                    case LinkWire.F_ERROR /* 4 */:
                        str10 = "Settings → About device → Version → tap \"Build number\" (or \"Version No.\") 7 times";
                        break;
                    case 2:
                        str10 = "Settings → About phone → tap \"OS version\" (or \"MIUI version\") 7 times";
                        break;
                    case LinkWire.F_EXIT /* 3 */:
                        str10 = "Settings → About → Software information → tap \"Build number\" 7 times";
                        break;
                    case LinkWire.F_STDIN_CLOSE /* 5 */:
                        str10 = "Settings → About phone → Software information (or Version) → tap \"Software version number\" 7 times";
                        break;
                    case LinkWire.F_DESTROY /* 6 */:
                        str10 = "Settings → About phone → Version → tap \"Build number\" 7 times";
                        break;
                    case 7:
                        str10 = "Settings → About phone → Software information → tap \"Build number\" 7 times";
                        break;
                    default:
                        str10 = "Settings → About phone → tap \"Build number\" 7 times";
                        break;
                }
                a(2, z7, "Enable Developer Options", str10, new z40(this, 4));
                if (z6) {
                    boolean z8 = zArr[i2];
                    if (v50.e() == 1) {
                        str11 = "Disable permission monitoring";
                    } else {
                        str11 = "Turn on the phone's security switch";
                    }
                    String str13 = str11;
                    iU = th0.u(v50.e());
                    if (iU != 1) {
                        str12 = "In Developer options turn on \"USB debugging (Security settings)\" and \"Install via USB\" (a restart may be needed)";
                    } else if (iU != i2) {
                        str12 = "Turn ON \"Disable permission monitoring\" in Developer options so your phone never blocks FastClicker";
                    } else {
                        str12 = "In Developer options turn on \"USB debugging (Security settings)\" if you see it";
                    }
                    a(3, z8, str13, str12, new z40(this, 5));
                    i10 = 4;
                } else {
                    i10 = 3;
                }
                a(i10, zArr[i3], "Turn on USB Debugging", "Open Developer Options and turn on \"USB debugging\"", new z40(this, 6));
                int i17 = i10 + 2;
                a(i10 + 1, zArr[4], "Turn on Wireless Debugging", "In Developer Options turn on \"Wireless debugging\". Your phone must be on Wi-Fi", new z40(this, 7));
                int i18 = i10 + i3;
                a(i17, zArr[5], "Disable ADB Authorization Timeout", "Turn ON \"Disable adb authorization timeout\" so the link never expires", new z40(this, i6));
                boolean z9 = zArr[6];
                StringBuilder sb3 = new StringBuilder("Tap \"Pair device with pairing code\" and type the 6-digit code in the FastClicker notification. Wait 4-5 seconds for \"Paired\"");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(Build.MANUFACTURER);
                sb4.append(" ");
                sb4.append(Build.BRAND);
                sb3.append(sb4.toString().toLowerCase(Locale.ROOT).contains("samsung") ? ". Samsung: if it does not finish, turn off Auto Blocker first" : "");
                a(i18, z9, "Pair Device with Pairing Code", sb3.toString(), new z40(this, 10));
            }
            i5 = w;
            str5 = "AUTO";
            z2 = true;
            str6 = "Smart Setup is working";
            str7 = "FastClicker is doing the steps for you. Please don't touch the phone.";
            str8 = "TAP TO STOP";
            z40Var2 = z40Var3;
        }
        g(i5, str5, z2, str6, str7, str8, z40Var2);
        i3 = 3;
        TextView textView4 = this.s;
        i6 = 8;
        if (z3) {
            i7 = 8;
        } else {
            i7 = 8;
        }
        textView4.setVisibility(i7);
        TextView textView5 = this.s;
        if (i13 == i3) {
            str9 = "Connecting… tap to try again";
        } else if (i13 == i2) {
            str9 = "Turn on Wi-Fi and connect";
        } else {
            str9 = "⟳  Reconnect Power Link";
        }
        textView5.setText(str9);
        this.o.setText(i15 + "/" + i + " Completed");
        TextView textView6 = this.o;
        if (i15 == i) {
            color = f10x;
        } else if (i15 == 0) {
            color = y;
        } else {
            color = getColor(R.color.colorPrimaryDark);
        }
        textView6.setTextColor(color);
        ((LinearLayout.LayoutParams) this.p.getLayoutParams()).weight = i15;
        ((LinearLayout.LayoutParams) this.q.getLayoutParams()).weight = Math.max(0, i - i15);
        this.p.requestLayout();
        sb = new StringBuilder();
        while (i8 < 7) {
            if (zArr[i8]) {
                c2 = '1';
            } else {
                c2 = '0';
            }
            sb.append(c2);
        }
        if (z6) {
            c = 'S';
        } else {
            c = 'n';
        }
        sb.append(c);
        sb.append(th0.y(v50.e()));
        if (sb.toString().equals(this.t)) {
            return;
        }
        this.t = sb.toString();
        this.n.removeAllViews();
        this.u = false;
        a(1, zArr[0], "Connect to Wi-Fi", "Connect your phone to a Wi-Fi network. Only needed for setup", new z40(this, i3));
        boolean z10 = zArr[1];
        strS0 = oo0.s0();
        switch (strS0.hashCode()) {
            case -1320380160:
                if (strS0.equals("oneplus")) {
                    i9 = -1;
                } else {
                    i9 = 0;
                }
                break;
            case -934971466:
                if (strS0.equals("realme")) {
                    i9 = -1;
                } else {
                    i9 = 1;
                }
                break;
            case -759499589:
                if (strS0.equals("xiaomi")) {
                    i9 = -1;
                } else {
                    i9 = i2;
                }
                break;
            case 3003984:
                if (strS0.equals("asus")) {
                    i9 = -1;
                } else {
                    i9 = i3;
                }
                break;
            case 3418016:
                if (strS0.equals("oppo")) {
                    i9 = -1;
                } else {
                    i9 = 4;
                }
                break;
            case 3620012:
                if (strS0.equals("vivo")) {
                    i9 = -1;
                } else {
                    i9 = 5;
                }
                break;
            case 1053048157:
                if (strS0.equals("transsion")) {
                    i9 = -1;
                } else {
                    i9 = 6;
                }
                break;
            case 1864941562:
                if (strS0.equals("samsung")) {
                    i9 = -1;
                } else {
                    i9 = 7;
                }
                break;
            default:
                i9 = -1;
                break;
        }
        switch (i9) {
            case 0:
                str10 = "Settings → About device → Version → tap \"Build number\" 7 times";
                break;
            case 1:
            case LinkWire.F_ERROR /* 4 */:
                str10 = "Settings → About device → Version → tap \"Build number\" (or \"Version No.\") 7 times";
                break;
            case 2:
                str10 = "Settings → About phone → tap \"OS version\" (or \"MIUI version\") 7 times";
                break;
            case LinkWire.F_EXIT /* 3 */:
                str10 = "Settings → About → Software information → tap \"Build number\" 7 times";
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                str10 = "Settings → About phone → Software information (or Version) → tap \"Software version number\" 7 times";
                break;
            case LinkWire.F_DESTROY /* 6 */:
                str10 = "Settings → About phone → Version → tap \"Build number\" 7 times";
                break;
            case 7:
                str10 = "Settings → About phone → Software information → tap \"Build number\" 7 times";
                break;
            default:
                str10 = "Settings → About phone → tap \"Build number\" 7 times";
                break;
        }
        a(2, z10, "Enable Developer Options", str10, new z40(this, 4));
        if (z6) {
            boolean z11 = zArr[i2];
            if (v50.e() == 1) {
                str11 = "Disable permission monitoring";
            } else {
                str11 = "Turn on the phone's security switch";
            }
            String str14 = str11;
            iU = th0.u(v50.e());
            if (iU != 1) {
                str12 = "In Developer options turn on \"USB debugging (Security settings)\" and \"Install via USB\" (a restart may be needed)";
            } else if (iU != i2) {
                str12 = "Turn ON \"Disable permission monitoring\" in Developer options so your phone never blocks FastClicker";
            } else {
                str12 = "In Developer options turn on \"USB debugging (Security settings)\" if you see it";
            }
            a(3, z11, str14, str12, new z40(this, 5));
            i10 = 4;
        } else {
            i10 = 3;
        }
        a(i10, zArr[i3], "Turn on USB Debugging", "Open Developer Options and turn on \"USB debugging\"", new z40(this, 6));
        int i19 = i10 + 2;
        a(i10 + 1, zArr[4], "Turn on Wireless Debugging", "In Developer Options turn on \"Wireless debugging\". Your phone must be on Wi-Fi", new z40(this, 7));
        int i110 = i10 + i3;
        a(i19, zArr[5], "Disable ADB Authorization Timeout", "Turn ON \"Disable adb authorization timeout\" so the link never expires", new z40(this, i6));
        boolean z12 = zArr[6];
        StringBuilder sb5 = new StringBuilder("Tap \"Pair device with pairing code\" and type the 6-digit code in the FastClicker notification. Wait 4-5 seconds for \"Paired\"");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Build.MANUFACTURER);
        sb6.append(" ");
        sb6.append(Build.BRAND);
        sb5.append(sb6.toString().toLowerCase(Locale.ROOT).contains("samsung") ? ". Samsung: if it does not finish, turn off Auto Blocker first" : "");
        a(i110, z12, "Pair Device with Pairing Code", sb5.toString(), new z40(this, 10));
    }

    public final void g(int i, String str, boolean z, String str2, String str3, String str4, z40 z40Var) {
        d50 d50Var = this.i;
        boolean z2 = z && !d50Var.m;
        d50Var.k = i;
        d50Var.l = str;
        d50Var.m = z;
        d50Var.invalidate();
        if (z2) {
            d50Var.postInvalidateOnAnimation();
        }
        this.j.setText(str2);
        this.k.setText(str3);
        this.r = z40Var;
        this.l.setText(str4 == null ? "" : str4);
        this.l.setVisibility(str4 == null ? 8 : 0);
        this.m.setClickable(z40Var != null);
        LinearLayout linearLayout = this.m;
        if (str4 != null) {
            str2 = str2 + ". " + str4;
        }
        linearLayout.setContentDescription(str2);
    }

    public final void h() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            Toast.makeText(this, "This phone needs a different setup. Please contact support", 1).show();
            return;
        }
        if (i >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 71);
            Toast.makeText(this, "Allow notifications first. The code is typed there", 1).show();
        } else if (!PowerLinkPairingService.c(this)) {
            Toast.makeText(this, "Couldn't start. Please try again", 1).show();
        } else {
            Toast.makeText(this, "Tap \"Pair device with pairing code\", then type the code in the notification", 1).show();
            v50.w(this);
        }
    }

    public final TextView i(String str, float f, int i, boolean z) {
        String str2;
        int i2;
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        if (z) {
            str2 = "sans-serif-medium";
            i2 = 1;
        } else {
            str2 = "sans-serif";
            i2 = 0;
        }
        textView.setTypeface(Typeface.create(str2, i2));
        return textView;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getColor(R.color.colorBg));
        getWindow().setNavigationBarColor(getColor(R.color.colorBg));
        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(getColor(R.color.colorBg));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(c(16.0f), c(14.0f), c(16.0f), c(28.0f));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setGravity(16);
        TextView textViewI = i("←", 22.0f, getColor(R.color.colorOnSurface), true);
        textViewI.setPadding(c(4.0f), c(6.0f), c(14.0f), c(6.0f));
        textViewI.setContentDescription("Back");
        textViewI.setOnClickListener(new a50(this, 0));
        linearLayout2.addView(textViewI);
        linearLayout2.addView(i("Power Link", 20.0f, getColor(R.color.colorOnSurface), true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewI2 = i("⋮", 22.0f, getColor(R.color.colorOnSurface), true);
        textViewI2.setPadding(c(14.0f), c(6.0f), c(6.0f), c(6.0f));
        textViewI2.setContentDescription("More");
        textViewI2.setOnClickListener(new u0(this, textViewI2, 5));
        linearLayout2.addView(textViewI2);
        linearLayout.addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.m = linearLayout3;
        linearLayout3.setOrientation(1);
        this.m.setGravity(1);
        this.m.setPadding(c(20.0f), c(20.0f), c(20.0f), c(22.0f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{getColor(R.color.colorHeroStart), getColor(R.color.colorHeroMid), getColor(R.color.colorHeroEnd)});
        gradientDrawable.setCornerRadius(c(26.0f));
        gradientDrawable.setStroke(c(1.0f), getColor(R.color.colorHeroStroke));
        this.m.setBackground(gradientDrawable);
        int i = v;
        TextView textViewI3 = i("FASTCLICKER  •  POWER LINK", 10.5f, i, true);
        textViewI3.setLetterSpacing(0.22f);
        this.m.addView(textViewI3);
        this.i = new d50(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c(116.0f), c(116.0f));
        layoutParams.topMargin = c(14.0f);
        this.m.addView(this.i, layoutParams);
        TextView textViewI4 = i("", 22.0f, -1, true);
        this.j = textViewI4;
        textViewI4.setGravity(17);
        this.j.setPadding(0, c(14.0f), 0, c(4.0f));
        this.m.addView(this.j);
        TextView textViewI5 = i("", 13.5f, Color.parseColor("#D7DCFF"), false);
        this.k = textViewI5;
        textViewI5.setGravity(17);
        this.k.setLineSpacing(0.0f, 1.18f);
        this.m.addView(this.k);
        TextView textViewI6 = i("", 11.0f, Color.parseColor("#1A1300"), true);
        this.l = textViewI6;
        textViewI6.setLetterSpacing(0.14f);
        this.l.setGravity(17);
        this.l.setPadding(c(16.0f), c(7.0f), c(16.0f), c(7.0f));
        this.l.setBackground(b(14.0f, i, 0, 0));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = c(14.0f);
        this.m.addView(this.l, layoutParams2);
        this.m.setOnClickListener(new a50(this, 1));
        linearLayout.addView(this.m, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewI7 = i("", 15.5f, -1, true);
        this.s = textViewI7;
        textViewI7.setGravity(17);
        this.s.setPadding(c(16.0f), c(15.0f), c(16.0f), c(15.0f));
        this.s.setBackground(b(16.0f, w, 0, 0));
        this.s.setClickable(true);
        this.s.setFocusable(true);
        this.s.setVisibility(8);
        this.s.setOnClickListener(new a50(this, 2));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = c(12.0f);
        linearLayout.addView(this.s, layoutParams3);
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout4.setGravity(16);
        linearLayout4.setPadding(c(4.0f), c(24.0f), c(4.0f), c(8.0f));
        linearLayout4.addView(i("Setup Checklist", 17.0f, getColor(R.color.colorOnSurface), true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        int i2 = f10x;
        TextView textViewI8 = i("", 14.0f, i2, true);
        this.o = textViewI8;
        linearLayout4.addView(textViewI8);
        linearLayout.addView(linearLayout4);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setBackground(b(3.0f, yn0.Q(this, "#2A3170", "#D3D8EE"), 0, 0));
        View view = new View(this);
        this.p = view;
        view.setBackground(b(3.0f, i2, 0, 0));
        this.q = new View(this);
        linearLayout5.addView(this.p, new LinearLayout.LayoutParams(0, -1, 0.0f));
        linearLayout5.addView(this.q, new LinearLayout.LayoutParams(0, -1, 1.0f));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, c(5.0f));
        layoutParams4.leftMargin = c(4.0f);
        layoutParams4.rightMargin = c(4.0f);
        layoutParams4.bottomMargin = c(14.0f);
        linearLayout.addView(linearLayout5, layoutParams4);
        LinearLayout linearLayout6 = new LinearLayout(this);
        this.n = linearLayout6;
        linearLayout6.setOrientation(1);
        linearLayout.addView(this.n, new LinearLayout.LayoutParams(-1, -2));
        setContentView(scrollView);
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.f.removeCallbacks(this.g);
        v50.d.remove(this.h);
        PowerLinkPairingService.n = null;
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        f();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        String[] strArr = v50.a;
        getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("setupStarted", true).apply();
        v50.F(this, true);
        v50.k(this, false);
        z40 z40Var = this.h;
        if (z40Var != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = v50.d;
            if (!copyOnWriteArrayList.contains(z40Var)) {
                copyOnWriteArrayList.add(z40Var);
            }
        }
        PowerLinkPairingService.n = new f60(3, this);
        this.t = "";
        this.f.post(this.g);
    }
}
