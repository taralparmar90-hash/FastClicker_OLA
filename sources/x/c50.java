package x;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class c50 implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            f = 0.985f;
        } else {
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            f = 1.0f;
        }
        view.setScaleX(f);
        view.setScaleY(f);
        return false;
    }
}
