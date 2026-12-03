package x;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class mg implements Iterator {
    public int a = -1;
    public int b;
    public int c;
    public js d;
    public int e;
    public final /* synthetic */ ng f;

    public mg(ng ngVar) {
        this.f = ngVar;
        int i = ngVar.b;
        int length = ngVar.a.length();
        if (length < 0) {
            throw new IllegalArgumentException(th0.g("Cannot coerce value to an empty range: maximum ", length, " is less than minimum 0."));
        }
        if (i < 0) {
            i = 0;
        } else if (i > length) {
            i = length;
        }
        this.b = i;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x007e  */
    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public final void a() {
        Integer numValueOf;
        vi0 vi0Var;
        u30 u30VarC;
        js jsVar;
        int i = this.c;
        if (i < 0) {
            this.a = 0;
            this.d = null;
            return;
        }
        ng ngVar = this.f;
        int i2 = ngVar.c;
        CharSequence charSequence = ngVar.a;
        if (i2 > 0) {
            int i3 = this.e + 1;
            this.e = i3;
            if (i3 < i2) {
                if (i > charSequence.length()) {
                    jsVar = new js(this.b, wi0.W(charSequence), 1);
                } else {
                    numValueOf = Integer.valueOf(this.c);
                    vi0Var = (vi0) ngVar.d;
                    switch (vi0Var.f) {
                        case 0:
                            u30VarC = vi0Var.c(numValueOf.intValue(), charSequence);
                            break;
                        default:
                            u30VarC = vi0Var.c(numValueOf.intValue(), charSequence);
                            break;
                    }
                    if (u30VarC == null) {
                        jsVar = new js(this.b, wi0.W(charSequence), 1);
                    } else {
                        int iIntValue = ((Number) u30VarC.f).intValue();
                        int iIntValue2 = ((Number) u30VarC.g).intValue();
                        this.d = yn0.n0(this.b, iIntValue);
                        int i4 = iIntValue + iIntValue2;
                        this.b = i4;
                        this.c = i4 + (iIntValue2 == 0 ? 1 : 0);
                    }
                }
                this.d = jsVar;
                this.c = -1;
            } else {
                jsVar = new js(this.b, wi0.W(charSequence), 1);
                this.d = jsVar;
                this.c = -1;
            }
        } else {
            if (i > charSequence.length()) {
                jsVar = new js(this.b, wi0.W(charSequence), 1);
            } else {
                numValueOf = Integer.valueOf(this.c);
                vi0Var = (vi0) ngVar.d;
                switch (vi0Var.f) {
                    case 0:
                        u30VarC = vi0Var.c(numValueOf.intValue(), charSequence);
                        break;
                    default:
                        u30VarC = vi0Var.c(numValueOf.intValue(), charSequence);
                        break;
                }
                if (u30VarC == null) {
                    jsVar = new js(this.b, wi0.W(charSequence), 1);
                } else {
                    int iIntValue3 = ((Number) u30VarC.f).intValue();
                    int iIntValue4 = ((Number) u30VarC.g).intValue();
                    this.d = yn0.n0(this.b, iIntValue3);
                    int i5 = iIntValue3 + iIntValue4;
                    this.b = i5;
                    this.c = i5 + (iIntValue4 == 0 ? 1 : 0);
                }
            }
            this.d = jsVar;
            this.c = -1;
        }
        this.a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a == -1) {
            a();
        }
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.a == -1) {
            a();
        }
        if (this.a == 0) {
            throw new NoSuchElementException();
        }
        js jsVar = this.d;
        yn0.k(jsVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.d = null;
        this.a = -1;
        return jsVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
