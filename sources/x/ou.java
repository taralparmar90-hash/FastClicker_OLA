package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class ou {
    public final vs a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ androidx.lifecycle.b d;

    public ou(androidx.lifecycle.b bVar, vs vsVar) {
        this.d = bVar;
        this.a = vsVar;
    }

    public final void c(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        androidx.lifecycle.b bVar = this.d;
        int i2 = bVar.c;
        bVar.c = i + i2;
        if (!bVar.d) {
            bVar.d = true;
            while (true) {
                try {
                    int i3 = bVar.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } catch (Throwable th) {
                    bVar.d = false;
                    throw th;
                }
            }
            bVar.d = false;
        }
        if (this.b) {
            bVar.c(this);
        }
    }

    public void d() {
    }

    public abstract boolean e();
}
