package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import x.h70;
import x.hd;
import x.md;
import x.n8;
import x.nl;
import x.ol;
import x.rp;
import x.xd;
import x.xq0;
import x.yd;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends xq0 {
    public ol o;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new int[32];
        this.l = new HashMap();
        this.h = context;
        g(attributeSet);
    }

    @Override // x.xq0, x.jd
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        ol olVar = new ol();
        olVar.s0 = 0;
        olVar.t0 = 0;
        olVar.u0 = 0;
        olVar.v0 = 0;
        olVar.w0 = 0;
        olVar.x0 = 0;
        olVar.y0 = false;
        olVar.z0 = 0;
        olVar.A0 = 0;
        olVar.B0 = new n8();
        olVar.C0 = null;
        olVar.D0 = -1;
        olVar.E0 = -1;
        olVar.F0 = -1;
        olVar.G0 = -1;
        olVar.H0 = -1;
        olVar.I0 = -1;
        olVar.J0 = 0.5f;
        olVar.K0 = 0.5f;
        olVar.L0 = 0.5f;
        olVar.M0 = 0.5f;
        olVar.N0 = 0.5f;
        olVar.O0 = 0.5f;
        olVar.P0 = 0;
        olVar.Q0 = 0;
        olVar.R0 = 2;
        olVar.S0 = 2;
        olVar.T0 = 0;
        olVar.U0 = -1;
        olVar.V0 = 0;
        olVar.W0 = new ArrayList();
        olVar.X0 = null;
        olVar.Y0 = null;
        olVar.Z0 = null;
        olVar.b1 = 0;
        this.o = olVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h70.b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.o.V0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    ol olVar2 = this.o;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    olVar2.s0 = dimensionPixelSize;
                    olVar2.t0 = dimensionPixelSize;
                    olVar2.u0 = dimensionPixelSize;
                    olVar2.v0 = dimensionPixelSize;
                } else if (index == 18) {
                    ol olVar3 = this.o;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    olVar3.u0 = dimensionPixelSize2;
                    olVar3.w0 = dimensionPixelSize2;
                    olVar3.x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.o.v0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.o.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.o.s0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.o.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.o.t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.o.T0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.o.D0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.o.E0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.o.F0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.o.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.o.G0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.o.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.o.J0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.o.L0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.o.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.o.M0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.o.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.o.K0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.o.R0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.o.S0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.o.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.o.Q0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.o.U0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.i = this.o;
        i();
    }

    @Override // x.jd
    public final void h(xd xdVar, boolean z) {
        ol olVar = this.o;
        int i = olVar.u0;
        if (i > 0 || olVar.v0 > 0) {
            if (z) {
                olVar.w0 = olVar.v0;
                olVar.x0 = i;
            } else {
                olVar.w0 = i;
                olVar.x0 = olVar.v0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:110:0x0204  */
    /* JADX WARN: Code duplicated, block: B:114:0x0220  */
    /* JADX WARN: Code duplicated, block: B:116:0x022c  */
    /* JADX WARN: Code duplicated, block: B:118:0x023e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0283  */
    /* JADX WARN: Code duplicated, block: B:138:0x028b  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:164:0x0301  */
    /* JADX WARN: Code duplicated, block: B:167:0x0333  */
    /* JADX WARN: Code duplicated, block: B:169:0x033f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0345  */
    /* JADX WARN: Code duplicated, block: B:172:0x0358  */
    /* JADX WARN: Code duplicated, block: B:175:0x038c  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:181:0x03bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x03be  */
    /* JADX WARN: Code duplicated, block: B:184:0x03c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:189:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:195:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:196:0x03df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:199:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:207:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:213:0x0404  */
    /* JADX WARN: Code duplicated, block: B:222:0x0416 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:223:0x0418  */
    /* JADX WARN: Code duplicated, block: B:224:0x0422  */
    /* JADX WARN: Code duplicated, block: B:229:0x0432  */
    /* JADX WARN: Code duplicated, block: B:238:0x0449  */
    /* JADX WARN: Code duplicated, block: B:241:0x0450  */
    /* JADX WARN: Code duplicated, block: B:243:0x0453  */
    /* JADX WARN: Code duplicated, block: B:245:0x0459  */
    /* JADX WARN: Code duplicated, block: B:256:0x0477  */
    /* JADX WARN: Code duplicated, block: B:261:0x048b  */
    /* JADX WARN: Code duplicated, block: B:266:0x049f  */
    /* JADX WARN: Code duplicated, block: B:268:0x04a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:274:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:276:0x04bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:277:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:282:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:285:0x04da  */
    /* JADX WARN: Code duplicated, block: B:286:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:291:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:294:0x050f  */
    /* JADX WARN: Code duplicated, block: B:296:0x052a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0530  */
    /* JADX WARN: Code duplicated, block: B:300:0x053e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0583 A[PHI: r0 r8 r21 r30
  0x0583: PHI (r0v33 x.xd) = (r0v30 x.xd), (r0v34 x.xd) binds: [B:320:0x058b, B:317:0x0561] A[DONT_GENERATE, DONT_INLINE]
  0x0583: PHI (r8v27 x.nl) = (r8v25 x.nl), (r8v30 x.nl) binds: [B:320:0x058b, B:317:0x0561] A[DONT_GENERATE, DONT_INLINE]
  0x0583: PHI (r21v8 int[]) = (r21v6 int[]), (r21v9 int[]) binds: [B:320:0x058b, B:317:0x0561] A[DONT_GENERATE, DONT_INLINE]
  0x0583: PHI (r30v5 int) = (r30v3 int), (r30v6 int) binds: [B:320:0x058b, B:317:0x0561] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:321:0x058d  */
    /* JADX WARN: Code duplicated, block: B:324:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:326:0x05af  */
    /* JADX WARN: Code duplicated, block: B:328:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:346:0x0601 A[PHI: r8 r36
  0x0601: PHI (r8v12 x.nl) = (r8v10 x.nl), (r8v15 x.nl) binds: [B:348:0x0607, B:345:0x05df] A[DONT_GENERATE, DONT_INLINE]
  0x0601: PHI (r36v3 x.xd[]) = (r36v1 x.xd[]), (r36v4 x.xd[]) binds: [B:348:0x0607, B:345:0x05df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:349:0x0609  */
    /* JADX WARN: Code duplicated, block: B:357:0x0632  */
    /* JADX WARN: Code duplicated, block: B:362:0x063a  */
    /* JADX WARN: Code duplicated, block: B:364:0x0642  */
    /* JADX WARN: Code duplicated, block: B:366:0x064c  */
    /* JADX WARN: Code duplicated, block: B:370:0x0663  */
    /* JADX WARN: Code duplicated, block: B:372:0x066b  */
    /* JADX WARN: Code duplicated, block: B:374:0x066f  */
    /* JADX WARN: Code duplicated, block: B:375:0x0680  */
    /* JADX WARN: Code duplicated, block: B:378:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:380:0x06be  */
    /* JADX WARN: Code duplicated, block: B:382:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:383:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:386:0x070b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:390:0x0720  */
    /* JADX WARN: Code duplicated, block: B:393:0x073d  */
    /* JADX WARN: Code duplicated, block: B:395:0x0743  */
    /* JADX WARN: Code duplicated, block: B:396:0x0759  */
    /* JADX WARN: Code duplicated, block: B:399:0x079c A[LOOP:18: B:398:0x079a->B:399:0x079c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:403:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:404:0x07cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:405:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:407:0x07d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:408:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:409:0x07da  */
    /* JADX WARN: Code duplicated, block: B:411:0x07df  */
    /* JADX WARN: Code duplicated, block: B:412:0x07e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:414:0x07eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:415:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:416:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:419:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:420:0x0801  */
    /* JADX WARN: Code duplicated, block: B:429:0x00d7 A[EDGE_INSN: B:429:0x00d7->B:60:0x00d7 BREAK  A[LOOP:1: B:54:0x00c3->B:59:0x00d3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:434:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:448:0x03db A[EDGE_INSN: B:448:0x03db->B:194:0x03db BREAK  A[LOOP:7: B:183:0x03c1->B:193:0x03d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x04c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x03fe A[EDGE_INSN: B:469:0x03fe->B:209:0x03fe BREAK  A[LOOP:13: B:198:0x03e4->B:208:0x03fb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:471:0x03fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:86:0x017f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0185  */
    /* JADX WARN: Code duplicated, block: B:90:0x019b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // x.xq0
    public final void j(ol olVar, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        xd[] xdVarArr;
        int i9;
        int i10;
        int i11;
        int i12;
        int[] iArr2;
        int i13;
        xd[] xdVarArr2;
        int i14;
        ArrayList arrayList;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int[] iArr3;
        int i24;
        nl nlVar;
        int i25;
        char c;
        char c2;
        int i26;
        int i27;
        int i28;
        int iMin;
        int iMin2;
        hd hdVar;
        hd hdVar2;
        hd hdVar3;
        hd hdVar4;
        int[] iArr4;
        xd[] xdVarArr3;
        int i29;
        ArrayList arrayList2;
        int i30;
        nl nlVar2;
        int[] iArr5;
        int i31;
        nl nlVar3;
        int i32;
        int i33;
        int i34;
        xd xdVar;
        int iT;
        boolean z;
        xd[] xdVarArr4;
        int i35;
        int size;
        int i36;
        int i37;
        boolean z2;
        int i38;
        hd hdVar5;
        hd hdVar6;
        hd hdVar7;
        int i39;
        int i40;
        int i41;
        int i42;
        hd hdVar8;
        nl nlVar4;
        ArrayList arrayList3;
        int iD;
        int iC;
        int i43;
        nl nlVar5;
        int iC2;
        nl nlVar6;
        int i44;
        int i45;
        xd xdVar2;
        int iU;
        boolean z3;
        int[] iArr6;
        xd xdVar3;
        int i46;
        int i47;
        xd[] xdVarArr5;
        int i48;
        int i49;
        int iCeil;
        int iCeil2;
        int i50;
        int i51;
        int i52;
        xd xdVar4;
        int iT2;
        boolean z4;
        xd[] xdVarArr6;
        Object obj;
        xd[] xdVarArr7;
        int i53;
        int i54;
        int iU2;
        int i55;
        int iT3;
        xd xdVar5;
        xd xdVar6;
        int i56;
        int i57;
        xd[] xdVarArr8;
        xd xdVar7;
        xd xdVar8;
        xd xdVar9;
        int i58;
        int i59;
        xd xdVar10;
        int iU3;
        int i60;
        nl nlVar7;
        int i61;
        int i62;
        ArrayList arrayList4;
        int i63;
        int i64;
        int i65;
        int i66;
        int i67;
        xd xdVar11;
        int iT4;
        boolean z5;
        xd[] xdVarArr9;
        int i68;
        int i69;
        int size2;
        int i70;
        int i71;
        int i72;
        boolean z6;
        int i73;
        hd hdVar9;
        hd hdVar10;
        hd hdVar11;
        hd hdVar12;
        int i74;
        int i75;
        int i76;
        nl nlVar8;
        ArrayList arrayList5;
        int iD2;
        int iC3;
        int i77;
        nl nlVar9;
        int iC4;
        int i78;
        int i79;
        int i80;
        int i81;
        xd xdVar12;
        int i82;
        int iU4;
        boolean z7;
        int i83;
        int i84;
        int i85;
        xd xdVar13;
        int i86;
        int i87;
        int i88;
        xd xdVar14;
        int mode = View.MeasureSpec.getMode(i);
        int size3 = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size4 = View.MeasureSpec.getSize(i2);
        boolean z8 = 0;
        if (olVar == null) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (olVar.r0 <= 0) {
            i3 = olVar.w0;
            i4 = olVar.x0;
            i5 = olVar.s0;
            i6 = olVar.t0;
            iArr = new int[2];
            i7 = (size3 - i3) - i4;
            i8 = olVar.V0;
            if (i8 == 1) {
                i7 = (size4 - i5) - i6;
            }
            if (i8 == 0) {
                if (olVar.D0 == -1) {
                    olVar.D0 = 0;
                }
                if (olVar.E0 == -1) {
                    olVar.E0 = 0;
                }
            } else {
                if (olVar.D0 == -1) {
                    olVar.D0 = 0;
                }
                if (olVar.E0 == -1) {
                    olVar.E0 = 0;
                }
            }
            xdVarArr = olVar.q0;
            i9 = 0;
            i10 = 0;
            while (true) {
                i11 = olVar.r0;
                if (i9 < i11) {
                    break;
                }
                if (olVar.q0[i9].g0 == 8) {
                    i10++;
                }
                i9++;
            }
            if (i10 > 0) {
                xdVarArr = new xd[i11 - i10];
                i88 = 0;
                i13 = 0;
                while (i88 < olVar.r0) {
                    xdVar14 = olVar.q0[i88];
                    int i89 = i7;
                    int[] iArr7 = iArr;
                    if (xdVar14.g0 != 8) {
                        xdVarArr[i13] = xdVar14;
                        i13++;
                    }
                    i88++;
                    i7 = i89;
                    iArr = iArr7;
                }
                i12 = i7;
                iArr2 = iArr;
            } else {
                i12 = i7;
                iArr2 = iArr;
                i13 = i11;
            }
            xdVarArr2 = xdVarArr;
            olVar.a1 = xdVarArr2;
            olVar.b1 = i13;
            i14 = olVar.T0;
            arrayList = olVar.W0;
            if (i14 != 0) {
                hdVar = olVar.J;
                hdVar2 = olVar.I;
                hdVar3 = olVar.K;
                hdVar4 = olVar.L;
                iArr4 = olVar.p0;
                if (i14 != 1) {
                    i22 = size4;
                    if (i14 != 2) {
                        i15 = i6;
                        i16 = i5;
                        i17 = i4;
                        i18 = i3;
                        i19 = mode;
                        i20 = size3;
                        i21 = mode2;
                        xdVarArr5 = xdVarArr2;
                        i48 = i12;
                        iArr3 = iArr2;
                        i49 = olVar.V0;
                        iCeil = olVar.U0;
                        if (i49 == 0) {
                            if (iCeil <= 0) {
                                i59 = 0;
                                iCeil2 = 0;
                                for (i58 = 0; i58 < i13; i58++) {
                                    if (i58 > 0) {
                                        i59 += olVar.P0;
                                    }
                                    xdVar10 = xdVarArr5[i58];
                                    if (xdVar10 != null) {
                                        iU3 = olVar.U(i48, xdVar10) + i59;
                                        if (iU3 > i48) {
                                            break;
                                        }
                                        iCeil2++;
                                        i59 = iU3;
                                    }
                                }
                            } else {
                                iCeil2 = iCeil;
                            }
                            iCeil = 0;
                        } else {
                            if (iCeil <= 0) {
                                i51 = 0;
                                i52 = 0;
                                for (i50 = 0; i50 < i13; i50++) {
                                    if (i50 > 0) {
                                        i51 += olVar.Q0;
                                    }
                                    xdVar4 = xdVarArr5[i50];
                                    if (xdVar4 != null) {
                                        iT2 = olVar.T(i48, xdVar4) + i51;
                                        if (iT2 > i48) {
                                            break;
                                        }
                                        i52++;
                                        i51 = iT2;
                                    }
                                }
                                iCeil = i52;
                            }
                            iCeil2 = 0;
                        }
                        if (olVar.Z0 == null) {
                            olVar.Z0 = new int[2];
                        }
                        z4 = (iCeil != 0 && i49 == 1) || (iCeil2 == 0 && i49 == 0);
                        while (!z4) {
                            if (i49 == 0) {
                                iCeil = (int) Math.ceil(i13 / iCeil2);
                            } else {
                                iCeil2 = (int) Math.ceil(i13 / iCeil);
                            }
                            xdVarArr6 = olVar.Y0;
                            if (xdVarArr6 != null || xdVarArr6.length < iCeil2) {
                                obj = null;
                                olVar.Y0 = new xd[iCeil2];
                            } else {
                                obj = null;
                                Arrays.fill(xdVarArr6, (Object) null);
                            }
                            xdVarArr7 = olVar.X0;
                            if (xdVarArr7 != null || xdVarArr7.length < iCeil) {
                                olVar.X0 = new xd[iCeil];
                            } else {
                                Arrays.fill(xdVarArr7, obj);
                            }
                            for (i53 = 0; i53 < iCeil2; i53++) {
                                i56 = 0;
                                while (i56 < iCeil) {
                                    i57 = (i56 * iCeil2) + i53;
                                    if (i49 == 1) {
                                        i57 = (i53 * iCeil) + i56;
                                    }
                                    xdVarArr8 = xdVarArr5;
                                    if (i57 < xdVarArr8.length && (xdVar7 = xdVarArr8[i57]) != null) {
                                        int iU5 = olVar.U(i48, xdVar7);
                                        xdVar8 = olVar.Y0[i53];
                                        if (xdVar8 != null || xdVar8.r() < iU5) {
                                            olVar.Y0[i53] = xdVar7;
                                        }
                                        int iT5 = olVar.T(i48, xdVar7);
                                        xdVar9 = olVar.X0[i56];
                                        if (xdVar9 != null || xdVar9.l() < iT5) {
                                            olVar.X0[i56] = xdVar7;
                                        }
                                    }
                                    i56++;
                                    xdVarArr5 = xdVarArr8;
                                }
                            }
                            xd[] xdVarArr10 = xdVarArr5;
                            iU2 = 0;
                            for (i54 = 0; i54 < iCeil2; i54++) {
                                xdVar6 = olVar.Y0[i54];
                                if (xdVar6 == null) {
                                    if (i54 > 0) {
                                        iU2 += olVar.P0;
                                    }
                                    iU2 = olVar.U(i48, xdVar6) + iU2;
                                }
                            }
                            iT3 = 0;
                            for (i55 = 0; i55 < iCeil; i55++) {
                                xdVar5 = olVar.X0[i55];
                                if (xdVar5 == null) {
                                    if (i55 > 0) {
                                        iT3 += olVar.Q0;
                                    }
                                    iT3 = olVar.T(i48, xdVar5) + iT3;
                                }
                            }
                            iArr3[0] = iU2;
                            iArr3[1] = iT3;
                            if (i49 == 0) {
                                if (iU2 > i48 || iCeil2 <= 1) {
                                    z4 = true;
                                } else {
                                    iCeil2--;
                                }
                            } else if (iT3 > i48 || iCeil <= 1) {
                                z4 = true;
                            } else {
                                iCeil--;
                            }
                            xdVarArr5 = xdVarArr10;
                        }
                        int[] iArr8 = olVar.Z0;
                        iArr8[0] = iCeil2;
                        iArr8[1] = iCeil;
                    } else if (i14 != 3) {
                        i15 = i6;
                        i16 = i5;
                        i17 = i4;
                        i18 = i3;
                        i19 = mode;
                        i20 = size3;
                        i21 = mode2;
                        iArr3 = iArr2;
                    } else {
                        i60 = olVar.V0;
                        if (i13 == 0) {
                            i15 = i6;
                            i16 = i5;
                            i17 = i4;
                            i18 = i3;
                            i19 = mode;
                            i20 = size3;
                            i21 = mode2;
                            iArr3 = iArr2;
                        } else {
                            arrayList.clear();
                            i61 = i12;
                            iArr3 = iArr2;
                            i15 = i6;
                            i16 = i5;
                            i62 = i4;
                            i18 = i3;
                            i21 = mode2;
                            arrayList4 = arrayList;
                            nlVar7 = new nl(olVar, i60, olVar.I, olVar.J, olVar.K, olVar.L, i61);
                            arrayList4.add(nlVar7);
                            if (i60 == 0) {
                                i78 = 0;
                                i64 = 0;
                                i79 = 0;
                                i80 = 0;
                                while (i80 < i13) {
                                    i81 = i78 + 1;
                                    xdVar12 = xdVarArr2[i80];
                                    i82 = i61;
                                    iU4 = olVar.U(i82, xdVar12);
                                    if (xdVar12.p0[0] == 3) {
                                        i64++;
                                    }
                                    int i90 = i64;
                                    z7 = (i79 != i82 || (olVar.P0 + i79) + iU4 > i82) && nlVar7.b != null;
                                    if ((!z7 || i80 <= 0 || (i87 = olVar.U0) <= 0 || i81 <= i87) && !z7) {
                                        i61 = i82;
                                        i83 = mode;
                                        i84 = size3;
                                        i85 = i62;
                                        xdVar13 = xdVar12;
                                        i86 = i80;
                                        if (i86 > 0) {
                                            i79 = olVar.P0 + iU4 + i79;
                                            i78 = i81;
                                        } else {
                                            i78 = i81;
                                            i79 = iU4;
                                        }
                                    } else {
                                        i61 = i82;
                                        i84 = size3;
                                        xdVar13 = xdVar12;
                                        i83 = mode;
                                        i85 = i62;
                                        i86 = i80;
                                        nl nlVar10 = new nl(olVar, i60, olVar.I, olVar.J, olVar.K, olVar.L, i61);
                                        nlVar10.n = i86;
                                        arrayList4.add(nlVar10);
                                        nlVar7 = nlVar10;
                                        i79 = iU4;
                                        i78 = 1;
                                    }
                                    nlVar7.a(xdVar13);
                                    i80 = i86 + 1;
                                    i64 = i90;
                                    size3 = i84;
                                    mode = i83;
                                    i62 = i85;
                                }
                                i19 = mode;
                                i20 = size3;
                                i17 = i62;
                            } else {
                                i19 = mode;
                                i20 = size3;
                                i17 = i62;
                                i63 = 0;
                                i64 = 0;
                                i65 = 0;
                                i66 = 0;
                                while (i66 < i13) {
                                    i67 = i63 + 1;
                                    xdVar11 = xdVarArr2[i66];
                                    int i91 = i61;
                                    iT4 = olVar.T(i91, xdVar11);
                                    if (xdVar11.p0[1] == 3) {
                                        i64++;
                                    }
                                    int i92 = i64;
                                    z5 = (i65 != i91 || (olVar.Q0 + i65) + iT4 > i91) && nlVar7.b != null;
                                    if ((!z5 || i66 <= 0 || (i68 = olVar.U0) <= 0 || i67 <= i68) && !z5) {
                                        xdVarArr9 = xdVarArr2;
                                        if (i66 > 0) {
                                            i65 = olVar.Q0 + iT4 + i65;
                                            i63 = i67;
                                        } else {
                                            i63 = i67;
                                            i65 = iT4;
                                        }
                                    } else {
                                        xdVarArr9 = xdVarArr2;
                                        nl nlVar11 = new nl(olVar, i60, olVar.I, olVar.J, olVar.K, olVar.L, i91);
                                        nlVar11.n = i66;
                                        arrayList4.add(nlVar11);
                                        nlVar7 = nlVar11;
                                        i65 = iT4;
                                        i63 = 1;
                                    }
                                    nlVar7.a(xdVar11);
                                    i66++;
                                    i64 = i92;
                                    xdVarArr2 = xdVarArr9;
                                    i61 = i91;
                                }
                            }
                            i69 = i61;
                            size2 = arrayList4.size();
                            int i93 = olVar.w0;
                            i70 = olVar.s0;
                            i71 = olVar.x0;
                            i72 = olVar.t0;
                            if (iArr4[0] != 2 || iArr4[1] == 2) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (i64 > 0 && z6) {
                                for (i77 = 0; i77 < size2; i77++) {
                                    nlVar9 = (nl) arrayList4.get(i77);
                                    if (i60 == 0) {
                                        iC4 = nlVar9.d();
                                    } else {
                                        iC4 = nlVar9.c();
                                    }
                                    nlVar9.e(i69 - iC4);
                                }
                            }
                            i73 = i93;
                            hdVar9 = hdVar;
                            hdVar10 = hdVar2;
                            hdVar11 = hdVar3;
                            hdVar12 = hdVar4;
                            i74 = 0;
                            i75 = 0;
                            i76 = 0;
                            while (i74 < size2) {
                                nlVar8 = (nl) arrayList4.get(i74);
                                if (i60 == 0) {
                                    if (i74 < size2 - 1) {
                                        hdVar12 = ((nl) arrayList4.get(i74 + 1)).b.J;
                                        i72 = 0;
                                    } else {
                                        i72 = olVar.t0;
                                        hdVar12 = hdVar4;
                                    }
                                    hd hdVar13 = nlVar8.b.L;
                                    nlVar8.f(i60, hdVar10, hdVar9, hdVar11, hdVar12, i73, i70, i71, i72, i69);
                                    int iMax = Math.max(i75, nlVar8.d());
                                    iC3 = nlVar8.c() + i76;
                                    if (i74 > 0) {
                                        iC3 += olVar.Q0;
                                    }
                                    size2 = size2;
                                    i75 = iMax;
                                    i76 = iC3;
                                    hdVar9 = hdVar13;
                                    arrayList4 = arrayList4;
                                    i70 = 0;
                                } else {
                                    arrayList5 = arrayList4;
                                    if (i74 < size2 - 1) {
                                        arrayList4 = arrayList5;
                                        hdVar11 = ((nl) arrayList4.get(i74 + 1)).b.I;
                                        i71 = 0;
                                    } else {
                                        arrayList4 = arrayList5;
                                        i71 = olVar.x0;
                                        hdVar11 = hdVar3;
                                    }
                                    hd hdVar14 = nlVar8.b.K;
                                    nlVar8.f(i60, hdVar10, hdVar9, hdVar11, hdVar12, i73, i70, i71, i72, i69);
                                    iD2 = nlVar8.d() + i75;
                                    int iMax2 = Math.max(i76, nlVar8.c());
                                    if (i74 > 0) {
                                        iD2 += olVar.P0;
                                    }
                                    i75 = iD2;
                                    hdVar10 = hdVar14;
                                    i76 = iMax2;
                                    i73 = 0;
                                }
                                i74++;
                                size2 = size2;
                            }
                            iArr3[0] = i75;
                            iArr3[1] = i76;
                        }
                    }
                } else {
                    i15 = i6;
                    i16 = i5;
                    i17 = i4;
                    i18 = i3;
                    i19 = mode;
                    i20 = size3;
                    i21 = mode2;
                    i22 = size4;
                    xdVarArr3 = xdVarArr2;
                    i29 = i12;
                    iArr3 = iArr2;
                    arrayList2 = arrayList;
                    i30 = olVar.V0;
                    if (i13 != 0) {
                        arrayList2.clear();
                        nlVar2 = new nl(olVar, i30, olVar.I, olVar.J, olVar.K, olVar.L, i29);
                        arrayList2.add(nlVar2);
                        if (i30 == 0) {
                            nlVar6 = nlVar2;
                            i33 = 0;
                            i44 = 0;
                            i45 = 0;
                            while (i45 < i13) {
                                xdVar2 = xdVarArr3[i45];
                                iU = olVar.U(i29, xdVar2);
                                if (xdVar2.p0[0] == 3) {
                                    i33++;
                                }
                                int i94 = i33;
                                z3 = (i44 != i29 || (olVar.P0 + i44) + iU > i29) && nlVar6.b != null;
                                if ((!z3 || i45 <= 0 || (i47 = olVar.U0) <= 0 || i45 % i47 != 0) && !z3) {
                                    iArr6 = iArr4;
                                    xdVar3 = xdVar2;
                                    i46 = i30;
                                    if (i45 > 0) {
                                        i44 = olVar.P0 + iU + i44;
                                    }
                                    nlVar6.a(xdVar3);
                                    i45++;
                                    i33 = i94;
                                    iArr4 = iArr6;
                                    i30 = i46;
                                } else {
                                    iArr6 = iArr4;
                                    xdVar3 = xdVar2;
                                    i46 = i30;
                                    nl nlVar12 = new nl(olVar, i30, olVar.I, olVar.J, olVar.K, olVar.L, i29);
                                    nlVar12.n = i45;
                                    arrayList2.add(nlVar12);
                                    nlVar6 = nlVar12;
                                }
                                i44 = iU;
                                nlVar6.a(xdVar3);
                                i45++;
                                i33 = i94;
                                iArr4 = iArr6;
                                i30 = i46;
                            }
                            iArr5 = iArr4;
                            i31 = i30;
                        } else {
                            iArr5 = iArr4;
                            i31 = i30;
                            nlVar3 = nlVar2;
                            i32 = 0;
                            i33 = 0;
                            i34 = 0;
                            while (i32 < i13) {
                                xdVar = xdVarArr3[i32];
                                iT = olVar.T(i29, xdVar);
                                if (xdVar.p0[1] == 3) {
                                    i33++;
                                }
                                int i95 = i33;
                                z = (i34 != i29 || (olVar.Q0 + i34) + iT > i29) && nlVar3.b != null;
                                if ((!z || i32 <= 0 || (i35 = olVar.U0) <= 0 || i32 % i35 != 0) && !z) {
                                    xdVarArr4 = xdVarArr3;
                                    if (i32 > 0) {
                                        i34 = olVar.Q0 + iT + i34;
                                    }
                                    nlVar3.a(xdVar);
                                    i32++;
                                    i33 = i95;
                                    xdVarArr3 = xdVarArr4;
                                } else {
                                    xdVarArr4 = xdVarArr3;
                                    nl nlVar13 = new nl(olVar, i31, olVar.I, olVar.J, olVar.K, olVar.L, i29);
                                    nlVar13.n = i32;
                                    arrayList2.add(nlVar13);
                                    nlVar3 = nlVar13;
                                }
                                i34 = iT;
                                nlVar3.a(xdVar);
                                i32++;
                                i33 = i95;
                                xdVarArr3 = xdVarArr4;
                            }
                        }
                        size = arrayList2.size();
                        int i96 = olVar.w0;
                        int i97 = olVar.s0;
                        i36 = olVar.x0;
                        i37 = olVar.t0;
                        if (iArr5[0] != 2 || iArr5[1] == 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i33 > 0 && z2) {
                            for (i43 = 0; i43 < size; i43++) {
                                nlVar5 = (nl) arrayList2.get(i43);
                                if (i31 == 0) {
                                    iC2 = nlVar5.d();
                                } else {
                                    iC2 = nlVar5.c();
                                }
                                nlVar5.e(i29 - iC2);
                            }
                        }
                        i38 = i97;
                        hdVar5 = hdVar2;
                        hdVar6 = hdVar3;
                        hdVar7 = hdVar4;
                        i39 = 0;
                        i40 = 0;
                        i41 = 0;
                        i42 = i96;
                        hdVar8 = hdVar;
                        while (i39 < size) {
                            nlVar4 = (nl) arrayList2.get(i39);
                            if (i31 == 0) {
                                if (i39 < size - 1) {
                                    hdVar7 = ((nl) arrayList2.get(i39 + 1)).b.J;
                                    i37 = 0;
                                } else {
                                    i37 = olVar.t0;
                                    hdVar7 = hdVar4;
                                }
                                hd hdVar15 = nlVar4.b.L;
                                nlVar4.f(i31, hdVar5, hdVar8, hdVar6, hdVar7, i42, i38, i36, i37, i29);
                                int iMax3 = Math.max(i40, nlVar4.d());
                                iC = nlVar4.c() + i41;
                                if (i39 > 0) {
                                    iC += olVar.Q0;
                                }
                                size = size;
                                i40 = iMax3;
                                i41 = iC;
                                hdVar8 = hdVar15;
                                arrayList2 = arrayList2;
                                i38 = 0;
                            } else {
                                arrayList3 = arrayList2;
                                if (i39 < size - 1) {
                                    arrayList2 = arrayList3;
                                    hdVar6 = ((nl) arrayList2.get(i39 + 1)).b.I;
                                    i36 = 0;
                                } else {
                                    arrayList2 = arrayList3;
                                    i36 = olVar.x0;
                                    hdVar6 = hdVar3;
                                }
                                hd hdVar16 = nlVar4.b.K;
                                nlVar4.f(i31, hdVar5, hdVar8, hdVar6, hdVar7, i42, i38, i36, i37, i29);
                                iD = nlVar4.d() + i40;
                                int iMax4 = Math.max(i41, nlVar4.c());
                                if (i39 > 0) {
                                    iD += olVar.P0;
                                }
                                i40 = iD;
                                i41 = iMax4;
                                i42 = 0;
                                hdVar5 = hdVar16;
                            }
                            i39++;
                            size = size;
                        }
                        iArr3[0] = i40;
                        iArr3[1] = i41;
                    }
                }
            } else {
                i15 = i6;
                i16 = i5;
                i17 = i4;
                i18 = i3;
                i19 = mode;
                i20 = size3;
                i21 = mode2;
                i22 = size4;
                i23 = i12;
                iArr3 = iArr2;
                i24 = olVar.V0;
                if (i13 == 0) {
                    if (arrayList.size() == 0) {
                        nlVar = new nl(olVar, i24, olVar.I, olVar.J, olVar.K, olVar.L, i23);
                        arrayList.add(nlVar);
                    } else {
                        nlVar = (nl) arrayList.get(0);
                        nlVar.c = 0;
                        nlVar.b = null;
                        nlVar.l = 0;
                        nlVar.m = 0;
                        nlVar.n = 0;
                        nlVar.o = 0;
                        nlVar.p = 0;
                        nlVar.f(i24, olVar.I, olVar.J, olVar.K, olVar.L, olVar.w0, olVar.s0, olVar.x0, olVar.t0, i23);
                    }
                    for (i25 = 0; i25 < i13; i25++) {
                        nlVar.a(xdVarArr2[i25]);
                    }
                    c = 0;
                    iArr3[0] = nlVar.d();
                    c2 = 1;
                    iArr3[1] = nlVar.c();
                }
                i26 = iArr3[c] + i18 + i17;
                i27 = iArr3[c2] + i16 + i15;
                i28 = i19;
                if (i28 == 1073741824) {
                    iMin = i20;
                } else if (i28 == Integer.MIN_VALUE) {
                    iMin = Math.min(i26, i20);
                } else if (i28 == 0) {
                    iMin = i26;
                } else {
                    iMin = 0;
                }
                if (i21 == 1073741824) {
                    iMin2 = i22;
                } else if (i21 == -2147483648) {
                    iMin2 = Math.min(i27, i22);
                } else if (i21 == 0) {
                    iMin2 = i27;
                } else {
                    iMin2 = 0;
                }
                olVar.z0 = iMin;
                olVar.A0 = iMin2;
                olVar.P(iMin);
                olVar.M(iMin2);
                if (olVar.r0 > 0) {
                    z8 = c2;
                } else {
                    z8 = 0;
                }
            }
            c = 0;
            c2 = 1;
            i26 = iArr3[c] + i18 + i17;
            i27 = iArr3[c2] + i16 + i15;
            i28 = i19;
            if (i28 == 1073741824) {
                iMin = i20;
            } else if (i28 == Integer.MIN_VALUE) {
                iMin = Math.min(i26, i20);
            } else if (i28 == 0) {
                iMin = i26;
            } else {
                iMin = 0;
            }
            if (i21 == 1073741824) {
                iMin2 = i22;
            } else if (i21 == -2147483648) {
                iMin2 = Math.min(i27, i22);
            } else if (i21 == 0) {
                iMin2 = i27;
            } else {
                iMin2 = 0;
            }
            olVar.z0 = iMin;
            olVar.A0 = iMin2;
            olVar.P(iMin);
            olVar.M(iMin2);
            if (olVar.r0 > 0) {
                z8 = c2;
            } else {
                z8 = 0;
            }
        } else {
            xd xdVar15 = olVar.T;
            md mdVar = xdVar15 != null ? ((yd) xdVar15).u0 : null;
            if (mdVar == null) {
                olVar.z0 = 0;
                olVar.A0 = 0;
            } else {
                for (int i98 = 0; i98 < olVar.r0; i98++) {
                    xd xdVar16 = olVar.q0[i98];
                    if (xdVar16 != null && !(xdVar16 instanceof rp)) {
                        int iK = xdVar16.k(0);
                        int iK2 = xdVar16.k(1);
                        if (iK != 3 || xdVar16.r == 1 || iK2 != 3 || xdVar16.s == 1) {
                            if (iK == 3) {
                                iK = 2;
                            }
                            if (iK2 == 3) {
                                iK2 = 2;
                            }
                            n8 n8Var = olVar.B0;
                            n8Var.a = iK;
                            n8Var.b = iK2;
                            n8Var.c = xdVar16.r();
                            olVar.B0.d = xdVar16.l();
                            mdVar.b(xdVar16, olVar.B0);
                            xdVar16.P(olVar.B0.e);
                            xdVar16.M(olVar.B0.f);
                            xdVar16.J(olVar.B0.g);
                        }
                    }
                }
                i3 = olVar.w0;
                i4 = olVar.x0;
                i5 = olVar.s0;
                i6 = olVar.t0;
                iArr = new int[2];
                i7 = (size3 - i3) - i4;
                i8 = olVar.V0;
                if (i8 == 1) {
                    i7 = (size4 - i5) - i6;
                }
                if (i8 == 0) {
                    if (olVar.D0 == -1) {
                        olVar.D0 = 0;
                    }
                    if (olVar.E0 == -1) {
                        olVar.E0 = 0;
                    }
                } else {
                    if (olVar.D0 == -1) {
                        olVar.D0 = 0;
                    }
                    if (olVar.E0 == -1) {
                        olVar.E0 = 0;
                    }
                }
                xdVarArr = olVar.q0;
                i9 = 0;
                i10 = 0;
                while (true) {
                    i11 = olVar.r0;
                    if (i9 < i11) {
                        break;
                        break;
                    } else {
                        if (olVar.q0[i9].g0 == 8) {
                            i10++;
                        }
                        i9++;
                    }
                }
                if (i10 > 0) {
                    xdVarArr = new xd[i11 - i10];
                    i88 = 0;
                    i13 = 0;
                    while (i88 < olVar.r0) {
                        xdVar14 = olVar.q0[i88];
                        int i810 = i7;
                        int[] iArr9 = iArr;
                        if (xdVar14.g0 != 8) {
                            xdVarArr[i13] = xdVar14;
                            i13++;
                        }
                        i88++;
                        i7 = i810;
                        iArr = iArr9;
                    }
                    i12 = i7;
                    iArr2 = iArr;
                } else {
                    i12 = i7;
                    iArr2 = iArr;
                    i13 = i11;
                }
                xdVarArr2 = xdVarArr;
                olVar.a1 = xdVarArr2;
                olVar.b1 = i13;
                i14 = olVar.T0;
                arrayList = olVar.W0;
                if (i14 != 0) {
                    hdVar = olVar.J;
                    hdVar2 = olVar.I;
                    hdVar3 = olVar.K;
                    hdVar4 = olVar.L;
                    iArr4 = olVar.p0;
                    if (i14 != 1) {
                        i22 = size4;
                        if (i14 != 2) {
                            i15 = i6;
                            i16 = i5;
                            i17 = i4;
                            i18 = i3;
                            i19 = mode;
                            i20 = size3;
                            i21 = mode2;
                            xdVarArr5 = xdVarArr2;
                            i48 = i12;
                            iArr3 = iArr2;
                            i49 = olVar.V0;
                            iCeil = olVar.U0;
                            if (i49 == 0) {
                                if (iCeil <= 0) {
                                    i59 = 0;
                                    iCeil2 = 0;
                                    while (i58 < i13) {
                                        if (i58 > 0) {
                                            i59 += olVar.P0;
                                        }
                                        xdVar10 = xdVarArr5[i58];
                                        if (xdVar10 != null) {
                                            iU3 = olVar.U(i48, xdVar10) + i59;
                                            if (iU3 > i48) {
                                                break;
                                                break;
                                            } else {
                                                iCeil2++;
                                                i59 = iU3;
                                            }
                                        }
                                    }
                                } else {
                                    iCeil2 = iCeil;
                                }
                                iCeil = 0;
                            } else {
                                if (iCeil <= 0) {
                                    i51 = 0;
                                    i52 = 0;
                                    while (i50 < i13) {
                                        if (i50 > 0) {
                                            i51 += olVar.Q0;
                                        }
                                        xdVar4 = xdVarArr5[i50];
                                        if (xdVar4 != null) {
                                            iT2 = olVar.T(i48, xdVar4) + i51;
                                            if (iT2 > i48) {
                                                break;
                                                break;
                                            } else {
                                                i52++;
                                                i51 = iT2;
                                            }
                                        }
                                    }
                                    iCeil = i52;
                                }
                                iCeil2 = 0;
                            }
                            if (olVar.Z0 == null) {
                                olVar.Z0 = new int[2];
                            }
                            if (iCeil != 0) {
                            }
                            while (!z4) {
                                if (i49 == 0) {
                                    iCeil = (int) Math.ceil(i13 / iCeil2);
                                } else {
                                    iCeil2 = (int) Math.ceil(i13 / iCeil);
                                }
                                xdVarArr6 = olVar.Y0;
                                if (xdVarArr6 != null) {
                                    obj = null;
                                    olVar.Y0 = new xd[iCeil2];
                                } else {
                                    obj = null;
                                    olVar.Y0 = new xd[iCeil2];
                                }
                                xdVarArr7 = olVar.X0;
                                if (xdVarArr7 != null) {
                                    olVar.X0 = new xd[iCeil];
                                } else {
                                    olVar.X0 = new xd[iCeil];
                                }
                                while (i53 < iCeil2) {
                                    i56 = 0;
                                    while (i56 < iCeil) {
                                        i57 = (i56 * iCeil2) + i53;
                                        if (i49 == 1) {
                                            i57 = (i53 * iCeil) + i56;
                                        }
                                        xdVarArr8 = xdVarArr5;
                                        if (i57 < xdVarArr8.length) {
                                            int iU6 = olVar.U(i48, xdVar7);
                                            xdVar8 = olVar.Y0[i53];
                                            if (xdVar8 != null) {
                                                olVar.Y0[i53] = xdVar7;
                                            } else {
                                                olVar.Y0[i53] = xdVar7;
                                            }
                                            int iT6 = olVar.T(i48, xdVar7);
                                            xdVar9 = olVar.X0[i56];
                                            if (xdVar9 != null) {
                                                olVar.X0[i56] = xdVar7;
                                            } else {
                                                olVar.X0[i56] = xdVar7;
                                            }
                                        }
                                        i56++;
                                        xdVarArr5 = xdVarArr8;
                                    }
                                }
                                xd[] xdVarArr11 = xdVarArr5;
                                iU2 = 0;
                                while (i54 < iCeil2) {
                                    xdVar6 = olVar.Y0[i54];
                                    if (xdVar6 == null) {
                                        if (i54 > 0) {
                                            iU2 += olVar.P0;
                                        }
                                        iU2 = olVar.U(i48, xdVar6) + iU2;
                                    }
                                }
                                iT3 = 0;
                                while (i55 < iCeil) {
                                    xdVar5 = olVar.X0[i55];
                                    if (xdVar5 == null) {
                                        if (i55 > 0) {
                                            iT3 += olVar.Q0;
                                        }
                                        iT3 = olVar.T(i48, xdVar5) + iT3;
                                    }
                                }
                                iArr3[0] = iU2;
                                iArr3[1] = iT3;
                                if (i49 == 0) {
                                    if (iU2 > i48) {
                                        z4 = true;
                                    } else {
                                        z4 = true;
                                    }
                                } else if (iT3 > i48) {
                                    z4 = true;
                                } else {
                                    z4 = true;
                                }
                                xdVarArr5 = xdVarArr11;
                            }
                            int[] iArr10 = olVar.Z0;
                            iArr10[0] = iCeil2;
                            iArr10[1] = iCeil;
                        } else if (i14 != 3) {
                            i15 = i6;
                            i16 = i5;
                            i17 = i4;
                            i18 = i3;
                            i19 = mode;
                            i20 = size3;
                            i21 = mode2;
                            iArr3 = iArr2;
                        } else {
                            i60 = olVar.V0;
                            if (i13 == 0) {
                                i15 = i6;
                                i16 = i5;
                                i17 = i4;
                                i18 = i3;
                                i19 = mode;
                                i20 = size3;
                                i21 = mode2;
                                iArr3 = iArr2;
                            } else {
                                arrayList.clear();
                                i61 = i12;
                                iArr3 = iArr2;
                                i15 = i6;
                                i16 = i5;
                                i62 = i4;
                                i18 = i3;
                                i21 = mode2;
                                arrayList4 = arrayList;
                                nlVar7 = new nl(olVar, i60, olVar.I, olVar.J, olVar.K, olVar.L, i61);
                                arrayList4.add(nlVar7);
                                if (i60 == 0) {
                                    i78 = 0;
                                    i64 = 0;
                                    i79 = 0;
                                    i80 = 0;
                                    while (i80 < i13) {
                                        i81 = i78 + 1;
                                        xdVar12 = xdVarArr2[i80];
                                        i82 = i61;
                                        iU4 = olVar.U(i82, xdVar12);
                                        if (xdVar12.p0[0] == 3) {
                                            i64++;
                                        }
                                        int i99 = i64;
                                        if (i79 != i82) {
                                        }
                                        if (z7) {
                                            i61 = i82;
                                            i83 = mode;
                                            i84 = size3;
                                            i85 = i62;
                                            xdVar13 = xdVar12;
                                            i86 = i80;
                                            if (i86 > 0) {
                                                i79 = olVar.P0 + iU4 + i79;
                                                i78 = i81;
                                            } else {
                                                i78 = i81;
                                                i79 = iU4;
                                            }
                                        } else {
                                            i61 = i82;
                                            i83 = mode;
                                            i84 = size3;
                                            i85 = i62;
                                            xdVar13 = xdVar12;
                                            i86 = i80;
                                            if (i86 > 0) {
                                                i79 = olVar.P0 + iU4 + i79;
                                                i78 = i81;
                                            } else {
                                                i78 = i81;
                                                i79 = iU4;
                                            }
                                        }
                                        nlVar7.a(xdVar13);
                                        i80 = i86 + 1;
                                        i64 = i99;
                                        size3 = i84;
                                        mode = i83;
                                        i62 = i85;
                                    }
                                    i19 = mode;
                                    i20 = size3;
                                    i17 = i62;
                                } else {
                                    i19 = mode;
                                    i20 = size3;
                                    i17 = i62;
                                    i63 = 0;
                                    i64 = 0;
                                    i65 = 0;
                                    i66 = 0;
                                    while (i66 < i13) {
                                        i67 = i63 + 1;
                                        xdVar11 = xdVarArr2[i66];
                                        int i910 = i61;
                                        iT4 = olVar.T(i910, xdVar11);
                                        if (xdVar11.p0[1] == 3) {
                                            i64++;
                                        }
                                        int i911 = i64;
                                        if (i65 != i910) {
                                        }
                                        if (z5) {
                                            xdVarArr9 = xdVarArr2;
                                            if (i66 > 0) {
                                                i65 = olVar.Q0 + iT4 + i65;
                                                i63 = i67;
                                            } else {
                                                i63 = i67;
                                                i65 = iT4;
                                            }
                                        } else {
                                            xdVarArr9 = xdVarArr2;
                                            if (i66 > 0) {
                                                i65 = olVar.Q0 + iT4 + i65;
                                                i63 = i67;
                                            } else {
                                                i63 = i67;
                                                i65 = iT4;
                                            }
                                        }
                                        nlVar7.a(xdVar11);
                                        i66++;
                                        i64 = i911;
                                        xdVarArr2 = xdVarArr9;
                                        i61 = i910;
                                    }
                                }
                                i69 = i61;
                                size2 = arrayList4.size();
                                int i912 = olVar.w0;
                                i70 = olVar.s0;
                                i71 = olVar.x0;
                                i72 = olVar.t0;
                                if (iArr4[0] != 2) {
                                    z6 = true;
                                } else {
                                    z6 = true;
                                }
                                if (i64 > 0) {
                                    while (i77 < size2) {
                                        nlVar9 = (nl) arrayList4.get(i77);
                                        if (i60 == 0) {
                                            iC4 = nlVar9.d();
                                        } else {
                                            iC4 = nlVar9.c();
                                        }
                                        nlVar9.e(i69 - iC4);
                                    }
                                }
                                i73 = i912;
                                hdVar9 = hdVar;
                                hdVar10 = hdVar2;
                                hdVar11 = hdVar3;
                                hdVar12 = hdVar4;
                                i74 = 0;
                                i75 = 0;
                                i76 = 0;
                                while (i74 < size2) {
                                    nlVar8 = (nl) arrayList4.get(i74);
                                    if (i60 == 0) {
                                        if (i74 < size2 - 1) {
                                            hdVar12 = ((nl) arrayList4.get(i74 + 1)).b.J;
                                            i72 = 0;
                                        } else {
                                            i72 = olVar.t0;
                                            hdVar12 = hdVar4;
                                        }
                                        hd hdVar17 = nlVar8.b.L;
                                        nlVar8.f(i60, hdVar10, hdVar9, hdVar11, hdVar12, i73, i70, i71, i72, i69);
                                        int iMax5 = Math.max(i75, nlVar8.d());
                                        iC3 = nlVar8.c() + i76;
                                        if (i74 > 0) {
                                            iC3 += olVar.Q0;
                                        }
                                        size2 = size2;
                                        i75 = iMax5;
                                        i76 = iC3;
                                        hdVar9 = hdVar17;
                                        arrayList4 = arrayList4;
                                        i70 = 0;
                                    } else {
                                        arrayList5 = arrayList4;
                                        if (i74 < size2 - 1) {
                                            arrayList4 = arrayList5;
                                            hdVar11 = ((nl) arrayList4.get(i74 + 1)).b.I;
                                            i71 = 0;
                                        } else {
                                            arrayList4 = arrayList5;
                                            i71 = olVar.x0;
                                            hdVar11 = hdVar3;
                                        }
                                        hd hdVar18 = nlVar8.b.K;
                                        nlVar8.f(i60, hdVar10, hdVar9, hdVar11, hdVar12, i73, i70, i71, i72, i69);
                                        iD2 = nlVar8.d() + i75;
                                        int iMax6 = Math.max(i76, nlVar8.c());
                                        if (i74 > 0) {
                                            iD2 += olVar.P0;
                                        }
                                        i75 = iD2;
                                        hdVar10 = hdVar18;
                                        i76 = iMax6;
                                        i73 = 0;
                                    }
                                    i74++;
                                    size2 = size2;
                                }
                                iArr3[0] = i75;
                                iArr3[1] = i76;
                            }
                        }
                    } else {
                        i15 = i6;
                        i16 = i5;
                        i17 = i4;
                        i18 = i3;
                        i19 = mode;
                        i20 = size3;
                        i21 = mode2;
                        i22 = size4;
                        xdVarArr3 = xdVarArr2;
                        i29 = i12;
                        iArr3 = iArr2;
                        arrayList2 = arrayList;
                        i30 = olVar.V0;
                        if (i13 != 0) {
                            arrayList2.clear();
                            nlVar2 = new nl(olVar, i30, olVar.I, olVar.J, olVar.K, olVar.L, i29);
                            arrayList2.add(nlVar2);
                            if (i30 == 0) {
                                nlVar6 = nlVar2;
                                i33 = 0;
                                i44 = 0;
                                i45 = 0;
                                while (i45 < i13) {
                                    xdVar2 = xdVarArr3[i45];
                                    iU = olVar.U(i29, xdVar2);
                                    if (xdVar2.p0[0] == 3) {
                                        i33++;
                                    }
                                    int i913 = i33;
                                    if (i44 != i29) {
                                    }
                                    if (z3) {
                                        iArr6 = iArr4;
                                        xdVar3 = xdVar2;
                                        i46 = i30;
                                        if (i45 > 0) {
                                            i44 = olVar.P0 + iU + i44;
                                        } else {
                                            i44 = iU;
                                        }
                                    } else {
                                        iArr6 = iArr4;
                                        xdVar3 = xdVar2;
                                        i46 = i30;
                                        if (i45 > 0) {
                                            i44 = olVar.P0 + iU + i44;
                                        } else {
                                            i44 = iU;
                                        }
                                    }
                                    nlVar6.a(xdVar3);
                                    i45++;
                                    i33 = i913;
                                    iArr4 = iArr6;
                                    i30 = i46;
                                }
                                iArr5 = iArr4;
                                i31 = i30;
                            } else {
                                iArr5 = iArr4;
                                i31 = i30;
                                nlVar3 = nlVar2;
                                i32 = 0;
                                i33 = 0;
                                i34 = 0;
                                while (i32 < i13) {
                                    xdVar = xdVarArr3[i32];
                                    iT = olVar.T(i29, xdVar);
                                    if (xdVar.p0[1] == 3) {
                                        i33++;
                                    }
                                    int i914 = i33;
                                    if (i34 != i29) {
                                    }
                                    if (z) {
                                        xdVarArr4 = xdVarArr3;
                                        if (i32 > 0) {
                                            i34 = olVar.Q0 + iT + i34;
                                        } else {
                                            i34 = iT;
                                        }
                                    } else {
                                        xdVarArr4 = xdVarArr3;
                                        if (i32 > 0) {
                                            i34 = olVar.Q0 + iT + i34;
                                        } else {
                                            i34 = iT;
                                        }
                                    }
                                    nlVar3.a(xdVar);
                                    i32++;
                                    i33 = i914;
                                    xdVarArr3 = xdVarArr4;
                                }
                            }
                            size = arrayList2.size();
                            int i915 = olVar.w0;
                            int i916 = olVar.s0;
                            i36 = olVar.x0;
                            i37 = olVar.t0;
                            if (iArr5[0] != 2) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            if (i33 > 0) {
                                while (i43 < size) {
                                    nlVar5 = (nl) arrayList2.get(i43);
                                    if (i31 == 0) {
                                        iC2 = nlVar5.d();
                                    } else {
                                        iC2 = nlVar5.c();
                                    }
                                    nlVar5.e(i29 - iC2);
                                }
                            }
                            i38 = i916;
                            hdVar5 = hdVar2;
                            hdVar6 = hdVar3;
                            hdVar7 = hdVar4;
                            i39 = 0;
                            i40 = 0;
                            i41 = 0;
                            i42 = i915;
                            hdVar8 = hdVar;
                            while (i39 < size) {
                                nlVar4 = (nl) arrayList2.get(i39);
                                if (i31 == 0) {
                                    if (i39 < size - 1) {
                                        hdVar7 = ((nl) arrayList2.get(i39 + 1)).b.J;
                                        i37 = 0;
                                    } else {
                                        i37 = olVar.t0;
                                        hdVar7 = hdVar4;
                                    }
                                    hd hdVar19 = nlVar4.b.L;
                                    nlVar4.f(i31, hdVar5, hdVar8, hdVar6, hdVar7, i42, i38, i36, i37, i29);
                                    int iMax7 = Math.max(i40, nlVar4.d());
                                    iC = nlVar4.c() + i41;
                                    if (i39 > 0) {
                                        iC += olVar.Q0;
                                    }
                                    size = size;
                                    i40 = iMax7;
                                    i41 = iC;
                                    hdVar8 = hdVar19;
                                    arrayList2 = arrayList2;
                                    i38 = 0;
                                } else {
                                    arrayList3 = arrayList2;
                                    if (i39 < size - 1) {
                                        arrayList2 = arrayList3;
                                        hdVar6 = ((nl) arrayList2.get(i39 + 1)).b.I;
                                        i36 = 0;
                                    } else {
                                        arrayList2 = arrayList3;
                                        i36 = olVar.x0;
                                        hdVar6 = hdVar3;
                                    }
                                    hd hdVar110 = nlVar4.b.K;
                                    nlVar4.f(i31, hdVar5, hdVar8, hdVar6, hdVar7, i42, i38, i36, i37, i29);
                                    iD = nlVar4.d() + i40;
                                    int iMax8 = Math.max(i41, nlVar4.c());
                                    if (i39 > 0) {
                                        iD += olVar.P0;
                                    }
                                    i40 = iD;
                                    i41 = iMax8;
                                    i42 = 0;
                                    hdVar5 = hdVar110;
                                }
                                i39++;
                                size = size;
                            }
                            iArr3[0] = i40;
                            iArr3[1] = i41;
                        }
                    }
                } else {
                    i15 = i6;
                    i16 = i5;
                    i17 = i4;
                    i18 = i3;
                    i19 = mode;
                    i20 = size3;
                    i21 = mode2;
                    i22 = size4;
                    i23 = i12;
                    iArr3 = iArr2;
                    i24 = olVar.V0;
                    if (i13 == 0) {
                        if (arrayList.size() == 0) {
                            nlVar = new nl(olVar, i24, olVar.I, olVar.J, olVar.K, olVar.L, i23);
                            arrayList.add(nlVar);
                        } else {
                            nlVar = (nl) arrayList.get(0);
                            nlVar.c = 0;
                            nlVar.b = null;
                            nlVar.l = 0;
                            nlVar.m = 0;
                            nlVar.n = 0;
                            nlVar.o = 0;
                            nlVar.p = 0;
                            nlVar.f(i24, olVar.I, olVar.J, olVar.K, olVar.L, olVar.w0, olVar.s0, olVar.x0, olVar.t0, i23);
                        }
                        while (i25 < i13) {
                            nlVar.a(xdVarArr2[i25]);
                        }
                        c = 0;
                        iArr3[0] = nlVar.d();
                        c2 = 1;
                        iArr3[1] = nlVar.c();
                    }
                    i26 = iArr3[c] + i18 + i17;
                    i27 = iArr3[c2] + i16 + i15;
                    i28 = i19;
                    if (i28 == 1073741824) {
                        iMin = i20;
                    } else if (i28 == Integer.MIN_VALUE) {
                        iMin = Math.min(i26, i20);
                    } else if (i28 == 0) {
                        iMin = i26;
                    } else {
                        iMin = 0;
                    }
                    if (i21 == 1073741824) {
                        iMin2 = i22;
                    } else if (i21 == -2147483648) {
                        iMin2 = Math.min(i27, i22);
                    } else if (i21 == 0) {
                        iMin2 = i27;
                    } else {
                        iMin2 = 0;
                    }
                    olVar.z0 = iMin;
                    olVar.A0 = iMin2;
                    olVar.P(iMin);
                    olVar.M(iMin2);
                    if (olVar.r0 > 0) {
                        z8 = c2;
                    } else {
                        z8 = 0;
                    }
                }
                c = 0;
                c2 = 1;
                i26 = iArr3[c] + i18 + i17;
                i27 = iArr3[c2] + i16 + i15;
                i28 = i19;
                if (i28 == 1073741824) {
                    iMin = i20;
                } else if (i28 == Integer.MIN_VALUE) {
                    iMin = Math.min(i26, i20);
                } else if (i28 == 0) {
                    iMin = i26;
                } else {
                    iMin = 0;
                }
                if (i21 == 1073741824) {
                    iMin2 = i22;
                } else if (i21 == -2147483648) {
                    iMin2 = Math.min(i27, i22);
                } else if (i21 == 0) {
                    iMin2 = i27;
                } else {
                    iMin2 = 0;
                }
                olVar.z0 = iMin;
                olVar.A0 = iMin2;
                olVar.P(iMin);
                olVar.M(iMin2);
                if (olVar.r0 > 0) {
                    z8 = c2;
                } else {
                    z8 = 0;
                }
            }
        }
        olVar.y0 = z8;
        setMeasuredDimension(olVar.z0, olVar.A0);
    }

    @Override // x.jd, android.view.View
    public final void onMeasure(int i, int i2) {
        j(this.o, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.o.L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.o.F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.o.M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.o.G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.o.R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.o.J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.o.P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.o.D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.o.N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.o.H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.o.O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.o.I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.o.U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.o.V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        ol olVar = this.o;
        olVar.s0 = i;
        olVar.t0 = i;
        olVar.u0 = i;
        olVar.v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.o.t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.o.w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.o.x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.o.s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.o.S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.o.K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.o.Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.o.E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.o.T0 = i;
        requestLayout();
    }
}
