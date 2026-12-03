package x;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class k30 {
    public static final int[] g = {Color.rgb(20, 220, 125), Color.rgb(0, 190, 255), Color.rgb(150, 90, 255), Color.rgb(255, 185, 35)};
    public final AccessibilityService a;
    public WindowManager c;
    public View d;
    public int e;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final pc f = new pc(12, this);

    public k30(AccessibilityService accessibilityService) {
        this.a = accessibilityService;
    }

    public final void a() {
        WindowManager windowManager;
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        Handler handler = this.b;
        if (looperMyLooper != mainLooper) {
            handler.post(new j30(this, 0));
            return;
        }
        handler.removeCallbacks(this.f);
        View view = this.d;
        this.d = null;
        if (view == null || (windowManager = this.c) == null) {
            return;
        }
        try {
            windowManager.removeViewImmediate(view);
        } catch (RuntimeException unused) {
        }
    }

    public final void b() {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        Handler handler = this.b;
        if (looperMyLooper != mainLooper) {
            handler.post(new j30(this, 1));
            return;
        }
        if (this.d != null) {
            return;
        }
        AccessibilityService accessibilityService = this.a;
        WindowManager windowManager = (WindowManager) accessibilityService.getSystemService("window");
        this.c = windowManager;
        if (windowManager == null) {
            return;
        }
        int iMax = Math.max(8, Math.round(accessibilityService.getResources().getDisplayMetrics().density * 9.0f));
        View view = new View(accessibilityService);
        view.setImportantForAccessibility(2);
        view.setContentDescription(null);
        int i = g[0];
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(1, Color.argb(180, 255, 255, 255));
        view.setBackground(gradientDrawable);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iMax, iMax, 2032, 536, -3);
        layoutParams.gravity = 8388661;
        layoutParams.x = Math.round(accessibilityService.getResources().getDisplayMetrics().density * 10.0f);
        layoutParams.y = Math.round(accessibilityService.getResources().getDisplayMetrics().density * 72.0f);
        layoutParams.alpha = 0.92f;
        try {
            this.c.addView(view, layoutParams);
            this.d = view;
            this.e = 0;
            handler.postDelayed(this.f, 1600L);
        } catch (RuntimeException unused) {
            this.d = null;
        }
    }
}
