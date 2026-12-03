package x;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class in implements hn {
    public final int a;
    public final int b = 1;
    public final /* synthetic */ jn c;

    public in(jn jnVar, int i) {
        this.c = jnVar;
        this.a = i;
    }

    @Override // x.hn
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        jn jnVar = this.c;
        rm rmVar = jnVar.w;
        int i = this.a;
        if (rmVar == null || i >= 0 || !rmVar.f().M(-1, 0)) {
            return jnVar.O(arrayList, arrayList2, i, this.b);
        }
        return false;
    }
}
