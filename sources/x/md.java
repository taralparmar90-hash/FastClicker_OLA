package x;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public final class md {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public md(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        return View.MeasureSpec.getMode(i2) == 1073741824 && (mode == Integer.MIN_VALUE || mode == 0) && i3 == View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0199  */
    /* JADX WARN: Code duplicated, block: B:115:0x019b  */
    /* JADX WARN: Code duplicated, block: B:117:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:135:0x01be  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:155:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:157:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:160:0x0201  */
    /* JADX WARN: Code duplicated, block: B:163:0x021b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0220  */
    /* JADX WARN: Code duplicated, block: B:167:0x0225  */
    /* JADX WARN: Code duplicated, block: B:170:0x022d  */
    /* JADX WARN: Code duplicated, block: B:171:0x0234  */
    /* JADX WARN: Code duplicated, block: B:174:0x023b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0248  */
    /* JADX WARN: Code duplicated, block: B:179:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0258 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0262 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x0269  */
    /* JADX WARN: Code duplicated, block: B:190:0x026d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0273  */
    /* JADX WARN: Code duplicated, block: B:193:0x0278  */
    /* JADX WARN: Code duplicated, block: B:196:0x0295  */
    /* JADX WARN: Code duplicated, block: B:197:0x0297  */
    /* JADX WARN: Code duplicated, block: B:204:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:207:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0110  */
    /* JADX WARN: Code duplicated, block: B:88:0x011b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0121  */
    public final void b(xd xdVar, n8 n8Var) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iU;
        int iMakeMeasureSpec3;
        yd ydVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ld ldVar;
        int i;
        int measuredWidth;
        int measuredHeight;
        int i2;
        int iMin;
        int i3;
        int i4;
        int measuredHeight2;
        int i5;
        int iMakeMeasureSpec4;
        boolean z7;
        int baseline;
        int i6;
        boolean z8;
        boolean z9;
        boolean z10;
        int i7;
        int i8;
        boolean z11;
        int i9;
        int i10;
        boolean z12;
        int i11;
        if (xdVar == null) {
            return;
        }
        if (xdVar.g0 == 8) {
            n8Var.e = 0;
            n8Var.f = 0;
            n8Var.g = 0;
            return;
        }
        if (xdVar.T == null) {
            return;
        }
        fh0 fh0Var = ConstraintLayout.u;
        ConstraintLayout constraintLayout = this.h;
        constraintLayout.getClass();
        int i12 = n8Var.a;
        int i13 = n8Var.b;
        int i14 = n8Var.c;
        int i15 = n8Var.d;
        int i16 = this.b + this.c;
        int i17 = this.d;
        View view = (View) xdVar.f0;
        int iU2 = th0.u(i12);
        hd hdVar = xdVar.K;
        hd hdVar2 = xdVar.I;
        if (iU2 == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        } else {
            if (iU2 != 1) {
                if (iU2 == 2) {
                    iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i17, -2);
                    boolean z13 = xdVar.r == 1;
                    int i18 = n8Var.j;
                    if (i18 == 1 || i18 == 2) {
                        boolean z14 = view.getMeasuredHeight() == xdVar.l();
                        if (n8Var.j == 2 || !z13 || ((z13 && z14) || xdVar.B())) {
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(xdVar.r(), 1073741824);
                        }
                    }
                } else if (iU2 != 3) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    int i19 = this.f;
                    int i20 = hdVar2 != null ? hdVar2.g : 0;
                    if (hdVar != null) {
                        i20 += hdVar.g;
                    }
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i19, i17 + i20, -1);
                }
                iU = th0.u(i13);
                if (iU != 0) {
                    if (iU != 1) {
                        i7 = this.g;
                        i8 = -2;
                    } else if (iU != 2) {
                        iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.g, i16, -2);
                        if (xdVar.s == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        i9 = n8Var.j;
                        if (i9 != 1) {
                            i10 = 2;
                            if (i9 == 2) {
                            }
                        } else {
                            i10 = 2;
                        }
                        if (view.getMeasuredWidth() == xdVar.r()) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (n8Var.j != i10 || !z11 || ((z11 && z12) || xdVar.C())) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(xdVar.l(), 1073741824);
                        }
                    } else if (iU != 3) {
                        iMakeMeasureSpec3 = 0;
                    } else {
                        i7 = this.g;
                        if (hdVar2 != null) {
                            i11 = xdVar.J.g;
                        } else {
                            i11 = 0;
                        }
                        if (hdVar != null) {
                            i11 += xdVar.L.g;
                        }
                        i16 += i11;
                        i8 = -1;
                    }
                    iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(i7, i16, i8);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                }
                ydVar = (yd) xdVar.T;
                if (ydVar == null && va0.F(constraintLayout.n, 256) && view.getMeasuredWidth() == xdVar.r() && view.getMeasuredWidth() < ydVar.r() && view.getMeasuredHeight() == xdVar.l() && view.getMeasuredHeight() < ydVar.l() && view.getBaseline() == xdVar.a0 && !xdVar.A() && a(xdVar.G, iMakeMeasureSpec2, xdVar.r()) && a(xdVar.H, iMakeMeasureSpec3, xdVar.l())) {
                    n8Var.e = xdVar.r();
                    n8Var.f = xdVar.l();
                    n8Var.g = xdVar.a0;
                    return;
                }
                if (i12 == 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (i13 == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i13 != 4 || i13 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i12 != 4 || i12 == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z || xdVar.W <= 0.0f) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z2 || xdVar.W <= 0.0f) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (view == null) {
                    return;
                }
                ldVar = (ld) view.getLayoutParams();
                i = n8Var.j;
                if (i == 1 && i != 2 && z && xdVar.r == 0 && z2 && xdVar.s == 0) {
                    measuredHeight2 = 0;
                    i6 = -1;
                    baseline = 0;
                    z7 = false;
                    iMin = 0;
                } else {
                    if ((view instanceof xq0) || !(xdVar instanceof ol)) {
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
                    } else {
                        ((xq0) view).j((ol) xdVar, iMakeMeasureSpec2, iMakeMeasureSpec3);
                    }
                    xdVar.G = iMakeMeasureSpec2;
                    xdVar.H = iMakeMeasureSpec3;
                    xdVar.g = false;
                    measuredWidth = view.getMeasuredWidth();
                    measuredHeight = view.getMeasuredHeight();
                    int baseline2 = view.getBaseline();
                    i2 = xdVar.u;
                    if (i2 > 0) {
                        iMin = Math.max(i2, measuredWidth);
                    } else {
                        iMin = measuredWidth;
                    }
                    i3 = xdVar.v;
                    if (i3 > 0) {
                        iMin = Math.min(i3, iMin);
                    }
                    i4 = xdVar.f59x;
                    if (i4 > 0) {
                        measuredHeight2 = Math.max(i4, measuredHeight);
                    } else {
                        measuredHeight2 = measuredHeight;
                    }
                    i5 = xdVar.y;
                    if (i5 > 0) {
                        measuredHeight2 = Math.min(i5, measuredHeight2);
                    }
                    if (!va0.F(constraintLayout.n, 1)) {
                        if (!z5 && z3) {
                            iMin = (int) ((measuredHeight2 * xdVar.W) + 0.5f);
                        } else if (z6 && z4) {
                            measuredHeight2 = (int) ((iMin / xdVar.W) + 0.5f);
                        }
                    }
                    if (measuredWidth == iMin || measuredHeight != measuredHeight2) {
                        if (measuredWidth != iMin) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                        }
                        if (measuredHeight != measuredHeight2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = iMakeMeasureSpec3;
                        }
                        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                        xdVar.G = iMakeMeasureSpec2;
                        xdVar.H = iMakeMeasureSpec4;
                        z7 = false;
                        xdVar.g = false;
                        int measuredWidth2 = view.getMeasuredWidth();
                        measuredHeight2 = view.getMeasuredHeight();
                        iMin = measuredWidth2;
                        baseline = view.getBaseline();
                        i6 = -1;
                    } else {
                        baseline = baseline2;
                        i6 = -1;
                        z7 = false;
                    }
                }
                if (baseline != i6) {
                    z8 = true;
                } else {
                    z8 = z7;
                }
                if (iMin == n8Var.c || measuredHeight2 != n8Var.d) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
                n8Var.i = z9;
                if (ldVar.c0) {
                    z10 = true;
                } else {
                    z10 = z8;
                }
                if (z10 && baseline != -1 && xdVar.a0 != baseline) {
                    n8Var.i = true;
                }
                n8Var.e = iMin;
                n8Var.f = measuredHeight2;
                n8Var.h = z10;
                n8Var.g = baseline;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i17, -2);
        }
        iMakeMeasureSpec2 = iMakeMeasureSpec;
        iU = th0.u(i13);
        if (iU != 0) {
            if (iU != 1) {
                i7 = this.g;
                i8 = -2;
            } else if (iU != 2) {
                iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.g, i16, -2);
                if (xdVar.s == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                i9 = n8Var.j;
                if (i9 != 1) {
                    i10 = 2;
                    if (i9 == 2) {
                    }
                } else {
                    i10 = 2;
                }
                if (view.getMeasuredWidth() == xdVar.r()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (n8Var.j != i10) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(xdVar.l(), 1073741824);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(xdVar.l(), 1073741824);
                }
            } else if (iU != 3) {
                iMakeMeasureSpec3 = 0;
            } else {
                i7 = this.g;
                if (hdVar2 != null) {
                    i11 = xdVar.J.g;
                } else {
                    i11 = 0;
                }
                if (hdVar != null) {
                    i11 += xdVar.L.g;
                }
                i16 += i11;
                i8 = -1;
            }
            iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(i7, i16, i8);
        } else {
            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        }
        ydVar = (yd) xdVar.T;
        if (ydVar == null) {
        }
        if (i12 == 3) {
            z = true;
        } else {
            z = false;
        }
        if (i13 == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i13 != 4) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (i12 != 4) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (z) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z2) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (view == null) {
            return;
        }
        ldVar = (ld) view.getLayoutParams();
        i = n8Var.j;
        if (i == 1) {
            if (view instanceof xq0) {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            } else {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            }
            xdVar.G = iMakeMeasureSpec2;
            xdVar.H = iMakeMeasureSpec3;
            xdVar.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline3 = view.getBaseline();
            i2 = xdVar.u;
            if (i2 > 0) {
                iMin = Math.max(i2, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i3 = xdVar.v;
            if (i3 > 0) {
                iMin = Math.min(i3, iMin);
            }
            i4 = xdVar.f59x;
            if (i4 > 0) {
                measuredHeight2 = Math.max(i4, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i5 = xdVar.y;
            if (i5 > 0) {
                measuredHeight2 = Math.min(i5, measuredHeight2);
            }
            if (!va0.F(constraintLayout.n, 1)) {
                if (!z5) {
                    if (z6) {
                        measuredHeight2 = (int) ((iMin / xdVar.W) + 0.5f);
                    }
                } else if (z6) {
                    measuredHeight2 = (int) ((iMin / xdVar.W) + 0.5f);
                }
            }
            if (measuredWidth == iMin) {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = iMakeMeasureSpec3;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                xdVar.G = iMakeMeasureSpec2;
                xdVar.H = iMakeMeasureSpec4;
                z7 = false;
                xdVar.g = false;
                int measuredWidth3 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                iMin = measuredWidth3;
                baseline = view.getBaseline();
                i6 = -1;
            } else {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = iMakeMeasureSpec3;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                xdVar.G = iMakeMeasureSpec2;
                xdVar.H = iMakeMeasureSpec4;
                z7 = false;
                xdVar.g = false;
                int measuredWidth4 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                iMin = measuredWidth4;
                baseline = view.getBaseline();
                i6 = -1;
            }
        } else {
            if (view instanceof xq0) {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            } else {
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec3);
            }
            xdVar.G = iMakeMeasureSpec2;
            xdVar.H = iMakeMeasureSpec3;
            xdVar.g = false;
            measuredWidth = view.getMeasuredWidth();
            measuredHeight = view.getMeasuredHeight();
            int baseline4 = view.getBaseline();
            i2 = xdVar.u;
            if (i2 > 0) {
                iMin = Math.max(i2, measuredWidth);
            } else {
                iMin = measuredWidth;
            }
            i3 = xdVar.v;
            if (i3 > 0) {
                iMin = Math.min(i3, iMin);
            }
            i4 = xdVar.f59x;
            if (i4 > 0) {
                measuredHeight2 = Math.max(i4, measuredHeight);
            } else {
                measuredHeight2 = measuredHeight;
            }
            i5 = xdVar.y;
            if (i5 > 0) {
                measuredHeight2 = Math.min(i5, measuredHeight2);
            }
            if (!va0.F(constraintLayout.n, 1)) {
                if (!z5) {
                    if (z6) {
                        measuredHeight2 = (int) ((iMin / xdVar.W) + 0.5f);
                    }
                } else if (z6) {
                    measuredHeight2 = (int) ((iMin / xdVar.W) + 0.5f);
                }
            }
            if (measuredWidth == iMin) {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = iMakeMeasureSpec3;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                xdVar.G = iMakeMeasureSpec2;
                xdVar.H = iMakeMeasureSpec4;
                z7 = false;
                xdVar.g = false;
                int measuredWidth5 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                iMin = measuredWidth5;
                baseline = view.getBaseline();
                i6 = -1;
            } else {
                if (measuredWidth != iMin) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                }
                if (measuredHeight != measuredHeight2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                } else {
                    iMakeMeasureSpec4 = iMakeMeasureSpec3;
                }
                view.measure(iMakeMeasureSpec2, iMakeMeasureSpec4);
                xdVar.G = iMakeMeasureSpec2;
                xdVar.H = iMakeMeasureSpec4;
                z7 = false;
                xdVar.g = false;
                int measuredWidth6 = view.getMeasuredWidth();
                measuredHeight2 = view.getMeasuredHeight();
                iMin = measuredWidth6;
                baseline = view.getBaseline();
                i6 = -1;
            }
        }
        if (baseline != i6) {
            z8 = true;
        } else {
            z8 = z7;
        }
        if (iMin == n8Var.c) {
            z9 = true;
        } else {
            z9 = true;
        }
        n8Var.i = z9;
        if (ldVar.c0) {
            z10 = true;
        } else {
            z10 = z8;
        }
        if (z10) {
            n8Var.i = true;
        }
        n8Var.e = iMin;
        n8Var.f = measuredHeight2;
        n8Var.h = z10;
        n8Var.g = baseline;
    }
}
