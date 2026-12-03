package x;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pa implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ pa(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f = i;
        this.j = obj;
        this.g = obj2;
        this.h = obj3;
        this.i = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Object obj = this.j;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        switch (i) {
            case 0:
                qa qaVar = (qa) obj4;
                if (qaVar != null) {
                    vs vsVar = (vs) obj;
                    ((ra) vsVar.g).F = true;
                    qaVar.b.c(false);
                    ((ra) vsVar.g).F = false;
                }
                MenuItem menuItem = (MenuItem) obj3;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((ay) obj2).q(menuItem, null, 4);
                    break;
                }
                break;
            case 1:
                ((ao) obj4).getClass();
                ao.g((Rect) obj2, (View) obj3);
                break;
            default:
                if (n50.q()) {
                    int[] iArr = (int[]) obj4;
                    List list = (List) obj3;
                    if (iArr[0] < list.size()) {
                        int i2 = iArr[0];
                        iArr[0] = i2 + 1;
                        ((Runnable) list.get(i2)).run();
                    }
                }
                n50.j((Context) obj2, (k50) obj);
                break;
        }
    }

    public pa(int[] iArr, ArrayList arrayList, Context context, k50 k50Var) {
        this.f = 2;
        this.g = iArr;
        this.h = arrayList;
        this.i = context;
        this.j = k50Var;
    }
}
