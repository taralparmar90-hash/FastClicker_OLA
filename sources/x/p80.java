package x;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p80 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ int c;
    public final /* synthetic */ List d;

    public /* synthetic */ p80(ArrayList arrayList, int i, ArrayList arrayList2, int i2) {
        this.a = i2;
        this.b = arrayList;
        this.c = i;
        this.d = arrayList2;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.a;
        List list = this.b;
        int i2 = this.c;
        List list2 = this.d;
        switch (i) {
            case 0:
                break;
        }
        return v80.Z(i2, list2.size(), list);
    }
}
