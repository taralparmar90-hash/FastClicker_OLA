package x;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.fastclicker.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class fi extends zj {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public AutoCompleteTextView h;
    public final qx i;
    public final qb j;
    public final zr k;
    public boolean l;
    public boolean m;
    public boolean n;
    public long o;
    public AccessibilityManager p;
    public ValueAnimator q;
    public ValueAnimator r;

    public fi(yj yjVar) {
        super(yjVar);
        this.i = new qx(2, this);
        this.j = new qb(this, 1);
        this.k = new zr(this);
        this.o = Long.MAX_VALUE;
        this.f = yn0.V(yjVar.getContext(), R.attr.motionDurationShort3, 67);
        this.e = yn0.V(yjVar.getContext(), R.attr.motionDurationShort3, 50);
        this.g = yn0.W(yjVar.getContext(), R.attr.motionEasingLinearInterpolator, m3.a);
    }

    @Override // x.zj
    public final void a() {
        if (this.p.isTouchExplorationEnabled() && this.h.getInputType() != 0 && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new kc(12, this));
    }

    @Override // x.zj
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // x.zj
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // x.zj
    public final View.OnFocusChangeListener e() {
        return this.j;
    }

    @Override // x.zj
    public final View.OnClickListener f() {
        return this.i;
    }

    @Override // x.zj
    public final zr h() {
        return this.k;
    }

    @Override // x.zj
    public final boolean i(int i) {
        return i != 0;
    }

    @Override // x.zj
    public final boolean j() {
        return this.l;
    }

    @Override // x.zj
    public final boolean l() {
        return this.n;
    }

    @Override // x.zj
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: x.di
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                fi fiVar = this.f;
                fiVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - fiVar.o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        fiVar.m = false;
                    }
                    fiVar.u();
                    fiVar.m = true;
                    fiVar.o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: x.ei
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                fi fiVar = this.a;
                fiVar.m = true;
                fiVar.o = System.currentTimeMillis();
                fiVar.t(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = lp0.a;
            this.d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // x.zj
    public final void n(g0 g0Var) {
        int inputType = this.h.getInputType();
        AccessibilityNodeInfo accessibilityNodeInfo = g0Var.a;
        if (inputType == 0) {
            accessibilityNodeInfo.setClassName(Spinner.class.getName());
        }
        if (Build.VERSION.SDK_INT >= 26 ? accessibilityNodeInfo.isShowingHintText() : g0Var.e(4)) {
            g0Var.j(null);
        }
    }

    @Override // x.zj
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (this.p.isEnabled() && this.h.getInputType() == 0) {
            boolean z = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.n && !this.h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z) {
                u();
                this.m = true;
                this.o = System.currentTimeMillis();
            }
        }
    }

    @Override // x.zj
    public final void r() {
        int i = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new pb(this, i));
        this.r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.e);
        valueAnimatorOfFloat2.addUpdateListener(new pb(this, i));
        this.q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new v0(6, this));
        this.p = (AccessibilityManager) this.c.getSystemService("accessibility");
    }

    @Override // x.zj
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z) {
        if (this.n != z) {
            this.n = z;
            this.r.cancel();
            this.q.start();
        }
    }

    public final void u() {
        if (this.h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        t(!this.n);
        if (!this.n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
