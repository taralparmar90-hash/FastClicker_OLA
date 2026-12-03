package x;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class nh {
    public static final int v = Color.parseColor("#18B981");
    public static final int w = Color.parseColor("#F59E0B");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f34x = Color.parseColor("#5A55FF");
    public static final int y = Color.parseColor("#F5C451");
    public final Activity a;
    public final View b;
    public FrameLayout d;
    public View e;
    public TextView f;
    public boolean i;
    public boolean j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public View p;
    public LinearLayout q;
    public TextView r;
    public View s;
    public View t;
    public TextView u;
    public final Handler c = new Handler(Looper.getMainLooper());
    public volatile boolean g = true;
    public int h = -1;

    public nh(Activity activity, LinearLayout linearLayout) {
        this.a = activity;
        this.b = linearLayout;
    }

    public static void a(nh nhVar, ViewGroup viewGroup) {
        if (!nhVar.i || nhVar.a.isFinishing() || nhVar.a.isDestroyed()) {
            return;
        }
        View view = nhVar.b;
        int i = 0;
        int i2 = 1;
        boolean z = view != null && view.getVisibility() == 0;
        nhVar.d.setVisibility(z ? 0 : 8);
        if (!z && nhVar.q != null) {
            nhVar.e(viewGroup);
        }
        if (z) {
            if (n50.b) {
                i = 2;
            } else if (!nhVar.g) {
                i = 1;
            }
            if (i != nhVar.h) {
                nhVar.g(i);
            }
            if (i != 0) {
                float fUptimeMillis = (SystemClock.uptimeMillis() % 1500) / 1500.0f;
                float f = (0.45f * fUptimeMillis) + 1.0f;
                nhVar.e.setScaleX(f);
                nhVar.e.setScaleY(f);
                nhVar.e.setAlpha((1.0f - fUptimeMillis) * 0.65f);
            } else {
                nhVar.e.setAlpha(0.0f);
            }
            if (nhVar.q != null) {
                nhVar.h();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - nhVar.o > 8000 && !n50.b) {
                nhVar.o = jElapsedRealtime;
                new Thread(new fh(i2, nhVar), "doctor-bubble").start();
            }
        }
        nhVar.c.postDelayed(new ih(nhVar, viewGroup, 1), 60L);
    }

    public static void b(Activity activity, LinearLayout linearLayout) {
        try {
            if (oo0.e1(activity)) {
                return;
            }
            new nh(activity, linearLayout).c();
        } catch (Throwable unused) {
        }
    }

    public final void c() {
        Activity activity = this.a;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        if (viewGroup == null) {
            return;
        }
        int iF = f(58.0f);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        frameLayout.setClipChildren(false);
        this.d.setClipToPadding(false);
        this.e = new View(activity);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke(f(2.0f), y);
        gradientDrawable.setColor(0);
        this.e.setBackground(gradientDrawable);
        this.d.addView(this.e, new FrameLayout.LayoutParams(iF, iF));
        TextView textView = new TextView(activity);
        textView.setText("⚕");
        textView.setTextSize(25.0f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setTypeface(Typeface.create("sans-serif", 1));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{f34x, Color.parseColor("#7A3CFF"), Color.parseColor("#B04BFF")});
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(f(1.5f), Color.parseColor("#99F5C451"));
        textView.setBackground(gradientDrawable2);
        try {
            textView.setElevation(f(10.0f));
        } catch (Throwable unused) {
        }
        this.d.addView(textView, new FrameLayout.LayoutParams(iF, iF));
        TextView textView2 = new TextView(activity);
        this.f = textView2;
        textView2.setTextSize(9.5f);
        this.f.setTextColor(-1);
        this.f.setGravity(17);
        this.f.setTypeface(Typeface.create("sans-serif-medium", 1));
        try {
            this.f.setElevation(f(12.0f));
        } catch (Throwable unused2) {
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(f(19.0f), f(19.0f));
        layoutParams.gravity = 8388661;
        this.d.addView(this.f, layoutParams);
        g(0);
        viewGroup.addView(this.d, new FrameLayout.LayoutParams(iF, iF));
        this.d.setVisibility(8);
        this.d.setOnTouchListener(new hh(this, viewGroup));
        viewGroup.post(new ih(this, viewGroup, 0));
    }

    public final float d(ViewGroup viewGroup, float f) {
        return Math.max(f(70.0f), Math.min(f, (viewGroup.getHeight() - this.d.getLayoutParams().height) - f(96.0f)));
    }

    public final void e(ViewGroup viewGroup) {
        LinearLayout linearLayout = this.q;
        if (linearLayout != null) {
            viewGroup.removeView(linearLayout);
        }
        View view = this.p;
        if (view != null) {
            viewGroup.removeView(view);
        }
        this.q = null;
        this.p = null;
    }

    public final int f(float f) {
        return Math.round(f * this.a.getResources().getDisplayMetrics().density);
    }

    public final void g(int i) {
        int i2;
        String str;
        this.h = i;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (i == 0) {
            i2 = v;
        } else {
            i2 = i == 1 ? w : f34x;
        }
        gradientDrawable.setColor(i2);
        gradientDrawable.setStroke(f(1.5f), Color.parseColor("#141A33"));
        this.f.setBackground(gradientDrawable);
        TextView textView = this.f;
        if (i == 0) {
            str = "✓";
        } else {
            str = i == 1 ? "!" : "…";
        }
        textView.setText(str);
    }

    public final void h() {
        String strConcat;
        if (this.q == null) {
            return;
        }
        boolean z = n50.b;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f(14.0f));
        gradientDrawable.setColor(z ? v : yn0.Q(this.a, "#2B2F63", "#C4C9E8"));
        this.s.setBackground(gradientDrawable);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.t.getLayoutParams();
        layoutParams.leftMargin = z ? f(25.0f) : f(3.0f);
        this.t.setLayoutParams(layoutParams);
        this.u.setText(z ? "ON" : "");
        this.u.setTextColor(-1);
        this.u.setGravity(17);
        ((FrameLayout.LayoutParams) this.u.getLayoutParams()).leftMargin = f(3.0f);
        String str = n50.d;
        TextView textView = this.r;
        if (z) {
            strConcat = str.isEmpty() ? "Working… switch off to stop" : str.concat("…  switch off to stop");
        } else {
            strConcat = this.g ? "Everything is fine. Switch on to check again" : "Something needs a fix. Switch on and Doctor does it";
        }
        textView.setText(strConcat);
    }

    public final TextView i(String str, float f, int i, boolean z) {
        String str2;
        int i2;
        TextView textView = new TextView(this.a);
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
}
