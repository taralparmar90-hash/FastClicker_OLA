package x;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class y7 implements Parcelable {
    public static final Parcelable.Creator<y7> CREATOR = new u1(4);
    public final int[] f;
    public final ArrayList g;
    public final int[] h;
    public final int[] i;
    public final int j;
    public final String k;
    public final int l;
    public final int m;
    public final CharSequence n;
    public final int o;
    public final CharSequence p;
    public final ArrayList q;
    public final ArrayList r;
    public final boolean s;

    public y7(Parcel parcel) {
        this.f = parcel.createIntArray();
        this.g = parcel.createStringArrayList();
        this.h = parcel.createIntArray();
        this.i = parcel.createIntArray();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.n = (CharSequence) creator.createFromParcel(parcel);
        this.o = parcel.readInt();
        this.p = (CharSequence) creator.createFromParcel(parcel);
        this.q = parcel.createStringArrayList();
        this.r = parcel.createStringArrayList();
        this.s = parcel.readInt() != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f);
        parcel.writeStringList(this.g);
        parcel.writeIntArray(this.h);
        parcel.writeIntArray(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        TextUtils.writeToParcel(this.n, parcel, 0);
        parcel.writeInt(this.o);
        TextUtils.writeToParcel(this.p, parcel, 0);
        parcel.writeStringList(this.q);
        parcel.writeStringList(this.r);
        parcel.writeInt(this.s ? 1 : 0);
    }

    public y7(x7 x7Var) {
        int size = x7Var.a.size();
        this.f = new int[size * 6];
        if (!x7Var.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.g = new ArrayList(size);
        this.h = new int[size];
        this.i = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            sn snVar = (sn) x7Var.a.get(i2);
            int i3 = i + 1;
            this.f[i] = snVar.a;
            ArrayList arrayList = this.g;
            rm rmVar = snVar.b;
            arrayList.add(rmVar != null ? rmVar.j : null);
            int[] iArr = this.f;
            iArr[i3] = snVar.c ? 1 : 0;
            iArr[i + 2] = snVar.d;
            iArr[i + 3] = snVar.e;
            int i4 = i + 5;
            iArr[i + 4] = snVar.f;
            i += 6;
            iArr[i4] = snVar.g;
            this.h[i2] = snVar.h.ordinal();
            this.i[i2] = snVar.i.ordinal();
        }
        this.j = x7Var.f;
        this.k = x7Var.h;
        this.l = x7Var.r;
        this.m = x7Var.i;
        this.n = x7Var.j;
        this.o = x7Var.k;
        this.p = x7Var.l;
        this.q = x7Var.m;
        this.r = x7Var.n;
        this.s = x7Var.o;
    }
}
