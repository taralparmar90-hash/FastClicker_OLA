package com.google.android.material.internal;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import x.ay;
import x.vy;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuView extends RecyclerView implements vy {
    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setLayoutManager(new LinearLayoutManager(1));
    }

    @Override // x.vy
    public final void a(ay ayVar) {
    }

    public int getWindowAnimations() {
        return 0;
    }
}
