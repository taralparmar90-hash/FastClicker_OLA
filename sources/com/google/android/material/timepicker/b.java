package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView f;

    public b(ClockFaceView clockFaceView) {
        this.f = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.y.i) - clockFaceView.G;
        if (height != clockFaceView.w) {
            clockFaceView.w = height;
            clockFaceView.n();
            int i = clockFaceView.w;
            ClockHandView clockHandView = clockFaceView.y;
            clockHandView.q = i;
            clockHandView.invalidate();
        }
        return true;
    }
}
