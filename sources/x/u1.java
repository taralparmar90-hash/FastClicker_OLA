package x;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new v1(parcel);
            case 1:
                j1 j1Var = new j1();
                j1Var.f = parcel.readInt();
                return j1Var;
            case 2:
                r5 r5Var = new r5(parcel);
                r5Var.f = parcel.readByte() != 0;
                return r5Var;
            case LinkWire.F_EXIT /* 3 */:
                c00 c00Var = new c00(parcel);
                c00Var.f = parcel.readInt();
                return c00Var;
            case LinkWire.F_ERROR /* 4 */:
                return new y7(parcel);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return new z7(parcel);
            case LinkWire.F_DESTROY /* 6 */:
                gn gnVar = new gn();
                gnVar.f = parcel.readString();
                gnVar.g = parcel.readInt();
                return gnVar;
            case 7:
                kn knVar = new kn();
                knVar.j = null;
                knVar.k = new ArrayList();
                knVar.l = new ArrayList();
                knVar.f = parcel.createStringArrayList();
                knVar.g = parcel.createStringArrayList();
                knVar.h = (y7[]) parcel.createTypedArray(y7.CREATOR);
                knVar.i = parcel.readInt();
                knVar.j = parcel.readString();
                knVar.k = parcel.createStringArrayList();
                knVar.l = parcel.createTypedArrayList(z7.CREATOR);
                knVar.m = parcel.createTypedArrayList(gn.CREATOR);
                return knVar;
            case 8:
                return new nn(parcel);
            case 9:
                pt ptVar = new pt();
                ptVar.f = parcel.readInt();
                ptVar.g = parcel.readInt();
                ptVar.h = parcel.readInt() == 1;
                return ptVar;
            case LinkWire.IN_TAP /* 10 */:
                fi0 fi0Var = new fi0();
                fi0Var.f = parcel.readInt();
                fi0Var.g = parcel.readInt();
                fi0Var.i = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    fi0Var.h = iArr;
                    parcel.readIntArray(iArr);
                }
                return fi0Var;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                gi0 gi0Var = new gi0();
                gi0Var.f = parcel.readInt();
                gi0Var.g = parcel.readInt();
                int i2 = parcel.readInt();
                gi0Var.h = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    gi0Var.i = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i3 = parcel.readInt();
                gi0Var.j = i3;
                if (i3 > 0) {
                    int[] iArr3 = new int[i3];
                    gi0Var.k = iArr3;
                    parcel.readIntArray(iArr3);
                }
                gi0Var.m = parcel.readInt() == 1;
                gi0Var.n = parcel.readInt() == 1;
                gi0Var.o = parcel.readInt() == 1;
                gi0Var.l = parcel.readArrayList(fi0.class.getClassLoader());
                return gi0Var;
            case LinkWire.IN_SWIPE /* 12 */:
                return new ParcelImpl(parcel);
            case LinkWire.IN_PING /* 13 */:
                b8 b8Var = new b8();
                b8Var.n = 255;
                b8Var.p = -2;
                b8Var.q = -2;
                b8Var.r = -2;
                b8Var.y = Boolean.TRUE;
                b8Var.f = parcel.readInt();
                b8Var.g = (Integer) parcel.readSerializable();
                b8Var.h = (Integer) parcel.readSerializable();
                b8Var.i = (Integer) parcel.readSerializable();
                b8Var.j = (Integer) parcel.readSerializable();
                b8Var.k = (Integer) parcel.readSerializable();
                b8Var.l = (Integer) parcel.readSerializable();
                b8Var.m = (Integer) parcel.readSerializable();
                b8Var.n = parcel.readInt();
                b8Var.o = parcel.readString();
                b8Var.p = parcel.readInt();
                b8Var.q = parcel.readInt();
                b8Var.r = parcel.readInt();
                b8Var.t = parcel.readString();
                b8Var.u = parcel.readString();
                b8Var.v = parcel.readInt();
                b8Var.f16x = (Integer) parcel.readSerializable();
                b8Var.z = (Integer) parcel.readSerializable();
                b8Var.A = (Integer) parcel.readSerializable();
                b8Var.B = (Integer) parcel.readSerializable();
                b8Var.C = (Integer) parcel.readSerializable();
                b8Var.D = (Integer) parcel.readSerializable();
                b8Var.E = (Integer) parcel.readSerializable();
                b8Var.H = (Integer) parcel.readSerializable();
                b8Var.F = (Integer) parcel.readSerializable();
                b8Var.G = (Integer) parcel.readSerializable();
                b8Var.y = (Boolean) parcel.readSerializable();
                b8Var.s = (Locale) parcel.readSerializable();
                b8Var.I = (Boolean) parcel.readSerializable();
                return b8Var;
            case 14:
                nx nxVar = new nx(parcel);
                nxVar.f = ((Integer) parcel.readValue(nx.class.getClassLoader())).intValue();
                return nxVar;
            case 15:
                return new v9((dz) parcel.readParcelable(dz.class.getClassLoader()), (dz) parcel.readParcelable(dz.class.getClassLoader()), (u9) parcel.readParcelable(u9.class.getClassLoader()), (dz) parcel.readParcelable(dz.class.getClassLoader()), parcel.readInt());
            case 16:
                return new jf(parcel.readLong());
            case 17:
                return dz.a(parcel.readInt(), parcel.readInt());
            case 18:
                tz tzVar = new tz();
                tzVar.f = parcel.readInt();
                tzVar.g = (v30) parcel.readParcelable(tz.class.getClassLoader());
                return tzVar;
            default:
                return new pk0(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v1[i];
            case 1:
                return new j1[i];
            case 2:
                return new r5[i];
            case LinkWire.F_EXIT /* 3 */:
                return new c00[i];
            case LinkWire.F_ERROR /* 4 */:
                return new y7[i];
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return new z7[i];
            case LinkWire.F_DESTROY /* 6 */:
                return new gn[i];
            case 7:
                return new kn[i];
            case 8:
                return new nn[i];
            case 9:
                return new pt[i];
            case LinkWire.IN_TAP /* 10 */:
                return new fi0[i];
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                return new gi0[i];
            case LinkWire.IN_SWIPE /* 12 */:
                return new ParcelImpl[i];
            case LinkWire.IN_PING /* 13 */:
                return new b8[i];
            case 14:
                return new nx[i];
            case 15:
                return new v9[i];
            case 16:
                return new jf[i];
            case 17:
                return new dz[i];
            case 18:
                return new tz[i];
            default:
                return new pk0[i];
        }
    }
}
