package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastclicker.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class p70 extends ConstraintLayout {
    public final o70 v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ux f37x;

    /* JADX WARN: Type inference failed for: r6v2, types: [x.o70] */
    public p70(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        ux uxVar = new ux();
        this.f37x = uxVar;
        ta0 ta0Var = new ta0(0.5f);
        sg0 sg0VarE = uxVar.f.a.e();
        sg0VarE.e = ta0Var;
        sg0VarE.f = ta0Var;
        sg0VarE.g = ta0Var;
        sg0VarE.h = ta0Var;
        uxVar.setShapeAppearanceModel(sg0VarE.a());
        this.f37x.l(ColorStateList.valueOf(-1));
        ux uxVar2 = this.f37x;
        WeakHashMap weakHashMap = lp0.a;
        setBackground(uxVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.f31x, R.attr.materialClockStyle, 0);
        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.v = new Runnable() { // from class: x.o70
            @Override // java.lang.Runnable
            public final void run() {
                this.f.n();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap weakHashMap = lp0.a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            o70 o70Var = this.v;
            handler.removeCallbacks(o70Var);
            handler.post(o70Var);
        }
    }

    public abstract void n();

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            o70 o70Var = this.v;
            handler.removeCallbacks(o70Var);
            handler.post(o70Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.f37x.l(ColorStateList.valueOf(i));
    }
}
