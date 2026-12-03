package x;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class tx extends Drawable.ConstantState {
    public tg0 a;
    public ni b;
    public ColorStateList c;
    public ColorStateList d;
    public final ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public final float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public final float o;
    public final int p;
    public int q;
    public int r;
    public final int s;
    public final boolean t;
    public final Paint.Style u;

    public tx(tx txVar) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = txVar.a;
        this.b = txVar.b;
        this.k = txVar.k;
        this.c = txVar.c;
        this.d = txVar.d;
        this.g = txVar.g;
        this.f = txVar.f;
        this.l = txVar.l;
        this.i = txVar.i;
        this.r = txVar.r;
        this.p = txVar.p;
        this.t = txVar.t;
        this.j = txVar.j;
        this.m = txVar.m;
        this.n = txVar.n;
        this.o = txVar.o;
        this.q = txVar.q;
        this.s = txVar.s;
        this.e = txVar.e;
        this.u = txVar.u;
        if (txVar.h != null) {
            this.h = new Rect(txVar.h);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        ux uxVar = new ux(this);
        uxVar.j = true;
        return uxVar;
    }

    public tx(tg0 tg0Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.a = tg0Var;
        this.b = null;
    }
}
