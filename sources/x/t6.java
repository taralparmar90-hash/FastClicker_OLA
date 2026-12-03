package x;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.fastclicker.CompanionPairActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t6 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Activity g;
    public final /* synthetic */ Object h;

    public /* synthetic */ t6(int i, Activity activity, Object obj) {
        this.f = i;
        this.g = activity;
        this.h = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f;
        Object obj = this.h;
        Activity activity = this.g;
        switch (i2) {
            case 0:
                try {
                    activity.startActivity(new Intent("android.intent.action.VIEW", (Uri) obj).addFlags(268435456));
                } catch (Exception unused) {
                    Toast.makeText(activity, "No browser found. Open fastclicker.online manually.", 1).show();
                    return;
                }
                break;
            default:
                ((CompanionPairActivity) activity).lambda$onCreate$1((JSONObject) obj, dialogInterface, i);
                break;
        }
    }
}
