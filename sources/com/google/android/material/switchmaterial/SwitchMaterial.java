package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import java.util.WeakHashMap;
import x.cp0;
import x.kj0;
import x.lp0;
import x.m70;
import x.ni;
import x.oo0;
import x.va0;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends kj0 {
    public static final int[][] f0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public final ni b0;
    public ColorStateList c0;
    public ColorStateList d0;
    public boolean e0;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        super(yn0.p0(context, attributeSet, com.fastclicker.R.attr.switchStyle, com.fastclicker.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet);
        Context context2 = getContext();
        this.b0 = new ni(context2);
        int[] iArr = m70.C;
        va0.t(context2, attributeSet, com.fastclicker.R.attr.switchStyle, com.fastclicker.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        va0.v(context2, attributeSet, iArr, com.fastclicker.R.attr.switchStyle, com.fastclicker.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.fastclicker.R.attr.switchStyle, com.fastclicker.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        this.e0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.c0 == null) {
            int iN = oo0.N(this, com.fastclicker.R.attr.colorSurface);
            int iN2 = oo0.N(this, com.fastclicker.R.attr.colorControlActivated);
            float dimension = getResources().getDimension(com.fastclicker.R.dimen.mtrl_switch_thumb_elevation);
            ni niVar = this.b0;
            if (niVar.a) {
                float fE = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = lp0.a;
                    fE += cp0.e((View) parent);
                }
                dimension += fE;
            }
            int iA = niVar.a(iN, dimension);
            this.c0 = new ColorStateList(f0, new int[]{oo0.u0(1.0f, iN, iN2), iA, oo0.u0(0.38f, iN, iN2), iA});
        }
        return this.c0;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.d0 == null) {
            int iN = oo0.N(this, com.fastclicker.R.attr.colorSurface);
            int iN2 = oo0.N(this, com.fastclicker.R.attr.colorControlActivated);
            int iN3 = oo0.N(this, com.fastclicker.R.attr.colorOnSurface);
            this.d0 = new ColorStateList(f0, new int[]{oo0.u0(0.54f, iN, iN2), oo0.u0(0.32f, iN, iN3), oo0.u0(0.12f, iN, iN2), oo0.u0(0.12f, iN, iN3)});
        }
        return this.d0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.e0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.e0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        ColorStateList materialThemeColorsTrackTintList;
        this.e0 = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            materialThemeColorsTrackTintList = getMaterialThemeColorsTrackTintList();
        } else {
            materialThemeColorsTrackTintList = null;
            setThumbTintList(null);
        }
        setTrackTintList(materialThemeColorsTrackTintList);
    }
}
