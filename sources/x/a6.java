package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a6 {
    public final TextView a;
    public vk0 b;
    public vk0 c;
    public vk0 d;
    public vk0 e;
    public vk0 f;
    public vk0 g;
    public vk0 h;
    public final j6 i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public a6(TextView textView) {
        this.a = textView;
        this.i = new j6(textView);
    }

    public static vk0 c(Context context, w4 w4Var, int i) {
        ColorStateList colorStateListH;
        synchronized (w4Var) {
            colorStateListH = w4Var.a.h(context, i);
        }
        if (colorStateListH == null) {
            return null;
        }
        vk0 vk0Var = new vk0(0);
        vk0Var.b = true;
        vk0Var.c = colorStateListH;
        return vk0Var;
    }

    public static void h(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i2 >= 30) {
            n9.e(editorInfo, text);
            return;
        }
        text.getClass();
        if (i2 >= 30) {
            n9.e(editorInfo, text);
            return;
        }
        int i3 = editorInfo.initialSelStart;
        int i4 = editorInfo.initialSelEnd;
        int i5 = i3 > i4 ? i4 : i3;
        if (i3 <= i4) {
            i3 = i4;
        }
        int length = text.length();
        if (i5 < 0 || i3 > length || (i = editorInfo.inputType & 4095) == 129 || i == 225 || i == 18) {
            eq.P(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            eq.P(editorInfo, text, i5, i3);
            return;
        }
        int i6 = i3 - i5;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int iMin = Math.min(text.length() - i3, i8 - Math.min(i5, (int) (((double) i8) * 0.8d)));
        int iMin2 = Math.min(i5, i8 - iMin);
        int i9 = i5 - iMin2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            iMin2--;
        }
        if (Character.isHighSurrogate(text.charAt((i3 + iMin) - 1))) {
            iMin--;
        }
        int i10 = iMin2 + i7;
        eq.P(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + iMin2), text.subSequence(i3, iMin + i3)) : text.subSequence(i9, i10 + iMin + i9), iMin2, i10);
    }

    public final void a(Drawable drawable, vk0 vk0Var) {
        if (drawable == null || vk0Var == null) {
            return;
        }
        w4.d(drawable, vk0Var, this.a.getDrawableState());
    }

    public final void b() {
        vk0 vk0Var = this.b;
        TextView textView = this.a;
        if (vk0Var != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final ColorStateList d() {
        vk0 vk0Var = this.h;
        if (vk0Var != null) {
            return (ColorStateList) vk0Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        vk0 vk0Var = this.h;
        if (vk0Var != null) {
            return (PorterDuff.Mode) vk0Var.d;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i) {
        boolean zG;
        boolean z;
        String strR;
        String strR2;
        char c;
        int i2;
        int i3;
        int i4;
        float fJ;
        int i5;
        int resourceId;
        int i6;
        TextView textView = this.a;
        Context context = textView.getContext();
        w4 w4VarA = w4.a();
        int[] iArr = n70.h;
        z1 z1VarV = z1.v(context, attributeSet, iArr, i);
        lp0.k(textView, textView.getContext(), iArr, attributeSet, (TypedArray) z1VarV.h, i);
        int iQ = z1VarV.q(0, -1);
        if (z1VarV.t(3)) {
            this.b = c(context, w4VarA, z1VarV.q(3, 0));
        }
        if (z1VarV.t(1)) {
            this.c = c(context, w4VarA, z1VarV.q(1, 0));
        }
        if (z1VarV.t(4)) {
            this.d = c(context, w4VarA, z1VarV.q(4, 0));
        }
        if (z1VarV.t(2)) {
            this.e = c(context, w4VarA, z1VarV.q(2, 0));
        }
        if (z1VarV.t(5)) {
            this.f = c(context, w4VarA, z1VarV.q(5, 0));
        }
        if (z1VarV.t(6)) {
            this.g = c(context, w4VarA, z1VarV.q(6, 0));
        }
        z1VarV.z();
        boolean z2 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = n70.w;
        if (iQ != -1) {
            z1 z1Var = new z1(context, context.obtainStyledAttributes(iQ, iArr2));
            if (z2 || !z1Var.t(14)) {
                zG = false;
                z = false;
            } else {
                zG = z1Var.g(14, false);
                z = true;
            }
            n(context, z1Var);
            int i7 = Build.VERSION.SDK_INT;
            if (z1Var.t(15)) {
                strR2 = z1Var.r(15);
                i6 = 26;
            } else {
                i6 = 26;
                strR2 = null;
            }
            strR = (i7 < i6 || !z1Var.t(13)) ? null : z1Var.r(13);
            z1Var.z();
        } else {
            zG = false;
            z = false;
            strR = null;
            strR2 = null;
        }
        z1 z1Var2 = new z1(context, context.obtainStyledAttributes(attributeSet, iArr2, i, 0));
        if (!z2 && z1Var2.t(14)) {
            zG = z1Var2.g(14, false);
            z = true;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (z1Var2.t(15)) {
            strR2 = z1Var2.r(15);
        }
        if (i8 >= 26) {
            c = '\r';
            if (z1Var2.t(13)) {
                strR = z1Var2.r(13);
            }
        } else {
            c = '\r';
        }
        if (i8 >= 28 && z1Var2.t(0) && z1Var2.j(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, z1Var2);
        z1Var2.z();
        if (!z2 && z) {
            textView.setAllCaps(zG);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (strR != null) {
            y5.d(textView, strR);
        }
        if (strR2 != null) {
            x5.b(textView, x5.a(strR2));
        }
        int[] iArr3 = n70.i;
        j6 j6Var = this.i;
        Context context2 = j6Var.j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = j6Var.i;
        lp0.k(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes, i);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            j6Var.a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i9 = 0; i9 < length; i9++) {
                    iArr4[i9] = typedArrayObtainTypedArray.getDimensionPixelSize(i9, -1);
                }
                j6Var.f = j6.b(iArr4);
                j6Var.i();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!j6Var.j()) {
            j6Var.a = 0;
        } else if (j6Var.a == 1) {
            if (!j6Var.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i5 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i5 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i5, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                j6Var.k(dimension2, dimension3, dimension);
            }
            j6Var.h();
        }
        if (lq0.c && j6Var.a != 0) {
            int[] iArr5 = j6Var.f;
            if (iArr5.length > 0) {
                if (y5.a(textView) != -1.0f) {
                    y5.b(textView, Math.round(j6Var.d), Math.round(j6Var.e), Math.round(j6Var.c), 0);
                } else {
                    y5.c(textView, iArr5, 0);
                }
            }
        }
        z1 z1Var3 = new z1(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int iQ2 = z1Var3.q(8, -1);
        Drawable drawableB = iQ2 != -1 ? w4VarA.b(context, iQ2) : null;
        int iQ3 = z1Var3.q(13, -1);
        Drawable drawableB2 = iQ3 != -1 ? w4VarA.b(context, iQ3) : null;
        int iQ4 = z1Var3.q(9, -1);
        Drawable drawableB3 = iQ4 != -1 ? w4VarA.b(context, iQ4) : null;
        int iQ5 = z1Var3.q(6, -1);
        Drawable drawableB4 = iQ5 != -1 ? w4VarA.b(context, iQ5) : null;
        int iQ6 = z1Var3.q(10, -1);
        Drawable drawableB5 = iQ6 != -1 ? w4VarA.b(context, iQ6) : null;
        int iQ7 = z1Var3.q(7, -1);
        Drawable drawableB6 = iQ7 != -1 ? w4VarA.b(context, iQ7) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (z1Var3.t(11)) {
            textView.setCompoundDrawableTintList(z1Var3.h(11));
        }
        if (z1Var3.t(12)) {
            i2 = -1;
            textView.setCompoundDrawableTintMode(uh.c(z1Var3.n(12, -1), null));
        } else {
            i2 = -1;
        }
        int iJ = z1Var3.j(15, i2);
        int iJ2 = z1Var3.j(18, i2);
        if (z1Var3.t(19)) {
            TypedValue typedValuePeekValue = ((TypedArray) z1Var3.h).peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i3 = -1;
                fJ = z1Var3.j(19, -1);
                i4 = -1;
            } else {
                int i10 = typedValuePeekValue.data;
                int i11 = i10 & 15;
                fJ = TypedValue.complexToFloat(i10);
                i4 = i11;
                i3 = -1;
            }
        } else {
            i3 = -1;
            i4 = -1;
            fJ = -1.0f;
        }
        z1Var3.z();
        if (iJ != i3) {
            af0.B(textView, iJ);
        }
        if (iJ2 != i3) {
            af0.C(textView, iJ2);
        }
        if (fJ != -1.0f) {
            if (i4 == i3) {
                af0.D(textView, (int) fJ);
            } else if (Build.VERSION.SDK_INT >= 34) {
                jo0.h(textView, i4, fJ);
            } else {
                af0.D(textView, Math.round(TypedValue.applyDimension(i4, fJ, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i) {
        String strR;
        z1 z1Var = new z1(context, context.obtainStyledAttributes(i, n70.w));
        boolean zT = z1Var.t(14);
        TextView textView = this.a;
        if (zT) {
            textView.setAllCaps(z1Var.g(14, false));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (z1Var.t(0) && z1Var.j(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, z1Var);
        if (i2 >= 26 && z1Var.t(13) && (strR = z1Var.r(13)) != null) {
            y5.d(textView, strR);
        }
        z1Var.z();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        j6 j6Var = this.i;
        if (j6Var.j()) {
            DisplayMetrics displayMetrics = j6Var.j.getResources().getDisplayMetrics();
            j6Var.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (j6Var.h()) {
                j6Var.a();
            }
        }
    }

    public final void j(int[] iArr, int i) {
        j6 j6Var = this.i;
        if (j6Var.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = j6Var.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                j6Var.f = j6.b(iArrCopyOf);
                if (!j6Var.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                j6Var.g = false;
            }
            if (j6Var.h()) {
                j6Var.a();
            }
        }
    }

    public final void k(int i) {
        j6 j6Var = this.i;
        if (j6Var.j()) {
            if (i == 0) {
                j6Var.a = 0;
                j6Var.d = -1.0f;
                j6Var.e = -1.0f;
                j6Var.c = -1.0f;
                j6Var.f = new int[0];
                j6Var.b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(th0.f("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = j6Var.j.getResources().getDisplayMetrics();
            j6Var.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (j6Var.h()) {
                j6Var.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new vk0(0);
        }
        vk0 vk0Var = this.h;
        vk0Var.c = colorStateList;
        vk0Var.b = colorStateList != null;
        this.b = vk0Var;
        this.c = vk0Var;
        this.d = vk0Var;
        this.e = vk0Var;
        this.f = vk0Var;
        this.g = vk0Var;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new vk0(0);
        }
        vk0 vk0Var = this.h;
        vk0Var.d = mode;
        vk0Var.a = mode != null;
        this.b = vk0Var;
        this.c = vk0Var;
        this.d = vk0Var;
        this.e = vk0Var;
        this.f = vk0Var;
        this.g = vk0Var;
    }

    public final void n(Context context, z1 z1Var) {
        String strR;
        Typeface typefaceCreate;
        Typeface typeface;
        this.j = z1Var.n(2, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iN = z1Var.n(11, -1);
            this.k = iN;
            if (iN != -1) {
                this.j &= 2;
            }
        }
        if (!z1Var.t(10) && !z1Var.t(12)) {
            if (z1Var.t(1)) {
                this.m = false;
                int iN2 = z1Var.n(1, 1);
                if (iN2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iN2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iN2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.l = typeface;
                return;
            }
            return;
        }
        this.l = null;
        int i2 = z1Var.t(12) ? 12 : 10;
        int i3 = this.k;
        int i4 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM = z1Var.m(i2, this.j, new v5(this, i3, i4, new WeakReference(this.a)));
                if (typefaceM != null) {
                    if (i >= 28 && this.k != -1) {
                        typefaceM = z5.a(Typeface.create(typefaceM, 0), this.k, (this.j & 2) != 0);
                    }
                    this.l = typefaceM;
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (strR = z1Var.r(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            typefaceCreate = Typeface.create(strR, this.j);
        } else {
            typefaceCreate = z5.a(Typeface.create(strR, 0), this.k, (this.j & 2) != 0);
        }
        this.l = typefaceCreate;
    }
}
