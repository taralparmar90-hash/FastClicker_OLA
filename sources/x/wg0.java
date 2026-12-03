package x;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wg0 extends ch0 {
    public final /* synthetic */ List c;
    public final /* synthetic */ Matrix d;

    public wg0(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // x.ch0
    public final void a(Matrix matrix, rg0 rg0Var, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((ch0) it.next()).a(this.d, rg0Var, i, canvas);
        }
    }
}
