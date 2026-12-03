package x;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class hy extends FrameLayout implements ac {
    public final CollapsibleActionView f;

    /* JADX WARN: Multi-variable type inference failed */
    public hy(View view) {
        super(view.getContext());
        this.f = (CollapsibleActionView) view;
        addView(view);
    }
}
