package x;

import android.window.BackEvent;

/* JADX INFO: loaded from: classes.dex */
public final class n3 {
    public static final n3 a = new n3();

    public final BackEvent a(float f, float f2, float f3, int i) {
        return new BackEvent(f, f2, f3, i);
    }

    public final float b(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        yn0.m(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
