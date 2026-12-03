package x;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d8 {
    public static final d8 f;
    public static final d8 g;
    public static final d8 h;
    public static final d8 i;
    public static final d8 j;
    public static final d8 k;
    public static final d8 l;
    public static final d8 m;
    public static final d8 n;
    public static final d8 o;
    public static final d8 p;
    public static final d8 q;
    public static final d8 r;
    public static final /* synthetic */ d8[] s;

    static {
        d8 d8Var = new d8("AZTEC", 0);
        f = d8Var;
        d8 d8Var2 = new d8("CODABAR", 1);
        g = d8Var2;
        d8 d8Var3 = new d8("CODE_39", 2);
        h = d8Var3;
        d8 d8Var4 = new d8("CODE_93", 3);
        i = d8Var4;
        d8 d8Var5 = new d8("CODE_128", 4);
        j = d8Var5;
        d8 d8Var6 = new d8("DATA_MATRIX", 5);
        k = d8Var6;
        d8 d8Var7 = new d8("EAN_8", 6);
        l = d8Var7;
        d8 d8Var8 = new d8("EAN_13", 7);
        m = d8Var8;
        d8 d8Var9 = new d8("ITF", 8);
        n = d8Var9;
        d8 d8Var10 = new d8("MAXICODE", 9);
        d8 d8Var11 = new d8("PDF_417", 10);
        o = d8Var11;
        d8 d8Var12 = new d8("QR_CODE", 11);
        p = d8Var12;
        d8 d8Var13 = new d8("RSS_14", 12);
        d8 d8Var14 = new d8("RSS_EXPANDED", 13);
        d8 d8Var15 = new d8("UPC_A", 14);
        q = d8Var15;
        d8 d8Var16 = new d8("UPC_E", 15);
        r = d8Var16;
        s = new d8[]{d8Var, d8Var2, d8Var3, d8Var4, d8Var5, d8Var6, d8Var7, d8Var8, d8Var9, d8Var10, d8Var11, d8Var12, d8Var13, d8Var14, d8Var15, d8Var16, new d8("UPC_EAN_EXTENSION", 16)};
    }

    public static d8 valueOf(String str) {
        return (d8) Enum.valueOf(d8.class, str);
    }

    public static d8[] values() {
        return (d8[]) s.clone();
    }
}
