package x;

import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o40 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ int h;
    public final /* synthetic */ int i;

    public /* synthetic */ o40(Object obj, int i, int i2, int i3) {
        this.f = i3;
        this.g = obj;
        this.h = i;
        this.i = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = this.i;
        int i3 = this.h;
        Object obj = this.g;
        switch (i) {
            case 0:
                ((w40) ((t40) obj).a).a(i3, i2);
                break;
            case 1:
                ((w40) ((t40) obj).a).a(i3, i2);
                break;
            default:
                RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
                ((RideAutoAcceptService) obj).Y1(i3, i2);
                break;
        }
    }
}
