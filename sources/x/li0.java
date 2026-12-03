package x;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.fastclicker.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class li0 extends LinearLayout {
    public final TextInputLayout f;
    public final e6 g;
    public CharSequence h;
    public final CheckableImageButton i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public int l;
    public ImageView.ScaleType m;
    public View.OnLongClickListener n;
    public boolean o;

    public li0(TextInputLayout textInputLayout, z1 z1Var) {
        CharSequence charSequenceS;
        super(textInputLayout.getContext());
        this.f = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.i = checkableImageButton;
        e6 e6Var = new e6(getContext(), null);
        this.g = e6Var;
        if (yn0.F(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.n;
        checkableImageButton.setOnClickListener(null);
        yn0.a0(checkableImageButton, onLongClickListener);
        this.n = null;
        checkableImageButton.setOnLongClickListener(null);
        yn0.a0(checkableImageButton, null);
        if (z1Var.t(69)) {
            this.j = yn0.z(getContext(), z1Var, 69);
        }
        if (z1Var.t(70)) {
            this.k = yn0.O(z1Var.n(70, -1), null);
        }
        if (z1Var.t(66)) {
            b(z1Var.k(66));
            if (z1Var.t(65) && checkableImageButton.getContentDescription() != (charSequenceS = z1Var.s(65))) {
                checkableImageButton.setContentDescription(charSequenceS);
            }
            checkableImageButton.setCheckable(z1Var.g(64, true));
        }
        int iJ = z1Var.j(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (iJ < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (iJ != this.l) {
            this.l = iJ;
            checkableImageButton.setMinimumWidth(iJ);
            checkableImageButton.setMinimumHeight(iJ);
        }
        if (z1Var.t(68)) {
            ImageView.ScaleType scaleTypeR = yn0.r(z1Var.n(68, -1));
            this.m = scaleTypeR;
            checkableImageButton.setScaleType(scaleTypeR);
        }
        e6Var.setVisibility(8);
        e6Var.setId(R.id.textinput_prefix_text);
        e6Var.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = lp0.a;
        e6Var.setAccessibilityLiveRegion(1);
        e6Var.setTextAppearance(z1Var.q(60, 0));
        if (z1Var.t(61)) {
            e6Var.setTextColor(z1Var.h(61));
        }
        CharSequence charSequenceS2 = z1Var.s(59);
        this.h = TextUtils.isEmpty(charSequenceS2) ? null : charSequenceS2;
        e6Var.setText(charSequenceS2);
        e();
        addView(checkableImageButton);
        addView(e6Var);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.i;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap weakHashMap = lp0.a;
        return this.g.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.i;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.j;
            PorterDuff.Mode mode = this.k;
            TextInputLayout textInputLayout = this.f;
            yn0.c(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            yn0.U(textInputLayout, checkableImageButton, this.j);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.n;
        checkableImageButton.setOnClickListener(null);
        yn0.a0(checkableImageButton, onLongClickListener);
        this.n = null;
        checkableImageButton.setOnLongClickListener(null);
        yn0.a0(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z) {
        CheckableImageButton checkableImageButton = this.i;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f.i;
        if (editText == null) {
            return;
        }
        if (this.i.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = lp0.a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = lp0.a;
        this.g.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i = (this.h == null || this.o) ? 8 : 0;
        setVisibility((this.i.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.g.setVisibility(i);
        this.f.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
