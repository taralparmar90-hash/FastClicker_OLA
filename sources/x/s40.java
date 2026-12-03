package x;

import android.os.Bundle;
import moe.shizuku.server.IShizukuApplication;

/* JADX INFO: loaded from: classes.dex */
public final class s40 extends IShizukuApplication.Stub {
    @Override // moe.shizuku.server.IShizukuApplication
    public final void bindApplication(Bundle bundle) {
        y40.c = bundle.getInt("shizuku:attach-reply-uid", -1);
        bundle.getInt("shizuku:attach-reply-version", -1);
        bundle.getInt("shizuku:attach-reply-patch-version", -1);
        bundle.getString("shizuku:attach-reply-secontext");
        y40.d = bundle.getBoolean("shizuku:attach-reply-permission-granted", false);
        y40.e = bundle.getBoolean("shizuku:attach-reply-should-show-request-permission-rationale", false);
        y40.r();
    }

    @Override // moe.shizuku.server.IShizukuApplication
    public final void dispatchRequestPermissionResult(int i, Bundle bundle) {
        boolean z = bundle.getBoolean("shizuku:request-permission-reply-allowed", false);
        y40.d = z;
        y40.s(i, z ? 0 : -1);
    }

    @Override // moe.shizuku.server.IShizukuApplication
    public final void showPermissionConfirmation(int i, int i2, String str, int i3) {
    }
}
