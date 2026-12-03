package x;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class ce implements de {
    public final ContentInfo.Builder f;

    public ce(ClipData clipData, int i) {
        this.f = v8.e(clipData, i);
    }

    @Override // x.de
    public final ge a() {
        return new ge(new vs(this.f.build()));
    }

    @Override // x.de
    public final void b(Bundle bundle) {
        this.f.setExtras(bundle);
    }

    @Override // x.de
    public final void d(Uri uri) {
        this.f.setLinkUri(uri);
    }

    @Override // x.de
    public final void e(int i) {
        this.f.setFlags(i);
    }
}
