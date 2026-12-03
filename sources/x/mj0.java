package x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class mj0 {
    public static final mj0 f;
    public static final mj0 g;
    public static final mj0 h;
    public static final /* synthetic */ mj0[] i;

    static {
        mj0 mj0Var = new mj0("FORCE_NONE", 0);
        f = mj0Var;
        mj0 mj0Var2 = new mj0("FORCE_SQUARE", 1);
        g = mj0Var2;
        mj0 mj0Var3 = new mj0("FORCE_RECTANGLE", 2);
        h = mj0Var3;
        i = new mj0[]{mj0Var, mj0Var2, mj0Var3};
    }

    public static mj0 valueOf(String str) {
        return (mj0) Enum.valueOf(mj0.class, str);
    }

    public static mj0[] values() {
        return (mj0[]) i.clone();
    }
}
