package x;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.DataOutputStream;
import java.io.File;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class pc implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pc(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() {
        k1 k1Var;
        int i = 0;
        switch (this.f) {
            case 0:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case 1:
                ph phVar = (ph) this.g;
                phVar.a(true);
                phVar.invalidateSelf();
                return;
            case 2:
                bi biVar = (bi) this.g;
                biVar.q = null;
                biVar.drawableStateChanged();
                return;
            case LinkWire.F_EXIT /* 3 */:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.g;
                if (searchView$SearchAutoComplete.k) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.k = false;
                    return;
                }
                return;
            case LinkWire.F_ERROR /* 4 */:
                ActionMenuView actionMenuView = ((Toolbar) this.g).f;
                if (actionMenuView == null || (k1Var = actionMenuView.y) == null) {
                    return;
                }
                k1Var.o();
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                mu muVar = (mu) this.g;
                if (muVar.t) {
                    if (muVar.r) {
                        muVar.r = false;
                        u7 u7Var = muVar.f;
                        u7Var.getClass();
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        u7Var.e = jCurrentAnimationTimeMillis;
                        u7Var.g = -1L;
                        u7Var.f = jCurrentAnimationTimeMillis;
                        u7Var.h = 0.5f;
                    }
                    u7 u7Var2 = muVar.f;
                    if ((u7Var2.g > 0 && AnimationUtils.currentAnimationTimeMillis() > u7Var2.g + ((long) u7Var2.i)) || !muVar.f()) {
                        muVar.t = false;
                        return;
                    }
                    if (muVar.s) {
                        muVar.s = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        muVar.h.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (u7Var2.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = u7Var2.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - u7Var2.f;
                    u7Var2.f = jCurrentAnimationTimeMillis2;
                    muVar.v.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * u7Var2.d));
                    View view = muVar.h;
                    WeakHashMap weakHashMap = lp0.a;
                    view.postOnAnimation(this);
                    return;
                }
                return;
            case LinkWire.F_DESTROY /* 6 */:
                ((op0) this.g).m(0);
                return;
            case 7:
                bg bgVar = (bg) this.g;
                bgVar.b.endViewTransition(bgVar.c);
                bgVar.d.b();
                return;
            case 8:
                yg ygVar = (yg) this.g;
                ygVar.b0.onDismiss(ygVar.j0);
                return;
            case 9:
                ((jn) this.g).y(true);
                return;
            case LinkWire.IN_TAP /* 10 */:
            default:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.g).h.l;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                ml mlVar = ml.B;
                ml mlVar2 = (ml) this.g;
                if (mlVar != mlVar2 || mlVar2.e == null) {
                    return;
                }
                if (!mlVar2.b.getBoolean("autoAccept", false) && System.currentTimeMillis() - mlVar2.b.getLong("planVerifiedAt", 0L) >= 150000) {
                    new Thread(new gl(i, this), "fc-bubble-plan").start();
                }
                ml.A.postDelayed(this, 30000L);
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                k30 k30Var = (k30) this.g;
                View view2 = k30Var.d;
                if (view2 == null) {
                    return;
                }
                int i2 = k30Var.e + 1;
                int[] iArr = k30.g;
                int length = i2 % iArr.length;
                k30Var.e = length;
                int i3 = iArr[length];
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(1);
                gradientDrawable.setColor(i3);
                gradientDrawable.setStroke(1, Color.argb(180, 255, 255, 255));
                view2.setBackground(gradientDrawable);
                k30Var.b.postDelayed(this, 1600L);
                return;
            case LinkWire.IN_PING /* 13 */:
                if (((m40) this.g).h.D0()) {
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    if (jUptimeMillis2 <= ((m40) this.g).o) {
                        ((m40) this.g).h.b6("porter:countdown");
                        m40 m40Var = (m40) this.g;
                        m40Var.h.S0(this, jUptimeMillis2 - m40Var.b > 14000 ? 50L : ((m40) this.g).a);
                        return;
                    }
                }
                ((m40) this.g).o = 0L;
                return;
            case 14:
                while (true) {
                    int i4 = 0;
                    while (true) {
                        try {
                            Thread.sleep(30000L);
                            String str = (String) this.g;
                            if (str.isEmpty() || new File(str).exists()) {
                            }
                            i4++;
                            if (i4 >= 3) {
                                System.exit(0);
                            }
                        } catch (InterruptedException unused) {
                            return;
                        }
                        break;
                    }
                }
                break;
            case 15:
                while (true) {
                    try {
                        synchronized (((DataOutputStream) this.g)) {
                            try {
                                ((DataOutputStream) this.g).writeByte(1);
                                ((DataOutputStream) this.g).flush();
                            } catch (Throwable th) {
                                throw th;
                            }
                            break;
                        }
                        Thread.sleep(700L);
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                break;
            case 16:
                e9 e9Var = (e9) this.g;
                e9Var.c = false;
                op0 op0Var = ((BottomSheetBehavior) e9Var.e).M;
                if (op0Var != null && op0Var.f()) {
                    e9Var.a(e9Var.b);
                    return;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) e9Var.e;
                if (bottomSheetBehavior.L == 2) {
                    bottomSheetBehavior.C(e9Var.b);
                    return;
                }
                return;
        }
    }
}
