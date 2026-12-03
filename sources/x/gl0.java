package x;

import android.os.Parcel;
import android.os.Parcelable;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final class gl0 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ gl0(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new hl0(parcel, null);
            case 1:
                return new qe(parcel, null);
            case 2:
                if (parcel.readParcelable(null) == null) {
                    return e.g;
                }
                throw new IllegalStateException("superState must be null");
            case LinkWire.F_EXIT /* 3 */:
                return new ga0(parcel, null);
            case LinkWire.F_ERROR /* 4 */:
                return new o3(parcel, null);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return new d9(parcel, (ClassLoader) null);
            case LinkWire.F_DESTROY /* 6 */:
                return new bx(parcel, null);
            case 7:
                return new bb(parcel, null);
            case 8:
                return new v30(parcel, null);
            case 9:
                return new xz(parcel, null);
            case LinkWire.IN_TAP /* 10 */:
                return new jh0(parcel, (ClassLoader) null);
            default:
                return new ik0(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hl0[i];
            case 1:
                return new qe[i];
            case 2:
                return new e[i];
            case LinkWire.F_EXIT /* 3 */:
                return new ga0[i];
            case LinkWire.F_ERROR /* 4 */:
                return new o3[i];
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return new d9[i];
            case LinkWire.F_DESTROY /* 6 */:
                return new bx[i];
            case 7:
                return new bb[i];
            case 8:
                return new v30[i];
            case 9:
                return new xz[i];
            case LinkWire.IN_TAP /* 10 */:
                return new jh0[i];
            default:
                return new ik0[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return new hl0(parcel, classLoader);
            case 1:
                return new qe(parcel, classLoader);
            case 2:
                if (parcel.readParcelable(classLoader) == null) {
                    return e.g;
                }
                throw new IllegalStateException("superState must be null");
            case LinkWire.F_EXIT /* 3 */:
                return new ga0(parcel, classLoader);
            case LinkWire.F_ERROR /* 4 */:
                return new o3(parcel, classLoader);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return new d9(parcel, classLoader);
            case LinkWire.F_DESTROY /* 6 */:
                return new bx(parcel, classLoader);
            case 7:
                return new bb(parcel, classLoader);
            case 8:
                return new v30(parcel, classLoader);
            case 9:
                return new xz(parcel, classLoader);
            case LinkWire.IN_TAP /* 10 */:
                return new jh0(parcel, classLoader);
            default:
                return new ik0(parcel, classLoader);
        }
    }
}
