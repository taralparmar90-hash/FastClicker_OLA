package x;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public abstract class i6 {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) j6.e(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
    }
}
