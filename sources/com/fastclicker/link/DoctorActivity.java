package com.fastclicker.link;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.fastclicker.R;
import java.util.ArrayList;
import x.fh;
import x.gh;
import x.l50;
import x.n50;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public final class DoctorActivity extends Activity {
    public static final int n = Color.parseColor("#5A55FF");
    public static final int o = Color.parseColor("#18B981");
    public static final int p = Color.parseColor("#F59E0B");
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public LinearLayout l;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final fh g = new fh(0, this);
    public String m = "";

    public final GradientDrawable a(float f, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(b(f));
        if (i2 != 0) {
            gradientDrawable.setStroke(b(1.0f), i2);
        }
        return gradientDrawable;
    }

    public final int b(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    public final void c() {
        TextView textView;
        int iQ;
        if (this.l == null) {
            return;
        }
        ArrayList<l50> arrayListH = n50.h(this);
        StringBuilder sb = new StringBuilder(n50.b ? "W|" + n50.d : "I");
        for (l50 l50Var : arrayListH) {
            sb.append('|');
            sb.append(l50Var.a);
            sb.append(l50Var.d ? '+' : '-');
            sb.append(l50Var.d ? l50Var.b : l50Var.c);
        }
        if (sb.toString().equals(this.m)) {
            return;
        }
        this.m = sb.toString();
        this.l.removeAllViews();
        int i = 0;
        for (l50 l50Var2 : arrayListH) {
            if (!l50Var2.d) {
                i++;
            }
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setGravity(16);
            linearLayout.setPadding(0, b(12.0f), 0, b(12.0f));
            TextView textViewD = d(l50Var2.d ? "✓" : "!", 15.0f, -1, true);
            textViewD.setGravity(17);
            textViewD.setBackground(a(14.0f, l50Var2.d ? o : p, 0));
            linearLayout.addView(textViewD, new LinearLayout.LayoutParams(b(28.0f), b(28.0f)));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout2.setOrientation(1);
            linearLayout2.setPadding(b(14.0f), 0, 0, 0);
            linearLayout2.addView(d(l50Var2.a, 15.0f, getColor(R.color.colorOnSurface), true));
            boolean z = l50Var2.d;
            linearLayout2.addView(d(z ? l50Var2.b : l50Var2.c, 12.5f, z ? getColor(R.color.colorOnSurfaceMuted) : yn0.Q(this, "#F7C873", "#B45309"), false));
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            this.l.addView(linearLayout);
        }
        boolean z2 = n50.b;
        this.k.setVisibility(z2 ? 0 : 8);
        if (z2) {
            this.h.setText("Fixing…");
            String str = n50.d;
            this.i.setText(str.isEmpty() ? "Please don't touch the phone for a few seconds." : str.concat("…  Please don't touch the phone."));
            this.j.setText("Working…");
            textView = this.j;
            iQ = yn0.Q(this, "#2A315C", "#6B66E8");
        } else {
            TextView textView2 = this.h;
            if (i == 0) {
                textView2.setText("All good");
                this.i.setText("FastClicker has everything it needs.");
                this.j.setText("Check everything again");
                textView = this.j;
                iQ = o;
            } else {
                textView2.setText(i == 1 ? "1 thing needs a fix" : i + " things need a fix");
                this.i.setText("Tap once. Doctor puts it right for you.");
                this.j.setText("Fix it for me");
                textView = this.j;
                iQ = n;
            }
        }
        textView.setBackground(a(16.0f, iQ, 0));
    }

    public final TextView d(String str, float f, int i, boolean z) {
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
        linearLayout.setPadding(b(16.0f), b(14.0f), b(16.0f), b(28.0f));
        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        TextView textViewD = d("←", 22.0f, getColor(R.color.colorOnSurface), true);
        textViewD.setPadding(b(4.0f), b(6.0f), b(14.0f), b(6.0f));
        textViewD.setContentDescription("Back");
        textViewD.setOnClickListener(new gh(this, 0));
        linearLayout.addView(textViewD);
        TextView textViewD2 = d("Doctor", 26.0f, getColor(R.color.colorOnSurface), true);
        this.h = textViewD2;
        textViewD2.setPadding(b(4.0f), b(10.0f), 0, 0);
        linearLayout.addView(this.h);
        TextView textViewD3 = d("", 14.0f, getColor(R.color.colorOnSurfaceMuted), false);
        this.i = textViewD3;
        textViewD3.setPadding(b(4.0f), b(6.0f), b(4.0f), b(18.0f));
        linearLayout.addView(this.i);
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.l = linearLayout2;
        linearLayout2.setOrientation(1);
        this.l.setBackground(a(18.0f, getColor(R.color.colorSurface), getColor(R.color.colorCardBorder)));
        this.l.setPadding(b(16.0f), b(8.0f), b(16.0f), b(8.0f));
        linearLayout.addView(this.l);
        TextView textViewD4 = d("", 16.0f, -1, true);
        this.j = textViewD4;
        textViewD4.setGravity(17);
        this.j.setPadding(b(16.0f), b(16.0f), b(16.0f), b(16.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = b(22.0f);
        linearLayout.addView(this.j, layoutParams);
        this.j.setOnClickListener(new gh(this, 1));
        TextView textViewD5 = d("Stop", 15.0f, yn0.Q(this, "#F7C873", "#B45309"), true);
        this.k = textViewD5;
        textViewD5.setGravity(17);
        this.k.setPadding(b(16.0f), b(14.0f), b(16.0f), b(14.0f));
        this.k.setBackground(a(16.0f, getColor(R.color.colorSurface), Color.parseColor("#F59E0B")));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = b(12.0f);
        linearLayout.addView(this.k, layoutParams2);
        this.k.setVisibility(8);
        this.k.setOnClickListener(new gh(this, 2));
        TextView textViewD6 = d("Doctor only changes FastClicker's own permissions. Nothing else on your phone is touched.", 12.0f, getColor(R.color.colorOnSurfaceMuted), false);
        textViewD6.setGravity(17);
        textViewD6.setPadding(b(8.0f), b(18.0f), b(8.0f), 0);
        linearLayout.addView(textViewD6);
        setContentView(scrollView);
        c();
    }

    @Override // android.app.Activity
    public final void onPause() {
        this.f.removeCallbacks(this.g);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f.post(this.g);
    }
}
