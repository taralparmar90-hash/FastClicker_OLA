package x;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class km implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ lm g;

    public /* synthetic */ km(lm lmVar, int i) {
        this.f = i;
        this.g = lmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        lm lmVar = this.g;
        switch (i) {
            case 0:
                ViewParent parent = lmVar.i.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                lmVar.a();
                View view = lmVar.i;
                if (view.isEnabled() && !view.isLongClickable() && lmVar.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    lmVar.l = true;
                    break;
                }
                break;
        }
    }
}
