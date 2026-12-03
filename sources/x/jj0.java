package x;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class jj0 extends si {
    public final /* synthetic */ int a = 1;
    public final WeakReference b;

    public jj0(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // x.si
    public final void a() {
        switch (this.a) {
            case 0:
                kj0 kj0Var = (kj0) this.b.get();
                if (kj0Var != null) {
                    kj0Var.c();
                }
                break;
        }
    }

    @Override // x.si
    public final void b() {
        WeakReference weakReference = this.b;
        switch (this.a) {
            case 0:
                kj0 kj0Var = (kj0) weakReference.get();
                if (kj0Var != null) {
                    kj0Var.c();
                }
                break;
            default:
                mj.a((EditText) weakReference.get(), 1);
                break;
        }
    }

    public jj0(kj0 kj0Var) {
        this.b = new WeakReference(kj0Var);
    }
}
