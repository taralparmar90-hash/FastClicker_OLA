package x;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.fastclicker.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ll0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {
    public static ll0 p;
    public static ll0 q;
    public final View f;
    public final CharSequence g;
    public final int h;
    public final kl0 i;
    public final kl0 j;
    public int k;
    public int l;
    public ml0 m;
    public boolean n;
    public boolean o;

    /* JADX WARN: Type inference failed for: r0v0, types: [x.kl0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [x.kl0] */
    public ll0(View view, CharSequence charSequence) {
        final int i = 0;
        this.i = new Runnable(this) { // from class: x.kl0
            public final /* synthetic */ ll0 g;

            {
                this.g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                ll0 ll0Var = this.g;
                switch (i2) {
                    case 0:
                        ll0Var.c(false);
                        break;
                    default:
                        ll0Var.a();
                        break;
                }
            }
        };
        final int i2 = 1;
        this.j = new Runnable(this) { // from class: x.kl0
            public final /* synthetic */ ll0 g;

            {
                this.g = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2;
                ll0 ll0Var = this.g;
                switch (i3) {
                    case 0:
                        ll0Var.c(false);
                        break;
                    default:
                        ll0Var.a();
                        break;
                }
            }
        };
        this.f = view;
        this.g = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = mp0.a;
        this.h = Build.VERSION.SDK_INT >= 28 ? ig.h(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.o = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(ll0 ll0Var) {
        ll0 ll0Var2 = p;
        if (ll0Var2 != null) {
            ll0Var2.f.removeCallbacks(ll0Var2.i);
        }
        p = ll0Var;
        if (ll0Var != null) {
            ll0Var.f.postDelayed(ll0Var.i, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        ll0 ll0Var = q;
        View view = this.f;
        if (ll0Var == this) {
            q = null;
            ml0 ml0Var = this.m;
            if (ml0Var != null) {
                View view2 = ml0Var.b;
                if (view2.getParent() != null) {
                    ((WindowManager) ml0Var.a.getSystemService("window")).removeView(view2);
                }
                this.m = null;
                this.o = true;
                view.removeOnAttachStateChangeListener(this);
            }
        }
        if (p == this) {
            b(null);
        }
        view.removeCallbacks(this.j);
    }

    public final void c(boolean z) {
        int height;
        int i;
        int i2;
        long longPressTimeout;
        long j;
        long j2;
        View view = this.f;
        if (view.isAttachedToWindow()) {
            b(null);
            ll0 ll0Var = q;
            if (ll0Var != null) {
                ll0Var.a();
            }
            q = this;
            this.n = z;
            ml0 ml0Var = new ml0(view.getContext());
            this.m = ml0Var;
            int width = this.k;
            int i3 = this.l;
            boolean z2 = this.n;
            View view2 = ml0Var.b;
            ViewParent parent = view2.getParent();
            Context context = ml0Var.a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            ml0Var.c.setText(this.g);
            WindowManager.LayoutParams layoutParams = ml0Var.d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i3 + dimensionPixelOffset2;
                i = i3 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z2 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView != null) {
                Rect rect = ml0Var.e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i2 = 0;
                } else {
                    Resources resources = context.getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i2 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = ml0Var.g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = ml0Var.f;
                view.getLocationOnScreen(iArr2);
                int i4 = iArr2[i2] - iArr[i2];
                iArr2[i2] = i4;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i4 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i5 = iArr2[1];
                int i6 = ((i + i5) - dimensionPixelOffset3) - measuredHeight;
                int i7 = i5 + height + dimensionPixelOffset3;
                if (!z2 ? measuredHeight + i7 > rect.height() : i6 >= 0) {
                    layoutParams.y = i6;
                } else {
                    layoutParams.y = i7;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.n) {
                j2 = 2500;
            } else {
                WeakHashMap weakHashMap = lp0.a;
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j = 15000;
                }
                j2 = j - longPressTimeout;
            }
            kl0 kl0Var = this.j;
            view.removeCallbacks(kl0Var);
            view.postDelayed(kl0Var, j2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.m != null && this.n) {
            return false;
        }
        View view2 = this.f;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.o = true;
                a();
            }
        } else if (view2.isEnabled() && this.m == null) {
            int x2 = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (this.o) {
                this.k = x2;
                this.l = y;
                this.o = false;
                b(this);
            } else {
                int iAbs = Math.abs(x2 - this.k);
                int i = this.h;
                if (iAbs > i || Math.abs(y - this.l) > i) {
                    this.k = x2;
                    this.l = y;
                    this.o = false;
                    b(this);
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.k = view.getWidth() / 2;
        this.l = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
