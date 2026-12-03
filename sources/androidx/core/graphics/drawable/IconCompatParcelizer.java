package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import com.fastclicker.link.core.LinkWire;
import java.nio.charset.Charset;
import x.qo0;
import x.ro0;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(qo0 qo0Var) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.a;
        if (qo0Var.e(1)) {
            i = ((ro0) qo0Var).e.readInt();
        }
        iconCompat.a = i;
        byte[] bArr = iconCompat.c;
        if (qo0Var.e(2)) {
            Parcel parcel = ((ro0) qo0Var).e;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = qo0Var.f(iconCompat.d, 3);
        int i3 = iconCompat.e;
        if (qo0Var.e(4)) {
            i3 = ((ro0) qo0Var).e.readInt();
        }
        iconCompat.e = i3;
        int i4 = iconCompat.f;
        if (qo0Var.e(5)) {
            i4 = ((ro0) qo0Var).e.readInt();
        }
        iconCompat.f = i4;
        iconCompat.g = (ColorStateList) qo0Var.f(iconCompat.g, 6);
        String string = iconCompat.i;
        if (qo0Var.e(7)) {
            string = ((ro0) qo0Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (qo0Var.e(8)) {
            string2 = ((ro0) qo0Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                break;
            case 0:
            default:
                return iconCompat;
            case 1:
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                parcelable = iconCompat.d;
                if (parcelable == null) {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case LinkWire.F_ERROR /* 4 */:
            case LinkWire.F_DESTROY /* 6 */:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case LinkWire.F_EXIT /* 3 */:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
        iconCompat.b = parcelable;
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, qo0 qo0Var) {
        qo0Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
            case 1:
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case LinkWire.F_EXIT /* 3 */:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case LinkWire.F_ERROR /* 4 */:
            case LinkWire.F_DESTROY /* 6 */:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            qo0Var.h(1);
            ((ro0) qo0Var).e.writeInt(i);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            qo0Var.h(2);
            int length = bArr.length;
            Parcel parcel = ((ro0) qo0Var).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            qo0Var.h(3);
            ((ro0) qo0Var).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            qo0Var.h(4);
            ((ro0) qo0Var).e.writeInt(i2);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            qo0Var.h(5);
            ((ro0) qo0Var).e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            qo0Var.h(6);
            ((ro0) qo0Var).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            qo0Var.h(7);
            ((ro0) qo0Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            qo0Var.h(8);
            ((ro0) qo0Var).e.writeString(str2);
        }
    }
}
