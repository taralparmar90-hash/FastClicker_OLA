package x;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class dz implements Comparable, Parcelable {
    public static final Parcelable.Creator<dz> CREATOR = new u1(17);
    public final Calendar f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public String l;

    public dz(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarB = un0.b(calendar);
        this.f = calendarB;
        this.g = calendarB.get(2);
        this.h = calendarB.get(1);
        this.i = calendarB.getMaximum(7);
        this.j = calendarB.getActualMaximum(5);
        this.k = calendarB.getTimeInMillis();
    }

    public static dz a(int i, int i2) {
        Calendar calendarD = un0.d(null);
        calendarD.set(1, i);
        calendarD.set(2, i2);
        return new dz(calendarD);
    }

    public static dz b(long j) {
        Calendar calendarD = un0.d(null);
        calendarD.setTimeInMillis(j);
        return new dz(calendarD);
    }

    public final String c() {
        if (this.l == null) {
            this.l = un0.a("yMMMM", Locale.getDefault()).format(new Date(this.f.getTimeInMillis()));
        }
        return this.l;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f.compareTo(((dz) obj).f);
    }

    public final int d(dz dzVar) {
        if (!(this.f instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (dzVar.g - this.g) + ((dzVar.h - this.h) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) obj;
        return this.g == dzVar.g && this.h == dzVar.h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.g), Integer.valueOf(this.h)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.h);
        parcel.writeInt(this.g);
    }
}
