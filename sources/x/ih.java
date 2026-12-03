package x;

import android.app.Activity;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class ih implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ ViewGroup g;
    public final /* synthetic */ nh h;

    public /* synthetic */ ih(nh nhVar, ViewGroup viewGroup, int i) {
        this.f = i;
        this.h = nhVar;
        this.g = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        ViewGroup viewGroup = this.g;
        nh nhVar = this.h;
        switch (i) {
            case 0:
                nhVar.getClass();
                int width = viewGroup.getWidth();
                int height = viewGroup.getHeight();
                int i2 = nhVar.d.getLayoutParams().width;
                if (width != 0 && height != 0) {
                    Activity activity = nhVar.a;
                    boolean z = activity.getSharedPreferences("fc_doctor_bubble", 0).getBoolean("right", true);
                    float f = activity.getSharedPreferences("fc_doctor_bubble", 0).getFloat("y", 0.58f);
                    nhVar.d.setX(z ? (width - i2) - nhVar.f(8.0f) : nhVar.f(8.0f));
                    nhVar.d.setY(nhVar.d(viewGroup, f * height));
                }
                nhVar.i = true;
                nh.a(nhVar, viewGroup);
                break;
            default:
                nh.a(nhVar, viewGroup);
                break;
        }
    }
}
