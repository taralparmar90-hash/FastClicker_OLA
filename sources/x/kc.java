package x;

import android.app.Activity;
import android.app.Application;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kc implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ kc(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = 2;
        int i2 = 1;
        switch (this.f) {
            case 0:
                ((androidx.activity.a) this.g).invalidateOptionsMenu();
                return;
            case 1:
                sc scVar = (sc) this.g;
                Runnable runnable = scVar.g;
                if (runnable != null) {
                    runnable.run();
                    scVar.g = null;
                    return;
                }
                return;
            case 2:
                uc.a((uc) this.g);
                return;
            case LinkWire.F_EXIT /* 3 */:
            case 9:
            default:
                ((TextInputLayout) this.g).i.requestLayout();
                return;
            case LinkWire.F_ERROR /* 4 */:
                Activity activity = (Activity) this.g;
                if (activity.isFinishing()) {
                    return;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 28) {
                    Class cls = t1.a;
                    activity.recreate();
                    return;
                }
                Class cls2 = t1.a;
                boolean z = i3 == 26 || i3 == 27;
                Method method = t1.f;
                if ((!z || method != null) && (t1.e != null || t1.d != null)) {
                    try {
                        Object obj2 = t1.c.get(activity);
                        if (obj2 != null && (obj = t1.b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            s1 s1Var = new s1(activity);
                            application.registerActivityLifecycleCallbacks(s1Var);
                            Handler handler = t1.g;
                            handler.post(new g1(s1Var, obj2, i2));
                            try {
                                if (i3 == 26 || i3 == 27) {
                                    Boolean bool = Boolean.FALSE;
                                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new g1(application, s1Var, i));
                                return;
                            } catch (Throwable th) {
                                handler.post(new g1(application, s1Var, i));
                                throw th;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                View view = (View) this.g;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case LinkWire.F_DESTROY /* 6 */:
                x60 x60Var = (x60) this.g;
                x60 x60Var2 = x60.n;
                yn0.m(x60Var, "this$0");
                if (x60Var.g == 0) {
                    x60Var.h = true;
                    x60Var.k.c0(bt.ON_PAUSE);
                }
                if (x60Var.f == 0 && x60Var.h) {
                    x60Var.k.c0(bt.ON_STOP);
                    x60Var.i = true;
                    return;
                }
                return;
            case 7:
                au auVar = (au) this.g;
                HashSet hashSet = auVar.a;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(auVar.b);
                }
                hashSet.clear();
                ArrayList arrayList = new ArrayList();
                Map map = bu.a;
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() == auVar) {
                        arrayList.add((String) entry.getKey());
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    map.remove((String) it2.next());
                }
                return;
            case 8:
                ((CarouselLayoutManager) this.g).l0();
                return;
            case LinkWire.IN_TAP /* 10 */:
                e9 e9Var = (e9) this.g;
                e9Var.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) e9Var.e;
                op0 op0Var = sideSheetBehavior.i;
                if (op0Var != null && op0Var.f()) {
                    e9Var.a(e9Var.b);
                    return;
                } else {
                    if (sideSheetBehavior.h == 2) {
                        sideSheetBehavior.r(e9Var.b);
                        return;
                    }
                    return;
                }
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                ((sb) this.g).t(true);
                return;
            case LinkWire.IN_SWIPE /* 12 */:
                fi fiVar = (fi) this.g;
                boolean zIsPopupShowing = fiVar.h.isPopupShowing();
                fiVar.t(zIsPopupShowing);
                fiVar.m = zIsPopupShowing;
                return;
        }
    }
}
