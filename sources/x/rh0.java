package x;

import android.R;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class rh0 extends li {
    public final View h;

    public rh0(View view) {
        super(6);
        this.h = view;
    }

    @Override // x.li
    public void x() {
        View viewFindViewById;
        View view = this.h;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new kc(5, viewFindViewById));
    }
}
