package x;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class qi0 extends IOException {
    public final bk f;

    public qi0(bk bkVar) {
        super("stream was reset: " + bkVar);
        this.f = bkVar;
    }
}
