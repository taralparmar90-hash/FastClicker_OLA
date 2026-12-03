package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import x.b5;
import x.bb;
import x.dx;
import x.lp0;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends b5 implements Checkable {
    public static final int[] l = {R.attr.state_checked};
    public boolean i;
    public boolean j;
    public boolean k;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.fastclicker.R.attr.imageButtonStyle);
        this.j = true;
        this.k = true;
        lp0.l(this, new dx(this, 1));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.i;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        return this.i ? View.mergeDrawableStates(super.onCreateDrawableState(i + 1), l) : super.onCreateDrawableState(i);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof bb)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bb bbVar = (bb) parcelable;
        super.onRestoreInstanceState(bbVar.f);
        setChecked(bbVar.h);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        bb bbVar = new bb(super.onSaveInstanceState());
        bbVar.h = this.i;
        return bbVar;
    }

    public void setCheckable(boolean z) {
        if (this.j != z) {
            this.j = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.j || this.i == z) {
            return;
        }
        this.i = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.k = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.k) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.i);
    }
}
