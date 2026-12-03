package x;

import android.animation.AnimatorSet;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ qv(MainActivity mainActivity, int i) {
        this.f = i;
        this.g = mainActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object, java.lang.Runnable, x.mw] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        String str;
        LinearLayout linearLayout2;
        int i = this.f;
        int i2 = R.color.colorGreen;
        int i3 = 18;
        switch (i) {
            case 0:
                this.g.y3 = true;
                return;
            case 1:
                int i4 = MainActivity.Q3;
                this.g.A();
                return;
            case 2:
                MainActivity mainActivity = this.g;
                mainActivity.J.edit().putBoolean(mainActivity.K("rejectModeEnabled"), true).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                mainActivity.n1();
                mainActivity.l2();
                return;
            case LinkWire.F_EXIT /* 3 */:
                MainActivity mainActivity2 = this.g;
                mainActivity2.u3 = true;
                mainActivity2.W0.setChecked(false);
                mainActivity2.u3 = false;
                return;
            case LinkWire.F_ERROR /* 4 */:
                int i5 = MainActivity.Q3;
                final MainActivity mainActivity3 = this.g;
                if (mainActivity3.isFinishing() || (linearLayout = mainActivity3.H0) == null || linearLayout.getVisibility() != 0) {
                    return;
                }
                AlertDialog alertDialog = mainActivity3.C3;
                if (alertDialog == null || !alertDialog.isShowing()) {
                    final boolean[] zArr = {false, false};
                    final AnimatorSet[] animatorSetArr = {null};
                    LinearLayout linearLayout3 = new LinearLayout(mainActivity3);
                    linearLayout3.setOrientation(1);
                    linearLayout3.setPadding(mainActivity3.a0(22), mainActivity3.a0(18), mainActivity3.a0(22), mainActivity3.a0(28));
                    linearLayout3.setClipChildren(false);
                    linearLayout3.setClipToPadding(false);
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#091329"), Color.parseColor("#111D3D")});
                    gradientDrawable.setCornerRadius(mainActivity3.a0(26));
                    gradientDrawable.setStroke(mainActivity3.a0(1), Color.parseColor("#3553A4"));
                    linearLayout3.setBackground(gradientDrawable);
                    LinearLayout linearLayout4 = new LinearLayout(mainActivity3);
                    linearLayout4.setOrientation(0);
                    linearLayout4.setGravity(16);
                    TextView textViewJ0 = mainActivity3.J0("💎  OFFICIAL COMMUNITY", 11.0f, Color.parseColor("#8FB4FF"), true);
                    textViewJ0.setLetterSpacing(0.08f);
                    linearLayout4.addView(textViewJ0, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView textViewJ1 = mainActivity3.J0("✕", 18.0f, -1, true);
                    textViewJ1.setGravity(17);
                    textViewJ1.setContentDescription("Skip community links");
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.parseColor("#24345C"));
                    gradientDrawable2.setCornerRadius(mainActivity3.a0(18));
                    gradientDrawable2.setStroke(mainActivity3.a0(1), Color.parseColor("#5475C8"));
                    textViewJ1.setBackground(gradientDrawable2);
                    textViewJ1.setClickable(true);
                    textViewJ1.setFocusable(true);
                    linearLayout4.addView(textViewJ1, new LinearLayout.LayoutParams(mainActivity3.a0(38), mainActivity3.a0(38)));
                    linearLayout3.addView(linearLayout4);
                    TextView textViewJ2 = mainActivity3.J0("🚀", 38.0f, -1, true);
                    textViewJ2.setGravity(17);
                    linearLayout3.addView(textViewJ2);
                    TextView textViewJ3 = mainActivity3.J0("Join FastClicker Official", 22.0f, -1, true);
                    textViewJ3.setGravity(17);
                    textViewJ3.setPadding(0, mainActivity3.a0(8), 0, mainActivity3.a0(5));
                    linearLayout3.addView(textViewJ3);
                    TextView textViewJ4 = mainActivity3.J0("Official updates, setup videos and support\nआधिकारिक अपडेट, सेटअप वीडियो और सपोर्ट", 13.0f, Color.parseColor("#C7D5FF"), false);
                    textViewJ4.setGravity(17);
                    textViewJ4.setPadding(0, 0, 0, mainActivity3.a0(16));
                    linearLayout3.addView(textViewJ4);
                    Button button = new Button(mainActivity3);
                    button.setText("✈️  Join Telegram Channel");
                    button.setAllCaps(false);
                    button.setTextColor(-1);
                    button.setTextSize(15.0f);
                    Typeface typeface = Typeface.DEFAULT_BOLD;
                    button.setTypeface(typeface);
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#229ED9")));
                    linearLayout3.addView(button, new LinearLayout.LayoutParams(-1, mainActivity3.a0(54)));
                    Button button2 = new Button(mainActivity3);
                    button2.setText("▶️  Subscribe YouTube");
                    button2.setAllCaps(false);
                    button2.setTextColor(-1);
                    button2.setTextSize(15.0f);
                    button2.setTypeface(typeface);
                    button2.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E62117")));
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, mainActivity3.a0(54));
                    layoutParams.setMargins(0, mainActivity3.a0(10), 0, 0);
                    linearLayout3.addView(button2, layoutParams);
                    TextView textViewJ5 = mainActivity3.J0("🛡️ FastClicker never asks for OTP, bank PIN or remote phone access.\nकोई OTP, UPI PIN या phone control कभी share न करें।", 12.0f, Color.parseColor("#FBD38D"), false);
                    textViewJ5.setGravity(17);
                    textViewJ5.setPadding(mainActivity3.a0(6), mainActivity3.a0(14), mainActivity3.a0(6), mainActivity3.a0(10));
                    linearLayout3.addView(textViewJ5);
                    Button button3 = new Button(mainActivity3);
                    button3.setText("Continue to FastClicker");
                    button3.setAllCaps(false);
                    button3.setEnabled(true);
                    mainActivity3.j2(button3, "#5B7CFA", "#8B5CF6", "#FFFFFF");
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, mainActivity3.a0(56));
                    layoutParams2.setMargins(0, mainActivity3.a0(4), 0, mainActivity3.a0(8));
                    linearLayout3.addView(button3, layoutParams2);
                    TextView textViewJ6 = mainActivity3.J0("Skip for now", 13.0f, Color.parseColor("#AFC2EE"), true);
                    textViewJ6.setGravity(17);
                    textViewJ6.setContentDescription("Skip community links and continue");
                    textViewJ6.setPadding(mainActivity3.a0(10), mainActivity3.a0(10), mainActivity3.a0(10), mainActivity3.a0(10));
                    textViewJ6.setClickable(true);
                    textViewJ6.setFocusable(true);
                    linearLayout3.addView(textViewJ6, new LinearLayout.LayoutParams(-1, mainActivity3.a0(44)));
                    final ew ewVar = new ew(mainActivity3, zArr, button3, new boolean[]{false}, animatorSetArr);
                    final int i6 = 0;
                    button.setOnClickListener(new View.OnClickListener() { // from class: x.fw
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i7 = i6;
                            Runnable runnable = ewVar;
                            boolean[] zArr2 = zArr;
                            MainActivity mainActivity4 = mainActivity3;
                            switch (i7) {
                                case 0:
                                    int i8 = MainActivity.Q3;
                                    mainActivity4.getClass();
                                    zArr2[0] = true;
                                    mainActivity4.P0();
                                    runnable.run();
                                    break;
                                default:
                                    int i9 = MainActivity.Q3;
                                    mainActivity4.getClass();
                                    zArr2[1] = true;
                                    mainActivity4.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                                    runnable.run();
                                    break;
                            }
                        }
                    });
                    final int i7 = 1;
                    button2.setOnClickListener(new View.OnClickListener() { // from class: x.fw
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i8 = i7;
                            Runnable runnable = ewVar;
                            boolean[] zArr2 = zArr;
                            MainActivity mainActivity4 = mainActivity3;
                            switch (i8) {
                                case 0:
                                    int i9 = MainActivity.Q3;
                                    mainActivity4.getClass();
                                    zArr2[0] = true;
                                    mainActivity4.P0();
                                    runnable.run();
                                    break;
                                default:
                                    int i10 = MainActivity.Q3;
                                    mainActivity4.getClass();
                                    zArr2[1] = true;
                                    mainActivity4.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                                    runnable.run();
                                    break;
                            }
                        }
                    });
                    c4 c4Var = new c4(mainActivity3, 17, animatorSetArr);
                    button3.setOnClickListener(new r7(3, c4Var));
                    textViewJ6.setOnClickListener(new r7(4, c4Var));
                    textViewJ1.setOnClickListener(new r7(5, c4Var));
                    ScrollView scrollView = new ScrollView(mainActivity3);
                    scrollView.setFillViewport(true);
                    scrollView.setClipToPadding(false);
                    scrollView.setVerticalScrollBarEnabled(false);
                    scrollView.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(mainActivity3).setView(scrollView).create();
                    mainActivity3.C3 = alertDialogCreate;
                    alertDialogCreate.setCancelable(true);
                    mainActivity3.C3.setCanceledOnTouchOutside(false);
                    mainActivity3.C3.setOnCancelListener(new ic(mainActivity3, 1));
                    mainActivity3.C3.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: x.gw
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i8 = MainActivity.Q3;
                            MainActivity mainActivity4 = mainActivity3;
                            mainActivity4.getClass();
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                            }
                            mainActivity4.C3 = null;
                            mainActivity4.b2();
                        }
                    });
                    mainActivity3.C3.show();
                    if (mainActivity3.C3.getWindow() != null) {
                        mainActivity3.C3.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                        mainActivity3.C3.getWindow().setLayout(-1, Math.round(mainActivity3.getResources().getDisplayMetrics().heightPixels * 0.9f));
                        return;
                    }
                    return;
                }
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                this.g.D0.setVisibility(8);
                return;
            case LinkWire.F_DESTROY /* 6 */:
                int i8 = MainActivity.Q3;
                this.g.B2();
                return;
            case 7:
                MainActivity mainActivity4 = this.g;
                if (o6.E(mainActivity4.J)) {
                    mainActivity4.X1();
                    return;
                }
                mainActivity4.d0();
                mainActivity4.z2();
                View view = mainActivity4.z1;
                if (view != null && view.getVisibility() == 0) {
                    mainActivity4.i1();
                    mainActivity4.D0();
                    mainActivity4.E0();
                    mainActivity4.h1();
                    mainActivity4.v2();
                    mainActivity4.n1();
                    mainActivity4.C2();
                }
                View view2 = mainActivity4.A1;
                if (view2 != null && view2.getVisibility() == 0) {
                    mainActivity4.A2();
                }
                View view3 = mainActivity4.y1;
                if (view3 != null && view3.getVisibility() == 0) {
                    mainActivity4.l1();
                }
                mainActivity4.E2(mainActivity4.J.getBoolean("autoAccept", false));
                return;
            case 8:
                MainActivity mainActivity5 = this.g;
                if (mainActivity5.R2 == null) {
                    return;
                }
                if (y40.i()) {
                    str = "READY";
                } else {
                    str = y40.h() ? "PERMISSION NEEDED" : "NOT CONNECTED";
                }
                boolean zEquals = "READY".equals(str);
                if (y10.j()) {
                    String[] strArr = v50.a;
                    Context applicationContext = mainActivity5.getApplicationContext();
                    if (v50.p(applicationContext) && (y10.j() || v50.f(applicationContext))) {
                        if (!applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("hideUserLocked", false)) {
                            applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideUserLocked", true).apply();
                        }
                        boolean z = v50.F;
                        v50.Q(applicationContext);
                        if (!z) {
                            v50.D(applicationContext);
                        }
                    }
                }
                TextView textView = mainActivity5.R2;
                if (zEquals) {
                    str = "✅ READY";
                }
                textView.setText(str);
                TextView textView2 = mainActivity5.R2;
                if (!zEquals) {
                    i2 = R.color.colorRed;
                }
                textView2.setTextColor(mainActivity5.getColor(i2));
                mainActivity5.R2.setBackgroundResource(zEquals ? R.drawable.badge_active_bg : R.drawable.badge_inactive_bg);
                boolean zT2 = RideAutoAcceptService.t2(mainActivity5, mainActivity5.J);
                if (mainActivity5.Z2 != null) {
                    boolean zP = v50.p(mainActivity5);
                    mainActivity5.Z2.setEnabled(zP || (zT2 && (zEquals || v50.f(mainActivity5))));
                    mainActivity5.n2(zP);
                }
                if (zT2 && zEquals) {
                    y10.d(mainActivity5.getPackageName());
                    y10.s(mainActivity5.getPackageName(), false);
                }
                Button button4 = mainActivity5.S2;
                if (button4 != null) {
                    button4.setEnabled(zT2 && !zEquals);
                    mainActivity5.S2.setAlpha((!zT2 || zEquals) ? 0.6f : 1.0f);
                    return;
                }
                return;
            case 9:
                int i9 = MainActivity.Q3;
                MainActivity mainActivity6 = this.g;
                mainActivity6.getClass();
                Toast.makeText(mainActivity6, "ℹ No update info found", 0).show();
                return;
            case LinkWire.IN_TAP /* 10 */:
                int i10 = MainActivity.Q3;
                this.g.X1();
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                int i11 = MainActivity.Q3;
                MainActivity mainActivity7 = this.g;
                mainActivity7.getClass();
                Toast.makeText(mainActivity7, "✅ App is up to date", 0).show();
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                int i12 = MainActivity.Q3;
                MainActivity mainActivity8 = this.g;
                mainActivity8.getClass();
                Toast.makeText(mainActivity8, "⚠ Update check failed", 0).show();
                return;
            case LinkWire.IN_PING /* 13 */:
                MainActivity mainActivity9 = this.g;
                mainActivity9.runOnUiThread(new iv(mainActivity9, o6.C(mainActivity9, mainActivity9.J), 2));
                return;
            case 14:
                int i13 = MainActivity.Q3;
                final MainActivity mainActivity10 = this.g;
                if (mainActivity10.isFinishing() || !mainActivity10.J.getBoolean("loggedIn", false) || (linearLayout2 = mainActivity10.H0) == null || linearLayout2.getVisibility() != 0) {
                    return;
                }
                if (og0.d(mainActivity10.J)) {
                    og0.f(mainActivity10, mainActivity10.J);
                    return;
                }
                AlertDialog alertDialog2 = mainActivity10.B3;
                if (alertDialog2 == null || !alertDialog2.isShowing()) {
                    mainActivity10.D3 = 0;
                    mainActivity10.E3 = false;
                    final String[] strArr2 = {"🛡️", "📘", "🛠️"};
                    final String[] strArr3 = {"Important Setup Notice", "जरूरी सेटअप सूचना", "If Ride Is Not Accepted"};
                    final String[] strArr4 = {"Read once before going online", "ऑनलाइन करने से पहले एक बार ध्यान से पढ़ें", "Check these settings before calling support"};
                    final String[] strArr5 = {"How to set filters:\n\n1. Fare only\nUse this when you want rides by earning. Example: Min fare Rs120. A Rs150 ride will be accepted and a Rs90 ride will be filtered.\n\n2. Distance only\nUse this when fare is not shown. Example: Max pickup 3 km and min drop 6 km. Pickup 2 km with drop 8 km will be accepted. Pickup 4 km or drop 3 km will be filtered.\n\n3. Fare + Distance\nUse this when both earning and distance must match. Example: Min fare Rs150, max pickup 3 km, min drop 6 km. All three conditions must pass.\n\nDrop area is strict. If you enter Aliganj, Alambagh, the ride will be accepted only when the drop address contains one of those areas. Keep drop area empty to accept by fare/distance only.", "फ़िल्टर कैसे सेट करें:\n\n1. केवल किराया\nजब सिर्फ़ कमाई के हिसाब से राइड लेनी हो। उदाहरण: न्यूनतम किराया Rs120. Rs150 राइड स्वीकार होगी, Rs90 राइड छोड़ दी जाएगी।\n\n2. केवल दूरी\nजब किराया न दिखे। उदाहरण: अधिकतम पिकअप 3 किमी और न्यूनतम ड्रॉप 6 किमी। पिकअप 2 किमी और ड्रॉप 8 किमी स्वीकार होगी।\n\n3. किराया + दूरी\nजब किराया और दूरी दोनों सही होने पर ही राइड लेनी हो।\n\nड्रॉप क्षेत्र सख़्त फ़िल्टर है। अगर आपने अलीगंज, आलमबाग लिखा है, तो राइड सिर्फ़ उसी ड्रॉप क्षेत्र में होने पर स्वीकार होगी।", "If the app stops, becomes slow, or does not accept rides:\n\n1. Keep FastClicker online only when you have an active plan.\n2. Accessibility Service must be ON. If Android disconnects it, open Accessibility Settings and turn it ON again.\n3. Battery optimization must be OFF for FastClicker. Otherwise Android can stop the app in background.\n4. Notification permission must be allowed. The app uses notification to stay ready and show ride status.\n5. Keep Rapido/Ola app open and online. FastClicker works only on the selected ride app and selected plan category.\n6. Ride Log shows only accepted rides and real missed rides. Filtered rides are skipped silently so the log stays clean.\n\nसमस्या आने पर जांच करें:\nएक्सेसिबिलिटी ऑन रखें, बैटरी ऑप्टिमाइजेशन बंद रखें, नोटिफ़िकेशन चालू रखें। Ride Log में सिर्फ़ स्वीकार हुई राइड और सच में छूटी राइड का कारण दिखेगा।"};
                    final LinearLayout linearLayout5 = new LinearLayout(mainActivity10);
                    linearLayout5.setOrientation(1);
                    linearLayout5.setPadding(mainActivity10.a0(18), mainActivity10.a0(20), mainActivity10.a0(18), mainActivity10.a0(18));
                    GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#090E20"), Color.parseColor("#111A35")});
                    gradientDrawable3.setCornerRadius(mainActivity10.a0(28));
                    gradientDrawable3.setStroke(mainActivity10.a0(1), Color.parseColor("#34436F"));
                    linearLayout5.setBackground(gradientDrawable3);
                    LinearLayout linearLayout6 = new LinearLayout(mainActivity10);
                    linearLayout6.setOrientation(1);
                    linearLayout6.setGravity(17);
                    linearLayout6.setPadding(mainActivity10.a0(16), mainActivity10.a0(14), mainActivity10.a0(16), mainActivity10.a0(14));
                    GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#5C5BFF"), Color.parseColor("#9B5CFF")});
                    gradientDrawable4.setCornerRadius(mainActivity10.a0(30));
                    gradientDrawable4.setStroke(mainActivity10.a0(1), Color.parseColor("#B5A7FF"));
                    linearLayout6.setBackground(gradientDrawable4);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.setMargins(0, 0, 0, mainActivity10.a0(14));
                    linearLayout5.addView(linearLayout6, layoutParams3);
                    final TextView textViewJ7 = mainActivity10.J0("", 48.0f, Color.parseColor("#FFE28A"), true);
                    textViewJ7.setGravity(17);
                    linearLayout6.addView(textViewJ7, new LinearLayout.LayoutParams(-1, -2));
                    final TextView textViewJ8 = mainActivity10.J0("", 23.0f, -1, true);
                    textViewJ8.setGravity(17);
                    textViewJ8.setShadowLayer(mainActivity10.a0(2), 0.0f, mainActivity10.a0(1), Color.parseColor("#55000000"));
                    linearLayout6.addView(textViewJ8);
                    final TextView textViewJ9 = mainActivity10.J0("", 13.0f, Color.parseColor("#9EADD2"), false);
                    textViewJ9.setGravity(17);
                    textViewJ9.setTextColor(Color.parseColor("#E2E6FF"));
                    textViewJ9.setPadding(0, mainActivity10.a0(6), 0, mainActivity10.a0(8));
                    linearLayout6.addView(textViewJ9);
                    TextView textViewJ10 = mainActivity10.J0("Swipe left/right  |  Auto slide in 5s", 12.0f, Color.parseColor("#DCE2FF"), true);
                    textViewJ10.setGravity(17);
                    textViewJ10.setPadding(mainActivity10.a0(12), mainActivity10.a0(7), mainActivity10.a0(12), mainActivity10.a0(7));
                    GradientDrawable gradientDrawable5 = new GradientDrawable();
                    gradientDrawable5.setColor(Color.parseColor("#33222B55"));
                    gradientDrawable5.setCornerRadius(mainActivity10.a0(18));
                    gradientDrawable5.setStroke(mainActivity10.a0(1), Color.parseColor("#55FFFFFF"));
                    textViewJ10.setBackground(gradientDrawable5);
                    linearLayout6.addView(textViewJ10);
                    LinearLayout linearLayout7 = new LinearLayout(mainActivity10);
                    linearLayout7.setGravity(17);
                    linearLayout7.setPadding(0, 0, 0, mainActivity10.a0(12));
                    final TextView textViewJ11 = mainActivity10.J0("", 20.0f, -1, true);
                    final TextView textViewJ12 = mainActivity10.J0("", 20.0f, -1, true);
                    final TextView textViewJ13 = mainActivity10.J0("", 20.0f, -1, true);
                    linearLayout7.addView(textViewJ11);
                    linearLayout7.addView(textViewJ12);
                    linearLayout7.addView(textViewJ13);
                    linearLayout5.addView(linearLayout7);
                    final ScrollView scrollView2 = new ScrollView(mainActivity10);
                    scrollView2.setFillViewport(false);
                    final TextView textViewJ14 = mainActivity10.J0("", 15.0f, Color.parseColor("#E8ECFF"), false);
                    textViewJ14.setLineSpacing(mainActivity10.a0(2), 1.05f);
                    textViewJ14.setPadding(mainActivity10.a0(16), mainActivity10.a0(14), mainActivity10.a0(16), mainActivity10.a0(14));
                    GradientDrawable gradientDrawable6 = new GradientDrawable();
                    gradientDrawable6.setColor(Color.parseColor("#151E34"));
                    gradientDrawable6.setCornerRadius(mainActivity10.a0(18));
                    gradientDrawable6.setStroke(mainActivity10.a0(1), Color.parseColor("#2D3C62"));
                    textViewJ14.setBackground(gradientDrawable6);
                    scrollView2.addView(textViewJ14);
                    linearLayout5.addView(scrollView2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                    LinearLayout linearLayout8 = new LinearLayout(mainActivity10);
                    linearLayout8.setOrientation(0);
                    linearLayout8.setPadding(0, mainActivity10.a0(14), 0, 0);
                    Button button5 = new Button(mainActivity10);
                    button5.setText("Skip");
                    button5.setAllCaps(false);
                    final Button button6 = new Button(mainActivity10);
                    button6.setText("Next");
                    button6.setAllCaps(false);
                    linearLayout8.addView(button5, new LinearLayout.LayoutParams(0, mainActivity10.a0(52), 1.0f));
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, mainActivity10.a0(52), 1.0f);
                    layoutParams4.setMargins(mainActivity10.a0(10), 0, 0, 0);
                    linearLayout8.addView(button6, layoutParams4);
                    linearLayout5.addView(linearLayout8);
                    final ?? r1 = new Runnable() { // from class: x.mw
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i14 = mainActivity10.D3;
                            textViewJ7.setText(strArr2[i14]);
                            textViewJ8.setText(strArr3[i14]);
                            textViewJ9.setText(strArr4[i14]);
                            String[] strArr6 = strArr5;
                            textViewJ14.setText(strArr6[i14]);
                            ScrollView scrollView3 = scrollView2;
                            scrollView3.post(new jw(scrollView3, 2));
                            textViewJ11.setText(i14 == 0 ? "●  " : "○  ");
                            textViewJ12.setText(i14 == 1 ? "●  " : "○  ");
                            textViewJ13.setText(i14 == 2 ? "●" : "○");
                            button6.setText(i14 == strArr6.length - 1 ? "Done" : "Next");
                            LinearLayout linearLayout9 = linearLayout5;
                            linearLayout9.setAlpha(0.72f);
                            linearLayout9.setScaleX(0.96f);
                            linearLayout9.setScaleY(0.96f);
                            linearLayout9.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).start();
                        }
                    };
                    final float[] fArr = {0.0f};
                    View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: x.nw
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view4, MotionEvent motionEvent) {
                            int i14 = MainActivity.Q3;
                            MainActivity mainActivity11 = mainActivity10;
                            mainActivity11.getClass();
                            int action = motionEvent.getAction();
                            float[] fArr2 = fArr;
                            if (action == 0) {
                                fArr2[0] = motionEvent.getRawX();
                                mainActivity11.E3 = true;
                                mainActivity11.h2();
                            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                float rawX = motionEvent.getRawX() - fArr2[0];
                                float fAbs = Math.abs(rawX);
                                float fA0 = mainActivity11.a0(70);
                                String[] strArr6 = strArr5;
                                Runnable runnable = r1;
                                if (fAbs > fA0) {
                                    mainActivity11.D3 = rawX < 0.0f ? (mainActivity11.D3 + 1) % strArr6.length : ((mainActivity11.D3 - 1) + strArr6.length) % 3;
                                    runnable.run();
                                }
                                mainActivity11.E3 = false;
                                mainActivity11.f2(strArr6.length, runnable);
                            }
                            return false;
                        }
                    };
                    linearLayout5.setOnTouchListener(onTouchListener);
                    scrollView2.setOnTouchListener(onTouchListener);
                    button5.setOnClickListener(new dv(mainActivity10, 25));
                    button6.setOnClickListener(new n7(mainActivity10, strArr5, r1, 1));
                    AlertDialog alertDialogCreate2 = new AlertDialog.Builder(mainActivity10).setView(linearLayout5).create();
                    mainActivity10.B3 = alertDialogCreate2;
                    alertDialogCreate2.setCanceledOnTouchOutside(false);
                    mainActivity10.B3.setOnDismissListener(new ow(0, mainActivity10));
                    mainActivity10.B3.show();
                    if (mainActivity10.B3.getWindow() != null) {
                        mainActivity10.B3.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
                        mainActivity10.B3.getWindow().setLayout(-1, -1);
                    }
                    r1.run();
                    mainActivity10.f2(3, r1);
                    return;
                }
                return;
            case 15:
                int i14 = MainActivity.Q3;
                this.g.l1();
                return;
            case 16:
                int i15 = MainActivity.Q3;
                this.g.l1();
                return;
            case 17:
                int i16 = MainActivity.Q3;
                MainActivity mainActivity11 = this.g;
                if (mainActivity11.isFinishing()) {
                    return;
                }
                mainActivity11.l1();
                return;
            case 18:
                MainActivity mainActivity12 = this.g;
                TextView textView3 = mainActivity12.a2;
                if (textView3 != null) {
                    textView3.setTextColor(mainActivity12.getColor(R.color.colorGreen));
                }
                mainActivity12.l1();
                Toast.makeText(mainActivity12, "🎉 Offer applied", 0).show();
                return;
            case 19:
                MainActivity mainActivity13 = this.g;
                mainActivity13.J.edit().putBoolean("dropFilterEnabled", true).putBoolean(mainActivity13.K("dropFilterEnabled"), true).putLong("localFilterSavedAt", System.currentTimeMillis()).apply();
                SwitchMaterial switchMaterial = mainActivity13.e3;
                if (switchMaterial != null) {
                    switchMaterial.setChecked(true);
                }
                mainActivity13.l2();
                mainActivity13.w2();
                mainActivity13.U1();
                return;
            case 20:
                MainActivity mainActivity14 = this.g;
                AtomicBoolean atomicBoolean = mainActivity14.U;
                try {
                    Boolean boolQ1 = oo0.q1(mainActivity14, mainActivity14.J, true);
                    atomicBoolean.set(false);
                    mainActivity14.runOnUiThread(new c4(mainActivity14, i3, boolQ1));
                    return;
                } catch (Throwable th) {
                    atomicBoolean.set(false);
                    throw th;
                }
            case 21:
                MainActivity mainActivity15 = this.g;
                mainActivity15.F0.setTranslationX(0.0f);
                mainActivity15.F0.setTranslationY(0.0f);
                mainActivity15.F0.setRotation(0.0f);
                mainActivity15.D0.setVisibility(8);
                mainActivity15.B2();
                return;
            case 22:
                MainActivity mainActivity16 = this.g;
                mainActivity16.J.edit().putBoolean("areaBlockEnabled", true).putBoolean("dropFilterEnabled", false).putBoolean(mainActivity16.K("dropFilterEnabled"), false).apply();
                SwitchMaterial switchMaterial2 = (SwitchMaterial) mainActivity16.findViewById(R.id.switchGoHome);
                if (switchMaterial2 != null) {
                    mainActivity16.O3 = true;
                    switchMaterial2.setChecked(false);
                    mainActivity16.O3 = false;
                }
                SwitchMaterial switchMaterial3 = mainActivity16.e3;
                if (switchMaterial3 != null) {
                    switchMaterial3.setChecked(false);
                }
                mainActivity16.r2();
                mainActivity16.w2();
                mainActivity16.R1();
                return;
            case 23:
                int i17 = MainActivity.Q3;
                this.g.x2();
                return;
            case 24:
                int i18 = MainActivity.Q3;
                this.g.x2();
                return;
            default:
                int i19 = MainActivity.Q3;
                this.g.N(false);
                return;
        }
    }
}
