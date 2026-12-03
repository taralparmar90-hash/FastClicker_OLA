package x;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.fastclicker.link.DoctorActivity;

/* JADX INFO: loaded from: classes.dex */
public final class kh implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ ViewGroup g;
    public final /* synthetic */ nh h;

    public /* synthetic */ kh(nh nhVar, ViewGroup viewGroup, int i) {
        this.f = i;
        this.h = nhVar;
        this.g = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        ViewGroup viewGroup = this.g;
        nh nhVar = this.h;
        switch (i) {
            case 0:
                nhVar.e(viewGroup);
                break;
            default:
                nhVar.e(viewGroup);
                Activity activity = nhVar.a;
                activity.startActivity(new Intent(activity, (Class<?>) DoctorActivity.class));
                break;
        }
    }
}
