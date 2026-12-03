package x;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class r50 {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final int b = Color.parseColor("#5A55FF");
    public static final int c = Color.parseColor("#F5C451");
    public static WindowManager d;
    public static LinearLayout e;
    public static TextView f;
    public static View g;
    public static q50 h;
    public static volatile boolean i;

    public static LinearLayout a(Context context, Runnable runnable) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(d(context, 14.0f), d(context, 8.0f), d(context, 8.0f), d(context, 8.0f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#F0141A33"), Color.parseColor("#F02A2470")});
        gradientDrawable.setCornerRadius(d(context, 26.0f));
        gradientDrawable.setStroke(d(context, 1.0f), Color.parseColor("#995A55FF"));
        linearLayout.setBackground(gradientDrawable);
        try {
            linearLayout.setElevation(d(context, 8.0f));
        } catch (Throwable unused) {
        }
        g = new View(context);
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{b, Color.parseColor("#7A3CFF"), Color.parseColor("#B04BFF")});
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(d(context, 1.0f), Color.parseColor("#99F5C451"));
        TextView textView = new TextView(context);
        textView.setText("⚕");
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setBackground(gradientDrawable2);
        g = textView;
        linearLayout.addView(textView, new LinearLayout.LayoutParams(d(context, 32.0f), d(context, 32.0f)));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(d(context, 10.0f), 0, d(context, 12.0f), 0);
        TextView textView2 = new TextView(context);
        textView2.setText("DOCTOR");
        textView2.setTextSize(9.5f);
        textView2.setLetterSpacing(0.16f);
        textView2.setTextColor(c);
        textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
        linearLayout2.addView(textView2);
        TextView textView3 = new TextView(context);
        f = textView3;
        textView3.setText("Starting");
        f.setTextSize(13.0f);
        f.setMaxWidth(d(context, 210.0f));
        f.setSingleLine(true);
        f.setTextColor(-1);
        f.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout2.addView(f);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-2, -2));
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(d(context, 15.0f));
        gradientDrawable3.setColor(Color.parseColor("#18B981"));
        view.setBackground(gradientDrawable3);
        frameLayout.addView(view, new FrameLayout.LayoutParams(d(context, 54.0f), d(context, 30.0f)));
        View view2 = new View(context);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(-1);
        view2.setBackground(gradientDrawable4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(d(context, 24.0f), d(context, 24.0f));
        layoutParams.leftMargin = d(context, 27.0f);
        layoutParams.topMargin = d(context, 3.0f);
        frameLayout.addView(view2, layoutParams);
        TextView textView4 = new TextView(context);
        textView4.setText("ON");
        textView4.setTextSize(9.5f);
        textView4.setTextColor(-1);
        textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView4.setGravity(17);
        frameLayout.addView(textView4, new FrameLayout.LayoutParams(d(context, 26.0f), d(context, 30.0f)));
        frameLayout.setOnClickListener(new p50(context, view, view2, textView4, runnable));
        linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(d(context, 54.0f), d(context, 30.0f)));
        return linearLayout;
    }

    public static void b() {
        if (!i || g == null) {
            return;
        }
        g.setAlpha((((float) Math.abs(Math.sin(((double) ((SystemClock.uptimeMillis() % 1200) / 1200.0f)) * 3.141592653589793d))) * 0.3f) + 0.7f);
        a.postDelayed(new xi(7), 50L);
    }

    public static void c() {
        WindowManager windowManager;
        WindowManager windowManager2;
        i = false;
        try {
            LinearLayout linearLayout = e;
            if (linearLayout != null && (windowManager2 = d) != null) {
                windowManager2.removeView(linearLayout);
            }
        } catch (Throwable unused) {
        }
        try {
            q50 q50Var = h;
            if (q50Var != null && (windowManager = d) != null) {
                windowManager.removeView(q50Var);
            }
        } catch (Throwable unused2) {
        }
        e = null;
        h = null;
        f = null;
        g = null;
    }

    public static int d(Context context, float f2) {
        return Math.round(f2 * context.getResources().getDisplayMetrics().density);
    }

    public static void e(int i2, int i3, boolean z) {
        if (!i || h == null) {
            return;
        }
        a.post(new o50(i2, i3, 0));
        if (z) {
            try {
                Thread.sleep(520L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(int i2, int i3) {
        if (!i || h == null) {
            return;
        }
        a.post(new o50(i2, i3, 1));
        try {
            Thread.sleep(520L);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        a.post(new xi(6));
    }
}
