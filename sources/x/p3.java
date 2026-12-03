package x;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class p3 implements tf0 {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public p3(r3 r3Var) {
        this.b = r3Var;
    }

    @Override // x.tf0
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((r3) obj).r().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((Set) obj));
                return bundle2;
        }
    }

    public p3(uf0 uf0Var) {
        yn0.m(uf0Var, "registry");
        this.b = new LinkedHashSet();
        uf0Var.b("androidx.savedstate.Restarter", this);
    }
}
