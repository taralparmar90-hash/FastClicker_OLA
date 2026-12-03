package x;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ee implements de, fe {
    public final /* synthetic */ int f = 0;
    public final ClipData g;
    public final int h;
    public int i;
    public Uri j;
    public Bundle k;

    public ee(ClipData clipData, int i) {
        this.g = clipData;
        this.h = i;
    }

    @Override // x.de
    public final ge a() {
        return new ge(new ee(this));
    }

    @Override // x.de
    public final void b(Bundle bundle) {
        this.k = bundle;
    }

    @Override // x.fe
    public final ClipData c() {
        return this.g;
    }

    @Override // x.de
    public final void d(Uri uri) {
        this.j = uri;
    }

    @Override // x.de
    public final void e(int i) {
        this.i = i;
    }

    @Override // x.fe
    public final int f() {
        return this.i;
    }

    @Override // x.fe
    public final ContentInfo h() {
        return null;
    }

    @Override // x.fe
    public final int m() {
        return this.h;
    }

    public final String toString() {
        String strValueOf;
        String str;
        switch (this.f) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(this.g.getDescription());
                sb.append(", source=");
                int i = this.h;
                if (i == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i != 4) {
                    strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.i;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (this.j == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + this.j.toString().length() + ")";
                }
                sb.append(str);
                return th0.j(sb, this.k != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public ee(ee eeVar) {
        ClipData clipData = eeVar.g;
        clipData.getClass();
        this.g = clipData;
        int i = eeVar.h;
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 5));
        }
        if (i > 5) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 5));
        }
        this.h = i;
        int i2 = eeVar.i;
        if ((i2 & 1) == i2) {
            this.i = i2;
            this.j = eeVar.j;
            this.k = eeVar.k;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }
}
