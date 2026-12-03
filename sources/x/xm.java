package x;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class xm implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int f = 1;
    public final /* synthetic */ androidx.fragment.app.a g;
    public final /* synthetic */ Object h;

    public xm(androidx.fragment.app.a aVar, View view) {
        this.g = aVar;
        this.h = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f;
        Object obj = this.h;
        switch (i) {
            case 0:
                androidx.fragment.app.a aVar = this.g;
                rm rmVar = aVar.c;
                aVar.k();
                ci0.f((ViewGroup) rmVar.J.getParent(), ((ym) obj).f.E()).e();
                break;
            default:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = lp0.a;
                ap0.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    public xm(ym ymVar, androidx.fragment.app.a aVar) {
        this.h = ymVar;
        this.g = aVar;
    }
}
