package x;

/* JADX INFO: loaded from: classes.dex */
public interface vp0 {
    default tp0 a(Class cls) {
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    default tp0 b(Class cls, kz kzVar) {
        return a(cls);
    }
}
