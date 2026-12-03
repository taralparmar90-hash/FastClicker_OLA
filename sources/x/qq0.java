package x;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class qq0 extends oq0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f38x = true;

    public void y1(View view, int i, int i2, int i3, int i4) {
        if (f38x) {
            try {
                pq0.a(view, i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f38x = false;
            }
        }
    }
}
