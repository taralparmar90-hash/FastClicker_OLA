package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class l5 extends g5 {
    public final SeekBar d;
    public Drawable e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public boolean h;
    public boolean i;

    public l5(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.d = seekBar;
    }

    @Override // x.g5
    public final void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.d;
        Context context = seekBar.getContext();
        int[] iArr = n70.g;
        z1 z1VarV = z1.v(context, attributeSet, iArr, R.attr.seekBarStyle);
        lp0.k(seekBar, seekBar.getContext(), iArr, attributeSet, (TypedArray) z1VarV.h, R.attr.seekBarStyle);
        Drawable drawableL = z1VarV.l(0);
        if (drawableL != null) {
            seekBar.setThumb(drawableL);
        }
        Drawable drawableK = z1VarV.k(1);
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.e = drawableK;
        if (drawableK != null) {
            drawableK.setCallback(seekBar);
            drawableK.setLayoutDirection(seekBar.getLayoutDirection());
            if (drawableK.isStateful()) {
                drawableK.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (z1VarV.t(3)) {
            this.g = uh.c(z1VarV.n(3, -1), this.g);
            this.i = true;
        }
        if (z1VarV.t(2)) {
            this.f = z1VarV.h(2);
            this.h = true;
        }
        z1VarV.z();
        c();
    }

    public final void c() {
        Drawable drawable = this.e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable drawableMutate = drawable.mutate();
                this.e = drawableMutate;
                if (this.h) {
                    drawableMutate.setTintList(this.f);
                }
                if (this.i) {
                    this.e.setTintMode(this.g);
                }
                if (this.e.isStateful()) {
                    this.e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.e != null) {
            SeekBar seekBar = this.d;
            int max = seekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.e.setBounds(-i, -i2, i, i2);
                float width = ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(seekBar.getPaddingLeft(), seekBar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
