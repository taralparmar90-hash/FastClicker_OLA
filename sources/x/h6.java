package x;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class h6 extends g6 {
    @Override // x.g6, x.i6
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // x.i6
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
