package x;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class v9 implements Parcelable {
    public static final Parcelable.Creator<v9> CREATOR = new u1(15);
    public final dz f;
    public final dz g;
    public final u9 h;
    public final dz i;
    public final int j;
    public final int k;
    public final int l;

    public v9(dz dzVar, dz dzVar2, u9 u9Var, dz dzVar3, int i) {
        Objects.requireNonNull(dzVar, "start cannot be null");
        Objects.requireNonNull(dzVar2, "end cannot be null");
        Objects.requireNonNull(u9Var, "validator cannot be null");
        this.f = dzVar;
        this.g = dzVar2;
        this.i = dzVar3;
        this.j = i;
        this.h = u9Var;
        if (dzVar3 != null && dzVar.f.compareTo(dzVar3.f) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (dzVar3 != null && dzVar3.f.compareTo(dzVar2.f) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > un0.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.l = dzVar.d(dzVar2) + 1;
        this.k = (dzVar2.h - dzVar.h) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9)) {
            return false;
        }
        v9 v9Var = (v9) obj;
        return this.f.equals(v9Var.f) && this.g.equals(v9Var.g) && Objects.equals(this.i, v9Var.i) && this.j == v9Var.j && this.h.equals(v9Var.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, this.g, this.i, Integer.valueOf(this.j), this.h});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f, 0);
        parcel.writeParcelable(this.g, 0);
        parcel.writeParcelable(this.i, 0);
        parcel.writeParcelable(this.h, 0);
        parcel.writeInt(this.j);
    }
}
