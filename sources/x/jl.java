package x;

import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class jl implements Choreographer.FrameCallback {
    public long a;
    public final /* synthetic */ float b;
    public final /* synthetic */ View c;
    public final /* synthetic */ float d;

    public jl(float f, ViewGroup viewGroup, float f2) {
        this.b = f;
        this.c = viewGroup;
        this.d = f2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.a == 0) {
            this.a = j;
        }
        float fMin = Math.min(1.0f, (j - this.a) / 1.8E8f);
        float f = 1.0f - fMin;
        float f2 = 1.0f - ((f * f) * f);
        float f3 = this.b;
        float f4 = ((1.0f - f3) * f2) + f3;
        View view = this.c;
        view.setAlpha(f2);
        view.setScaleX(f4);
        view.setScaleY(f4);
        view.setTranslationX((1.0f - f2) * this.d);
        if (fMin < 1.0f) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }
}
