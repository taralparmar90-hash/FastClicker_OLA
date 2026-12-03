package x;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zr implements u10 {
    public final /* synthetic */ Object a;

    public /* synthetic */ zr(Object obj) {
        this.a = obj;
    }

    @Override // x.u10
    public boolean a() {
        RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) this.a;
        RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
        return rideAutoAcceptService.N6();
    }

    public boolean b(vs vsVar, int i, Bundle bundle) {
        View view = (View) this.a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ds) vsVar.g).a();
                Parcelable parcelable = (Parcelable) ((ds) vsVar.g).d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        ClipData clipData = new ClipData(((ds) vsVar.g).c(), new ClipData.Item(((ds) vsVar.g).e()));
        de ceVar = i2 >= 31 ? new ce(clipData, 2) : new ee(clipData, 2);
        ceVar.d(((ds) vsVar.g).b());
        ceVar.b(bundle);
        return lp0.h(view, ceVar.a()) == null;
    }
}
