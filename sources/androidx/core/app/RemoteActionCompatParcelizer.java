package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import x.qo0;
import x.ro0;
import x.so0;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(qo0 qo0Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        so0 so0VarG = remoteActionCompat.a;
        if (qo0Var.e(1)) {
            so0VarG = qo0Var.g();
        }
        remoteActionCompat.a = (IconCompat) so0VarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (qo0Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ro0) qo0Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (qo0Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ro0) qo0Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) qo0Var.f(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        if (qo0Var.e(5)) {
            z = ((ro0) qo0Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z;
        boolean z2 = remoteActionCompat.f;
        if (qo0Var.e(6)) {
            z2 = ((ro0) qo0Var).e.readInt() != 0;
        }
        remoteActionCompat.f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, qo0 qo0Var) {
        qo0Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        qo0Var.h(1);
        qo0Var.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        qo0Var.h(2);
        Parcel parcel = ((ro0) qo0Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        qo0Var.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        qo0Var.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        qo0Var.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        qo0Var.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
