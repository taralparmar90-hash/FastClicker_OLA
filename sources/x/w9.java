package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public final class w9 {
    public final t3 a;
    public final t3 b;

    public w9(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(oo0.b1(R.attr.materialCalendarStyle, context, lx.class.getCanonicalName()).data, m70.n);
        t3.b(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        t3.b(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        t3.b(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        t3.b(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListY = yn0.y(context, typedArrayObtainStyledAttributes, 7);
        this.a = t3.b(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        t3.b(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.b = t3.b(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListY.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
