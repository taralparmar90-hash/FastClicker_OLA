package x;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.fastclicker.link.PowerLinkPairingService;
import com.fastclicker.link.PowerLinkWatchdogService;

/* JADX INFO: loaded from: classes.dex */
public final class vl extends ContentObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl(Handler handler, Context context) {
        super(handler);
        this.a = 1;
        this.b = context;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        switch (this.a) {
            case 1:
                Handler handler = v50.G;
                handler.removeCallbacksAndMessages(null);
                handler.postDelayed(new fh(7, this), 150L);
                break;
            case 2:
                try {
                    int i = Settings.Global.getInt(((PowerLinkWatchdogService) this.b).getContentResolver(), "adb_wifi_enabled", 0);
                    ((PowerLinkWatchdogService) this.b).e();
                    if (i != 1 && PowerLinkPairingService.m && !v50.S()) {
                        PowerLinkPairingService.e((PowerLinkWatchdogService) this.b);
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(Object obj, Handler handler, int i) {
        super(handler);
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        switch (this.a) {
            case 0:
                ((wl) this.b).c();
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}
