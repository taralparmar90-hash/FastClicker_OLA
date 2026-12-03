package x;

import android.view.ViewGroup;
import com.fastclicker.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class xl0 {
    public static final v7 a = new v7();
    public static final ThreadLocal b = new ThreadLocal();
    public static final ArrayList c = new ArrayList();

    public static void a(ViewGroup viewGroup, tl0 tl0Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (tl0Var == null) {
            tl0Var = a;
        }
        tl0 tl0VarClone = tl0Var.clone();
        ArrayList arrayList2 = (ArrayList) b().get(viewGroup);
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((tl0) it.next()).y(viewGroup);
            }
        }
        if (tl0VarClone != null) {
            tl0VarClone.i(viewGroup, true);
        }
        th0.n(viewGroup.getTag(R.id.transition_current_scene));
        viewGroup.setTag(R.id.transition_current_scene, null);
        if (tl0VarClone != null) {
            wl0 wl0Var = new wl0();
            wl0Var.f = tl0VarClone;
            wl0Var.g = viewGroup;
            viewGroup.addOnAttachStateChangeListener(wl0Var);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(wl0Var);
        }
    }

    public static e7 b() {
        e7 e7Var;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (e7Var = (e7) weakReference.get()) != null) {
            return e7Var;
        }
        e7 e7Var2 = new e7();
        threadLocal.set(new WeakReference(e7Var2));
        return e7Var2;
    }
}
