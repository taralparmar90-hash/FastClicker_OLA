package x;

import android.view.View;
import com.fastclicker.link.DoctorActivity;

/* JADX INFO: loaded from: classes.dex */
public final class gh implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ DoctorActivity g;

    public /* synthetic */ gh(DoctorActivity doctorActivity, int i) {
        this.f = i;
        this.g = doctorActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                this.g.finish();
                break;
            case 1:
                if (!n50.b) {
                    n50.k(this.g, new f60(1, this));
                    DoctorActivity doctorActivity = this.g;
                    int i = DoctorActivity.n;
                    doctorActivity.c();
                    break;
                }
                break;
            default:
                n50.B();
                int i2 = DoctorActivity.n;
                this.g.c();
                break;
        }
    }
}
