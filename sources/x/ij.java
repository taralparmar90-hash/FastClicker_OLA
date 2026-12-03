package x;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ij {
    public int a = 1;
    public final az b;
    public az c;
    public az d;
    public int e;
    public int f;
    public final boolean g;
    public final int[] h;

    public ij(az azVar, boolean z, int[] iArr) {
        this.b = azVar;
        this.c = azVar;
        this.g = z;
        this.h = iArr;
    }

    public final void a() {
        this.a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        int[] iArr;
        yy yyVarC = this.c.b.c();
        int iA = yyVarC.a(6);
        if ((iA == 0 || ((ByteBuffer) yyVarC.d).get(iA + yyVarC.a) == 0) && this.e != 65039) {
            return this.g && ((iArr = this.h) == null || Arrays.binarySearch(iArr, this.c.b.a(0)) < 0);
        }
        return true;
    }
}
