package x;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class p50 implements View.OnClickListener {
    public final /* synthetic */ Context f;
    public final /* synthetic */ View g;
    public final /* synthetic */ View h;
    public final /* synthetic */ TextView i;
    public final /* synthetic */ Runnable j;

    public p50(Context context, View view, View view2, TextView textView, Runnable runnable) {
        this.f = context;
        this.g = view;
        this.h = view2;
        this.i = textView;
        this.j = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        Context context = this.f;
        gradientDrawable.setCornerRadius(r50.d(context, 15.0f));
        gradientDrawable.setColor(Color.parseColor("#4A4F86"));
        this.g.setBackground(gradientDrawable);
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        layoutParams.leftMargin = r50.d(context, 3.0f);
        view2.setLayoutParams(layoutParams);
        this.i.setText("");
        TextView textView = r50.f;
        if (textView != null) {
            textView.setText("Stopping…");
        }
        Runnable runnable = this.j;
        if (runnable != null) {
            runnable.run();
        }
    }
}
