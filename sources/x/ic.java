package x;

import android.app.Activity;
import android.content.DialogInterface;
import com.fastclicker.CompanionPairActivity;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ic implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;

    public /* synthetic */ ic(Activity activity, int i) {
        this.f = i;
        this.g = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i = this.f;
        Activity activity = this.g;
        switch (i) {
            case 0:
                ((CompanionPairActivity) activity).lambda$onCreate$3(dialogInterface);
                break;
            default:
                th0.k(((MainActivity) activity).J, "socialOnboardingCompleteV1", true);
                break;
        }
    }
}
