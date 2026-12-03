package x;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public abstract class d60 {
    public static final int a = Color.parseColor("#F5C451");
    public static final int b = Color.parseColor("#18B981");
    public static FrameLayout c;
    public static WindowManager d;
    public static WindowManager.LayoutParams e;
    public static c60 f;
    public static TextView g;
    public static TextView h;
    public static LinearLayout i;
    public static LinearLayout j;
    public static ValueAnimator k;

    public static int a(Context context, float f2) {
        return Math.round(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static void b() {
        WindowManager windowManager;
        try {
            ValueAnimator valueAnimator = k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            FrameLayout frameLayout = c;
            if (frameLayout != null && (windowManager = d) != null) {
                windowManager.removeView(frameLayout);
            }
        } catch (Throwable unused) {
        }
        c = null;
        f = null;
        k = null;
    }

    public static void c(boolean z) {
        if (c == null) {
            return;
        }
        try {
            int i2 = 0;
            i.setVisibility(z ? 8 : 0);
            TextView textView = h;
            if (!z) {
                i2 = 8;
            }
            textView.setVisibility(i2);
            if (z) {
                h.setText("Enter your PIN. Smart Setup carries on right after");
            }
            FrameLayout frameLayout = c;
            frameLayout.setBackground(z ? null : frameLayout.getBackground());
            if (z) {
                WindowManager.LayoutParams layoutParams = e;
                layoutParams.flags |= 16;
                layoutParams.height = -2;
            } else {
                WindowManager.LayoutParams layoutParams2 = e;
                layoutParams2.flags &= -17;
                layoutParams2.height = -1;
            }
            d.updateViewLayout(c, e);
        } catch (Throwable unused) {
        }
    }

    public static void d(RideAutoAcceptService rideAutoAcceptService, e50 e50Var) {
        if (c != null) {
            return;
        }
        try {
            d = (WindowManager) rideAutoAcceptService.getSystemService("window");
            FrameLayout frameLayout = new FrameLayout(rideAutoAcceptService);
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#F2080A24"), Color.parseColor("#F2160F5C"), Color.parseColor("#F22E22A8")}));
            int iMax = Math.max(e(rideAutoAcceptService, "status_bar_height"), a(rideAutoAcceptService, 24.0f));
            int iE = e(rideAutoAcceptService, "navigation_bar_height");
            int i2 = rideAutoAcceptService.getResources().getDisplayMetrics().heightPixels;
            LinearLayout linearLayout = new LinearLayout(rideAutoAcceptService);
            i = linearLayout;
            linearLayout.setOrientation(1);
            i.setGravity(1);
            i.setPadding(0, iMax + a(rideAutoAcceptService, 12.0f), 0, 0);
            ScrollView scrollView = new ScrollView(rideAutoAcceptService);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout2 = new LinearLayout(rideAutoAcceptService);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(1);
            linearLayout2.setPadding(a(rideAutoAcceptService, 28.0f), a(rideAutoAcceptService, 8.0f), a(rideAutoAcceptService, 28.0f), a(rideAutoAcceptService, 12.0f));
            scrollView.addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2));
            i.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
            TextView textViewF = f(rideAutoAcceptService, "FASTCLICKER  •  SMART SETUP", 11.0f, a, true);
            textViewF.setLetterSpacing(0.22f);
            linearLayout2.addView(textViewF);
            int iMax2 = Math.max(a(rideAutoAcceptService, 96.0f), Math.min(a(rideAutoAcceptService, 190.0f), Math.round(i2 * 0.2f)));
            c60 c60Var = new c60(rideAutoAcceptService);
            f = c60Var;
            int iA = a(rideAutoAcceptService, 18.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iMax2, iMax2);
            layoutParams.topMargin = iA;
            layoutParams.bottomMargin = 0;
            linearLayout2.addView(c60Var, layoutParams);
            TextView textViewF2 = f(rideAutoAcceptService, "Setting things up for you", 24.0f, -1, true);
            textViewF2.setGravity(17);
            int iA2 = a(rideAutoAcceptService, 22.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = iA2;
            layoutParams2.bottomMargin = 0;
            linearLayout2.addView(textViewF2, layoutParams2);
            TextView textViewF3 = f(rideAutoAcceptService, "Getting ready…", 15.0f, Color.parseColor("#D7DCFF"), false);
            g = textViewF3;
            textViewF3.setGravity(17);
            TextView textView = g;
            int iA3 = a(rideAutoAcceptService, 8.0f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = iA3;
            layoutParams3.bottomMargin = 0;
            linearLayout2.addView(textView, layoutParams3);
            LinearLayout linearLayout3 = new LinearLayout(rideAutoAcceptService);
            j = linearLayout3;
            linearLayout3.setOrientation(1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor("#26FFFFFF"));
            gradientDrawable.setCornerRadius(a(rideAutoAcceptService, 22.0f));
            gradientDrawable.setStroke(a(rideAutoAcceptService, 1.0f), Color.parseColor("#44F5C451"));
            j.setBackground(gradientDrawable);
            j.setPadding(a(rideAutoAcceptService, 20.0f), a(rideAutoAcceptService, 14.0f), a(rideAutoAcceptService, 20.0f), a(rideAutoAcceptService, 14.0f));
            LinearLayout linearLayout4 = j;
            int iA4 = a(rideAutoAcceptService, 24.0f);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = iA4;
            layoutParams4.bottomMargin = 0;
            linearLayout2.addView(linearLayout4, layoutParams4);
            LinearLayout linearLayout5 = new LinearLayout(rideAutoAcceptService);
            linearLayout5.setOrientation(1);
            linearLayout5.setGravity(1);
            linearLayout5.setPadding(a(rideAutoAcceptService, 28.0f), a(rideAutoAcceptService, 10.0f), a(rideAutoAcceptService, 28.0f), iE + a(rideAutoAcceptService, 18.0f));
            TextView textViewF4 = f(rideAutoAcceptService, "Please don't touch the phone", 12.5f, Color.parseColor("#AAB2E8"), false);
            textViewF4.setGravity(17);
            linearLayout5.addView(textViewF4);
            TextView textViewF5 = f(rideAutoAcceptService, "Stop Smart Setup", 15.0f, -1, true);
            textViewF5.setGravity(17);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(Color.parseColor("#40FFFFFF"));
            gradientDrawable2.setCornerRadius(a(rideAutoAcceptService, 22.0f));
            gradientDrawable2.setStroke(a(rideAutoAcceptService, 1.0f), Color.parseColor("#B3FFFFFF"));
            textViewF5.setBackground(gradientDrawable2);
            textViewF5.setPadding(a(rideAutoAcceptService, 34.0f), a(rideAutoAcceptService, 13.0f), a(rideAutoAcceptService, 34.0f), a(rideAutoAcceptService, 13.0f));
            textViewF5.setMinHeight(a(rideAutoAcceptService, 48.0f));
            textViewF5.setOnClickListener(new lh(1, e50Var));
            int iA5 = a(rideAutoAcceptService, 10.0f);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams5.topMargin = iA5;
            layoutParams5.bottomMargin = 0;
            linearLayout5.addView(textViewF5, layoutParams5);
            i.addView(linearLayout5, new LinearLayout.LayoutParams(-1, -2));
            frameLayout.addView(i, new FrameLayout.LayoutParams(-1, -1));
            TextView textViewF6 = f(rideAutoAcceptService, "", 15.0f, -1, true);
            h = textViewF6;
            textViewF6.setGravity(17);
            GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#F2160F5C"), Color.parseColor("#F25A55FF")});
            gradientDrawable3.setCornerRadius(a(rideAutoAcceptService, 18.0f));
            gradientDrawable3.setStroke(a(rideAutoAcceptService, 1.0f), Color.parseColor("#88F5C451"));
            h.setBackground(gradientDrawable3);
            h.setPadding(a(rideAutoAcceptService, 18.0f), a(rideAutoAcceptService, 14.0f), a(rideAutoAcceptService, 18.0f), a(rideAutoAcceptService, 14.0f));
            h.setVisibility(8);
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams6.setMargins(a(rideAutoAcceptService, 14.0f), a(rideAutoAcceptService, 40.0f), a(rideAutoAcceptService, 14.0f), 0);
            frameLayout.addView(h, layoutParams6);
            WindowManager.LayoutParams layoutParams7 = new WindowManager.LayoutParams(-1, -1, 2032, 776, -3);
            e = layoutParams7;
            layoutParams7.gravity = 48;
            c = frameLayout;
            d.addView(frameLayout, layoutParams7);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            k = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(2600L);
            k.setRepeatCount(-1);
            k.setInterpolator(new LinearInterpolator());
            k.addUpdateListener(new b60());
            k.start();
        } catch (Throwable unused) {
            c = null;
        }
    }

    public static int e(RideAutoAcceptService rideAutoAcceptService, String str) {
        try {
            int identifier = rideAutoAcceptService.getResources().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                return rideAutoAcceptService.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static TextView f(Context context, String str, float f2, int i2, boolean z) {
        String str2;
        int i3;
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(f2);
        textView.setTextColor(i2);
        if (z) {
            str2 = "sans-serif-medium";
            i3 = 1;
        } else {
            str2 = "sans-serif";
            i3 = 0;
        }
        textView.setTypeface(Typeface.create(str2, i3));
        return textView;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    public static void g(String[] strArr, boolean[] zArr, int i2, String str) {
        String str2;
        int color;
        String str3;
        int color2;
        if (c == null) {
            return;
        }
        try {
            TextView textView = g;
            if (textView != null && str != null) {
                textView.setText(str);
            }
            Context context = c.getContext();
            j.removeAllViews();
            int i3 = 0;
            while (i3 < strArr.length) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setGravity(16);
                linearLayout.setPadding(0, a(context, 5.0f), 0, a(context, 5.0f));
                boolean z = zArr[i3];
                if (z) {
                    str2 = "✓";
                } else {
                    str2 = i3 == i2 ? "●" : "○";
                }
                if (z) {
                    color = b;
                } else {
                    color = i3 == i2 ? a : Color.parseColor("#7F86B8");
                }
                boolean z2 = true;
                TextView textViewF = f(context, str2, 15.0f, color, true);
                textViewF.setGravity(17);
                linearLayout.addView(textViewF, new LinearLayout.LayoutParams(a(context, 26.0f), -2));
                String str4 = strArr[i3];
                if (zArr[i3]) {
                    str3 = "#9BE8C8";
                } else {
                    if (i3 == i2) {
                        color2 = -1;
                    } else {
                        str3 = "#9AA2D6";
                    }
                    if (i3 == i2) {
                        z2 = false;
                    }
                    linearLayout.addView(f(context, str4, 14.5f, color2, z2));
                    j.addView(linearLayout);
                    i3++;
                }
                color2 = Color.parseColor(str3);
                if (i3 == i2) {
                    z2 = false;
                }
                linearLayout.addView(f(context, str4, 14.5f, color2, z2));
                j.addView(linearLayout);
                i3++;
            }
        } catch (Throwable unused) {
        }
    }
}
