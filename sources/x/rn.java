package x;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class rn extends wq0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn(rm rmVar, ViewGroup viewGroup, int i) {
        super(rmVar, "Attempting to use <fragment> tag to add fragment " + rmVar + " to container " + viewGroup);
        if (i != 1) {
            return;
        }
        yn0.m(viewGroup, "container");
        super(rmVar, "Attempting to add fragment " + rmVar + " to container " + viewGroup + " which is not a FragmentContainerView");
    }
}
