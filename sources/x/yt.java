package x;

import android.os.Parcel;
import android.os.Parcelable;
import com.fastclicker.link.core.LinkRemoteProcess;

/* JADX INFO: loaded from: classes.dex */
public final class yt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return new LinkRemoteProcess(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new LinkRemoteProcess[i];
    }
}
