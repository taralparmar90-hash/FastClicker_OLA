package x;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ku implements View.OnTouchListener {
    public final /* synthetic */ lu f;

    public ku(lu luVar) {
        this.f = luVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        f5 f5Var;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        lu luVar = this.f;
        if (action == 0 && (f5Var = luVar.E) != null && f5Var.isShowing() && x2 >= 0 && x2 < luVar.E.getWidth() && y >= 0 && y < luVar.E.getHeight()) {
            luVar.A.postDelayed(luVar.w, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        luVar.A.removeCallbacks(luVar.w);
        return false;
    }
}
