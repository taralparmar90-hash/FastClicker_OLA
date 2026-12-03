package x;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class qz extends FrameLayout implements uy {
    public static final int[] L = {R.attr.state_checked};
    public static final vf0 M;
    public static final pz N;
    public Drawable A;
    public Drawable B;
    public ValueAnimator C;
    public vf0 D;
    public float E;
    public boolean F;
    public int G;
    public int H;
    public boolean I;
    public int J;
    public a8 K;
    public boolean f;
    public ColorStateList g;
    public Drawable h;
    public int i;
    public int j;
    public int k;
    public float l;
    public float m;
    public float n;
    public int o;
    public boolean p;
    public final FrameLayout q;
    public final View r;
    public final ImageView s;
    public final ViewGroup t;
    public final TextView u;
    public final TextView v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f39x;
    public fy y;
    public ColorStateList z;

    static {
        Object obj = null;
        M = new vf0(obj);
        N = new pz(obj);
    }

    public qz(Context context) {
        super(context);
        this.f = false;
        this.w = -1;
        this.f39x = 0;
        this.D = M;
        this.E = 0.0f;
        this.F = false;
        this.G = 0;
        this.H = 0;
        this.I = false;
        this.J = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.q = (FrameLayout) findViewById(com.fastclicker.R.id.navigation_bar_item_icon_container);
        this.r = findViewById(com.fastclicker.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.fastclicker.R.id.navigation_bar_item_icon_view);
        this.s = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.fastclicker.R.id.navigation_bar_item_labels_group);
        this.t = viewGroup;
        TextView textView = (TextView) findViewById(com.fastclicker.R.id.navigation_bar_item_small_label_view);
        this.u = textView;
        TextView textView2 = (TextView) findViewById(com.fastclicker.R.id.navigation_bar_item_large_label_view);
        this.v = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.i = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.j = viewGroup.getPaddingBottom();
        this.k = getResources().getDimensionPixelSize(com.fastclicker.R.dimen.m3_navigation_item_active_indicator_label_padding);
        WeakHashMap weakHashMap = lp0.a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new w8(1, this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public static void f(TextView textView, int i) {
        int iRound;
        textView.setTextAppearance(i);
        Context context = textView.getContext();
        if (i == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, m70.D);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void g(float f, float f2, int i, TextView textView) {
        textView.setScaleX(f);
        textView.setScaleY(f2);
        textView.setVisibility(i);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.q;
        return frameLayout != null ? frameLayout : this.s;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof qz) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        return getIconOrContainer().getMeasuredHeight() + ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin;
    }

    private int getSuggestedIconWidth() {
        a8 a8Var = this.K;
        int minimumWidth = a8Var == null ? 0 : a8Var.getMinimumWidth() - this.K.j.b.B.intValue();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.s.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    public static void k(ViewGroup viewGroup, int i) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i);
    }

    public final void a(float f, float f2) {
        this.l = f - f2;
        this.m = (f2 * 1.0f) / f;
        this.n = (f * 1.0f) / f2;
    }

    public final void b() {
        fy fyVar = this.y;
        if (fyVar != null) {
            setChecked(fyVar.isChecked());
        }
    }

    @Override // x.uy
    public final void c(fy fyVar) {
        this.y = fyVar;
        setCheckable(fyVar.isCheckable());
        setChecked(fyVar.isChecked());
        setEnabled(fyVar.isEnabled());
        setIcon(fyVar.getIcon());
        setTitle(fyVar.e);
        setId(fyVar.a);
        if (!TextUtils.isEmpty(fyVar.q)) {
            setContentDescription(fyVar.q);
        }
        vt.L(this, !TextUtils.isEmpty(fyVar.r) ? fyVar.r : fyVar.e);
        setVisibility(fyVar.isVisible() ? 0 : 8);
        this.f = true;
    }

    public final void d() {
        Drawable rippleDrawable = this.h;
        ColorStateList colorStateList = this.g;
        FrameLayout frameLayout = this.q;
        RippleDrawable rippleDrawable2 = null;
        boolean z = true;
        if (colorStateList != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.F && getActiveIndicatorDrawable() != null && frameLayout != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(yn0.Y(this.g), null, activeIndicatorDrawable);
                z = false;
            } else if (rippleDrawable == null) {
                ColorStateList colorStateList2 = this.g;
                int iX = yn0.x(colorStateList2, yn0.l);
                int[] iArr = yn0.k;
                rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{yn0.m, iArr, StateSet.NOTHING}, new int[]{iX, yn0.x(colorStateList2, iArr), yn0.x(colorStateList2, yn0.j)}), null, null);
            }
        }
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            frameLayout.setForeground(rippleDrawable2);
        }
        WeakHashMap weakHashMap = lp0.a;
        setBackground(rippleDrawable);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.q;
        if (frameLayout != null && this.F) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e(float f, float f2) {
        View view = this.r;
        if (view != null) {
            vf0 vf0Var = this.D;
            vf0Var.getClass();
            view.setScaleX(m3.a(0.4f, 1.0f, f));
            view.setScaleY(vf0Var.f(f, f2));
            view.setAlpha(m3.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        }
        this.E = f;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.r;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public a8 getBadge() {
        return this.K;
    }

    public int getItemBackgroundResId() {
        return com.fastclicker.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // x.uy
    public fy getItemData() {
        return this.y;
    }

    public int getItemDefaultMarginResId() {
        return com.fastclicker.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.w;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.t;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + (viewGroup.getVisibility() == 0 ? this.k : 0) + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.t;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    public final void i(ImageView imageView) {
        if (this.K != null) {
            if (imageView != null) {
                setClipChildren(true);
                setClipToPadding(true);
                a8 a8Var = this.K;
                if (a8Var != null) {
                    if (a8Var.c() != null) {
                        a8Var.c().setForeground(null);
                    } else {
                        imageView.getOverlay().remove(a8Var);
                    }
                }
            }
            this.K = null;
        }
    }

    public final void j(int i) {
        View view = this.r;
        if (view == null || i <= 0) {
            return;
        }
        int iMin = Math.min(this.G, i - (this.J * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.I && this.o == 2) ? iMin : this.H;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        fy fyVar = this.y;
        if (fyVar != null && fyVar.isCheckable() && this.y.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, L);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        a8 a8Var = this.K;
        if (a8Var != null && a8Var.isVisible()) {
            fy fyVar = this.y;
            CharSequence charSequence = fyVar.e;
            if (!TextUtils.isEmpty(fyVar.q)) {
                charSequence = this.y.q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            a8 a8Var2 = this.K;
            CharSequence quantityString = null;
            if (a8Var2.isVisible()) {
                b8 b8Var = a8Var2.j.b;
                String str = b8Var.o;
                if (str != null) {
                    CharSequence charSequence2 = b8Var.t;
                    quantityString = charSequence2 != null ? charSequence2 : str;
                } else if (!a8Var2.f()) {
                    quantityString = b8Var.u;
                } else if (b8Var.v != 0 && (context = (Context) a8Var2.f.get()) != null) {
                    if (a8Var2.m != -2) {
                        int iD = a8Var2.d();
                        int i = a8Var2.m;
                        if (iD <= i) {
                            quantityString = context.getResources().getQuantityString(b8Var.v, a8Var2.d(), Integer.valueOf(a8Var2.d()));
                        } else {
                            quantityString = context.getString(b8Var.w, Integer.valueOf(i));
                        }
                    } else {
                        quantityString = context.getResources().getQuantityString(b8Var.v, a8Var2.d(), Integer.valueOf(a8Var2.d()));
                    }
                }
            }
            sb.append((Object) quantityString);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) f0.e(0, 1, getItemVisiblePosition(), 1, isSelected()).f);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) d0.e.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.fastclicker.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new gx(i, 1, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.r;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        d();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.F = z;
        d();
        View view = this.r;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.H = i;
        j(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i) {
        if (this.k != i) {
            this.k = i;
            b();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.J = i;
        j(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.I = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.G = i;
        j(getWidth());
    }

    public void setBadge(a8 a8Var) {
        a8 a8Var2 = this.K;
        if (a8Var2 == a8Var) {
            return;
        }
        boolean z = a8Var2 != null;
        ImageView imageView = this.s;
        if (z && imageView != null) {
            i(imageView);
        }
        this.K = a8Var;
        if (imageView == null || a8Var == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        a8 a8Var3 = this.K;
        Rect rect = new Rect();
        imageView.getDrawingRect(rect);
        a8Var3.setBounds(rect);
        a8Var3.h(imageView, null);
        if (a8Var3.c() != null) {
            a8Var3.c().setForeground(a8Var3);
        } else {
            imageView.getOverlay().add(a8Var3);
        }
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0095  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f6 A[PHI: r2 r3
  0x00f6: PHI (r2v5 android.view.View) = (r2v3 android.view.View), (r2v10 android.view.View) binds: [B:37:0x0119, B:30:0x00f4] A[DONT_GENERATE, DONT_INLINE]
  0x00f6: PHI (r3v8 int) = (r3v6 int), (r3v9 int) binds: [B:37:0x0119, B:30:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0102 A[PHI: r2 r3
  0x0102: PHI (r2v4 android.view.View) = (r2v3 android.view.View), (r2v10 android.view.View) binds: [B:37:0x0119, B:30:0x00f4] A[DONT_GENERATE, DONT_INLINE]
  0x0102: PHI (r3v7 int) = (r3v6 int), (r3v9 int) binds: [B:37:0x0119, B:30:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    public void setChecked(boolean z) {
        View iconOrContainer;
        int i;
        TextView textView = this.v;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.u;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f = z ? 1.0f : 0.0f;
        if (this.F && this.f) {
            WeakHashMap weakHashMap = lp0.a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.C;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.C = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.E, f);
                this.C = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new oz(this, f));
                this.C.setInterpolator(yn0.W(getContext(), com.fastclicker.R.attr.motionEasingEmphasizedInterpolator, m3.b));
                this.C.setDuration(yn0.V(getContext(), com.fastclicker.R.attr.motionDurationLong2, getResources().getInteger(com.fastclicker.R.integer.material_motion_duration_long_1)));
                this.C.start();
            } else {
                e(f, f);
            }
        } else {
            e(f, f);
        }
        int i2 = this.o;
        ViewGroup viewGroup = this.t;
        if (i2 != -1) {
            if (i2 == 0) {
                iconOrContainer = getIconOrContainer();
                i = this.i;
                if (z) {
                    h(iconOrContainer, i, 49);
                    k(viewGroup, this.j);
                    textView.setVisibility(0);
                } else {
                    h(iconOrContainer, i, 17);
                    k(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i2 == 1) {
                k(viewGroup, this.j);
                if (z) {
                    h(getIconOrContainer(), (int) (this.i + this.l), 49);
                    g(1.0f, 1.0f, 0, textView);
                    float f2 = this.m;
                    g(f2, f2, 4, textView2);
                } else {
                    h(getIconOrContainer(), this.i, 49);
                    float f3 = this.n;
                    g(f3, f3, 4, textView);
                    g(1.0f, 1.0f, 0, textView2);
                }
            } else if (i2 == 2) {
                h(getIconOrContainer(), this.i, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.p) {
            iconOrContainer = getIconOrContainer();
            i = this.i;
            if (z) {
                h(iconOrContainer, i, 49);
                k(viewGroup, this.j);
                textView.setVisibility(0);
            } else {
                h(iconOrContainer, i, 17);
                k(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            k(viewGroup, this.j);
            if (z) {
                h(getIconOrContainer(), (int) (this.i + this.l), 49);
                g(1.0f, 1.0f, 0, textView);
                float f4 = this.m;
                g(f4, f4, 4, textView2);
            } else {
                h(getIconOrContainer(), this.i, 49);
                float f5 = this.n;
                g(f5, f5, 4, textView);
                g(1.0f, 1.0f, 0, textView2);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.u.setEnabled(z);
        this.v.setEnabled(z);
        this.s.setEnabled(z);
        if (z) {
            ep0.a(this, PointerIcon.getSystemIcon(getContext(), 1002));
        } else {
            WeakHashMap weakHashMap = lp0.a;
            ep0.a(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.A) {
            return;
        }
        this.A = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.B = drawable;
            ColorStateList colorStateList = this.z;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.s.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        ImageView imageView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.z = colorStateList;
        if (this.y == null || (drawable = this.B) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.B.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }

    public void setItemPaddingBottom(int i) {
        if (this.j != i) {
            this.j = i;
            b();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.i != i) {
            this.i = i;
            b();
        }
    }

    public void setItemPosition(int i) {
        this.w = i;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.g = colorStateList;
        d();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.o != i) {
            this.o = i;
            this.D = (this.I && i == 2) ? N : M;
            j(getWidth());
            b();
        }
    }

    public void setShifting(boolean z) {
        if (this.p != z) {
            this.p = z;
            b();
        }
    }

    public void setTextAppearanceActive(int i) {
        this.f39x = i;
        TextView textView = this.v;
        f(textView, i);
        a(this.u.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z) {
        setTextAppearanceActive(this.f39x);
        TextView textView = this.v;
        textView.setTypeface(textView.getTypeface(), z ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i) {
        TextView textView = this.u;
        f(textView, i);
        a(textView.getTextSize(), this.v.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.u.setTextColor(colorStateList);
            this.v.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.u.setText(charSequence);
        this.v.setText(charSequence);
        fy fyVar = this.y;
        if (fyVar == null || TextUtils.isEmpty(fyVar.q)) {
            setContentDescription(charSequence);
        }
        fy fyVar2 = this.y;
        if (fyVar2 != null && !TextUtils.isEmpty(fyVar2.r)) {
            charSequence = this.y.r;
        }
        vt.L(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.h = drawable;
        d();
    }
}
