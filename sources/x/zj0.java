package x;

/* JADX INFO: loaded from: classes.dex */
public abstract class zj0 {
    public final yj0 a;

    public zj0(ek ekVar) {
        this.a = ekVar;
    }

    public abstract boolean a();

    public final boolean b(int i, CharSequence charSequence) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        yj0 yj0Var = this.a;
        if (yj0Var == null) {
            return a();
        }
        int iA = yj0Var.a(i, charSequence);
        if (iA == 0) {
            return true;
        }
        if (iA != 1) {
            return a();
        }
        return false;
    }
}
