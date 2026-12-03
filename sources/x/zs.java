package x;

/* JADX INFO: loaded from: classes.dex */
public final class zs {
    public static bt a(ct ctVar) {
        yn0.m(ctVar, "state");
        int iOrdinal = ctVar.ordinal();
        if (iOrdinal == 1) {
            return bt.ON_CREATE;
        }
        if (iOrdinal == 2) {
            return bt.ON_START;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return bt.ON_RESUME;
    }
}
