package x;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.bottomappbar.BottomAppBar$Behavior;

/* JADX INFO: loaded from: classes.dex */
public final class w8 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w8(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        a8 a8Var;
        int i9 = this.a;
        Object obj = this.b;
        switch (i9) {
            case 0:
                ((BottomAppBar$Behavior) obj).getClass();
                throw null;
            default:
                qz qzVar = (qz) obj;
                if (qzVar.s.getVisibility() != 0 || (a8Var = qzVar.K) == null) {
                    return;
                }
                Rect rect = new Rect();
                ImageView imageView = qzVar.s;
                imageView.getDrawingRect(rect);
                a8Var.setBounds(rect);
                a8Var.h(imageView, null);
                return;
        }
    }
}
