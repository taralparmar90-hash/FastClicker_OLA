package x;

import android.view.accessibility.AccessibilityWindowInfo;
import com.fastclicker.link.core.LinkWire;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fa implements ToIntFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ fa(int i) {
        this.a = i;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ((ga) obj).c;
            case 1:
                return ((ga) obj).b;
            case 2:
                return ((AccessibilityWindowInfo) obj).getLayer();
            case LinkWire.F_EXIT /* 3 */:
                return ((fn0) obj).c;
            case LinkWire.F_ERROR /* 4 */:
                return ((fn0) obj).b;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return ((fn0) obj).b;
            case LinkWire.F_DESTROY /* 6 */:
                return ((fn0) obj).c;
            case 7:
                return ((fn0) obj).b;
            case 8:
                return ((fn0) obj).c;
            default:
                return ((fn0) obj).b;
        }
    }
}
