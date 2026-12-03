package x;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class sb extends zj {
    public final int e;
    public final int f;
    public final TimeInterpolator g;
    public final TimeInterpolator h;
    public EditText i;
    public final qx j;
    public final qb k;
    public AnimatorSet l;
    public ValueAnimator m;

    public sb(yj yjVar) {
        super(yjVar);
        this.j = new qx(1, this);
        this.k = new qb(this, 0);
        this.e = yn0.V(yjVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f = yn0.V(yjVar.getContext(), R.attr.motionDurationShort3, 150);
        this.g = yn0.W(yjVar.getContext(), R.attr.motionEasingLinearInterpolator, m3.a);
        this.h = yn0.W(yjVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, m3.d);
    }

    @Override // x.zj
    public final void a() {
        if (this.b.u != null) {
            return;
        }
        t(u());
    }

    @Override // x.zj
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // x.zj
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // x.zj
    public final View.OnFocusChangeListener e() {
        return this.k;
    }

    @Override // x.zj
    public final View.OnClickListener f() {
        return this.j;
    }

    @Override // x.zj
    public final View.OnFocusChangeListener g() {
        return this.k;
    }

    @Override // x.zj
    public final void m(EditText editText) {
        this.i = editText;
        this.a.setEndIconVisible(u());
    }

    @Override // x.zj
    public final void p(boolean z) {
        if (this.b.u == null) {
            return;
        }
        t(z);
    }

    @Override // x.zj
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new pb(this, 0));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i = this.e;
        valueAnimatorOfFloat2.setDuration(i);
        valueAnimatorOfFloat2.addUpdateListener(new pb(this, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        this.l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.l.addListener(new rb(this, 0));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i);
        valueAnimatorOfFloat3.addUpdateListener(new pb(this, 1));
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new rb(this, 1));
    }

    @Override // x.zj
    public final void s() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new kc(11, this));
        }
    }

    public final void t(boolean z) {
        boolean z2 = this.b.d() == z;
        if (z && !this.l.isRunning()) {
            this.m.cancel();
            this.l.start();
            if (z2) {
                this.l.end();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        this.l.cancel();
        this.m.start();
        if (z2) {
            this.m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.i;
        return editText != null && (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
    }
}
