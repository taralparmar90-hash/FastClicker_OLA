package x;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ek implements yj0, t7, ke, eh, f70 {
    public static final ek e = new ek();
    public static final ek f = new ek();
    public static final ek g = new ek();
    public static final ek h = new ek();
    public static final ek i = new ek();

    public ek(int i2, long j, String str) {
        SystemClock.elapsedRealtimeNanos();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // x.yj0
    public int a(int i2, CharSequence charSequence) {
        int i3 = 0;
        i3 = 2;
        for (int i4 = 0; i4 < i2 && i3 == 2; i4++) {
            byte directionality = Character.getDirectionality(charSequence.charAt(i4));
            ak0 ak0Var = bk0.a;
            if (directionality == 0) {
                i3 = 1;
                continue;
            } else if (directionality != 1 && directionality != 2) {
                switch (directionality) {
                    case 14:
                    case 15:
                        i3 = 1;
                        continue;
                    case 16:
                    case 17:
                        break;
                    default:
                        i3 = 2;
                        continue;
                }
            }
        }
        return i3;
    }

    public List b(String str) throws UnknownHostException {
        yn0.m(str, "hostname");
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            yn0.l(allByName, "getAllByName(hostname)");
            int length = allByName.length;
            if (length != 0) {
                return length != 1 ? new ArrayList(new w6(allByName, false)) : oo0.w0(allByName[0]);
            }
            return qj.f;
        } catch (NullPointerException e2) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e2);
            throw unknownHostException;
        }
    }

    public ek(RecyclerView recyclerView) {
    }
}
