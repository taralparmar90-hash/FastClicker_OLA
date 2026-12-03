package x;

/* JADX INFO: loaded from: classes.dex */
public enum e70 {
    g("http/1.0"),
    h("http/1.1"),
    i("spdy/3.1"),
    j("h2"),
    k("h2_prior_knowledge"),
    l("quic");

    public final String f;

    e70(String str) {
        this.f = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f;
    }
}
