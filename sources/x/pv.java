package x;

import android.app.Activity;
import android.content.DialogInterface;
import com.fastclicker.CompanionPairActivity;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pv implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;

    public /* synthetic */ pv(Activity activity, int i) {
        this.f = i;
        this.g = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f;
        Activity activity = this.g;
        switch (i2) {
            case 0:
                MainActivity mainActivity = (MainActivity) activity;
                mainActivity.z3 = false;
                mainActivity.A3 = false;
                uw uwVar = mainActivity.L;
                if (uwVar != null) {
                    mainActivity.K.removeCallbacks(uwVar);
                }
                uw uwVar2 = mainActivity.M;
                if (uwVar2 != null) {
                    mainActivity.K.removeCallbacks(uwVar2);
                }
                mainActivity.g2();
                uw uwVar3 = mainActivity.o3;
                if (uwVar3 != null) {
                    mainActivity.K.removeCallbacks(uwVar3);
                }
                oo0.s(mainActivity);
                mainActivity.J.edit().putBoolean("loggedIn", false).putBoolean("autoAccept", false).putBoolean("wizardDone", false).remove("userId").remove("userName").remove("userLogin").remove("userCreatedAt").remove("referralCode").remove("referralTotal").remove("referralPending").remove("referralComplete").remove("referralEarnedDays").remove("referralLastRewardDays").remove("selectedOfferCode").remove("pendingCashfreeOrderId").remove("pendingCashfreeStartedAt").remove("planId").remove("planExpiry").remove("planType").remove("planCategory").remove("appOnline").remove("autoAcceptAllowed").remove("planVerifiedAt").remove("isTrial").remove("trialMode").remove("trialRideLimit").remove("trialRidesLeft").apply();
                mainActivity.V1();
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) activity;
                int i3 = MainActivity.Q3;
                BottomNavigationView bottomNavigationView = mainActivity2.w1;
                if (bottomNavigationView == null) {
                    mainActivity2.Z1(R.id.navPlan);
                } else {
                    bottomNavigationView.setSelectedItemId(R.id.navPlan);
                }
                break;
            default:
                ((CompanionPairActivity) activity).lambda$onCreate$2(dialogInterface, i);
                break;
        }
    }
}
