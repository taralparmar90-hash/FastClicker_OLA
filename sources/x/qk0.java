package x;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;

/* JADX INFO: loaded from: classes.dex */
public final class qk0 implements View.OnTouchListener {
    public final /* synthetic */ GestureDetector f;

    public qk0(GestureDetector gestureDetector) {
        this.f = gestureDetector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (((Checkable) view).isChecked()) {
            return this.f.onTouchEvent(motionEvent);
        }
        return false;
    }
}
