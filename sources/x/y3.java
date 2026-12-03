package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class y3 {
    public final /* synthetic */ int a;
    public ColorStateList b = null;
    public PorterDuff.Mode c = null;
    public boolean d = false;
    public boolean e = false;
    public boolean f;
    public final TextView g;

    public /* synthetic */ y3(TextView textView, int i) {
        this.a = i;
        this.g = textView;
    }

    public final void a() {
        TextView textView = this.g;
        Drawable buttonDrawable = ((CompoundButton) textView).getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.d) {
                    drawableMutate.setTintList(this.b);
                }
                if (this.e) {
                    drawableMutate.setTintMode(this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CompoundButton) textView).getDrawableState());
                }
                ((CompoundButton) textView).setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b() {
        TextView textView = this.g;
        Drawable checkMarkDrawable = ((CheckedTextView) textView).getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.d) {
                    drawableMutate.setTintList(this.b);
                }
                if (this.e) {
                    drawableMutate.setTintMode(this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(((CheckedTextView) textView).getDrawableState());
                }
                ((CheckedTextView) textView).setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public final void c(AttributeSet attributeSet, int i) {
        int iQ;
        int iQ2;
        int iQ3;
        int iQ4;
        int i2 = this.a;
        TextView textView = this.g;
        switch (i2) {
            case 0:
                CheckedTextView checkedTextView = (CheckedTextView) textView;
                Context context = checkedTextView.getContext();
                int[] iArr = n70.l;
                z1 z1VarV = z1.v(context, attributeSet, iArr, i);
                lp0.k(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, (TypedArray) z1VarV.h, i);
                try {
                    if (z1VarV.t(1) && (iQ2 = z1VarV.q(1, 0)) != 0) {
                        try {
                            ((CheckedTextView) textView).setCheckMarkDrawable(eq.t(((CheckedTextView) textView).getContext(), iQ2));
                        } catch (Resources.NotFoundException unused) {
                            if (z1VarV.t(0)) {
                                ((CheckedTextView) textView).setCheckMarkDrawable(eq.t(((CheckedTextView) textView).getContext(), iQ));
                            }
                        }
                        break;
                    } else if (z1VarV.t(0) && (iQ = z1VarV.q(0, 0)) != 0) {
                        ((CheckedTextView) textView).setCheckMarkDrawable(eq.t(((CheckedTextView) textView).getContext(), iQ));
                    }
                    if (z1VarV.t(2)) {
                        ((CheckedTextView) textView).setCheckMarkTintList(z1VarV.h(2));
                    }
                    if (z1VarV.t(3)) {
                        ((CheckedTextView) textView).setCheckMarkTintMode(uh.c(z1VarV.n(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    z1VarV.z();
                }
            default:
                CompoundButton compoundButton = (CompoundButton) textView;
                Context context2 = compoundButton.getContext();
                int[] iArr2 = n70.m;
                z1 z1VarV2 = z1.v(context2, attributeSet, iArr2, i);
                lp0.k(compoundButton, compoundButton.getContext(), iArr2, attributeSet, (TypedArray) z1VarV2.h, i);
                try {
                    if (z1VarV2.t(1) && (iQ4 = z1VarV2.q(1, 0)) != 0) {
                        try {
                            ((CompoundButton) textView).setButtonDrawable(eq.t(((CompoundButton) textView).getContext(), iQ4));
                        } catch (Resources.NotFoundException unused2) {
                            if (z1VarV2.t(0)) {
                                ((CompoundButton) textView).setButtonDrawable(eq.t(((CompoundButton) textView).getContext(), iQ3));
                            }
                        }
                        break;
                    } else if (z1VarV2.t(0) && (iQ3 = z1VarV2.q(0, 0)) != 0) {
                        ((CompoundButton) textView).setButtonDrawable(eq.t(((CompoundButton) textView).getContext(), iQ3));
                    }
                    if (z1VarV2.t(2)) {
                        ((CompoundButton) textView).setButtonTintList(z1VarV2.h(2));
                    }
                    if (z1VarV2.t(3)) {
                        ((CompoundButton) textView).setButtonTintMode(uh.c(z1VarV2.n(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    z1VarV2.z();
                }
        }
    }
}
