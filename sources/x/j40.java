package x;

import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j40 implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ we0 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j40(Object obj, String str, we0 we0Var, int i) {
        this.a = i;
        this.d = obj;
        this.b = str;
        this.c = we0Var;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                m40 m40Var = (m40) obj2;
                String str = this.b;
                m40Var.p(str);
                if (((Boolean) obj).booleanValue()) {
                    m40Var.v(this.c, str, "gesture_completed");
                }
                break;
            default:
                a80 a80Var = (a80) obj2;
                String str2 = this.b;
                we0 we0Var = this.c;
                we0 we0Var2 = (we0) obj;
                String[] strArr = a80.t;
                a80Var.getClass();
                if (we0Var2 != null) {
                    try {
                        a80Var.a.I0("com.rapido.rider", new nv(a80Var, str2, we0Var, we0Var2, 1));
                    } catch (RejectedExecutionException unused) {
                        return;
                    }
                    break;
                }
                break;
        }
    }
}
