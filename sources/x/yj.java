package x;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.fastclicker.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class yj extends LinearLayout {
    public static final /* synthetic */ int B = 0;
    public final wj A;
    public final TextInputLayout f;
    public final FrameLayout g;
    public final CheckableImageButton h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public View.OnLongClickListener k;
    public final CheckableImageButton l;
    public final nd m;
    public int n;
    public final LinkedHashSet o;
    public ColorStateList p;
    public PorterDuff.Mode q;
    public int r;
    public ImageView.ScaleType s;
    public View.OnLongClickListener t;
    public CharSequence u;
    public final e6 v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public EditText f62x;
    public final AccessibilityManager y;
    public zr z;

    public yj(TextInputLayout textInputLayout, z1 z1Var) {
        CharSequence charSequenceS;
        super(textInputLayout.getContext());
        this.n = 0;
        this.o = new LinkedHashSet();
        this.A = new wj(this);
        xj xjVar = new xj(this);
        this.y = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.g = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.h = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.l = checkableImageButtonA2;
        nd ndVar = new nd();
        ndVar.h = new SparseArray();
        ndVar.i = this;
        ndVar.f = z1Var.q(28, 0);
        ndVar.g = z1Var.q(52, 0);
        this.m = ndVar;
        e6 e6Var = new e6(getContext(), null);
        this.v = e6Var;
        if (z1Var.t(38)) {
            this.i = yn0.z(getContext(), z1Var, 38);
        }
        if (z1Var.t(39)) {
            this.j = yn0.O(z1Var.n(39, -1), null);
        }
        if (z1Var.t(37)) {
            i(z1Var.k(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = lp0.a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!z1Var.t(53)) {
            if (z1Var.t(32)) {
                this.p = yn0.z(getContext(), z1Var, 32);
            }
            if (z1Var.t(33)) {
                this.q = yn0.O(z1Var.n(33, -1), null);
            }
        }
        if (z1Var.t(30)) {
            g(z1Var.n(30, 0));
            if (z1Var.t(27) && checkableImageButtonA2.getContentDescription() != (charSequenceS = z1Var.s(27))) {
                checkableImageButtonA2.setContentDescription(charSequenceS);
            }
            checkableImageButtonA2.setCheckable(z1Var.g(26, true));
        } else if (z1Var.t(53)) {
            if (z1Var.t(54)) {
                this.p = yn0.z(getContext(), z1Var, 54);
            }
            if (z1Var.t(55)) {
                this.q = yn0.O(z1Var.n(55, -1), null);
            }
            g(z1Var.g(53, false) ? 1 : 0);
            CharSequence charSequenceS2 = z1Var.s(51);
            if (checkableImageButtonA2.getContentDescription() != charSequenceS2) {
                checkableImageButtonA2.setContentDescription(charSequenceS2);
            }
        }
        int iJ = z1Var.j(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iJ < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (iJ != this.r) {
            this.r = iJ;
            checkableImageButtonA2.setMinimumWidth(iJ);
            checkableImageButtonA2.setMinimumHeight(iJ);
            checkableImageButtonA.setMinimumWidth(iJ);
            checkableImageButtonA.setMinimumHeight(iJ);
        }
        if (z1Var.t(31)) {
            ImageView.ScaleType scaleTypeR = yn0.r(z1Var.n(31, -1));
            this.s = scaleTypeR;
            checkableImageButtonA2.setScaleType(scaleTypeR);
            checkableImageButtonA.setScaleType(scaleTypeR);
        }
        e6Var.setVisibility(8);
        e6Var.setId(R.id.textinput_suffix_text);
        e6Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        e6Var.setAccessibilityLiveRegion(1);
        e6Var.setTextAppearance(z1Var.q(72, 0));
        if (z1Var.t(73)) {
            e6Var.setTextColor(z1Var.h(73));
        }
        CharSequence charSequenceS3 = z1Var.s(71);
        this.u = TextUtils.isEmpty(charSequenceS3) ? null : charSequenceS3;
        e6Var.setText(charSequenceS3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(e6Var);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.j0.add(xjVar);
        if (textInputLayout.i != null) {
            xjVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new oa(2, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (yn0.F(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final zj b() {
        int i = this.n;
        nd ndVar = this.m;
        SparseArray sparseArray = (SparseArray) ndVar.h;
        zj weVar = (zj) sparseArray.get(i);
        if (weVar == null) {
            if (i != -1) {
                int i2 = 1;
                if (i == 0) {
                    weVar = new we((yj) ndVar.i, i2);
                } else if (i == 1) {
                    weVar = new w30((yj) ndVar.i, ndVar.g);
                } else if (i == 2) {
                    weVar = new sb((yj) ndVar.i);
                } else {
                    if (i != 3) {
                        throw new IllegalArgumentException(th0.f("Invalid end icon mode: ", i));
                    }
                    weVar = new fi((yj) ndVar.i);
                }
            } else {
                weVar = new we((yj) ndVar.i, 0);
            }
            sparseArray.append(i, weVar);
        }
        return weVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.l;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = lp0.a;
        return this.v.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.g.getVisibility() == 0 && this.l.getVisibility() == 0;
    }

    public final boolean e() {
        return this.h.getVisibility() == 0;
    }

    public final void f(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean zIsChecked;
        zj zjVarB = b();
        boolean zK = zjVarB.k();
        CheckableImageButton checkableImageButton = this.l;
        boolean z3 = true;
        if (!zK || (zIsChecked = checkableImageButton.isChecked()) == zjVarB.l()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!zIsChecked);
            z2 = true;
        }
        if (!(zjVarB instanceof fi) || (zIsActivated = checkableImageButton.isActivated()) == zjVarB.j()) {
            z3 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z3) {
            yn0.U(this.f, checkableImageButton, this.p);
        }
    }

    public final void g(int i) {
        if (this.n == i) {
            return;
        }
        zj zjVarB = b();
        zr zrVar = this.z;
        AccessibilityManager accessibilityManager = this.y;
        if (zrVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new w(zrVar));
        }
        this.z = null;
        zjVarB.s();
        this.n = i;
        Iterator it = this.o.iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
        h(i != 0);
        zj zjVarB2 = b();
        int iD = this.m.f;
        if (iD == 0) {
            iD = zjVarB2.d();
        }
        Drawable drawableT = iD != 0 ? eq.t(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.l;
        checkableImageButton.setImageDrawable(drawableT);
        TextInputLayout textInputLayout = this.f;
        if (drawableT != null) {
            yn0.c(textInputLayout, checkableImageButton, this.p, this.q);
            yn0.U(textInputLayout, checkableImageButton, this.p);
        }
        int iC = zjVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(zjVarB2.k());
        if (!zjVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        zjVarB2.r();
        zr zrVarH = zjVarB2.h();
        this.z = zrVarH;
        if (zrVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = lp0.a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new w(this.z));
            }
        }
        View.OnClickListener onClickListenerF = zjVarB2.f();
        View.OnLongClickListener onLongClickListener = this.t;
        checkableImageButton.setOnClickListener(onClickListenerF);
        yn0.a0(checkableImageButton, onLongClickListener);
        EditText editText = this.f62x;
        if (editText != null) {
            zjVarB2.m(editText);
            j(zjVarB2);
        }
        yn0.c(textInputLayout, checkableImageButton, this.p, this.q);
        f(true);
    }

    public final void h(boolean z) {
        if (d() != z) {
            this.l.setVisibility(z ? 0 : 8);
            k();
            m();
            this.f.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.h;
        checkableImageButton.setImageDrawable(drawable);
        l();
        yn0.c(this.f, checkableImageButton, this.i, this.j);
    }

    public final void j(zj zjVar) {
        if (this.f62x == null) {
            return;
        }
        if (zjVar.e() != null) {
            this.f62x.setOnFocusChangeListener(zjVar.e());
        }
        if (zjVar.g() != null) {
            this.l.setOnFocusChangeListener(zjVar.g());
        }
    }

    public final void k() {
        this.g.setVisibility((this.l.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.u == null || this.w) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.h;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.o.q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.n != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f;
        if (textInputLayout.i == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.i;
            WeakHashMap weakHashMap = lp0.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.i.getPaddingTop();
        int paddingBottom = textInputLayout.i.getPaddingBottom();
        WeakHashMap weakHashMap2 = lp0.a;
        this.v.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        e6 e6Var = this.v;
        int visibility = e6Var.getVisibility();
        int i = (this.u == null || this.w) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        k();
        e6Var.setVisibility(i);
        this.f.q();
    }
}
