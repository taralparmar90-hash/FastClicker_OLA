package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class tg0 {
    public va0 a = new bf0();
    public va0 b = new bf0();
    public va0 c = new bf0();
    public va0 d = new bf0();
    public se e = new f(0.0f);
    public se f = new f(0.0f);
    public se g = new f(0.0f);
    public se h = new f(0.0f);
    public li i = yn0.t();
    public li j = yn0.t();
    public li k = yn0.t();
    public li l = yn0.t();

    public static sg0 a(Context context, int i, int i2, f fVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(m70.z);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            se seVarC = c(typedArrayObtainStyledAttributes, 5, fVar);
            se seVarC2 = c(typedArrayObtainStyledAttributes, 8, seVarC);
            se seVarC3 = c(typedArrayObtainStyledAttributes, 9, seVarC);
            se seVarC4 = c(typedArrayObtainStyledAttributes, 7, seVarC);
            se seVarC5 = c(typedArrayObtainStyledAttributes, 6, seVarC);
            sg0 sg0Var = new sg0();
            va0 va0VarS = yn0.s(i4);
            sg0Var.a = va0VarS;
            sg0.b(va0VarS);
            sg0Var.e = seVarC2;
            va0 va0VarS2 = yn0.s(i5);
            sg0Var.b = va0VarS2;
            sg0.b(va0VarS2);
            sg0Var.f = seVarC3;
            va0 va0VarS3 = yn0.s(i6);
            sg0Var.c = va0VarS3;
            sg0.b(va0VarS3);
            sg0Var.g = seVarC4;
            va0 va0VarS4 = yn0.s(i7);
            sg0Var.d = va0VarS4;
            sg0.b(va0VarS4);
            sg0Var.h = seVarC5;
            return sg0Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static sg0 b(Context context, AttributeSet attributeSet, int i, int i2) {
        f fVar = new f(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m70.r, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, fVar);
    }

    public static se c(TypedArray typedArray, int i, se seVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return seVar;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new f(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new ta0(typedValuePeekValue.getFraction(1.0f, 1.0f)) : seVar;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(li.class) && this.j.getClass().equals(li.class) && this.i.getClass().equals(li.class) && this.k.getClass().equals(li.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof bf0) && (this.a instanceof bf0) && (this.c instanceof bf0) && (this.d instanceof bf0));
    }

    public final sg0 e() {
        sg0 sg0Var = new sg0();
        sg0Var.a = new bf0();
        sg0Var.b = new bf0();
        sg0Var.c = new bf0();
        sg0Var.d = new bf0();
        sg0Var.e = new f(0.0f);
        sg0Var.f = new f(0.0f);
        sg0Var.g = new f(0.0f);
        sg0Var.h = new f(0.0f);
        sg0Var.i = yn0.t();
        sg0Var.j = yn0.t();
        sg0Var.k = yn0.t();
        sg0Var.a = this.a;
        sg0Var.b = this.b;
        sg0Var.c = this.c;
        sg0Var.d = this.d;
        sg0Var.e = this.e;
        sg0Var.f = this.f;
        sg0Var.g = this.g;
        sg0Var.h = this.h;
        sg0Var.i = this.i;
        sg0Var.j = this.j;
        sg0Var.k = this.k;
        sg0Var.l = this.l;
        return sg0Var;
    }
}
