package x;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class an implements w1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jn b;

    public /* synthetic */ an(jn jnVar, int i) {
        this.a = i;
        this.b = jnVar;
    }

    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                jn jnVar = this.b;
                gn gnVar = (gn) jnVar.C.pollFirst();
                if (gnVar != null) {
                    jnVar.c.h(gnVar.f);
                    break;
                }
                break;
            case 1:
            default:
                b((v1) obj);
                break;
            case 2:
                b((v1) obj);
                break;
        }
    }

    public final void b(v1 v1Var) {
        int i = this.a;
        jn jnVar = this.b;
        switch (i) {
            case 2:
                gn gnVar = (gn) jnVar.C.pollFirst();
                if (gnVar != null) {
                    rm rmVarH = jnVar.c.h(gnVar.f);
                    if (rmVarH != null) {
                        int i2 = v1Var.f;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            rmVarH.toString();
                            Objects.toString(v1Var.g);
                        }
                        break;
                    }
                }
                break;
            default:
                gn gnVar2 = (gn) jnVar.C.pollFirst();
                if (gnVar2 != null) {
                    rm rmVarH2 = jnVar.c.h(gnVar2.f);
                    if (rmVarH2 != null) {
                        int i3 = v1Var.f;
                        if (Log.isLoggable("FragmentManager", 2)) {
                            rmVarH2.toString();
                            Objects.toString(v1Var.g);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
