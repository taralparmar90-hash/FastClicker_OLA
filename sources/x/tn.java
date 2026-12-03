package x;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class tn {
    public static final yn a = new yn();
    public static final ao b;

    static {
        ao aoVar;
        try {
            aoVar = (ao) fo.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            aoVar = null;
        }
        b = aoVar;
    }

    public static void a(ArrayList arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
