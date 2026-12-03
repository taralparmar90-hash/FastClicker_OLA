package x;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes.dex */
public final class o4 extends p4 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ s4 d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(s4 s4Var, Context context) {
        super(s4Var);
        this.d = s4Var;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // x.p4
    public final IntentFilter c() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
    
        if (r1.a != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        if (r1 < 22) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return 1;
     */
    @Override // x.p4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d() {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.o4.d():int");
    }

    @Override // x.p4
    public final void f() {
        int i = this.c;
        s4 s4Var = this.d;
        switch (i) {
            case 0:
                s4Var.l(true, true);
                break;
            default:
                s4Var.l(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(s4 s4Var, z1 z1Var) {
        super(s4Var);
        this.d = s4Var;
        this.e = z1Var;
    }
}
