package x;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class kl implements View.OnTouchListener {
    public float f;
    public float g;
    public int h;
    public int i;
    public Rect j;
    public boolean k;
    public final /* synthetic */ ml l;

    public kl(ml mlVar) {
        this.l = mlVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Rect rect;
        Rect rect2;
        int actionMasked = motionEvent.getActionMasked();
        ml mlVar = this.l;
        if (actionMasked == 0) {
            this.f = motionEvent.getRawX();
            this.g = motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = mlVar.f;
            this.h = layoutParams.x;
            this.i = layoutParams.y;
            this.j = mlVar.q();
            this.k = false;
            view.setScaleX(0.9f);
            view.setScaleY(0.9f);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawX = motionEvent.getRawX() - this.f;
                float rawY = motionEvent.getRawY() - this.g;
                if (!this.k && Math.hypot(rawX, rawY) > ViewConfiguration.get(mlVar.a).getScaledTouchSlop()) {
                    this.k = true;
                    mlVar.d();
                }
                if (this.k && (rect2 = this.j) != null) {
                    int iRound = Math.round(this.h + rawX);
                    int i = rect2.left;
                    int iMax = Math.max(i, rect2.right - mlVar.f.width);
                    if (((long) iRound) * 2 > ((long) i) + ((long) iMax)) {
                        i = iMax;
                    }
                    int iH = o6.h(Math.round(this.i + rawY), rect2.top, rect2.bottom, mlVar.f.height);
                    WindowManager.LayoutParams layoutParams2 = mlVar.f;
                    if (layoutParams2.x != i || layoutParams2.y != iH) {
                        layoutParams2.x = i;
                        layoutParams2.y = iH;
                        mlVar.f();
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        if (this.k && (rect = this.j) != null) {
            mlVar.u = mlVar.f.x > rect.left;
            mlVar.b.edit().putBoolean("floatBubbleDockRight", mlVar.u).putInt("floatBubbleX", mlVar.f.x).putInt("floatBubbleY", mlVar.f.y).apply();
        } else if (motionEvent.getActionMasked() == 1) {
            if (mlVar.l == null) {
                mlVar.n();
            } else {
                mlVar.d();
            }
        }
        this.j = null;
        return true;
    }
}
