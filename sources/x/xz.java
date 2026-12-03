package x;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class xz extends e {
    public static final Parcelable.Creator<xz> CREATOR = new gl0(9);
    public Bundle h;

    public xz(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.h = parcel.readBundle(classLoader == null ? xz.class.getClassLoader() : classLoader);
    }

    @Override // x.e, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        parcel.writeBundle(this.h);
    }
}
