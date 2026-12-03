package x;

import android.transition.Transition;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class wn implements Transition.TransitionListener {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c = null;
    public final /* synthetic */ ArrayList d = null;
    public final /* synthetic */ Object e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ yn g;

    public wn(yn ynVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.g = ynVar;
        this.a = obj;
        this.b = arrayList;
        this.e = obj2;
        this.f = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        yn ynVar = this.g;
        Object obj = this.a;
        if (obj != null) {
            ynVar.t(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            ynVar.t(obj2, this.d, null);
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            ynVar.t(obj3, this.f, null);
        }
    }
}
