package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class mt extends ViewGroup {
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public boolean m;
    public int[] n;
    public int[] o;
    public Drawable p;
    public int q;
    public int r;
    public int s;
    public int t;

    public mt(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f = true;
        this.g = -1;
        this.h = 0;
        this.j = 8388659;
        int[] iArr = n70.n;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        z1 z1Var = new z1(context, typedArrayObtainStyledAttributes);
        lp0.k(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        int iN = z1Var.n(1, -1);
        if (iN >= 0) {
            setOrientation(iN);
        }
        int iN2 = z1Var.n(0, -1);
        if (iN2 >= 0) {
            setGravity(iN2);
        }
        boolean zG = z1Var.g(2, true);
        if (!zG) {
            setBaselineAligned(zG);
        }
        this.l = ((TypedArray) z1Var.h).getFloat(4, -1.0f);
        this.g = z1Var.n(3, -1);
        this.m = z1Var.g(7, false);
        setDividerDrawable(z1Var.k(5));
        this.s = z1Var.n(8, 0);
        this.t = z1Var.j(6, 0);
        z1Var.z();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof lt;
    }

    public final void d(Canvas canvas, int i) {
        this.p.setBounds(getPaddingLeft() + this.t, i, (getWidth() - getPaddingRight()) - this.t, this.r + i);
        this.p.draw(canvas);
    }

    public final void e(Canvas canvas, int i) {
        this.p.setBounds(i, getPaddingTop() + this.t, this.q + i, (getHeight() - getPaddingBottom()) - this.t);
        this.p.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public lt generateDefaultLayoutParams() {
        int i = this.i;
        if (i == 0) {
            return new lt(-2, -2);
        }
        if (i == 1) {
            return new lt(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public lt generateLayoutParams(AttributeSet attributeSet) {
        return new lt(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.g < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.g;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.g == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.h;
        if (this.i == 1 && (i = this.j & 112) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.k) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.k;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((lt) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.g;
    }

    public Drawable getDividerDrawable() {
        return this.p;
    }

    public int getDividerPadding() {
        return this.t;
    }

    public int getDividerWidth() {
        return this.q;
    }

    public int getGravity() {
        return this.j;
    }

    public int getOrientation() {
        return this.i;
    }

    public int getShowDividers() {
        return this.s;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.l;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public lt generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof lt) {
            return new lt((lt) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new lt((ViewGroup.MarginLayoutParams) layoutParams) : new lt(layoutParams);
    }

    public final boolean i(int i) {
        if (i == 0) {
            return (this.s & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.s & 4) != 0;
        }
        if ((this.s & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int bottom;
        if (this.p == null) {
            return;
        }
        int i = 0;
        if (this.i == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i < virtualChildCount) {
                View childAt = getChildAt(i);
                if (childAt != null && childAt.getVisibility() != 8 && i(i)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((lt) childAt.getLayoutParams())).topMargin) - this.r);
                }
                i++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.r;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((lt) childAt2.getLayoutParams())).bottomMargin;
                }
                d(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z = lq0.a;
        boolean z2 = getLayoutDirection() == 1;
        while (i < virtualChildCount2) {
            View childAt3 = getChildAt(i);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i)) {
                lt ltVar = (lt) childAt3.getLayoutParams();
                e(canvas, z2 ? childAt3.getRight() + ((LinearLayout.LayoutParams) ltVar).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) ltVar).leftMargin) - this.q);
            }
            i++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                lt ltVar2 = (lt) childAt4.getLayoutParams();
                if (z2) {
                    left = childAt4.getLeft();
                    paddingRight = ((LinearLayout.LayoutParams) ltVar2).leftMargin;
                    right = (left - paddingRight) - this.q;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) ltVar2).rightMargin;
                }
            } else if (z2) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.q;
            }
            e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("x.mt");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("x.mt");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int i6;
        int i7;
        int i8;
        int baseline;
        int i9;
        int i10;
        int measuredHeight;
        int paddingTop;
        int i11;
        int i12;
        int i13 = 8;
        if (this.i == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i14 = i3 - i;
            int paddingRight = i14 - getPaddingRight();
            int paddingRight2 = (i14 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i15 = this.j;
            int i16 = i15 & 112;
            int i17 = 8388615 & i15;
            if (i16 != 16) {
                paddingTop = i16 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.k;
            } else {
                paddingTop = getPaddingTop() + (((i4 - i2) - this.k) / 2);
            }
            int i18 = 0;
            while (i18 < virtualChildCount) {
                View childAt = getChildAt(i18);
                if (childAt != null && childAt.getVisibility() != i13) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    lt ltVar = (lt) childAt.getLayoutParams();
                    int i19 = ((LinearLayout.LayoutParams) ltVar).gravity;
                    if (i19 < 0) {
                        i19 = i17;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i19, getLayoutDirection()) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i12 = ((LinearLayout.LayoutParams) ltVar).leftMargin + paddingLeft2;
                        } else {
                            i11 = paddingRight - measuredWidth;
                        }
                        if (i(i18)) {
                            paddingTop += this.r;
                        }
                        int i20 = paddingTop + ((LinearLayout.LayoutParams) ltVar).topMargin;
                        childAt.layout(i12, i20, measuredWidth + i12, i20 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) ltVar).bottomMargin + i20;
                    } else {
                        i11 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) ltVar).leftMargin;
                    }
                    i12 = i11 - ((LinearLayout.LayoutParams) ltVar).rightMargin;
                    if (i(i18)) {
                        paddingTop += this.r;
                    }
                    int i21 = paddingTop + ((LinearLayout.LayoutParams) ltVar).topMargin;
                    childAt.layout(i12, i21, measuredWidth + i12, i21 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) ltVar).bottomMargin + i21;
                }
                i18++;
                i13 = 8;
            }
            return;
        }
        boolean z2 = lq0.a;
        boolean z3 = getLayoutDirection() == 1;
        int paddingTop2 = getPaddingTop();
        int i22 = i4 - i2;
        int paddingBottom = i22 - getPaddingBottom();
        int paddingBottom2 = (i22 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i23 = this.j;
        int i24 = 8388615 & i23;
        int i25 = i23 & 112;
        boolean z4 = this.f;
        int[] iArr = this.n;
        int[] iArr2 = this.o;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i24, getLayoutDirection());
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.k;
        } else {
            paddingLeft = getPaddingLeft() + (((i3 - i) - this.k) / 2);
        }
        if (z3) {
            i6 = virtualChildCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i26 = 0;
        while (i26 < virtualChildCount2) {
            int i27 = (i5 * i26) + i6;
            View childAt2 = getChildAt(i27);
            if (childAt2 == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    lt ltVar2 = (lt) childAt2.getLayoutParams();
                    if (z4) {
                        i8 = virtualChildCount2;
                        baseline = ((LinearLayout.LayoutParams) ltVar2).height != -1 ? childAt2.getBaseline() : -1;
                        i9 = ((LinearLayout.LayoutParams) ltVar2).gravity;
                        if (i9 < 0) {
                            i9 = i25;
                        }
                        i10 = i9 & 112;
                        if (i10 != 16) {
                            measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) ltVar2).topMargin) - ((LinearLayout.LayoutParams) ltVar2).bottomMargin;
                        } else if (i10 != 48) {
                            measuredHeight = ((LinearLayout.LayoutParams) ltVar2).topMargin + paddingTop2;
                            if (baseline != -1) {
                                measuredHeight = (iArr[1] - baseline) + measuredHeight;
                            }
                        } else if (i10 != 80) {
                            measuredHeight = paddingTop2;
                        } else {
                            measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) ltVar2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (i(i27)) {
                            paddingLeft += this.q;
                        }
                        int i28 = paddingLeft + ((LinearLayout.LayoutParams) ltVar2).leftMargin;
                        childAt2.layout(i28, measuredHeight, i28 + measuredWidth2, measuredHeight + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) ltVar2).rightMargin + i28;
                    } else {
                        i8 = virtualChildCount2;
                    }
                    i9 = ((LinearLayout.LayoutParams) ltVar2).gravity;
                    if (i9 < 0) {
                        i9 = i25;
                    }
                    i10 = i9 & 112;
                    if (i10 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight3) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) ltVar2).topMargin) - ((LinearLayout.LayoutParams) ltVar2).bottomMargin;
                    } else if (i10 != 48) {
                        measuredHeight = ((LinearLayout.LayoutParams) ltVar2).topMargin + paddingTop2;
                        if (baseline != -1) {
                            measuredHeight = (iArr[1] - baseline) + measuredHeight;
                        }
                    } else if (i10 != 80) {
                        measuredHeight = paddingTop2;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) ltVar2).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                        }
                    }
                    if (i(i27)) {
                        paddingLeft += this.q;
                    }
                    int i29 = paddingLeft + ((LinearLayout.LayoutParams) ltVar2).leftMargin;
                    childAt2.layout(i29, measuredHeight, i29 + measuredWidth2, measuredHeight + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) ltVar2).rightMargin + i29;
                }
                i26++;
                i6 = i7;
                i5 = i5;
                virtualChildCount2 = i8;
                i25 = i25;
            }
            i8 = virtualChildCount2;
            i26++;
            i6 = i7;
            i5 = i5;
            virtualChildCount2 = i8;
            i25 = i25;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02a0 A[PHI: r14
  0x02a0: PHI (r14v19 int) = (r14v17 int), (r14v20 int) binds: [B:137:0x02b1, B:131:0x029d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:212:0x047f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0484  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:217:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:220:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:221:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:223:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:239:0x052e  */
    /* JADX WARN: Code duplicated, block: B:245:0x053f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x0549  */
    /* JADX WARN: Code duplicated, block: B:251:0x0552 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0554  */
    /* JADX WARN: Code duplicated, block: B:279:0x05db  */
    /* JADX WARN: Code duplicated, block: B:281:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:283:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:288:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:289:0x0603  */
    /* JADX WARN: Code duplicated, block: B:313:0x0685  */
    /* JADX WARN: Code duplicated, block: B:315:0x068c  */
    /* JADX WARN: Code duplicated, block: B:318:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:320:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:322:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:332:0x0703 A[PHI: r7
  0x0703: PHI (r7v46 int) = (r7v42 int), (r7v47 int) binds: [B:336:0x0714, B:330:0x0700] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:367:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:372:0x07e2  */
    /* JADX WARN: Code duplicated, block: B:380:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:387:0x082a  */
    /* JADX WARN: Code duplicated, block: B:390:0x084d  */
    /* JADX WARN: Code duplicated, block: B:392:0x085b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0867  */
    /* JADX WARN: Code duplicated, block: B:396:0x0873  */
    /* JADX WARN: Code duplicated, block: B:397:0x0888  */
    /* JADX WARN: Code duplicated, block: B:427:0x0610 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:435:0x0889 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        char c;
        int iMax;
        int i3;
        float f;
        int i4;
        int i5;
        int i6;
        char c2;
        int i7;
        View childAt;
        int i8;
        int i9;
        int i10;
        int baseline;
        int i11;
        int iMakeMeasureSpec;
        int i12;
        View childAt2;
        lt ltVar;
        int i13;
        View childAt3;
        lt ltVar2;
        int i14;
        int iMax2;
        float f2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z;
        boolean z2;
        lt ltVar3;
        int measuredWidth;
        int i21;
        boolean z3;
        int i22;
        boolean z4;
        int i23;
        int measuredHeight;
        boolean z5;
        int baseline2;
        int i24;
        int i25;
        boolean z6;
        int i26;
        int i27;
        boolean z7;
        lt ltVar4;
        boolean z8;
        int i28;
        boolean z9;
        int iMax3;
        int i29 = -2;
        int i30 = 1073741824;
        int i31 = 8;
        int i32 = Integer.MIN_VALUE;
        float f3 = 0.0f;
        boolean z10 = true;
        if (this.i == 1) {
            this.k = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i33 = this.g;
            boolean z11 = this.m;
            boolean z12 = true;
            int i34 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z13 = false;
            int iMax6 = 0;
            int i35 = 0;
            int i36 = 0;
            boolean z14 = false;
            float f4 = 0.0f;
            while (i34 < virtualChildCount) {
                View childAt4 = getChildAt(i34);
                if (childAt4 == null) {
                    this.k = this.k;
                } else {
                    if (childAt4.getVisibility() != i31) {
                        if (i(i34)) {
                            this.k += this.r;
                        }
                        lt ltVar5 = (lt) childAt4.getLayoutParams();
                        float f5 = ((LinearLayout.LayoutParams) ltVar5).weight;
                        f4 += f5;
                        if (mode2 == i30 && ((LinearLayout.LayoutParams) ltVar5).height == 0 && f5 > f3) {
                            int i37 = this.k;
                            this.k = Math.max(i37, ((LinearLayout.LayoutParams) ltVar5).topMargin + i37 + ((LinearLayout.LayoutParams) ltVar5).bottomMargin);
                            i33 = i33;
                            ltVar4 = ltVar5;
                            z8 = true;
                            z7 = true;
                        } else {
                            if (((LinearLayout.LayoutParams) ltVar5).height != 0 || f5 <= f3) {
                                i27 = i32;
                            } else {
                                ((LinearLayout.LayoutParams) ltVar5).height = i29;
                                i27 = 0;
                            }
                            int i38 = f4 == f3 ? this.k : 0;
                            z7 = true;
                            ltVar4 = ltVar5;
                            measureChildWithMargins(childAt4, i, 0, i2, i38);
                            if (i27 != i32) {
                                ((LinearLayout.LayoutParams) ltVar4).height = i27;
                            }
                            int measuredHeight2 = childAt4.getMeasuredHeight();
                            int i39 = this.k;
                            this.k = Math.max(i39, i39 + measuredHeight2 + ((LinearLayout.LayoutParams) ltVar4).topMargin + ((LinearLayout.LayoutParams) ltVar4).bottomMargin);
                            int i40 = iMax6;
                            if (z11) {
                                iMax6 = Math.max(measuredHeight2, i40);
                            }
                            z8 = z13;
                        }
                        if (i33 >= 0 && i33 == i34 + 1) {
                            this.h = this.k;
                        }
                        if (i34 < i33 && ((LinearLayout.LayoutParams) ltVar4).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        i28 = mode;
                        if (i28 == 1073741824 || ((LinearLayout.LayoutParams) ltVar4).width != -1) {
                            z9 = false;
                        } else {
                            z9 = z7;
                            z14 = z9;
                        }
                        int i41 = ((LinearLayout.LayoutParams) ltVar4).leftMargin + ((LinearLayout.LayoutParams) ltVar4).rightMargin;
                        int measuredWidth2 = childAt4.getMeasuredWidth() + i41;
                        iMax3 = Math.max(i35, measuredWidth2);
                        int iCombineMeasuredStates = View.combineMeasuredStates(i36, childAt4.getMeasuredState());
                        boolean z15 = (z12 && ((LinearLayout.LayoutParams) ltVar4).width == -1) ? z7 : false;
                        if (((LinearLayout.LayoutParams) ltVar4).weight > 0.0f) {
                            if (!z9) {
                                i41 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i41);
                        } else {
                            int i42 = iMax5;
                            if (!z9) {
                                i41 = measuredWidth2;
                            }
                            iMax4 = Math.max(iMax4, i41);
                            iMax5 = i42;
                        }
                        z13 = z8;
                        i36 = iCombineMeasuredStates;
                        z12 = z15;
                    }
                    i34++;
                    mode = i28;
                    i35 = iMax3;
                    i33 = i33;
                    z10 = z7;
                    mode2 = mode2;
                    virtualChildCount = virtualChildCount;
                    i29 = -2;
                    i30 = 1073741824;
                    i31 = 8;
                    i32 = Integer.MIN_VALUE;
                    f3 = 0.0f;
                }
                i33 = i33;
                mode2 = mode2;
                i28 = mode;
                virtualChildCount = virtualChildCount;
                iMax3 = i35;
                z7 = true;
                i34++;
                mode = i28;
                i35 = iMax3;
                i33 = i33;
                z10 = z7;
                mode2 = mode2;
                virtualChildCount = virtualChildCount;
                i29 = -2;
                i30 = 1073741824;
                i31 = 8;
                i32 = Integer.MIN_VALUE;
                f3 = 0.0f;
            }
            int i43 = mode2;
            int i44 = mode;
            int i45 = virtualChildCount;
            boolean z16 = z10;
            int iMax7 = iMax4;
            int i46 = iMax5;
            int i47 = iMax6;
            int i48 = i35;
            int iCombineMeasuredStates2 = i36;
            if (this.k > 0 && i(i45)) {
                this.k += this.r;
            }
            int i49 = i43;
            if (z11 && (i49 == Integer.MIN_VALUE || i49 == 0)) {
                this.k = 0;
                for (int i50 = 0; i50 < i45; i50++) {
                    View childAt5 = getChildAt(i50);
                    if (childAt5 == null) {
                        this.k = this.k;
                    } else if (childAt5.getVisibility() != 8) {
                        lt ltVar6 = (lt) childAt5.getLayoutParams();
                        int i51 = this.k;
                        this.k = Math.max(i51, i51 + i47 + ((LinearLayout.LayoutParams) ltVar6).topMargin + ((LinearLayout.LayoutParams) ltVar6).bottomMargin);
                    }
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.k;
            this.k = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, 0);
            int i52 = (16777215 & iResolveSizeAndState) - this.k;
            if (z13 || (i52 != 0 && f4 > 0.0f)) {
                float f6 = this.l;
                if (f6 > 0.0f) {
                    f4 = f6;
                }
                this.k = 0;
                int i53 = 0;
                while (i53 < i45) {
                    View childAt6 = getChildAt(i53);
                    if (childAt6.getVisibility() == 8) {
                        i24 = i49;
                    } else {
                        lt ltVar7 = (lt) childAt6.getLayoutParams();
                        float f7 = ((LinearLayout.LayoutParams) ltVar7).weight;
                        if (f7 > 0.0f) {
                            int measuredHeight3 = (int) ((i52 * f7) / f4);
                            f4 -= f7;
                            int i54 = i52 - measuredHeight3;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) ltVar7).leftMargin + ((LinearLayout.LayoutParams) ltVar7).rightMargin, ((LinearLayout.LayoutParams) ltVar7).width);
                            if (((LinearLayout.LayoutParams) ltVar7).height == 0) {
                                i26 = 1073741824;
                                if (i49 == 1073741824) {
                                    if (measuredHeight3 <= 0) {
                                        measuredHeight3 = 0;
                                    }
                                }
                                childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i26));
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt6.getMeasuredState() & (-256));
                                i52 = i54;
                            } else {
                                i26 = 1073741824;
                            }
                            measuredHeight3 = childAt6.getMeasuredHeight() + measuredHeight3;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt6.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i26));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt6.getMeasuredState() & (-256));
                            i52 = i54;
                        }
                        int i55 = ((LinearLayout.LayoutParams) ltVar7).leftMargin + ((LinearLayout.LayoutParams) ltVar7).rightMargin;
                        int measuredWidth3 = childAt6.getMeasuredWidth() + i55;
                        int iMax8 = Math.max(i48, measuredWidth3);
                        if (i44 != 1073741824) {
                            i24 = i49;
                            i25 = -1;
                            if (((LinearLayout.LayoutParams) ltVar7).width != -1) {
                            }
                            iMax7 = Math.max(iMax7, i55);
                            if (z12 || ((LinearLayout.LayoutParams) ltVar7).width != i25) {
                                z6 = false;
                            } else {
                                z6 = z16;
                            }
                            int i56 = this.k;
                            this.k = Math.max(i56, childAt6.getMeasuredHeight() + i56 + ((LinearLayout.LayoutParams) ltVar7).topMargin + ((LinearLayout.LayoutParams) ltVar7).bottomMargin);
                            z12 = z6;
                            i48 = iMax8;
                        } else {
                            i24 = i49;
                            i25 = -1;
                        }
                        i55 = measuredWidth3;
                        iMax7 = Math.max(iMax7, i55);
                        if (z12) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        int i57 = this.k;
                        this.k = Math.max(i57, childAt6.getMeasuredHeight() + i57 + ((LinearLayout.LayoutParams) ltVar7).topMargin + ((LinearLayout.LayoutParams) ltVar7).bottomMargin);
                        z12 = z6;
                        i48 = iMax8;
                    }
                    i53++;
                    i49 = i24;
                }
                this.k = getPaddingBottom() + getPaddingTop() + this.k;
            } else {
                iMax7 = Math.max(iMax7, i46);
                if (z11 && i49 != 1073741824) {
                    for (int i58 = 0; i58 < i45; i58++) {
                        View childAt7 = getChildAt(i58);
                        if (childAt7 != null && childAt7.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((lt) childAt7.getLayoutParams())).weight > 0.0f) {
                            childAt7.measure(View.MeasureSpec.makeMeasureSpec(childAt7.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i47, 1073741824));
                        }
                    }
                }
            }
            int i59 = i48;
            if (z12 || i44 == 1073741824) {
                iMax7 = i59;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax7, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), iResolveSizeAndState);
            if (z14) {
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i60 = 0; i60 < i45; i60++) {
                    View childAt8 = getChildAt(i60);
                    if (childAt8.getVisibility() != 8) {
                        lt ltVar8 = (lt) childAt8.getLayoutParams();
                        if (((LinearLayout.LayoutParams) ltVar8).width == -1) {
                            int i61 = ((LinearLayout.LayoutParams) ltVar8).height;
                            ((LinearLayout.LayoutParams) ltVar8).height = childAt8.getMeasuredHeight();
                            measureChildWithMargins(childAt8, iMakeMeasureSpec2, 0, i2, 0);
                            ((LinearLayout.LayoutParams) ltVar8).height = i61;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.k = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.n == null || this.o == null) {
            this.n = new int[4];
            this.o = new int[4];
        }
        int[] iArr = this.n;
        int[] iArr2 = this.o;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z17 = this.f;
        boolean z18 = this.m;
        boolean z19 = mode3 == 1073741824;
        boolean z20 = true;
        int iMax9 = 0;
        float f8 = 0.0f;
        int i62 = 0;
        int i63 = 0;
        int i64 = 0;
        int iMax10 = 0;
        int iMax11 = 0;
        boolean z21 = false;
        boolean z22 = false;
        while (i63 < virtualChildCount2) {
            View childAt9 = getChildAt(i63);
            if (childAt9 == null) {
                this.k = this.k;
                i20 = i63;
                z = z18;
                z2 = z17;
            } else {
                int i65 = iMax9;
                int i66 = i62;
                if (childAt9.getVisibility() == 8) {
                    z2 = z17;
                    iMax9 = i65;
                    i62 = i66;
                    i20 = i63;
                    z = z18;
                } else {
                    if (i(i63)) {
                        this.k += this.q;
                    }
                    lt ltVar9 = (lt) childAt9.getLayoutParams();
                    float f9 = ((LinearLayout.LayoutParams) ltVar9).weight;
                    float f10 = f8 + f9;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) ltVar9).width == 0 && f9 > 0.0f) {
                        if (z19) {
                            this.k = ((LinearLayout.LayoutParams) ltVar9).leftMargin + ((LinearLayout.LayoutParams) ltVar9).rightMargin + this.k;
                        } else {
                            int i67 = this.k;
                            this.k = Math.max(i67, ((LinearLayout.LayoutParams) ltVar9).leftMargin + i67 + ((LinearLayout.LayoutParams) ltVar9).rightMargin);
                        }
                        if (z17) {
                            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt9.measure(iMakeMeasureSpec3, iMakeMeasureSpec3);
                            ltVar3 = ltVar9;
                            i17 = i65;
                            i18 = i66;
                            i20 = i63;
                            z = z18;
                            z2 = z17;
                        } else {
                            ltVar3 = ltVar9;
                            i17 = i65;
                            i18 = i66;
                            i20 = i63;
                            i22 = 1073741824;
                            z = z18;
                            z2 = z17;
                            z3 = true;
                        }
                        if (mode4 == i22 && ((LinearLayout.LayoutParams) ltVar3).height == -1) {
                            z4 = true;
                            z22 = true;
                        } else {
                            z4 = false;
                        }
                        i23 = ((LinearLayout.LayoutParams) ltVar3).topMargin + ((LinearLayout.LayoutParams) ltVar3).bottomMargin;
                        measuredHeight = childAt9.getMeasuredHeight() + i23;
                        int iCombineMeasuredStates3 = View.combineMeasuredStates(i64, childAt9.getMeasuredState());
                        if (!z2 && (baseline2 = childAt9.getBaseline()) != -1) {
                            int i68 = ((LinearLayout.LayoutParams) ltVar3).gravity;
                            if (i68 < 0) {
                                i68 = this.j;
                            }
                            int i69 = (((i68 & 112) >> 4) & (-2)) >> 1;
                            iArr[i69] = Math.max(iArr[i69], baseline2);
                            iArr2[i69] = Math.max(iArr2[i69], measuredHeight - baseline2);
                        }
                        int iMax12 = Math.max(i18, measuredHeight);
                        if (z20 || ((LinearLayout.LayoutParams) ltVar3).height != -1) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (((LinearLayout.LayoutParams) ltVar3).weight > 0.0f) {
                            if (z4) {
                                measuredHeight = i23;
                            }
                            iMax11 = Math.max(iMax11, measuredHeight);
                            iMax9 = i17;
                        } else {
                            if (z4) {
                                measuredHeight = i23;
                            }
                            iMax9 = Math.max(i17, measuredHeight);
                        }
                        i62 = iMax12;
                        i64 = iCombineMeasuredStates3;
                        z21 = z3;
                        z20 = z5;
                        f8 = f10;
                    } else {
                        int i70 = i63;
                        if (((LinearLayout.LayoutParams) ltVar9).width == 0) {
                            f2 = 0.0f;
                            if (f9 > 0.0f) {
                                ((LinearLayout.LayoutParams) ltVar9).width = -2;
                                i15 = 0;
                            }
                            if (f10 == f2) {
                                i16 = this.k;
                            } else {
                                i16 = 0;
                            }
                            i17 = i65;
                            i18 = i66;
                            i19 = i15;
                            i20 = i70;
                            z = z18;
                            z2 = z17;
                            measureChildWithMargins(childAt9, i, i16, i2, 0);
                            if (i19 != Integer.MIN_VALUE) {
                                ltVar3 = ltVar9;
                                ((LinearLayout.LayoutParams) ltVar3).width = i19;
                            } else {
                                ltVar3 = ltVar9;
                            }
                            measuredWidth = childAt9.getMeasuredWidth();
                            i21 = this.k;
                            if (z19) {
                                this.k = ((LinearLayout.LayoutParams) ltVar3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) ltVar3).rightMargin + i21;
                            } else {
                                this.k = Math.max(i21, i21 + measuredWidth + ((LinearLayout.LayoutParams) ltVar3).leftMargin + ((LinearLayout.LayoutParams) ltVar3).rightMargin);
                            }
                            if (z) {
                                iMax10 = Math.max(measuredWidth, iMax10);
                            }
                        } else {
                            f2 = 0.0f;
                        }
                        i15 = Integer.MIN_VALUE;
                        if (f10 == f2) {
                            i16 = this.k;
                        } else {
                            i16 = 0;
                        }
                        i17 = i65;
                        i18 = i66;
                        i19 = i15;
                        i20 = i70;
                        z = z18;
                        z2 = z17;
                        measureChildWithMargins(childAt9, i, i16, i2, 0);
                        if (i19 != Integer.MIN_VALUE) {
                            ltVar3 = ltVar9;
                            ((LinearLayout.LayoutParams) ltVar3).width = i19;
                        } else {
                            ltVar3 = ltVar9;
                        }
                        measuredWidth = childAt9.getMeasuredWidth();
                        i21 = this.k;
                        if (z19) {
                            this.k = ((LinearLayout.LayoutParams) ltVar3).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) ltVar3).rightMargin + i21;
                        } else {
                            this.k = Math.max(i21, i21 + measuredWidth + ((LinearLayout.LayoutParams) ltVar3).leftMargin + ((LinearLayout.LayoutParams) ltVar3).rightMargin);
                        }
                        if (z) {
                            iMax10 = Math.max(measuredWidth, iMax10);
                        }
                    }
                    z3 = z21;
                    i22 = 1073741824;
                    if (mode4 == i22) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    i23 = ((LinearLayout.LayoutParams) ltVar3).topMargin + ((LinearLayout.LayoutParams) ltVar3).bottomMargin;
                    measuredHeight = childAt9.getMeasuredHeight() + i23;
                    int iCombineMeasuredStates4 = View.combineMeasuredStates(i64, childAt9.getMeasuredState());
                    if (!z2) {
                    }
                    int iMax13 = Math.max(i18, measuredHeight);
                    if (z20) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    if (((LinearLayout.LayoutParams) ltVar3).weight > 0.0f) {
                        if (z4) {
                            measuredHeight = i23;
                        }
                        iMax11 = Math.max(iMax11, measuredHeight);
                        iMax9 = i17;
                    } else {
                        if (z4) {
                            measuredHeight = i23;
                        }
                        iMax9 = Math.max(i17, measuredHeight);
                    }
                    i62 = iMax13;
                    i64 = iCombineMeasuredStates4;
                    z21 = z3;
                    z20 = z5;
                    f8 = f10;
                }
            }
            i63 = i20 + 1;
            z18 = z;
            z17 = z2;
        }
        int i71 = i62;
        boolean z23 = z18;
        boolean z24 = z17;
        if (this.k > 0 && i(virtualChildCount2)) {
            this.k += this.q;
        }
        int i72 = iArr[1];
        if (i72 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c = 3;
            if (iArr[3] == -1) {
                iMax = i71;
            }
            if (z23 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                this.k = 0;
                for (i13 = 0; i13 < virtualChildCount2; i13++) {
                    childAt3 = getChildAt(i13);
                    if (childAt3 == null) {
                        iMax2 = this.k;
                    } else {
                        if (childAt3.getVisibility() == 8) {
                            ltVar2 = (lt) childAt3.getLayoutParams();
                            i14 = this.k;
                            if (z19) {
                                this.k = ((LinearLayout.LayoutParams) ltVar2).leftMargin + iMax10 + ((LinearLayout.LayoutParams) ltVar2).rightMargin + i14;
                            } else {
                                iMax2 = Math.max(i14, i14 + iMax10 + ((LinearLayout.LayoutParams) ltVar2).leftMargin + ((LinearLayout.LayoutParams) ltVar2).rightMargin);
                            }
                        }
                    }
                    this.k = iMax2;
                }
            }
            int paddingRight = getPaddingRight() + getPaddingLeft() + this.k;
            this.k = paddingRight;
            int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
            i3 = (16777215 & iResolveSizeAndState2) - this.k;
            if (!z21 || (i3 != 0 && f8 > 0.0f)) {
                f = this.l;
                if (f > 0.0f) {
                    f8 = f;
                }
                iArr[3] = -1;
                iArr[2] = -1;
                iArr[1] = -1;
                iArr[0] = -1;
                iArr2[3] = -1;
                iArr2[2] = -1;
                iArr2[1] = -1;
                iArr2[0] = -1;
                this.k = 0;
                int iCombineMeasuredStates5 = i64;
                iMax = -1;
                i4 = 0;
                while (i4 < virtualChildCount2) {
                    childAt = getChildAt(i4);
                    if (childAt != null || childAt.getVisibility() == 8) {
                        i8 = i3;
                        virtualChildCount2 = virtualChildCount2;
                    } else {
                        lt ltVar10 = (lt) childAt.getLayoutParams();
                        float f11 = ((LinearLayout.LayoutParams) ltVar10).weight;
                        if (f11 > 0.0f) {
                            int measuredWidth4 = (int) ((i3 * f11) / f8);
                            float f12 = f8 - f11;
                            int i73 = i3 - measuredWidth4;
                            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) ltVar10).topMargin + ((LinearLayout.LayoutParams) ltVar10).bottomMargin, ((LinearLayout.LayoutParams) ltVar10).height);
                            if (((LinearLayout.LayoutParams) ltVar10).width == 0) {
                                i11 = 1073741824;
                                if (mode3 == 1073741824) {
                                    if (measuredWidth4 <= 0) {
                                        measuredWidth4 = 0;
                                    }
                                }
                                childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i11), childMeasureSpec2);
                                iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState() & (-16777216));
                                f8 = f12;
                                i9 = i73;
                            } else {
                                i11 = 1073741824;
                            }
                            measuredWidth4 = childAt.getMeasuredWidth() + measuredWidth4;
                            if (measuredWidth4 < 0) {
                                measuredWidth4 = 0;
                            }
                            childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i11), childMeasureSpec2);
                            iCombineMeasuredStates5 = View.combineMeasuredStates(iCombineMeasuredStates5, childAt.getMeasuredState() & (-16777216));
                            f8 = f12;
                            i9 = i73;
                        } else {
                            i9 = i3;
                        }
                        if (z19) {
                            this.k = childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) ltVar10).leftMargin + ((LinearLayout.LayoutParams) ltVar10).rightMargin + this.k;
                        } else {
                            int i74 = this.k;
                            this.k = Math.max(i74, childAt.getMeasuredWidth() + i74 + ((LinearLayout.LayoutParams) ltVar10).leftMargin + ((LinearLayout.LayoutParams) ltVar10).rightMargin);
                        }
                        boolean z25 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) ltVar10).height == -1;
                        int i75 = ((LinearLayout.LayoutParams) ltVar10).topMargin + ((LinearLayout.LayoutParams) ltVar10).bottomMargin;
                        int measuredHeight4 = childAt.getMeasuredHeight() + i75;
                        iMax = Math.max(iMax, measuredHeight4);
                        if (!z25) {
                            i75 = measuredHeight4;
                        }
                        iMax9 = Math.max(iMax9, i75);
                        if (z20) {
                            i10 = -1;
                            boolean z26 = ((LinearLayout.LayoutParams) ltVar10).height == -1;
                            if (!z24 && (baseline = childAt.getBaseline()) != i10) {
                                int i76 = ((LinearLayout.LayoutParams) ltVar10).gravity;
                                if (i76 < 0) {
                                    i76 = this.j;
                                }
                                int i77 = (((i76 & 112) >> 4) & (-2)) >> 1;
                                iArr[i77] = Math.max(iArr[i77], baseline);
                                iArr2[i77] = Math.max(iArr2[i77], measuredHeight4 - baseline);
                            }
                            z20 = z26;
                            i8 = i9;
                            f8 = f8;
                        } else {
                            i10 = -1;
                        }
                        if (!z24) {
                        }
                        z20 = z26;
                        i8 = i9;
                        f8 = f8;
                    }
                    i4++;
                    i3 = i8;
                    virtualChildCount2 = virtualChildCount2;
                }
                i5 = virtualChildCount2;
                this.k = getPaddingRight() + getPaddingLeft() + this.k;
                i6 = iArr[1];
                if (i6 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                    c2 = 3;
                    if (iArr[3] == -1) {
                        i7 = 0;
                    }
                    i64 = iCombineMeasuredStates5;
                } else {
                    c2 = 3;
                }
                i7 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i6, iArr[2]))));
                i64 = iCombineMeasuredStates5;
            } else {
                iMax9 = Math.max(iMax9, iMax11);
                if (z23 && mode3 != 1073741824) {
                    for (int i78 = 0; i78 < virtualChildCount2; i78++) {
                        View childAt10 = getChildAt(i78);
                        if (childAt10 != null && childAt10.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((lt) childAt10.getLayoutParams())).weight > 0.0f) {
                            childAt10.measure(View.MeasureSpec.makeMeasureSpec(iMax10, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt10.getMeasuredHeight(), 1073741824));
                        }
                    }
                }
                i5 = virtualChildCount2;
                i7 = 0;
            }
            if (z20 || mode4 == 1073741824) {
                iMax9 = iMax;
            }
            setMeasuredDimension((i64 & (-16777216)) | iResolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax9, getSuggestedMinimumHeight()), i2, i64 << 16));
            if (z22) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                i12 = i5;
                while (i7 < i12) {
                    childAt2 = getChildAt(i7);
                    if (childAt2.getVisibility() != 8) {
                        ltVar = (lt) childAt2.getLayoutParams();
                        if (((LinearLayout.LayoutParams) ltVar).height == -1) {
                            int i79 = ((LinearLayout.LayoutParams) ltVar).width;
                            ((LinearLayout.LayoutParams) ltVar).width = childAt2.getMeasuredWidth();
                            measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                            ((LinearLayout.LayoutParams) ltVar).width = i79;
                        }
                    }
                    i7++;
                }
            }
        }
        c = 3;
        iMax = Math.max(i71, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c], Math.max(iArr[0], Math.max(i72, iArr[2]))));
        if (z23) {
            this.k = 0;
            while (i13 < virtualChildCount2) {
                childAt3 = getChildAt(i13);
                if (childAt3 == null) {
                    iMax2 = this.k;
                } else {
                    if (childAt3.getVisibility() == 8) {
                        ltVar2 = (lt) childAt3.getLayoutParams();
                        i14 = this.k;
                        if (z19) {
                            this.k = ((LinearLayout.LayoutParams) ltVar2).leftMargin + iMax10 + ((LinearLayout.LayoutParams) ltVar2).rightMargin + i14;
                        } else {
                            iMax2 = Math.max(i14, i14 + iMax10 + ((LinearLayout.LayoutParams) ltVar2).leftMargin + ((LinearLayout.LayoutParams) ltVar2).rightMargin);
                        }
                    }
                }
                this.k = iMax2;
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.k;
        this.k = paddingRight2;
        int iResolveSizeAndState3 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        i3 = (16777215 & iResolveSizeAndState3) - this.k;
        if (z21) {
            f = this.l;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.k = 0;
            int iCombineMeasuredStates6 = i64;
            iMax = -1;
            i4 = 0;
            while (i4 < virtualChildCount2) {
                childAt = getChildAt(i4);
                if (childAt != null) {
                    i8 = i3;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i8 = i3;
                    virtualChildCount2 = virtualChildCount2;
                }
                i4++;
                i3 = i8;
                virtualChildCount2 = virtualChildCount2;
            }
            i5 = virtualChildCount2;
            this.k = getPaddingRight() + getPaddingLeft() + this.k;
            i6 = iArr[1];
            if (i6 != -1) {
                c2 = 3;
                i7 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i6, iArr[2]))));
            } else {
                c2 = 3;
                i7 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i6, iArr[2]))));
            }
            i64 = iCombineMeasuredStates6;
        } else {
            f = this.l;
            if (f > 0.0f) {
                f8 = f;
            }
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            this.k = 0;
            int iCombineMeasuredStates7 = i64;
            iMax = -1;
            i4 = 0;
            while (i4 < virtualChildCount2) {
                childAt = getChildAt(i4);
                if (childAt != null) {
                    i8 = i3;
                    virtualChildCount2 = virtualChildCount2;
                } else {
                    i8 = i3;
                    virtualChildCount2 = virtualChildCount2;
                }
                i4++;
                i3 = i8;
                virtualChildCount2 = virtualChildCount2;
            }
            i5 = virtualChildCount2;
            this.k = getPaddingRight() + getPaddingLeft() + this.k;
            i6 = iArr[1];
            if (i6 != -1) {
                c2 = 3;
                i7 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i6, iArr[2]))));
            } else {
                c2 = 3;
                i7 = 0;
                iMax = Math.max(iMax, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i6, iArr[2]))));
            }
            i64 = iCombineMeasuredStates7;
        }
        if (z20) {
            iMax9 = iMax;
        } else {
            iMax9 = iMax;
        }
        setMeasuredDimension((i64 & (-16777216)) | iResolveSizeAndState3, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax9, getSuggestedMinimumHeight()), i2, i64 << 16));
        if (z22) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
            i12 = i5;
            while (i7 < i12) {
                childAt2 = getChildAt(i7);
                if (childAt2.getVisibility() != 8) {
                    ltVar = (lt) childAt2.getLayoutParams();
                    if (((LinearLayout.LayoutParams) ltVar).height == -1) {
                        int i710 = ((LinearLayout.LayoutParams) ltVar).width;
                        ((LinearLayout.LayoutParams) ltVar).width = childAt2.getMeasuredWidth();
                        measureChildWithMargins(childAt2, i, 0, iMakeMeasureSpec, 0);
                        ((LinearLayout.LayoutParams) ltVar).width = i710;
                    }
                }
                i7++;
            }
        }
    }

    public void setBaselineAligned(boolean z) {
        this.f = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.g = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.p) {
            return;
        }
        this.p = drawable;
        if (drawable != null) {
            this.q = drawable.getIntrinsicWidth();
            this.r = drawable.getIntrinsicHeight();
        } else {
            this.q = 0;
            this.r = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.t = i;
    }

    public void setGravity(int i) {
        if (this.j != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.j = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.j;
        if ((8388615 & i3) != i2) {
            this.j = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.m = z;
    }

    public void setOrientation(int i) {
        if (this.i != i) {
            this.i = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.s) {
            requestLayout();
        }
        this.s = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.j;
        if ((i3 & 112) != i2) {
            this.j = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.l = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
