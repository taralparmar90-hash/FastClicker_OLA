package x;

import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class yf0 {
    public HashSet a;
    public boolean b = true;
    public boolean c;
    public boolean d;
    public int e;

    public final int a(LinkedHashSet linkedHashSet) {
        HashSet hashSet = this.a;
        if (hashSet != null && hashSet.equals(linkedHashSet)) {
            boolean z = this.b;
            if (z) {
                this.c = true;
            } else {
                this.d = true;
            }
            this.b = !z;
        }
        this.a = new HashSet(linkedHashSet);
        int i = this.e;
        if (i >= 40) {
            return 3;
        }
        if (this.c && this.d) {
            return 3;
        }
        this.e = i + 1;
        return this.b ? 1 : 2;
    }

    public final void b() {
        this.a = null;
        this.b = true;
        this.c = false;
        this.d = false;
        this.e = 0;
    }
}
