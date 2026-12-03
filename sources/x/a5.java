package x;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class a5 {
    public final TextView a;
    public final vs b;

    public a5(TextView textView) {
        this.a = textView;
        this.b = new vs(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((li) this.b.g).j(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, n70.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z) {
        ((li) this.b.g).t(z);
    }

    public final void d(boolean z) {
        ((li) this.b.g).w(z);
    }
}
