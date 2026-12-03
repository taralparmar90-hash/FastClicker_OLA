package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.fastclicker.R;
import com.google.android.material.button.MaterialButton;
import x.e6;
import x.h5;
import x.m6;
import x.m70;
import x.oo0;
import x.ox;
import x.s3;
import x.sx;
import x.u3;
import x.va0;
import x.w3;
import x.wx;
import x.yn0;
import x.zw;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends m6 {
    @Override // x.m6
    public final s3 a(Context context, AttributeSet attributeSet) {
        return new zw(context, attributeSet);
    }

    @Override // x.m6
    public final u3 b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // x.m6
    public final w3 c(Context context, AttributeSet attributeSet) {
        return new ox(context, attributeSet);
    }

    @Override // x.m6
    public final h5 d(Context context, AttributeSet attributeSet) {
        sx sxVar = new sx(yn0.p0(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = sxVar.getContext();
        TypedArray typedArrayW = va0.W(context2, attributeSet, m70.q, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayW.hasValue(0)) {
            sxVar.setButtonTintList(yn0.y(context2, typedArrayW, 0));
        }
        sxVar.k = typedArrayW.getBoolean(1, false);
        typedArrayW.recycle();
        return sxVar;
    }

    @Override // x.m6
    public final e6 e(Context context, AttributeSet attributeSet) {
        wx wxVar = new wx(yn0.p0(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = wxVar.getContext();
        if (oo0.a1(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = m70.t;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iN = wx.n(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iN == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, m70.s);
                    int iN2 = wx.n(wxVar.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iN2 >= 0) {
                        wxVar.setLineHeight(iN2);
                    }
                }
            }
        }
        return wxVar;
    }
}
