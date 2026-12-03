package x;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class bx extends e {
    public static final Parcelable.Creator<bx> CREATOR = new gl0(6);
    public boolean h;

    public bx(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            bx.class.getClassLoader();
        }
        this.h = parcel.readInt() == 1;
    }

    @Override // x.e, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, i);
        parcel.writeInt(this.h ? 1 : 0);
    }
}
