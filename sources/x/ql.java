package x;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityWindowInfo;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ql implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ ql(int i) {
        this.a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 1:
                String[] strArr = e10.a;
                return Integer.compare(((Integer) ((Object[]) obj)[0]).intValue(), ((Integer) ((Object[]) obj2)[0]).intValue());
            case 2:
                Object[] objArr = (Object[]) obj;
                Object[] objArr2 = (Object[]) obj2;
                String[] strArr2 = e10.a;
                int iCompare = Integer.compare(((Integer) objArr[0]).intValue(), ((Integer) objArr2[0]).intValue());
                return iCompare != 0 ? iCompare : Integer.compare(((Integer) objArr[1]).intValue(), ((Integer) objArr2[1]).intValue());
            case LinkWire.F_EXIT /* 3 */:
                ke0 ke0Var = (ke0) obj;
                ke0 ke0Var2 = (ke0) obj2;
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                Rect rect = ke0Var.a;
                int i2 = rect.top;
                int i3 = rect.left;
                boolean zIsEmpty = rect.isEmpty();
                int i4 = ke0Var.b;
                Rect rect2 = ke0Var2.a;
                return oo0.t(i2, i3, zIsEmpty, i4, rect2.top, rect2.left, rect2.isEmpty(), ke0Var2.b);
            case LinkWire.F_ERROR /* 4 */:
                ke0 ke0Var3 = (ke0) obj;
                ke0 ke0Var4 = (ke0) obj2;
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                int i5 = ke0Var3.a.left;
                int i6 = ke0Var4.a.left;
                return i5 != i6 ? Integer.compare(i5, i6) : Integer.compare(ke0Var3.b, ke0Var4.b);
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
                int iS = va0.s((String) obj, null);
                int iS2 = va0.s((String) obj2, null);
                if (iS < 0) {
                    iS = Integer.MAX_VALUE;
                }
                if (iS2 < 0) {
                    iS2 = Integer.MAX_VALUE;
                }
                return Integer.compare(iS, iS2);
            case LinkWire.F_DESTROY /* 6 */:
                AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj;
                AccessibilityWindowInfo accessibilityWindowInfo2 = (AccessibilityWindowInfo) obj2;
                RideAutoAcceptService rideAutoAcceptService4 = RideAutoAcceptService.O4;
                if (accessibilityWindowInfo == null) {
                    return accessibilityWindowInfo2 == null ? 0 : 1;
                }
                if (accessibilityWindowInfo2 == null) {
                    return -1;
                }
                return Integer.compare(accessibilityWindowInfo2.getLayer(), accessibilityWindowInfo.getLayer());
            case 7:
                RideAutoAcceptService rideAutoAcceptService5 = RideAutoAcceptService.O4;
                return Integer.compare(((AccessibilityWindowInfo) obj2).getLayer(), ((AccessibilityWindowInfo) obj).getLayer());
            case 8:
                qe0 qe0Var = (qe0) obj;
                qe0 qe0Var2 = (qe0) obj2;
                RideAutoAcceptService rideAutoAcceptService6 = RideAutoAcceptService.O4;
                Rect rect3 = qe0Var.a;
                int i7 = rect3.top;
                int i8 = rect3.left;
                boolean zIsEmpty2 = rect3.isEmpty();
                int i9 = qe0Var.c;
                Rect rect4 = qe0Var2.a;
                return oo0.t(i7, i8, zIsEmpty2, i9, rect4.top, rect4.left, rect4.isEmpty(), qe0Var2.c);
            default:
                RideAutoAcceptService rideAutoAcceptService7 = RideAutoAcceptService.O4;
                Rect rect5 = ((je0) obj).a;
                int i10 = rect5.top;
                Rect rect6 = ((je0) obj2).a;
                int i11 = rect6.top;
                return i10 != i11 ? Integer.compare(i10, i11) : Integer.compare(rect5.left, rect6.left);
        }
    }
}
