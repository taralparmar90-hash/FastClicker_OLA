package x;

import android.content.Context;
import com.fastclicker.link.core.LinkWire;
import java.util.function.BooleanSupplier;

/* JADX INFO: loaded from: classes.dex */
public final class i50 implements BooleanSupplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ i50(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        switch (this.a) {
            case 0:
                return v50.t(this.b);
            case 1:
                return n50.f(this.b);
            case 2:
                return n50.t(this.b);
            case LinkWire.F_EXIT /* 3 */:
                return v50.t(this.b);
            case LinkWire.F_ERROR /* 4 */:
                return n50.t(this.b);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return n50.c(this.b);
            case LinkWire.F_DESTROY /* 6 */:
                return n50.p(this.b);
            default:
                v50.v = 0L;
                return v50.G();
        }
    }
}
