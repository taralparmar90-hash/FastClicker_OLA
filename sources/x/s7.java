package x;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.fastclicker.MainActivity;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class s7 {
    public static final String[] e = {"FastClicker never asks for your OTP, PIN or bank details.", "It never takes money from your accounts and it is not a fraud.", "It only reads the ride request on your screen and accepts it for you.", "Never share your OTP with anyone."};
    public static final String[] f = {"FastClicker कभी आपका OTP, PIN या बैंक की जानकारी नहीं मांगता।", "यह आपके खाते से पैसे नहीं लेता और कोई फ्रॉड नहीं है।", "यह सिर्फ़ आपकी स्क्रीन पर आई राइड को पढ़कर आपके लिए एक्सेप्ट करता है।", "अपना OTP किसी को भी न बताएं।"};
    public final Activity a;
    public final SharedPreferences b;
    public Dialog c;
    public boolean d;

    public s7(Activity activity) {
        this.a = activity;
        this.b = activity.getSharedPreferences("fc_auth_ui", 0);
    }

    /* JADX WARN: Type inference failed for: r9v10, types: [x.p7] */
    /* JADX WARN: Type inference failed for: r9v6, types: [x.p7] */
    /* JADX WARN: Type inference failed for: r9v8, types: [x.p7] */
    public static void a(Activity activity, ViewGroup viewGroup, final vs vsVar) {
        LinearLayout linearLayout = new LinearLayout(activity);
        final int i = 1;
        linearLayout.setOrientation(1);
        final int i2 = 0;
        linearLayout.setPadding(0, b(activity, 6), 0, b(activity, 10));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        View view = new View(activity);
        view.setBackgroundColor(activity.getColor(R.color.colorOutline));
        linearLayout2.addView(view, new LinearLayout.LayoutParams(0, b(activity, 1), 1.0f));
        TextView textViewI = i(activity, "  SUPPORT  ", 11.0f, activity.getColor(R.color.colorPrimary), true);
        textViewI.setLetterSpacing(0.18f);
        linearLayout2.addView(textViewI);
        View view2 = new View(activity);
        view2.setBackgroundColor(activity.getColor(R.color.colorOutline));
        linearLayout2.addView(view2, new LinearLayout.LayoutParams(0, b(activity, 1), 1.0f));
        linearLayout.addView(linearLayout2);
        TextView textViewI2 = i(activity, "Need help? Talk to our Support team  •  मदद चाहिए? Support से बात करें", 12.0f, activity.getColor(R.color.colorOnSurfaceMuted), false);
        textViewI2.setGravity(17);
        textViewI2.setPadding(0, b(activity, 8), 0, b(activity, 12));
        linearLayout.addView(textViewI2);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(0);
        linearLayout3.addView(d(activity, "✈", "Telegram", Color.parseColor("#229ED9"), new Runnable() { // from class: x.p7
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                vs vsVar2 = vsVar;
                switch (i3) {
                    case 0:
                        MainActivity mainActivity = (MainActivity) vsVar2.g;
                        int i4 = MainActivity.Q3;
                        mainActivity.M0("https://t.me/fastclickerofficial");
                        break;
                    case 1:
                        MainActivity mainActivity2 = (MainActivity) vsVar2.g;
                        int i5 = MainActivity.Q3;
                        mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/91".concat(mainActivity2.k2()))));
                        break;
                    default:
                        MainActivity mainActivity3 = (MainActivity) vsVar2.g;
                        int i6 = MainActivity.Q3;
                        mainActivity3.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                        break;
                }
            }
        }), e(activity, true));
        linearLayout3.addView(d(activity, "💬", "WhatsApp", Color.parseColor("#25D366"), new Runnable() { // from class: x.p7
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                vs vsVar2 = vsVar;
                switch (i3) {
                    case 0:
                        MainActivity mainActivity = (MainActivity) vsVar2.g;
                        int i4 = MainActivity.Q3;
                        mainActivity.M0("https://t.me/fastclickerofficial");
                        break;
                    case 1:
                        MainActivity mainActivity2 = (MainActivity) vsVar2.g;
                        int i5 = MainActivity.Q3;
                        mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/91".concat(mainActivity2.k2()))));
                        break;
                    default:
                        MainActivity mainActivity3 = (MainActivity) vsVar2.g;
                        int i6 = MainActivity.Q3;
                        mainActivity3.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                        break;
                }
            }
        }), e(activity, true));
        final int i3 = 2;
        linearLayout3.addView(d(activity, "▶", "YouTube", Color.parseColor("#FF3D3D"), new Runnable() { // from class: x.p7
            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                vs vsVar2 = vsVar;
                switch (i4) {
                    case 0:
                        MainActivity mainActivity = (MainActivity) vsVar2.g;
                        int i5 = MainActivity.Q3;
                        mainActivity.M0("https://t.me/fastclickerofficial");
                        break;
                    case 1:
                        MainActivity mainActivity2 = (MainActivity) vsVar2.g;
                        int i6 = MainActivity.Q3;
                        mainActivity2.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://wa.me/91".concat(mainActivity2.k2()))));
                        break;
                    default:
                        MainActivity mainActivity3 = (MainActivity) vsVar2.g;
                        int i7 = MainActivity.Q3;
                        mainActivity3.M0("https://youtube.com/@fastclicker-fast?si=NmsDQkJXSDDXwuh7");
                        break;
                }
            }
        }), e(activity, false));
        linearLayout.addView(linearLayout3);
        boolean zJ = y10.j();
        TextView textViewI3 = i(activity, zJ ? "●  Power Running" : "⚡  Power Setup  •  for max speed", 13.0f, -1, true);
        textViewI3.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{activity.getColor(R.color.colorPrimaryDark), activity.getColor(R.color.colorPrimary), activity.getColor(R.color.colorViolet)});
        gradientDrawable.setCornerRadius(b(activity, 16));
        textViewI3.setBackground(gradientDrawable);
        textViewI3.setClickable(true);
        textViewI3.setContentDescription(zJ ? "Power Running" : "Power Setup");
        textViewI3.setOnClickListener(new q7(i2, vsVar));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, b(activity, 50));
        layoutParams.setMargins(0, b(activity, 10), 0, 0);
        linearLayout.addView(textViewI3, layoutParams);
        viewGroup.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
    }

    public static int b(Activity activity, int i) {
        return Math.round(i * activity.getResources().getDisplayMetrics().density);
    }

    public static void c(Activity activity, TextView textView, boolean z) {
        CharSequence charSequence;
        if (z) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{activity.getColor(R.color.colorPrimaryDark), activity.getColor(R.color.colorViolet)});
            gradientDrawable.setCornerRadius(b(activity, 8));
            textView.setBackground(gradientDrawable);
            charSequence = "✓";
        } else {
            textView.setBackground(g(activity, -1, activity.getColor(R.color.colorPrimary), 2, 8));
            charSequence = "";
        }
        textView.setText(charSequence);
    }

    public static LinearLayout d(Activity activity, String str, String str2, int i, p7 p7Var) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        int i2 = 16777215 & i;
        linearLayout.setBackground(g(activity, 520093696 | i2, i2 | 1711276032, 1, 16));
        TextView textViewI = i(activity, str, 15.0f, i, true);
        TextView textViewI2 = i(activity, " ".concat(str2), 12.5f, activity.getColor(R.color.colorOnSurface), true);
        linearLayout.addView(textViewI);
        linearLayout.addView(textViewI2);
        linearLayout.setClickable(true);
        linearLayout.setContentDescription(str2.concat(" support"));
        linearLayout.setOnClickListener(new r7(0, p7Var));
        return linearLayout;
    }

    public static LinearLayout.LayoutParams e(Activity activity, boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, b(activity, 50), 1.0f);
        if (z) {
            layoutParams.setMargins(0, 0, b(activity, 8), 0);
        }
        return layoutParams;
    }

    public static LinearLayout f(Activity activity, String str, String str2) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        linearLayout.setPadding(0, 0, 0, b(activity, 14));
        TextView textViewI = i(activity, "✓", 13.0f, -1, true);
        textViewI.setGravity(17);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{activity.getColor(R.color.colorPrimaryDark), activity.getColor(R.color.colorViolet)});
        gradientDrawable.setShape(1);
        textViewI.setBackground(gradientDrawable);
        linearLayout.addView(textViewI, new LinearLayout.LayoutParams(b(activity, 22), b(activity, 22)));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(1);
        TextView textViewI2 = i(activity, str, 14.0f, activity.getColor(R.color.colorOnSurface), true);
        TextView textViewI3 = i(activity, str2, 12.5f, activity.getColor(R.color.colorOnSurfaceMuted), false);
        textViewI3.setPadding(0, b(activity, 2), 0, 0);
        linearLayout2.addView(textViewI2);
        linearLayout2.addView(textViewI3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMargins(b(activity, 12), 0, 0, 0);
        linearLayout.addView(linearLayout2, layoutParams);
        return linearLayout;
    }

    public static GradientDrawable g(Activity activity, int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(b(activity, i3), i2);
        gradientDrawable.setCornerRadius(b(activity, i4));
        return gradientDrawable;
    }

    public static TextView i(Activity activity, String str, float f2, int i, boolean z) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(f2);
        textView.setTextColor(i);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        return textView;
    }

    public final void h(final pw pwVar) {
        Activity activity = this.a;
        if (activity.isFinishing()) {
            return;
        }
        int i = 0;
        if (this.b.getBoolean("noticeAccepted", false)) {
            if (pwVar != null) {
                pwVar.run();
                return;
            }
            return;
        }
        try {
            Dialog dialog = this.c;
            if (dialog == null || !dialog.isShowing()) {
                final Dialog dialog2 = new Dialog(activity);
                dialog2.requestWindowFeature(1);
                dialog2.setCancelable(true);
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setOrientation(1);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(activity.getColor(R.color.colorSurface));
                gradientDrawable.setCornerRadius(b(activity, 26));
                linearLayout.setBackground(gradientDrawable);
                linearLayout.setClipToOutline(true);
                LinearLayout linearLayout2 = new LinearLayout(activity);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(1);
                linearLayout2.setPadding(b(activity, 20), b(activity, 22), b(activity, 20), b(activity, 18));
                linearLayout2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{activity.getColor(R.color.colorHeroStart), activity.getColor(R.color.colorHeroMid), activity.getColor(R.color.colorHeroEnd)}));
                ImageView imageView = new ImageView(activity);
                imageView.setImageResource(R.drawable.fc_logo);
                imageView.setContentDescription("FastClicker");
                linearLayout2.addView(imageView, new LinearLayout.LayoutParams(b(activity, 72), b(activity, 72)));
                TextView textViewI = i(activity, "Important notice", 20.0f, -1, true);
                textViewI.setPadding(0, b(activity, 10), 0, 0);
                linearLayout2.addView(textViewI);
                linearLayout2.addView(i(activity, "ज़रूरी सूचना", 13.0f, Color.parseColor("#F5C451"), true));
                linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
                LinearLayout linearLayout3 = new LinearLayout(activity);
                linearLayout3.setOrientation(1);
                linearLayout3.setPadding(b(activity, 20), b(activity, 16), b(activity, 20), b(activity, 4));
                int i2 = 0;
                while (true) {
                    String[] strArr = e;
                    if (i2 >= 4) {
                        break;
                    }
                    linearLayout3.addView(f(activity, strArr[i2], f[i2]));
                    i2++;
                }
                ScrollView scrollView = new ScrollView(activity);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.addView(linearLayout3);
                linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                final LinearLayout linearLayout4 = new LinearLayout(activity);
                linearLayout4.setOrientation(0);
                linearLayout4.setGravity(16);
                linearLayout4.setBackground(g(activity, activity.getColor(R.color.colorPrimaryLight), activity.getColor(R.color.colorPrimaryTintStroke), 1, 14));
                linearLayout4.setPadding(b(activity, 14), b(activity, 12), b(activity, 14), b(activity, 12));
                TextView textView = new TextView(activity);
                textView.setGravity(17);
                textView.setTextColor(-1);
                textView.setTextSize(15.0f);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
                linearLayout4.addView(textView, new LinearLayout.LayoutParams(b(activity, 26), b(activity, 26)));
                TextView textViewI2 = i(activity, "I have read and agree  •  मैंने पढ़ लिया है", 13.0f, activity.getColor(R.color.colorOnSurface), true);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams.setMargins(b(activity, 12), 0, 0, 0);
                linearLayout4.addView(textViewI2, layoutParams);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.setMargins(b(activity, 20), b(activity, 12), b(activity, 20), 0);
                linearLayout.addView(linearLayout4, layoutParams2);
                TextView textViewI3 = i(activity, "Continue  •  आगे बढ़ें", 15.0f, -1, true);
                textViewI3.setGravity(17);
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{activity.getColor(R.color.colorPrimaryDark), activity.getColor(R.color.colorPrimary), activity.getColor(R.color.colorViolet)});
                gradientDrawable2.setCornerRadius(b(activity, 16));
                textViewI3.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, b(activity, 52));
                layoutParams3.setMargins(b(activity, 20), b(activity, 14), b(activity, 20), b(activity, 20));
                linearLayout.addView(textViewI3, layoutParams3);
                final boolean[] zArr = {false};
                c(activity, textView, false);
                linearLayout4.setOnClickListener(new n7(zArr, activity, textView, i));
                textViewI3.setOnClickListener(new View.OnClickListener() { // from class: x.o7
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        LinearLayout linearLayout5 = linearLayout4;
                        s7 s7Var = this.f;
                        s7Var.getClass();
                        if (!zArr[0]) {
                            try {
                                ObjectAnimator.ofFloat(linearLayout5, "translationX", 0.0f, -14.0f, 14.0f, -10.0f, 10.0f, -5.0f, 5.0f, 0.0f).setDuration(420L).start();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        s7Var.b.edit().putBoolean("noticeAccepted", true).apply();
                        dialog2.dismiss();
                        Runnable runnable = pwVar;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
                dialog2.setContentView(linearLayout);
                Window window = dialog2.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    int iRound = Math.round(activity.getResources().getDisplayMetrics().widthPixels * 0.92f);
                    int iRound2 = Math.round(activity.getResources().getDisplayMetrics().heightPixels * 0.86f);
                    linearLayout.measure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound2, Integer.MIN_VALUE));
                    window.setLayout(iRound, Math.min(linearLayout.getMeasuredHeight(), iRound2));
                    window.setDimAmount(0.62f);
                }
                this.c = dialog2;
                dialog2.show();
            }
        } catch (Throwable unused) {
        }
    }
}
