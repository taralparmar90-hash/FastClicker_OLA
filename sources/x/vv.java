package x;

import android.app.Activity;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.fastclicker.MainActivity;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vv implements View.OnClickListener {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ String g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ KeyEvent.Callback i;
    public final /* synthetic */ View j;

    public /* synthetic */ vv(MainActivity mainActivity, View view, View view2, String str) {
        this.h = mainActivity;
        this.i = view;
        this.j = view2;
        this.g = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        String str = this.g;
        View view2 = this.j;
        KeyEvent.Callback callback = this.i;
        Object obj = this.h;
        switch (i) {
            case 0:
                MainActivity mainActivity = (MainActivity) obj;
                View view3 = (View) callback;
                int i2 = MainActivity.Q3;
                mainActivity.getClass();
                boolean z = view3.getVisibility() != 0;
                try {
                    ViewParent parent = view3.getParent();
                    if (parent instanceof ViewGroup) {
                        AutoTransition autoTransition = new AutoTransition();
                        autoTransition.setDuration(230L);
                        TransitionManager.beginDelayedTransition((ViewGroup) parent, autoTransition);
                    }
                    break;
                } catch (Throwable unused) {
                }
                view3.setVisibility(z ? 0 : 8);
                if (view2 != null) {
                    view2.animate().rotation(z ? 180.0f : 0.0f).setDuration(230L).start();
                }
                if (str != null) {
                    th0.k(mainActivity.J, str, z);
                }
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Activity activity = (Activity) callback;
                TextView textView = (TextView) view2;
                if (linkedHashSet.contains(str)) {
                    linkedHashSet.remove(str);
                    gm0.d(activity, textView, false);
                } else if (linkedHashSet.size() < 2) {
                    linkedHashSet.add(str);
                    gm0.d(activity, textView, true);
                }
                break;
        }
    }

    public /* synthetic */ vv(LinkedHashSet linkedHashSet, String str, Activity activity, TextView textView) {
        this.h = linkedHashSet;
        this.g = str;
        this.i = activity;
        this.j = textView;
    }
}
