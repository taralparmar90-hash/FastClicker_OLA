package x;

import android.accessibilityservice.AccessibilityService;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.fastclicker.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ml {
    public static ml B;
    public static volatile long D;
    public final AccessibilityService a;
    public final SharedPreferences b;
    public final WindowManager c;
    public final float d;
    public hl e;
    public WindowManager.LayoutParams f;
    public GradientDrawable g;
    public GradientDrawable h;
    public FrameLayout i;
    public TextView j;
    public TextView k;
    public LinearLayout l;
    public t90 m;
    public t90 n;
    public long s;
    public long t;
    public boolean u;
    public boolean v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final al f32x;
    public final bl y;
    public static final Handler A = new Handler(Looper.getMainLooper());
    public static volatile ll C = new ll(null, null, -1, -1, -1, 0, -1, 0);
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public final pc z = new pc(11, this);

    public ml(AccessibilityService accessibilityService, SharedPreferences sharedPreferences) {
        int i = 0;
        this.f32x = new al(i, this);
        this.y = new bl(this, i);
        this.a = accessibilityService;
        this.b = sharedPreferences;
        this.c = (WindowManager) accessibilityService.getSystemService("window");
        this.d = accessibilityService.getResources().getDisplayMetrics().density;
    }

    public static boolean g(int i) {
        if (i < 0) {
            return false;
        }
        ll llVar = C;
        return i == llVar.c || i == llVar.d || (i == llVar.e && SystemClock.uptimeMillis() < llVar.g) || (i == llVar.f && SystemClock.uptimeMillis() < llVar.h);
    }

    public static void h(SharedPreferences sharedPreferences) {
        if (sharedPreferences != null && sharedPreferences.getBoolean("floatBubbleOn", false) && sharedPreferences.getBoolean("autoAccept", false)) {
            D = SystemClock.elapsedRealtime();
            th0.k(sharedPreferences, "autoAccept", false);
        }
    }

    public static void o(SharedPreferences sharedPreferences, String str) {
        if (sharedPreferences == null || !sharedPreferences.getBoolean("floatBubbleOn", false)) {
            return;
        }
        A.post(new c4(sharedPreferences, 7, str));
    }

    public static WindowManager.LayoutParams s(int i, int i2, int i3) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2032, i3 | 16778024, -3);
        layoutParams.gravity = 51;
        if (Build.VERSION.SDK_INT >= 30) {
            layoutParams.setFitInsetsTypes(0);
        }
        return layoutParams;
    }

    public final void a(LinearLayout linearLayout, String str, String str2, double d, String str3) {
        TextView textViewE = e(th0.i("●  ", str2, d >= 0.0d ? String.format(Locale.US, " • %.1f km", Double.valueOf(d)) : ""), 11.0f, Color.parseColor(str), true);
        textViewE.setPadding(0, b(8.0f), 0, 0);
        linearLayout.addView(textViewE);
        String strTrim = str3 != null ? str3.trim() : "";
        if (strTrim.isEmpty()) {
            return;
        }
        TextView textViewE2 = e(strTrim, 11.0f, Color.parseColor("#D7DCFF"), false);
        textViewE2.setMaxLines(2);
        textViewE2.setEllipsize(TextUtils.TruncateAt.END);
        textViewE2.setPadding(b(13.0f), b(3.0f), 0, 0);
        linearLayout.addView(textViewE2);
    }

    public final int b(float f) {
        return Math.round(f * this.d);
    }

    public final void c() {
        int color;
        String str;
        JSONObject jSONObject;
        if (this.l == null) {
            return;
        }
        Handler handler = A;
        bl blVar = this.y;
        handler.removeCallbacks(blVar);
        handler.postDelayed(blVar, 9000L);
        this.l.removeAllViews();
        SharedPreferences sharedPreferences = this.b;
        final int i = 0;
        boolean z = sharedPreferences.getBoolean("autoAccept", false);
        AccessibilityService accessibilityService = this.a;
        View view = new View(accessibilityService);
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{Color.parseColor("#00F5C451"), Color.parseColor("#FFF5C451"), Color.parseColor("#00F5C451")}));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, b(2.0f));
        layoutParams.bottomMargin = b(9.0f);
        this.l.addView(view, layoutParams);
        LinearLayout linearLayout = new LinearLayout(accessibilityService);
        linearLayout.setGravity(16);
        linearLayout.addView(e(this.v ? "●  Starting…" : z ? "●  Searching rides" : "●  Paused", 13.0f, Color.parseColor(z ? "#5CF2B0" : "#FFC86B"), true), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewE = e("✕", 14.0f, Color.parseColor("#9AA3D6"), true);
        textViewE.setPadding(b(10.0f), b(2.0f), b(2.0f), b(4.0f));
        textViewE.setOnClickListener(new View.OnClickListener(this) { // from class: x.dl
            public final /* synthetic */ ml g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                ml mlVar = this.g;
                switch (i2) {
                    case 0:
                        mlVar.d();
                        break;
                    default:
                        boolean z2 = mlVar.b.getBoolean("autoAccept", false);
                        SharedPreferences sharedPreferences2 = mlVar.b;
                        if (z2) {
                            sharedPreferences2.edit().putBoolean("autoAccept", false).apply();
                            mlVar.p();
                            break;
                        } else if (!mlVar.v) {
                            if (!mlVar.j()) {
                                mlVar.v = true;
                                if (mlVar.l != null) {
                                    mlVar.c();
                                }
                                new Thread(new bl(mlVar, 2), "fc-bubble-play").start();
                            } else {
                                sharedPreferences2.edit().putBoolean("autoAccept", true).apply();
                                mlVar.d();
                                mlVar.p();
                            }
                            break;
                        }
                        break;
                }
            }
        });
        linearLayout.addView(textViewE);
        this.l.addView(linearLayout);
        TextView textViewE2 = e(this.v ? "Please wait…" : z ? "Turn OFF" : "Turn ON", 15.0f, -1, true);
        textViewE2.setGravity(17);
        if (z) {
            color = Color.parseColor("#F59E0B");
            str = "#EA6A12";
        } else {
            color = Color.parseColor("#10B981");
            str = "#059669";
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{color, Color.parseColor(str)});
        gradientDrawable.setCornerRadius(b(14.0f));
        textViewE2.setBackground(gradientDrawable);
        textViewE2.setAlpha(this.v ? 0.6f : 1.0f);
        final int i2 = 1;
        textViewE2.setOnClickListener(new View.OnClickListener(this) { // from class: x.dl
            public final /* synthetic */ ml g;

            {
                this.g = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                ml mlVar = this.g;
                switch (i3) {
                    case 0:
                        mlVar.d();
                        break;
                    default:
                        boolean z2 = mlVar.b.getBoolean("autoAccept", false);
                        SharedPreferences sharedPreferences2 = mlVar.b;
                        if (z2) {
                            sharedPreferences2.edit().putBoolean("autoAccept", false).apply();
                            mlVar.p();
                            break;
                        } else if (!mlVar.v) {
                            if (!mlVar.j()) {
                                mlVar.v = true;
                                if (mlVar.l != null) {
                                    mlVar.c();
                                }
                                new Thread(new bl(mlVar, 2), "fc-bubble-play").start();
                            } else {
                                sharedPreferences2.edit().putBoolean("autoAccept", true).apply();
                                mlVar.d();
                                mlVar.p();
                            }
                            break;
                        }
                        break;
                }
            }
        });
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, b(44.0f));
        layoutParams2.topMargin = b(10.0f);
        this.l.addView(textViewE2, layoutParams2);
        TextView textViewE3 = e("LAST ACCEPTED RIDE", 9.5f, Color.parseColor("#F5C451"), true);
        textViewE3.setLetterSpacing(0.14f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = b(12.0f);
        this.l.addView(textViewE3, layoutParams3);
        LinearLayout linearLayout2 = new LinearLayout(accessibilityService);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(b(10.0f), b(9.0f), b(10.0f), b(9.0f));
        linearLayout2.setBackground(m(13.0f, Color.parseColor("#14FFFFFF"), Color.parseColor("#22FFFFFF")));
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = b(6.0f);
        this.l.addView(linearLayout2, layoutParams4);
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("rideHistoryJson", "[]"));
            jSONObject = null;
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && "accepted".equals(jSONObjectOptJSONObject.optString("status")) && (jSONObject == null || jSONObjectOptJSONObject.optLong("time", 0L) > jSONObject.optLong("time", 0L))) {
                    jSONObject = jSONObjectOptJSONObject;
                }
            }
        } catch (Throwable unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            linearLayout2.addView(e("No accepted ride yet", 12.0f, Color.parseColor("#AEB6E6"), false));
            return;
        }
        LinearLayout linearLayout3 = new LinearLayout(accessibilityService);
        linearLayout3.setGravity(16);
        LinearLayout linearLayout4 = new LinearLayout(accessibilityService);
        linearLayout4.setOrientation(1);
        linearLayout4.addView(e(jSONObject.optString("app", "Ride") + "  ✓ Accepted", 12.5f, -1, true));
        TextView textViewE4 = e(new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(new Date(jSONObject.optLong("time", 0L))), 10.0f, Color.parseColor("#9AA3D6"), false);
        textViewE4.setPadding(0, b(3.0f), 0, 0);
        linearLayout4.addView(textViewE4);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        String strV = va0.V(jSONObject.optDouble("fare", -1.0d));
        linearLayout3.addView(e("--".equals(strV) ? "₹ --" : th0.q("₹", strV), 18.0f, Color.parseColor("#5CF2B0"), true));
        linearLayout2.addView(linearLayout3);
        a(linearLayout2, "#34D399", "Pickup", jSONObject.optDouble("pickupKm", -1.0d), jSONObject.optString("pickupAddr", ""));
        a(linearLayout2, "#F87171", "Drop", jSONObject.optDouble("dropKm", -1.0d), jSONObject.optString("dropAddr", ""));
    }

    public final void d() {
        A.removeCallbacks(this.y);
        LinearLayout linearLayout = this.l;
        this.l = null;
        if (linearLayout != null) {
            try {
                this.c.removeViewImmediate(linearLayout);
            } catch (RuntimeException unused) {
            }
        }
        this.n = null;
        int i = this.p;
        if (i >= 0) {
            this.r = i;
            this.t = SystemClock.uptimeMillis() + 750;
        }
        this.p = -1;
        i();
    }

    public final TextView e(String str, float f, int i, boolean z) {
        TextView textView = new TextView(this.a);
        textView.setText(str);
        textView.setTextSize(f);
        textView.setTextColor(i);
        textView.setIncludeFontPadding(false);
        textView.setTypeface(Typeface.create(z ? "sans-serif-medium" : "sans-serif", z ? 1 : 0));
        return textView;
    }

    public final void f() {
        hl hlVar = this.e;
        if (hlVar == null) {
            return;
        }
        try {
            this.c.updateViewLayout(hlVar, this.f);
            WindowManager.LayoutParams layoutParams = this.f;
            int i = layoutParams.x;
            int i2 = layoutParams.y;
            this.m = new t90(i, i2, layoutParams.width + i, layoutParams.height + i2);
            i();
        } catch (RuntimeException unused) {
        }
    }

    public final void i() {
        ml mlVar = B;
        if (mlVar == this || mlVar == null) {
            C = new ll(this.m, this.n, this.o, this.p, this.q, this.s, this.r, this.t);
        }
    }

    public final boolean j() {
        SharedPreferences sharedPreferences = this.b;
        try {
            return (o6.E(sharedPreferences) || va0.i == null || !oo0.c1(this.a, sharedPreferences)) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void k(View view, boolean z) {
        if (view.getWidth() > 0 && view.getHeight() > 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            t90 t90Var = new t90(i, i2, view.getWidth() + i, view.getHeight() + i2);
            if (z) {
                this.n = t90Var;
            } else {
                this.m = t90Var;
            }
        }
        i();
    }

    public final void l() {
        A.removeCallbacks(this.z);
        d();
        hl hlVar = this.e;
        if (hlVar != null) {
            try {
                this.c.removeViewImmediate(hlVar);
            } catch (RuntimeException unused) {
            }
            this.e = null;
        }
        this.m = null;
        int i = this.o;
        if (i >= 0) {
            this.q = i;
            this.s = SystemClock.uptimeMillis() + 750;
        }
        this.o = -1;
        i();
        this.v = false;
        this.w = false;
    }

    public final GradientDrawable m(float f, int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(b(f));
        if (i2 != 0) {
            gradientDrawable.setStroke(b(1.0f), i2);
        }
        return gradientDrawable;
    }

    public final void n() {
        int iB;
        if (this.e == null) {
            return;
        }
        d();
        LinearLayout linearLayout = new LinearLayout(this.a);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(b(12.0f), b(12.0f), b(12.0f), b(12.0f));
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{Color.parseColor("#F51B1F4A"), Color.parseColor("#F50B0E2A")});
        gradientDrawable.setCornerRadius(b(20.0f));
        gradientDrawable.setStroke(b(1.0f), Color.parseColor("#668D88FF"));
        linearLayout.setBackground(gradientDrawable);
        linearLayout.setImportantForAccessibility(4);
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: x.fl
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                ml mlVar = this.f;
                mlVar.getClass();
                if (motionEvent.getActionMasked() != 4) {
                    return false;
                }
                mlVar.d();
                return false;
            }
        });
        linearLayout.setClipToOutline(true);
        this.l = linearLayout;
        c();
        Rect rectQ = q();
        int iMin = Math.min(b(252.0f), Math.max(1, rectQ.width()));
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int iMin2 = Math.min(linearLayout.getMeasuredHeight(), Math.max(1, rectQ.height()));
        WindowManager.LayoutParams layoutParamsS = s(iMin, iMin2, 262144);
        boolean z = this.u;
        WindowManager.LayoutParams layoutParams = this.f;
        if (z) {
            iB = (layoutParams.x - iMin) - b(6.0f);
        } else {
            iB = b(6.0f) + layoutParams.x + layoutParams.width;
        }
        layoutParamsS.x = o6.h(iB, rectQ.left, rectQ.right, iMin);
        layoutParamsS.y = o6.h(this.f.y - b(20.0f), rectQ.top, rectQ.bottom, iMin2);
        try {
            this.c.addView(linearLayout, layoutParamsS);
            int i = layoutParamsS.x;
            int i2 = layoutParamsS.y;
            this.n = new t90(i, i2, iMin + i, iMin2 + i2);
            i();
            linearLayout.post(new c4(this, 10, linearLayout));
            float fB = z ? b(14.0f) : -b(14.0f);
            linearLayout.setAlpha(0.0f);
            linearLayout.setScaleX(0.94f);
            linearLayout.setScaleY(0.94f);
            linearLayout.setTranslationX(fB);
            Choreographer.getInstance().postFrameCallback(new jl(0.94f, linearLayout, fB));
        } catch (RuntimeException unused) {
            this.l = null;
        }
    }

    public final void p() {
        if (B != this) {
            return;
        }
        SharedPreferences sharedPreferences = this.b;
        int i = 0;
        if (!sharedPreferences.getBoolean("floatBubbleOn", false) || !sharedPreferences.getBoolean("loggedIn", false)) {
            l();
            return;
        }
        if (this.e == null) {
            int iB = b(58.0f);
            AccessibilityService accessibilityService = this.a;
            hl hlVar = new hl(this, accessibilityService);
            hlVar.setImportantForAccessibility(4);
            View view = new View(accessibilityService);
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.h = gradientDrawable;
            gradientDrawable.setShape(1);
            this.h.setGradientType(1);
            this.h.setGradientRadius(iB / 2.0f);
            view.setBackground(this.h);
            hlVar.addView(view, new FrameLayout.LayoutParams(iB, iB, 17));
            this.i = new FrameLayout(accessibilityService);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            this.g = gradientDrawable2;
            gradientDrawable2.setShape(1);
            this.i.setBackground(this.g);
            ImageView imageView = new ImageView(accessibilityService);
            try {
                imageView.setImageDrawable(accessibilityService.getPackageManager().getApplicationIcon(accessibilityService.getPackageName()));
            } catch (Throwable unused) {
                imageView.setImageResource(R.mipmap.ic_launcher);
            }
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setClipToOutline(true);
            imageView.setOutlineProvider(new il(i, this));
            this.i.addView(imageView, new FrameLayout.LayoutParams(b(28.0f), b(28.0f), 17));
            hlVar.addView(this.i, new FrameLayout.LayoutParams(b(34.0f), b(34.0f), 17));
            TextView textViewE = e("", 9.0f, -1, true);
            textViewE.setTextSize(1, 9.0f);
            textViewE.setGravity(17);
            textViewE.setSingleLine(true);
            this.k = textViewE;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(b(56.0f), b(14.0f), 49);
            layoutParams.topMargin = b(1.0f);
            hlVar.addView(this.k, layoutParams);
            TextView textViewE2 = e("", 10.0f, -1, true);
            textViewE2.setTextSize(1, 10.0f);
            textViewE2.setGravity(17);
            textViewE2.setSingleLine(true);
            this.j = textViewE2;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(b(37.0f), b(16.0f), 81);
            layoutParams2.bottomMargin = b(1.0f);
            hlVar.addView(this.j, layoutParams2);
            this.f = s(iB, iB, 0);
            Rect rectQ = q();
            int i2 = sharedPreferences.getInt("floatBubbleX", rectQ.left);
            int i3 = rectQ.left;
            int iMax = Math.max(i3, rectQ.right - iB);
            if (((long) i2) * 2 > ((long) i3) + ((long) iMax)) {
                i3 = iMax;
            }
            boolean z = sharedPreferences.getBoolean("floatBubbleDockRight", i3 != rectQ.left);
            this.u = z;
            this.f.x = z ? Math.max(rectQ.left, rectQ.right - iB) : rectQ.left;
            this.f.y = o6.h(sharedPreferences.getInt("floatBubbleY", Math.round(rectQ.height() * 0.28f) + rectQ.top), rectQ.top, rectQ.bottom, iB);
            hlVar.setOnTouchListener(new kl(this));
            try {
                this.c.addView(hlVar, this.f);
                this.e = hlVar;
                WindowManager.LayoutParams layoutParams3 = this.f;
                int i4 = layoutParams3.x;
                int i5 = layoutParams3.y;
                this.m = new t90(i4, i5, i4 + iB, iB + i5);
                i();
                hlVar.post(new c4(this, 9, hlVar));
                hlVar.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: x.el
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                        ml mlVar = this.a;
                        if (mlVar.e == view2) {
                            mlVar.k(view2, false);
                        }
                    }
                });
                hlVar.setAlpha(0.0f);
                hlVar.setScaleX(0.6f);
                hlVar.setScaleY(0.6f);
                hlVar.setTranslationX(0.0f);
                Choreographer.getInstance().postFrameCallback(new jl(0.6f, hlVar, 0.0f));
                Handler handler = A;
                pc pcVar = this.z;
                handler.removeCallbacks(pcVar);
                handler.post(pcVar);
            } catch (RuntimeException e) {
                e.getMessage();
            }
        }
        if (this.e == null) {
            return;
        }
        boolean z2 = sharedPreferences.getBoolean("autoAccept", false);
        if (z2) {
            this.w = false;
        }
        GradientDrawable gradientDrawable3 = this.g;
        int[] iArr = new int[2];
        iArr[0] = Color.parseColor(z2 ? "#22E39A" : "#FFC247");
        iArr[1] = Color.parseColor(z2 ? "#0A9E68" : "#F07F13");
        gradientDrawable3.setColors(iArr);
        this.g.setOrientation(GradientDrawable.Orientation.TL_BR);
        this.g.setStroke(b(1.0f), Color.parseColor("#E6FFFFFF"));
        GradientDrawable gradientDrawable4 = this.h;
        int[] iArr2 = new int[3];
        iArr2[0] = Color.parseColor(z2 ? "#AA22E39A" : "#AAFFA724");
        iArr2[1] = Color.parseColor(z2 ? "#5522E39A" : "#55FFA724");
        iArr2[2] = 0;
        gradientDrawable4.setColors(iArr2);
        this.j.setBackground(m(8.0f, Color.parseColor(z2 ? "#086843" : "#8C3E08"), -1));
        this.j.setText(z2 ? "ON" : "OFF");
        this.k.setBackground(m(7.0f, Color.parseColor(this.w ? "#0B513D" : "#211A50"), Color.parseColor(this.w ? "#94FFD0" : "#CFC5FF")));
        this.k.setText(this.w ? "ACCEPTED" : "RIDE");
        if (this.l != null) {
            c();
        }
    }

    public final Rect q() {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                WindowMetrics currentWindowMetrics = this.c.getCurrentWindowMetrics();
                Rect rect = new Rect(currentWindowMetrics.getBounds());
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                rect.set(rect.left + insetsIgnoringVisibility.left, rect.top + insetsIgnoringVisibility.top, rect.right - insetsIgnoringVisibility.right, rect.bottom - insetsIgnoringVisibility.bottom);
                if (!rect.isEmpty()) {
                    return rect;
                }
            } catch (RuntimeException unused) {
            }
        }
        Rect rect2 = new Rect();
        hl hlVar = this.e;
        if (hlVar != null) {
            hlVar.getWindowVisibleDisplayFrame(rect2);
        }
        if (!rect2.isEmpty()) {
            return rect2;
        }
        int iB = b(24.0f);
        AccessibilityService accessibilityService = this.a;
        return new Rect(0, iB, accessibilityService.getResources().getDisplayMetrics().widthPixels, accessibilityService.getResources().getDisplayMetrics().heightPixels);
    }

    public final void r(ViewGroup viewGroup, boolean z) {
        AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo;
        if (B == this) {
            if (viewGroup == (z ? this.l : this.e) && viewGroup.isAttachedToWindow() && (accessibilityNodeInfoCreateAccessibilityNodeInfo = viewGroup.createAccessibilityNodeInfo()) != null) {
                try {
                    if (z) {
                        this.p = accessibilityNodeInfoCreateAccessibilityNodeInfo.getWindowId();
                    } else {
                        this.o = accessibilityNodeInfoCreateAccessibilityNodeInfo.getWindowId();
                    }
                    k(viewGroup, z);
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
                } catch (Throwable th) {
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
                    throw th;
                }
            }
        }
    }
}
