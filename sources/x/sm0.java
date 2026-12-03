package x;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class sm0 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final aj0 b;
    public volatile int c = 0;

    public sm0(aj0 aj0Var, int i) {
        this.b = aj0Var;
        this.a = i;
    }

    public final int a(int i) {
        yy yyVarC = c();
        int iA = yyVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        Object obj = yyVarC.d;
        int i2 = iA + yyVarC.a;
        return ((ByteBuffer) obj).getInt((i * 4) + ((ByteBuffer) obj).getInt(i2) + i2 + 4);
    }

    public final int b() {
        yy yyVarC = c();
        int iA = yyVarC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i = iA + yyVarC.a;
        return ((ByteBuffer) yyVarC.d).getInt(((ByteBuffer) yyVarC.d).getInt(i) + i);
    }

    public final yy c() {
        ThreadLocal threadLocal = d;
        yy yyVar = (yy) threadLocal.get();
        if (yyVar == null) {
            yyVar = new yy();
            threadLocal.set(yyVar);
        }
        zy zyVar = (zy) this.b.a;
        int iA = zyVar.a(6);
        if (iA != 0) {
            int i = iA + zyVar.a;
            int i2 = (this.a * 4) + ((ByteBuffer) zyVar.d).getInt(i) + i + 4;
            yyVar.b(((ByteBuffer) zyVar.d).getInt(i2) + i2, (ByteBuffer) zyVar.d);
        }
        return yyVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        yy yyVarC = c();
        int iA = yyVarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) yyVarC.d).getInt(iA + yyVarC.a) : 0));
        sb.append(", codepoints:");
        int iB = b();
        for (int i = 0; i < iB; i++) {
            sb.append(Integer.toHexString(a(i)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
