package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import x.n70;

/* JADX INFO: loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {
    public final int f;
    public final int g;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n70.t);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
