package x;

import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public final class uu implements tu {
    public final LocaleList a;

    public uu(Object obj) {
        this.a = (LocaleList) obj;
    }

    @Override // x.tu
    public final Object a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return this.a.equals(((tu) obj).a());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
