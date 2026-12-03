package x;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public class m6 {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};
    public static final int[] d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};
    public static final int[] f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final kh0 h = new kh0();
    public final Object[] a = new Object[2];

    public s3 a(Context context, AttributeSet attributeSet) {
        return new s3(context, attributeSet);
    }

    public u3 b(Context context, AttributeSet attributeSet) {
        return new u3(context, attributeSet, com.fastclicker.R.attr.buttonStyle);
    }

    public w3 c(Context context, AttributeSet attributeSet) {
        return new w3(context, attributeSet, com.fastclicker.R.attr.checkboxStyle);
    }

    public h5 d(Context context, AttributeSet attributeSet) {
        return new h5(context, attributeSet);
    }

    public e6 e(Context context, AttributeSet attributeSet) {
        return new e6(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        kh0 kh0Var = h;
        Constructor constructor = (Constructor) kh0Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            kh0Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }

    public final void g(TextView textView, String str) {
        if (textView != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
