package x;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ga0 extends e {
    public static final Parcelable.Creator<ga0> CREATOR = new gl0(3);
    public Parcelable h;

    public ga0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.h = parcel.readParcelable(classLoader == null ? x90.class.getClassLoader() : classLoader);
    }

    @Override // x.e, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.h, 0);
    }
}
