package x;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class qp extends View {
    public boolean f;

    public qp(Context context) {
        super(context);
        this.f = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.f = z;
    }

    public void setGuidelineBegin(int i) {
        ld ldVar = (ld) getLayoutParams();
        if (this.f && ldVar.a == i) {
            return;
        }
        ldVar.a = i;
        setLayoutParams(ldVar);
    }

    public void setGuidelineEnd(int i) {
        ld ldVar = (ld) getLayoutParams();
        if (this.f && ldVar.b == i) {
            return;
        }
        ldVar.b = i;
        setLayoutParams(ldVar);
    }

    public void setGuidelinePercent(float f) {
        ld ldVar = (ld) getLayoutParams();
        if (this.f && ldVar.c == f) {
            return;
        }
        ldVar.c = f;
        setLayoutParams(ldVar);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
