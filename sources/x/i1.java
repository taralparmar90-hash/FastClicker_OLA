package x;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends d5 implements l1 {
    public final /* synthetic */ k1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(k1 k1Var, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.i = k1Var;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        vt.L(this, getContentDescription());
        setOnTouchListener(new h1(this, this, k1Var, 0));
    }

    @Override // x.l1
    public final boolean a() {
        return false;
    }

    @Override // x.l1
    public final boolean b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.i.o();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
