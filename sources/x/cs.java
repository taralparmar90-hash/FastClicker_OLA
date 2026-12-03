package x;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class cs implements ds {
    public final InputContentInfo f;

    public cs(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f = new InputContentInfo(uri, clipDescription, uri2);
    }

    @Override // x.ds
    public final void a() {
        this.f.requestPermission();
    }

    @Override // x.ds
    public final Uri b() {
        return this.f.getLinkUri();
    }

    @Override // x.ds
    public final ClipDescription c() {
        return this.f.getDescription();
    }

    @Override // x.ds
    public final Object d() {
        return this.f;
    }

    @Override // x.ds
    public final Uri e() {
        return this.f.getContentUri();
    }

    public cs(Object obj) {
        this.f = (InputContentInfo) obj;
    }
}
