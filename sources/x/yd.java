package x;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class yd extends kr0 {
    public int A0;
    public ua[] B0;
    public ua[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final n8 L0;
    public final z1 r0;
    public final pg s0;
    public int t0;
    public md u0;
    public boolean v0;
    public final st w0;
    public int x0;
    public int y0;
    public int z0;

    public yd() {
        this.q0 = new ArrayList();
        this.r0 = new z1(this);
        pg pgVar = new pg();
        pgVar.b = true;
        pgVar.c = true;
        pgVar.e = new ArrayList();
        new ArrayList();
        pgVar.f = null;
        pgVar.g = new n8();
        pgVar.h = new ArrayList();
        pgVar.a = this;
        pgVar.d = this;
        this.s0 = pgVar;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new st();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new ua[4];
        this.C0 = new ua[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new n8();
    }

    public static void W(xd xdVar, md mdVar, n8 n8Var) {
        int i;
        int i2;
        if (mdVar == null) {
            return;
        }
        if (xdVar.g0 == 8 || (xdVar instanceof rp) || (xdVar instanceof f8)) {
            n8Var.e = 0;
            n8Var.f = 0;
            return;
        }
        int[] iArr = xdVar.p0;
        n8Var.a = iArr[0];
        n8Var.b = iArr[1];
        n8Var.c = xdVar.r();
        n8Var.d = xdVar.l();
        n8Var.i = false;
        n8Var.j = 0;
        boolean z = n8Var.a == 3;
        boolean z2 = n8Var.b == 3;
        boolean z3 = z && xdVar.W > 0.0f;
        boolean z4 = z2 && xdVar.W > 0.0f;
        if (z && xdVar.u(0) && xdVar.r == 0 && !z3) {
            n8Var.a = 2;
            if (z2 && xdVar.s == 0) {
                n8Var.a = 1;
            }
            z = false;
        }
        if (z2 && xdVar.u(1) && xdVar.s == 0 && !z4) {
            n8Var.b = 2;
            if (z && xdVar.r == 0) {
                n8Var.b = 1;
            }
            z2 = false;
        }
        if (xdVar.B()) {
            n8Var.a = 1;
            z = false;
        }
        if (xdVar.C()) {
            n8Var.b = 1;
            z2 = false;
        }
        int[] iArr2 = xdVar.t;
        if (z3) {
            if (iArr2[0] == 4) {
                n8Var.a = 1;
            } else if (!z2) {
                if (n8Var.b == 1) {
                    i2 = n8Var.d;
                } else {
                    n8Var.a = 2;
                    mdVar.b(xdVar, n8Var);
                    i2 = n8Var.f;
                }
                n8Var.a = 1;
                n8Var.c = (int) (xdVar.W * i2);
            }
        }
        if (z4) {
            if (iArr2[1] == 4) {
                n8Var.b = 1;
            } else if (!z) {
                if (n8Var.a == 1) {
                    i = n8Var.c;
                } else {
                    n8Var.b = 2;
                    mdVar.b(xdVar, n8Var);
                    i = n8Var.e;
                }
                n8Var.b = 1;
                n8Var.d = xdVar.X == -1 ? (int) (i / xdVar.W) : (int) (xdVar.W * i);
            }
        }
        mdVar.b(xdVar, n8Var);
        xdVar.P(n8Var.e);
        xdVar.M(n8Var.f);
        xdVar.E = n8Var.h;
        xdVar.J(n8Var.g);
        n8Var.j = 0;
    }

    @Override // x.kr0, x.xd
    public final void D() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        super.D();
    }

    @Override // x.xd
    public final void Q(boolean z, boolean z2) {
        super.Q(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((xd) this.q0.get(i)).Q(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:349:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:352:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:360:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:361:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:367:0x0610  */
    /* JADX WARN: Code duplicated, block: B:373:0x0629  */
    /* JADX WARN: Code duplicated, block: B:376:0x062f  */
    /* JADX WARN: Code duplicated, block: B:378:0x0637 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:380:0x0640  */
    /* JADX WARN: Code duplicated, block: B:381:0x0645  */
    /* JADX WARN: Code duplicated, block: B:386:0x0653  */
    /* JADX WARN: Code duplicated, block: B:390:0x065e  */
    /* JADX WARN: Code duplicated, block: B:393:0x0669 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:395:0x066f  */
    /* JADX WARN: Code duplicated, block: B:398:0x0677  */
    /* JADX WARN: Code duplicated, block: B:402:0x067e  */
    /* JADX WARN: Code duplicated, block: B:405:0x0688  */
    /* JADX WARN: Code duplicated, block: B:407:0x0694  */
    /* JADX WARN: Code duplicated, block: B:411:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:414:0x06b6 A[Catch: Exception -> 0x06c4, LOOP:12: B:413:0x06b4->B:414:0x06b6, LOOP_END, TryCatch #7 {Exception -> 0x06c4, blocks: (B:412:0x06a8, B:414:0x06b6, B:418:0x06cb), top: B:556:0x06a8 }] */
    /* JADX WARN: Code duplicated, block: B:423:0x06d8 A[Catch: Exception -> 0x0703, TRY_LEAVE, TryCatch #9 {Exception -> 0x0703, blocks: (B:421:0x06d2, B:423:0x06d8), top: B:560:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:435:0x0707  */
    /* JADX WARN: Code duplicated, block: B:438:0x070d A[Catch: Exception -> 0x06f9, TRY_ENTER, TryCatch #3 {Exception -> 0x06f9, blocks: (B:427:0x06f2, B:438:0x070d, B:440:0x0713, B:443:0x0733, B:445:0x0739, B:449:0x0751), top: B:548:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:443:0x0733 A[Catch: Exception -> 0x06f9, TRY_ENTER, TryCatch #3 {Exception -> 0x06f9, blocks: (B:427:0x06f2, B:438:0x070d, B:440:0x0713, B:443:0x0733, B:445:0x0739, B:449:0x0751), top: B:548:0x06f2 }] */
    /* JADX WARN: Code duplicated, block: B:455:0x0760 A[Catch: Exception -> 0x078b, TryCatch #1 {Exception -> 0x078b, blocks: (B:436:0x0709, B:441:0x072f, B:453:0x075c, B:455:0x0760, B:457:0x0766), top: B:544:0x0709 }] */
    /* JADX WARN: Code duplicated, block: B:471:0x078f  */
    /* JADX WARN: Code duplicated, block: B:473:0x0794 A[PHI: r21 r22 r24
  0x0794: PHI (r21v4 ??) = (r21v32 ??), (r21v33 ??) binds: [B:477:0x07b1, B:472:0x0791] A[DONT_GENERATE, DONT_INLINE]
  0x0794: PHI (r22v3 x.hd) = (r22v5 x.hd), (r22v11 x.hd) binds: [B:477:0x07b1, B:472:0x0791] A[DONT_GENERATE, DONT_INLINE]
  0x0794: PHI (r24v3 x.hd) = (r24v5 x.hd), (r24v12 x.hd) binds: [B:477:0x07b1, B:472:0x0791] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:481:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:483:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:485:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:488:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:490:0x07f4 A[LOOP:13: B:489:0x07f2->B:490:0x07f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:494:0x0807 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:509:0x086d  */
    /* JADX WARN: Code duplicated, block: B:512:0x087f  */
    /* JADX WARN: Code duplicated, block: B:513:0x088a  */
    /* JADX WARN: Code duplicated, block: B:516:0x089d  */
    /* JADX WARN: Code duplicated, block: B:517:0x08a5  */
    /* JADX WARN: Code duplicated, block: B:519:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:521:0x08af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:524:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:527:0x08c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:532:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:534:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:535:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:539:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:560:0x06d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:608:0x0699 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v102 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v90, types: [int] */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v16 */
    /* JADX WARN: Type inference failed for: r21v17 */
    /* JADX WARN: Type inference failed for: r21v18 */
    /* JADX WARN: Type inference failed for: r21v19 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v20 */
    /* JADX WARN: Type inference failed for: r21v24 */
    /* JADX WARN: Type inference failed for: r21v25 */
    /* JADX WARN: Type inference failed for: r21v26 */
    /* JADX WARN: Type inference failed for: r21v27 */
    /* JADX WARN: Type inference failed for: r21v28 */
    /* JADX WARN: Type inference failed for: r21v29 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r21v31 */
    /* JADX WARN: Type inference failed for: r21v32 */
    /* JADX WARN: Type inference failed for: r21v33 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r30v0, types: [x.kr0, x.xd, x.yd] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r5v41, types: [int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v72, types: [int] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    @Override // x.kr0
    public final void S() {
        int iL;
        ?? r23;
        hd hdVar;
        int i;
        int i2;
        int i3;
        hd hdVar2;
        st stVar;
        int i4;
        boolean z;
        boolean z2;
        char c;
        boolean z3;
        int i5;
        int i6;
        ?? r12;
        int i7;
        boolean z4;
        ?? r21;
        int i8;
        ?? r22;
        ?? r24;
        boolean zX;
        int size;
        int i9;
        boolean z5;
        xd xdVar;
        ?? r25;
        boolean z6;
        boolean z7;
        int iMax;
        ?? r6;
        ?? r17;
        boolean z8;
        int iMax2;
        ?? r0;
        boolean z9;
        boolean z10;
        ?? r1;
        int i10;
        boolean z11;
        ?? r2;
        boolean z12;
        boolean z13;
        ?? r3;
        ?? r26;
        boolean z14;
        int i11;
        boolean z15;
        int i12;
        ?? r27;
        WeakReference weakReference;
        hd hdVar3;
        WeakReference weakReference2;
        WeakReference weakReference3;
        WeakReference weakReference4;
        hd hdVar4;
        xd xdVar2;
        int i13;
        int i14;
        int i15;
        char c2;
        lr0 lr0Var;
        lr0 lr0Var2;
        int i16;
        int iR;
        int i17;
        int iB;
        lr0 lr0Var3;
        lr0 lr0Var4;
        Object obj;
        int i18;
        int[] iArr;
        boolean[] zArr = va0.v;
        this.Y = 0;
        this.Z = 0;
        this.E0 = false;
        this.F0 = false;
        int size2 = this.q0.size();
        int iMax3 = Math.max(0, r());
        int iMax4 = Math.max(0, l());
        int[] iArr2 = this.p0;
        int i19 = iArr2[1];
        int i20 = iArr2[0];
        int i21 = this.t0;
        hd hdVar5 = this.J;
        hd hdVar6 = this.I;
        if (i21 == 0 && va0.F(this.D0, 1)) {
            md mdVar = this.u0;
            int i22 = iArr2[0];
            int i23 = iArr2[1];
            F();
            ArrayList arrayList = this.q0;
            int size3 = arrayList.size();
            for (int i24 = 0; i24 < size3; i24++) {
                ((xd) arrayList.get(i24)).F();
            }
            boolean z16 = this.v0;
            if (i22 == 1) {
                K(0, r());
            } else {
                hdVar6.l(0);
                this.Y = 0;
            }
            int i25 = 0;
            boolean z17 = false;
            boolean z18 = false;
            while (i25 < size3) {
                hd hdVar7 = hdVar6;
                xd xdVar3 = (xd) arrayList.get(i25);
                int i26 = iMax4;
                if (xdVar3 instanceof rp) {
                    rp rpVar = (rp) xdVar3;
                    iArr = iArr2;
                    if (rpVar.u0 == 1) {
                        int iR2 = rpVar.r0;
                        if (iR2 == -1) {
                            if (rpVar.s0 != -1 && B()) {
                                iR2 = r() - rpVar.s0;
                            } else if (B()) {
                                iR2 = (int) ((rpVar.q0 * r()) + 0.5f);
                            }
                            rpVar.S(iR2);
                        } else {
                            rpVar.S(iR2);
                        }
                        z17 = true;
                    }
                } else {
                    iArr = iArr2;
                    if ((xdVar3 instanceof f8) && ((f8) xdVar3).U() == 0) {
                        z18 = true;
                    }
                }
                i25++;
                iMax4 = i26;
                hdVar6 = hdVar7;
                iArr2 = iArr;
            }
            iL = iMax4;
            r23 = iArr2;
            hdVar = hdVar6;
            if (z17) {
                for (int i27 = 0; i27 < size3; i27++) {
                    xd xdVar4 = (xd) arrayList.get(i27);
                    if (xdVar4 instanceof rp) {
                        rp rpVar2 = (rp) xdVar4;
                        if (rpVar2.u0 == 1) {
                            oo0.V(0, rpVar2, mdVar, z16);
                        }
                    }
                }
            }
            oo0.V(0, this, mdVar, z16);
            if (z18) {
                for (int i28 = 0; i28 < size3; i28++) {
                    xd xdVar5 = (xd) arrayList.get(i28);
                    if (xdVar5 instanceof f8) {
                        f8 f8Var = (f8) xdVar5;
                        if (f8Var.U() == 0 && f8Var.T()) {
                            oo0.V(1, f8Var, mdVar, z16);
                        }
                    }
                }
            }
            if (i23 == 1) {
                L(0, l());
            } else {
                hdVar5.l(0);
                this.Z = 0;
            }
            boolean z19 = false;
            boolean z20 = false;
            for (int i29 = 0; i29 < size3; i29++) {
                xd xdVar6 = (xd) arrayList.get(i29);
                if (xdVar6 instanceof rp) {
                    rp rpVar3 = (rp) xdVar6;
                    if (rpVar3.u0 == 0) {
                        int iL2 = rpVar3.r0;
                        if (iL2 == -1) {
                            if (rpVar3.s0 != -1 && C()) {
                                iL2 = l() - rpVar3.s0;
                            } else if (C()) {
                                iL2 = (int) ((rpVar3.q0 * l()) + 0.5f);
                            }
                            rpVar3.S(iL2);
                        } else {
                            rpVar3.S(iL2);
                        }
                        z19 = true;
                    }
                } else if ((xdVar6 instanceof f8) && ((f8) xdVar6).U() == 1) {
                    z20 = true;
                }
            }
            if (z19) {
                for (int i30 = 0; i30 < size3; i30++) {
                    xd xdVar7 = (xd) arrayList.get(i30);
                    if (xdVar7 instanceof rp) {
                        rp rpVar4 = (rp) xdVar7;
                        if (rpVar4.u0 == 0) {
                            oo0.s1(1, rpVar4, mdVar);
                        }
                    }
                }
            }
            oo0.s1(0, this, mdVar);
            if (z20) {
                for (int i31 = 0; i31 < size3; i31++) {
                    xd xdVar8 = (xd) arrayList.get(i31);
                    if (xdVar8 instanceof f8) {
                        f8 f8Var2 = (f8) xdVar8;
                        if (f8Var2.U() == 1 && f8Var2.T()) {
                            oo0.s1(1, f8Var2, mdVar);
                        }
                    }
                }
            }
            for (int i32 = 0; i32 < size3; i32++) {
                xd xdVar9 = (xd) arrayList.get(i32);
                if (xdVar9.A() && oo0.l(xdVar9)) {
                    W(xdVar9, mdVar, oo0.g);
                    if (!(xdVar9 instanceof rp)) {
                        i18 = 0;
                        oo0.V(0, xdVar9, mdVar, z16);
                    } else if (((rp) xdVar9).u0 == 0) {
                        i18 = 0;
                    } else {
                        oo0.V(0, xdVar9, mdVar, z16);
                    }
                    oo0.s1(i18, xdVar9, mdVar);
                }
            }
            for (int i33 = 0; i33 < size2; i33++) {
                xd xdVar10 = (xd) this.q0.get(i33);
                if (xdVar10.A() && !(xdVar10 instanceof rp) && !(xdVar10 instanceof f8) && !(xdVar10 instanceof ol) && !xdVar10.F) {
                    int iK = xdVar10.k(0);
                    int iK2 = xdVar10.k(1);
                    if (iK != 3 || xdVar10.r == 1 || iK2 != 3 || xdVar10.s == 1) {
                        W(xdVar10, this.u0, new n8());
                    }
                }
            }
        } else {
            iL = iMax4;
            r23 = iArr2;
            hdVar = hdVar6;
        }
        st stVar2 = this.w0;
        if (size2 <= 2 || !((i20 == 2 || i19 == 2) && va0.F(this.D0, 1024))) {
            i = iMax3;
            i2 = size2;
            i3 = i19;
            hdVar2 = hdVar5;
            stVar = stVar2;
            i4 = i20;
        } else {
            md mdVar2 = this.u0;
            ArrayList arrayList2 = this.q0;
            int size4 = arrayList2.size();
            int i34 = 0;
            while (true) {
                if (i34 < size4) {
                    xd xdVar11 = (xd) arrayList2.get(i34);
                    ?? r7 = r23[0];
                    ?? r5 = r23[1];
                    int[] iArr3 = xdVar11.p0;
                    hdVar2 = hdVar5;
                    if (eq.U(r7, r5, iArr3[0], iArr3[1]) && !(xdVar11 instanceof ol)) {
                        i34++;
                        hdVar5 = hdVar2;
                    } else {
                        i13 = iMax3;
                        i2 = size2;
                        i14 = i19;
                        i15 = i20;
                        stVar = stVar2;
                    }
                } else {
                    hdVar2 = hdVar5;
                    int i35 = 0;
                    ArrayList arrayList3 = null;
                    ArrayList<dq> arrayList4 = null;
                    ArrayList arrayList5 = null;
                    ArrayList<dq> arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    while (i35 < size4) {
                        int i36 = size2;
                        xd xdVar12 = (xd) arrayList2.get(i35);
                        int i37 = i19;
                        ?? r8 = r23[0];
                        int i38 = iMax3;
                        ?? r4 = r23[1];
                        int i39 = i20;
                        int[] iArr4 = xdVar12.p0;
                        st stVar3 = stVar2;
                        if (!eq.U(r8, r4, iArr4[0], iArr4[1])) {
                            W(xdVar12, mdVar2, this.L0);
                        }
                        boolean z21 = xdVar12 instanceof rp;
                        if (z21) {
                            rp rpVar5 = (rp) xdVar12;
                            if (rpVar5.u0 == 0) {
                                if (arrayList5 == null) {
                                    arrayList5 = new ArrayList();
                                }
                                arrayList5.add(rpVar5);
                            }
                            if (rpVar5.u0 == 1) {
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(rpVar5);
                            }
                        }
                        if (xdVar12 instanceof dq) {
                            if (xdVar12 instanceof f8) {
                                f8 f8Var3 = (f8) xdVar12;
                                if (f8Var3.U() == 0) {
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    arrayList4.add(f8Var3);
                                }
                                int iU = f8Var3.U();
                                obj = f8Var3;
                                if (iU == 1) {
                                    if (arrayList6 == null) {
                                        arrayList6 = new ArrayList();
                                        obj = f8Var3;
                                    }
                                }
                            } else {
                                dq dqVar = (dq) xdVar12;
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                arrayList4.add(dqVar);
                                obj = dqVar;
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                    obj = dqVar;
                                }
                            }
                            arrayList6.add(obj);
                        }
                        if (xdVar12.I.f == null && xdVar12.K.f == null && !z21 && !(xdVar12 instanceof f8)) {
                            if (arrayList7 == null) {
                                arrayList7 = new ArrayList();
                            }
                            arrayList7.add(xdVar12);
                        }
                        if (xdVar12.J.f == null && xdVar12.L.f == null && xdVar12.M.f == null && !z21 && !(xdVar12 instanceof f8)) {
                            if (arrayList8 == null) {
                                arrayList8 = new ArrayList();
                            }
                            arrayList8.add(xdVar12);
                        }
                        i35++;
                        i19 = i37;
                        size2 = i36;
                        iMax3 = i38;
                        i20 = i39;
                        stVar2 = stVar3;
                    }
                    i13 = iMax3;
                    st stVar4 = stVar2;
                    i2 = size2;
                    i14 = i19;
                    i15 = i20;
                    ArrayList<lr0> arrayList9 = new ArrayList();
                    if (arrayList3 != null) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            eq.q((rp) it.next(), 0, arrayList9, null);
                        }
                    }
                    int i40 = 0;
                    lr0 lr0Var5 = null;
                    if (arrayList4 != null) {
                        for (dq dqVar2 : arrayList4) {
                            lr0 lr0VarQ = eq.q(dqVar2, i40, arrayList9, lr0Var5);
                            dqVar2.S(i40, lr0VarQ, arrayList9);
                            lr0VarQ.a(arrayList9);
                            i40 = 0;
                            lr0Var5 = null;
                        }
                    }
                    HashSet hashSet = j(2).a;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            eq.q(((hd) it2.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet2 = j(4).a;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            eq.q(((hd) it3.next()).d, 0, arrayList9, null);
                        }
                    }
                    HashSet hashSet3 = j(7).a;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            eq.q(((hd) it4.next()).d, 0, arrayList9, null);
                        }
                    }
                    lr0 lr0Var6 = null;
                    if (arrayList7 != null) {
                        Iterator it5 = arrayList7.iterator();
                        while (it5.hasNext()) {
                            eq.q((xd) it5.next(), 0, arrayList9, null);
                        }
                    }
                    if (arrayList5 != null) {
                        Iterator it6 = arrayList5.iterator();
                        while (it6.hasNext()) {
                            eq.q((rp) it6.next(), 1, arrayList9, null);
                        }
                    }
                    int i41 = 1;
                    if (arrayList6 != null) {
                        for (dq dqVar3 : arrayList6) {
                            lr0 lr0VarQ2 = eq.q(dqVar3, i41, arrayList9, lr0Var6);
                            dqVar3.S(i41, lr0VarQ2, arrayList9);
                            lr0VarQ2.a(arrayList9);
                            i41 = 1;
                            lr0Var6 = null;
                        }
                    }
                    HashSet hashSet4 = j(3).a;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            eq.q(((hd) it7.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet5 = j(6).a;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            eq.q(((hd) it8.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet6 = j(5).a;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            eq.q(((hd) it9.next()).d, 1, arrayList9, null);
                        }
                    }
                    HashSet hashSet7 = j(7).a;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            eq.q(((hd) it10.next()).d, 1, arrayList9, null);
                        }
                    }
                    if (arrayList8 != null) {
                        Iterator it11 = arrayList8.iterator();
                        while (it11.hasNext()) {
                            eq.q((xd) it11.next(), 1, arrayList9, null);
                        }
                    }
                    for (int i42 = 0; i42 < size4; i42++) {
                        xd xdVar13 = (xd) arrayList2.get(i42);
                        int[] iArr5 = xdVar13.p0;
                        if (iArr5[0] == 3 && iArr5[1] == 3) {
                            int i43 = xdVar13.n0;
                            int size5 = arrayList9.size();
                            int i44 = 0;
                            while (true) {
                                if (i44 >= size5) {
                                    lr0Var3 = null;
                                    break;
                                }
                                lr0Var3 = (lr0) arrayList9.get(i44);
                                if (i43 == lr0Var3.b) {
                                    break;
                                } else {
                                    i44++;
                                }
                            }
                            int i45 = xdVar13.o0;
                            int size6 = arrayList9.size();
                            int i46 = 0;
                            while (true) {
                                if (i46 >= size6) {
                                    lr0Var4 = null;
                                    break;
                                }
                                lr0Var4 = (lr0) arrayList9.get(i46);
                                if (i45 == lr0Var4.b) {
                                    break;
                                } else {
                                    i46++;
                                }
                            }
                            if (lr0Var3 != null && lr0Var4 != null) {
                                lr0Var3.c(0, lr0Var4);
                                lr0Var4.c = 2;
                                arrayList9.remove(lr0Var3);
                            }
                        }
                    }
                    if (arrayList9.size() > 1) {
                        if (r23[0] == 2) {
                            int i47 = 0;
                            lr0Var = null;
                            for (lr0 lr0Var7 : arrayList9) {
                                if (lr0Var7.c != 1) {
                                    st stVar5 = stVar4;
                                    int iB2 = lr0Var7.b(stVar5, 0);
                                    if (iB2 > i47) {
                                        lr0Var = lr0Var7;
                                        i47 = iB2;
                                    }
                                    stVar4 = stVar5;
                                }
                            }
                            stVar = stVar4;
                            c2 = 1;
                            if (lr0Var != null) {
                                N(1);
                                P(i47);
                            }
                            if (r23[c2] == 2) {
                                i17 = 0;
                                lr0Var2 = null;
                                for (lr0 lr0Var8 : arrayList9) {
                                    if (lr0Var8.c != 0 && (iB = lr0Var8.b(stVar, 1)) > i17) {
                                        lr0Var2 = lr0Var8;
                                        i17 = iB;
                                    }
                                }
                                if (lr0Var2 != null) {
                                    O(1);
                                    M(i17);
                                } else {
                                    lr0Var2 = null;
                                }
                            } else {
                                lr0Var2 = null;
                            }
                            if (lr0Var == null || lr0Var2 != null) {
                                i4 = i15;
                                if (i4 == 2) {
                                    i16 = i13;
                                    if (i16 < r() || i16 <= 0) {
                                        iR = r();
                                    } else {
                                        P(i16);
                                        this.E0 = true;
                                    }
                                    i3 = i14;
                                    if (i3 == 2) {
                                        iL = iL;
                                        if (iL < l() || iL <= 0) {
                                            iL = l();
                                        } else {
                                            M(iL);
                                            this.F0 = true;
                                        }
                                    } else {
                                        iL = iL;
                                    }
                                    i = iR;
                                    z = true;
                                } else {
                                    i16 = i13;
                                }
                                iR = i16;
                                i3 = i14;
                                if (i3 == 2) {
                                    iL = iL;
                                    if (iL < l()) {
                                        iL = l();
                                    } else {
                                        iL = l();
                                    }
                                } else {
                                    iL = iL;
                                }
                                i = iR;
                                z = true;
                            }
                            if (!X(64) || X(128)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            stVar.getClass();
                            stVar.h = false;
                            if (this.D0 == 0 && z2) {
                                c = 1;
                                stVar.h = true;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList10 = this.q0;
                            if (r23[0] != 2 || r23[c] == 2) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.z0 = 0;
                            this.A0 = 0;
                            i5 = i2;
                            for (i6 = 0; i6 < i5; i6++) {
                                xdVar2 = (xd) this.q0.get(i6);
                                if (xdVar2 instanceof kr0) {
                                    ((kr0) xdVar2).S();
                                }
                            }
                            boolean zX2 = X(64);
                            r12 = z;
                            i7 = 0;
                            z4 = true;
                            while (z4) {
                                i8 = i7 + 1;
                                try {
                                    stVar.t();
                                    this.z0 = 0;
                                    this.A0 = 0;
                                    h(stVar);
                                    for (i12 = 0; i12 < i5; i12++) {
                                        ((xd) this.q0.get(i12)).h(stVar);
                                    }
                                    U(stVar);
                                    try {
                                        weakReference = this.G0;
                                        if (weakReference != null) {
                                            try {
                                                if (weakReference.get() != null) {
                                                    hd hdVar8 = (hd) this.G0.get();
                                                    hdVar3 = hdVar2;
                                                    try {
                                                        uh0 uh0VarK = stVar.k(hdVar3);
                                                        st stVar6 = this.w0;
                                                        r27 = r12;
                                                        hdVar2 = hdVar3;
                                                        try {
                                                            stVar6.f(stVar6.k(hdVar8), uh0VarK, 0, 5);
                                                            this.G0 = null;
                                                            r27 = r27;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            z15 = true;
                                                            r22 = r27;
                                                            z14 = z15;
                                                            r26 = r22;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            r24 = r26;
                                                            if (z14) {
                                                                zArr[2] = false;
                                                                zX = X(64);
                                                                R(stVar, zX);
                                                                size = this.q0.size();
                                                                i9 = 0;
                                                                z5 = false;
                                                                while (i9 < size) {
                                                                    xdVar = (xd) this.q0.get(i9);
                                                                    xdVar.R(stVar, zX);
                                                                    boolean z22 = zX;
                                                                    int i48 = size;
                                                                    if (xdVar.h == -1) {
                                                                        z5 = true;
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    i9++;
                                                                    zX = z22;
                                                                    size = i48;
                                                                    z5 = z5;
                                                                }
                                                                z6 = z5;
                                                                r25 = r24;
                                                            } else {
                                                                R(stVar, zX2);
                                                                for (i11 = 0; i11 < i5; i11++) {
                                                                    ((xd) this.q0.get(i11)).R(stVar, zX2);
                                                                }
                                                                z6 = false;
                                                                r25 = r26;
                                                            }
                                                            if (z3) {
                                                                z7 = z3;
                                                            } else {
                                                                z7 = z3;
                                                            }
                                                            iMax = Math.max(this.b0, r());
                                                            if (iMax > r()) {
                                                                P(iMax);
                                                                r6 = 1;
                                                                r23[0] = 1;
                                                                z8 = true;
                                                                r17 = 1;
                                                            } else {
                                                                r6 = 1;
                                                                r17 = r25;
                                                                z8 = z6;
                                                            }
                                                            iMax2 = Math.max(this.c0, l());
                                                            if (iMax2 > l()) {
                                                                M(iMax2);
                                                                r23[r6] = r6;
                                                                ?? r9 = r6;
                                                                z9 = r9 == true ? 1 : 0;
                                                                r0 = r9;
                                                            } else {
                                                                r0 = r17;
                                                                z9 = z8;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z13 = z9;
                                                                z13 = z9;
                                                                if (r23[0] == 2) {
                                                                    r3 = r0;
                                                                    z13 = z9;
                                                                    if (r() > i) {
                                                                        this.E0 = r6;
                                                                        r23[0] = r6;
                                                                        P(i);
                                                                        ?? r10 = r6;
                                                                        z13 = r10 == true ? 1 : 0;
                                                                        r3 = r10;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z10 = z13;
                                                                z10 = z13;
                                                                if (r23[r6] != 2) {
                                                                }
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                } else {
                                                                    z12 = z11;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z7;
                                                                z4 = z12;
                                                            } else {
                                                                r1 = r0;
                                                                z10 = z9;
                                                            }
                                                            i10 = 8;
                                                            r2 = r1;
                                                            z11 = z10;
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            } else {
                                                                z12 = z11;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z7;
                                                            z4 = z12;
                                                        }
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        r27 = r12;
                                                        hdVar2 = hdVar3;
                                                    }
                                                } else {
                                                    r27 = r12;
                                                }
                                                try {
                                                    weakReference2 = this.I0;
                                                    if (weakReference2 != null && weakReference2.get() != null) {
                                                        hd hdVar9 = (hd) this.I0.get();
                                                        uh0 uh0VarK2 = stVar.k(this.L);
                                                        st stVar7 = this.w0;
                                                        stVar7.f(uh0VarK2, stVar7.k(hdVar9), 0, 5);
                                                        this.I0 = null;
                                                    }
                                                    weakReference3 = this.H0;
                                                    if (weakReference3 != null && weakReference3.get() != null) {
                                                        hd hdVar10 = (hd) this.H0.get();
                                                        hdVar4 = hdVar;
                                                        try {
                                                            uh0 uh0VarK3 = stVar.k(hdVar4);
                                                            st stVar8 = this.w0;
                                                            hdVar = hdVar4;
                                                            stVar8.f(stVar8.k(hdVar10), uh0VarK3, 0, 5);
                                                            this.H0 = null;
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            hdVar = hdVar4;
                                                            z15 = true;
                                                            r22 = r27;
                                                            z14 = z15;
                                                            r26 = r22;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            r24 = r26;
                                                            if (z14) {
                                                                R(stVar, zX2);
                                                                while (i11 < i5) {
                                                                    ((xd) this.q0.get(i11)).R(stVar, zX2);
                                                                }
                                                                z6 = false;
                                                                r25 = r26;
                                                            }
                                                            if (z3) {
                                                                z7 = z3;
                                                            } else {
                                                                z7 = z3;
                                                            }
                                                            iMax = Math.max(this.b0, r());
                                                            if (iMax > r()) {
                                                                P(iMax);
                                                                r6 = 1;
                                                                r23[0] = 1;
                                                                z8 = true;
                                                                r17 = 1;
                                                            } else {
                                                                r6 = 1;
                                                                r17 = r25;
                                                                z8 = z6;
                                                            }
                                                            iMax2 = Math.max(this.c0, l());
                                                            if (iMax2 > l()) {
                                                                M(iMax2);
                                                                r23[r6] = r6;
                                                                ?? r11 = r6;
                                                                z9 = r11 == true ? 1 : 0;
                                                                r0 = r11;
                                                            } else {
                                                                r0 = r17;
                                                                z9 = z8;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z13 = z9;
                                                                z13 = z9;
                                                                if (r23[0] == 2) {
                                                                    r3 = r0;
                                                                    z13 = z9;
                                                                    if (r() > i) {
                                                                        this.E0 = r6;
                                                                        r23[0] = r6;
                                                                        P(i);
                                                                        ?? r13 = r6;
                                                                        z13 = r13 == true ? 1 : 0;
                                                                        r3 = r13;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z10 = z13;
                                                                z10 = z13;
                                                                if (r23[r6] != 2) {
                                                                }
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                } else {
                                                                    z12 = z11;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z7;
                                                                z4 = z12;
                                                            } else {
                                                                r1 = r0;
                                                                z10 = z9;
                                                            }
                                                            i10 = 8;
                                                            r2 = r1;
                                                            z11 = z10;
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            } else {
                                                                z12 = z11;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z7;
                                                            z4 = z12;
                                                        }
                                                    }
                                                    weakReference4 = this.J0;
                                                    if (weakReference4 == null && weakReference4.get() != null) {
                                                        hd hdVar11 = (hd) this.J0.get();
                                                        uh0 uh0VarK4 = stVar.k(this.K);
                                                        try {
                                                            st stVar9 = this.w0;
                                                            try {
                                                                stVar9.f(uh0VarK4, stVar9.k(hdVar11), 0, 5);
                                                                try {
                                                                    this.J0 = null;
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                    z14 = true;
                                                                    r26 = r27;
                                                                    e.printStackTrace();
                                                                    System.out.println("EXCEPTION : " + e);
                                                                    r24 = r26;
                                                                    if (z14) {
                                                                        R(stVar, zX2);
                                                                        while (i11 < i5) {
                                                                            ((xd) this.q0.get(i11)).R(stVar, zX2);
                                                                        }
                                                                        z6 = false;
                                                                        r25 = r26;
                                                                    }
                                                                    if (z3) {
                                                                        z7 = z3;
                                                                    } else {
                                                                        z7 = z3;
                                                                    }
                                                                    iMax = Math.max(this.b0, r());
                                                                    if (iMax > r()) {
                                                                        P(iMax);
                                                                        r6 = 1;
                                                                        r23[0] = 1;
                                                                        z8 = true;
                                                                        r17 = 1;
                                                                    } else {
                                                                        r6 = 1;
                                                                        r17 = r25;
                                                                        z8 = z6;
                                                                    }
                                                                    iMax2 = Math.max(this.c0, l());
                                                                    if (iMax2 > l()) {
                                                                        M(iMax2);
                                                                        r23[r6] = r6;
                                                                        ?? r14 = r6;
                                                                        z9 = r14 == true ? 1 : 0;
                                                                        r0 = r14;
                                                                    } else {
                                                                        r0 = r17;
                                                                        z9 = z8;
                                                                    }
                                                                    if (r0 == 0) {
                                                                        r3 = r0;
                                                                        r3 = r0;
                                                                        z13 = z9;
                                                                        z13 = z9;
                                                                        if (r23[0] == 2) {
                                                                            r3 = r0;
                                                                            z13 = z9;
                                                                            if (r() > i) {
                                                                                this.E0 = r6;
                                                                                r23[0] = r6;
                                                                                P(i);
                                                                                ?? r15 = r6;
                                                                                z13 = r15 == true ? 1 : 0;
                                                                                r3 = r15;
                                                                            }
                                                                        }
                                                                        r1 = r3;
                                                                        r1 = r3;
                                                                        z10 = z13;
                                                                        z10 = z13;
                                                                        if (r23[r6] != 2) {
                                                                        }
                                                                        if (i8 > i10) {
                                                                            z12 = false;
                                                                        } else {
                                                                            z12 = z11;
                                                                        }
                                                                        r12 = r2;
                                                                        i7 = i8;
                                                                        z3 = z7;
                                                                        z4 = z12;
                                                                    } else {
                                                                        r1 = r0;
                                                                        z10 = z9;
                                                                    }
                                                                    i10 = 8;
                                                                    r2 = r1;
                                                                    z11 = z10;
                                                                    if (i8 > i10) {
                                                                        z12 = false;
                                                                    } else {
                                                                        z12 = z11;
                                                                    }
                                                                    r12 = r2;
                                                                    i7 = i8;
                                                                    z3 = z7;
                                                                    z4 = z12;
                                                                }
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            z14 = true;
                                                            r26 = r27;
                                                            e.printStackTrace();
                                                            System.out.println("EXCEPTION : " + e);
                                                            r24 = r26;
                                                            if (z14) {
                                                                zArr[2] = false;
                                                                zX = X(64);
                                                                R(stVar, zX);
                                                                size = this.q0.size();
                                                                i9 = 0;
                                                                z5 = false;
                                                                while (i9 < size) {
                                                                    xdVar = (xd) this.q0.get(i9);
                                                                    xdVar.R(stVar, zX);
                                                                    boolean z23 = zX;
                                                                    int i49 = size;
                                                                    if (xdVar.h == -1) {
                                                                        z5 = true;
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    i9++;
                                                                    zX = z23;
                                                                    size = i49;
                                                                    z5 = z5;
                                                                }
                                                                z6 = z5;
                                                                r25 = r24;
                                                            } else {
                                                                R(stVar, zX2);
                                                                while (i11 < i5) {
                                                                    ((xd) this.q0.get(i11)).R(stVar, zX2);
                                                                }
                                                                z6 = false;
                                                                r25 = r26;
                                                            }
                                                            if (z3) {
                                                                z7 = z3;
                                                            } else {
                                                                z7 = z3;
                                                            }
                                                            iMax = Math.max(this.b0, r());
                                                            if (iMax > r()) {
                                                                P(iMax);
                                                                r6 = 1;
                                                                r23[0] = 1;
                                                                z8 = true;
                                                                r17 = 1;
                                                            } else {
                                                                r6 = 1;
                                                                r17 = r25;
                                                                z8 = z6;
                                                            }
                                                            iMax2 = Math.max(this.c0, l());
                                                            if (iMax2 > l()) {
                                                                M(iMax2);
                                                                r23[r6] = r6;
                                                                ?? r16 = r6;
                                                                z9 = r16 == true ? 1 : 0;
                                                                r0 = r16;
                                                            } else {
                                                                r0 = r17;
                                                                z9 = z8;
                                                            }
                                                            if (r0 == 0) {
                                                                r3 = r0;
                                                                r3 = r0;
                                                                z13 = z9;
                                                                z13 = z9;
                                                                if (r23[0] == 2) {
                                                                    r3 = r0;
                                                                    z13 = z9;
                                                                    if (r() > i) {
                                                                        this.E0 = r6;
                                                                        r23[0] = r6;
                                                                        P(i);
                                                                        ?? r18 = r6;
                                                                        z13 = r18 == true ? 1 : 0;
                                                                        r3 = r18;
                                                                    }
                                                                }
                                                                r1 = r3;
                                                                r1 = r3;
                                                                z10 = z13;
                                                                z10 = z13;
                                                                if (r23[r6] != 2) {
                                                                }
                                                                if (i8 > i10) {
                                                                    z12 = false;
                                                                } else {
                                                                    z12 = z11;
                                                                }
                                                                r12 = r2;
                                                                i7 = i8;
                                                                z3 = z7;
                                                                z4 = z12;
                                                            } else {
                                                                r1 = r0;
                                                                z10 = z9;
                                                            }
                                                            i10 = 8;
                                                            r2 = r1;
                                                            z11 = z10;
                                                            if (i8 > i10) {
                                                                z12 = false;
                                                            } else {
                                                                z12 = z11;
                                                            }
                                                            r12 = r2;
                                                            i7 = i8;
                                                            z3 = z7;
                                                            z4 = z12;
                                                        }
                                                    }
                                                    stVar.p();
                                                    r24 = r27;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                r27 = r12;
                                            }
                                            zArr[2] = false;
                                            zX = X(64);
                                            R(stVar, zX);
                                            size = this.q0.size();
                                            i9 = 0;
                                            z5 = false;
                                            while (i9 < size) {
                                                xdVar = (xd) this.q0.get(i9);
                                                xdVar.R(stVar, zX);
                                                boolean z24 = zX;
                                                int i410 = size;
                                                if (xdVar.h == -1 || xdVar.i != -1) {
                                                    z5 = true;
                                                }
                                                i9++;
                                                zX = z24;
                                                size = i410;
                                                z5 = z5;
                                            }
                                            z6 = z5;
                                            r25 = r24;
                                        } else {
                                            r27 = r12;
                                            weakReference2 = this.I0;
                                            if (weakReference2 != null) {
                                                hd hdVar12 = (hd) this.I0.get();
                                                uh0 uh0VarK5 = stVar.k(this.L);
                                                st stVar10 = this.w0;
                                                stVar10.f(uh0VarK5, stVar10.k(hdVar12), 0, 5);
                                                this.I0 = null;
                                            }
                                            weakReference3 = this.H0;
                                            if (weakReference3 != null) {
                                                hd hdVar13 = (hd) this.H0.get();
                                                hdVar4 = hdVar;
                                                uh0 uh0VarK6 = stVar.k(hdVar4);
                                                st stVar11 = this.w0;
                                                hdVar = hdVar4;
                                                stVar11.f(stVar11.k(hdVar13), uh0VarK6, 0, 5);
                                                this.H0 = null;
                                            }
                                            weakReference4 = this.J0;
                                            if (weakReference4 == null) {
                                            }
                                            stVar.p();
                                            r24 = r27;
                                            zArr[2] = false;
                                            zX = X(64);
                                            R(stVar, zX);
                                            size = this.q0.size();
                                            i9 = 0;
                                            z5 = false;
                                            while (i9 < size) {
                                                xdVar = (xd) this.q0.get(i9);
                                                xdVar.R(stVar, zX);
                                                boolean z25 = zX;
                                                int i411 = size;
                                                if (xdVar.h == -1) {
                                                    z5 = true;
                                                } else {
                                                    z5 = true;
                                                }
                                                i9++;
                                                zX = z25;
                                                size = i411;
                                                z5 = z5;
                                            }
                                            z6 = z5;
                                            r25 = r24;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        r27 = r12;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    r22 = r12;
                                    z15 = z4;
                                }
                                if (z3 || i8 >= 8 || !zArr[2]) {
                                    z7 = z3;
                                } else {
                                    int i50 = 0;
                                    int iMax5 = 0;
                                    int iMax6 = 0;
                                    while (i50 < i5) {
                                        xd xdVar14 = (xd) this.q0.get(i50);
                                        iMax6 = Math.max(iMax6, xdVar14.r() + xdVar14.Y);
                                        iMax5 = Math.max(iMax5, xdVar14.l() + xdVar14.Z);
                                        i50++;
                                        z3 = z3;
                                    }
                                    z7 = z3;
                                    int iMax7 = Math.max(this.b0, iMax6);
                                    int iMax8 = Math.max(this.c0, iMax5);
                                    z6 = z6;
                                    r25 = r25;
                                    if (i4 == 2) {
                                        z6 = z6;
                                        r25 = r25;
                                        if (r() < iMax7) {
                                            P(iMax7);
                                            r23[0] = 2;
                                            z6 = true;
                                            r25 = 1;
                                        }
                                    }
                                    if (i3 == 2 && l() < iMax8) {
                                        M(iMax8);
                                        r23[1] = 2;
                                        z6 = true;
                                        r25 = 1;
                                    }
                                }
                                iMax = Math.max(this.b0, r());
                                if (iMax > r()) {
                                    P(iMax);
                                    r6 = 1;
                                    r23[0] = 1;
                                    z8 = true;
                                    r17 = 1;
                                } else {
                                    r6 = 1;
                                    r17 = r25;
                                    z8 = z6;
                                }
                                iMax2 = Math.max(this.c0, l());
                                if (iMax2 > l()) {
                                    M(iMax2);
                                    r23[r6] = r6;
                                    ?? r19 = r6;
                                    z9 = r19 == true ? 1 : 0;
                                    r0 = r19;
                                } else {
                                    r0 = r17;
                                    z9 = z8;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z13 = z9;
                                    z13 = z9;
                                    if (r23[0] == 2 && i > 0) {
                                        r3 = r0;
                                        z13 = z9;
                                        if (r() > i) {
                                            this.E0 = r6;
                                            r23[0] = r6;
                                            P(i);
                                            ?? r110 = r6;
                                            z13 = r110 == true ? 1 : 0;
                                            r3 = r110;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z10 = z13;
                                    z10 = z13;
                                    if (r23[r6] != 2 && iL > 0) {
                                        r1 = r3;
                                        z10 = z13;
                                        if (l() > iL) {
                                            this.F0 = r6;
                                            r23[r6] = r6;
                                            M(iL);
                                            r2 = 1;
                                            i10 = 8;
                                            z11 = true;
                                        }
                                    }
                                    if (i8 > i10) {
                                        z12 = false;
                                    } else {
                                        z12 = z11;
                                    }
                                    r12 = r2;
                                    i7 = i8;
                                    z3 = z7;
                                    z4 = z12;
                                } else {
                                    r1 = r0;
                                    z10 = z9;
                                }
                                i10 = 8;
                                r2 = r1;
                                z11 = z10;
                                if (i8 > i10) {
                                    z12 = false;
                                } else {
                                    z12 = z11;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z7;
                                z4 = z12;
                            }
                            r21 = r12;
                            this.q0 = arrayList10;
                            if (r21 != 0) {
                                r23[0] = i4;
                                r23[1] = i3;
                            }
                            G(stVar.m);
                        }
                        stVar = stVar4;
                        c2 = 1;
                        lr0Var = null;
                        if (r23[c2] == 2) {
                            i17 = 0;
                            lr0Var2 = null;
                            while (r0.hasNext()) {
                                if (lr0Var8.c != 0) {
                                    lr0Var2 = lr0Var8;
                                    i17 = iB;
                                }
                            }
                            if (lr0Var2 != null) {
                                O(1);
                                M(i17);
                            } else {
                                lr0Var2 = null;
                            }
                        } else {
                            lr0Var2 = null;
                        }
                        if (lr0Var == null) {
                        }
                        i4 = i15;
                        if (i4 == 2) {
                            i16 = i13;
                            if (i16 < r()) {
                            }
                            iR = r();
                            i3 = i14;
                            if (i3 == 2) {
                                iL = iL;
                                if (iL < l()) {
                                    iL = l();
                                } else {
                                    iL = l();
                                }
                            } else {
                                iL = iL;
                            }
                            i = iR;
                            z = true;
                            if (X(64)) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            stVar.getClass();
                            stVar.h = false;
                            if (this.D0 == 0) {
                                c = 1;
                            } else {
                                c = 1;
                            }
                            ArrayList arrayList11 = this.q0;
                            if (r23[0] != 2) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            this.z0 = 0;
                            this.A0 = 0;
                            i5 = i2;
                            while (i6 < i5) {
                                xdVar2 = (xd) this.q0.get(i6);
                                if (xdVar2 instanceof kr0) {
                                    ((kr0) xdVar2).S();
                                }
                            }
                            boolean zX3 = X(64);
                            r12 = z;
                            i7 = 0;
                            z4 = true;
                            while (z4) {
                                i8 = i7 + 1;
                                stVar.t();
                                this.z0 = 0;
                                this.A0 = 0;
                                h(stVar);
                                while (i12 < i5) {
                                    ((xd) this.q0.get(i12)).h(stVar);
                                }
                                U(stVar);
                                weakReference = this.G0;
                                if (weakReference != null) {
                                    if (weakReference.get() != null) {
                                        hd hdVar14 = (hd) this.G0.get();
                                        hdVar3 = hdVar2;
                                        uh0 uh0VarK7 = stVar.k(hdVar3);
                                        st stVar12 = this.w0;
                                        r27 = r12;
                                        hdVar2 = hdVar3;
                                        stVar12.f(stVar12.k(hdVar14), uh0VarK7, 0, 5);
                                        this.G0 = null;
                                        r27 = r27;
                                    } else {
                                        r27 = r12;
                                    }
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        hd hdVar15 = (hd) this.I0.get();
                                        uh0 uh0VarK8 = stVar.k(this.L);
                                        st stVar13 = this.w0;
                                        stVar13.f(uh0VarK8, stVar13.k(hdVar15), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        hd hdVar16 = (hd) this.H0.get();
                                        hdVar4 = hdVar;
                                        uh0 uh0VarK9 = stVar.k(hdVar4);
                                        st stVar14 = this.w0;
                                        hdVar = hdVar4;
                                        stVar14.f(stVar14.k(hdVar16), uh0VarK9, 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    stVar.p();
                                    r24 = r27;
                                    zArr[2] = false;
                                    zX = X(64);
                                    R(stVar, zX);
                                    size = this.q0.size();
                                    i9 = 0;
                                    z5 = false;
                                    while (i9 < size) {
                                        xdVar = (xd) this.q0.get(i9);
                                        xdVar.R(stVar, zX);
                                        boolean z26 = zX;
                                        int i412 = size;
                                        if (xdVar.h == -1) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        i9++;
                                        zX = z26;
                                        size = i412;
                                        z5 = z5;
                                    }
                                    z6 = z5;
                                    r25 = r24;
                                } else {
                                    r27 = r12;
                                    weakReference2 = this.I0;
                                    if (weakReference2 != null) {
                                        hd hdVar17 = (hd) this.I0.get();
                                        uh0 uh0VarK10 = stVar.k(this.L);
                                        st stVar15 = this.w0;
                                        stVar15.f(uh0VarK10, stVar15.k(hdVar17), 0, 5);
                                        this.I0 = null;
                                    }
                                    weakReference3 = this.H0;
                                    if (weakReference3 != null) {
                                        hd hdVar18 = (hd) this.H0.get();
                                        hdVar4 = hdVar;
                                        uh0 uh0VarK11 = stVar.k(hdVar4);
                                        st stVar16 = this.w0;
                                        hdVar = hdVar4;
                                        stVar16.f(stVar16.k(hdVar18), uh0VarK11, 0, 5);
                                        this.H0 = null;
                                    }
                                    weakReference4 = this.J0;
                                    if (weakReference4 == null) {
                                    }
                                    stVar.p();
                                    r24 = r27;
                                    zArr[2] = false;
                                    zX = X(64);
                                    R(stVar, zX);
                                    size = this.q0.size();
                                    i9 = 0;
                                    z5 = false;
                                    while (i9 < size) {
                                        xdVar = (xd) this.q0.get(i9);
                                        xdVar.R(stVar, zX);
                                        boolean z27 = zX;
                                        int i413 = size;
                                        if (xdVar.h == -1) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        i9++;
                                        zX = z27;
                                        size = i413;
                                        z5 = z5;
                                    }
                                    z6 = z5;
                                    r25 = r24;
                                }
                                if (z3) {
                                    z7 = z3;
                                } else {
                                    z7 = z3;
                                }
                                iMax = Math.max(this.b0, r());
                                if (iMax > r()) {
                                    P(iMax);
                                    r6 = 1;
                                    r23[0] = 1;
                                    z8 = true;
                                    r17 = 1;
                                } else {
                                    r6 = 1;
                                    r17 = r25;
                                    z8 = z6;
                                }
                                iMax2 = Math.max(this.c0, l());
                                if (iMax2 > l()) {
                                    M(iMax2);
                                    r23[r6] = r6;
                                    ?? r111 = r6;
                                    z9 = r111 == true ? 1 : 0;
                                    r0 = r111;
                                } else {
                                    r0 = r17;
                                    z9 = z8;
                                }
                                if (r0 == 0) {
                                    r3 = r0;
                                    r3 = r0;
                                    z13 = z9;
                                    z13 = z9;
                                    if (r23[0] == 2) {
                                        r3 = r0;
                                        z13 = z9;
                                        if (r() > i) {
                                            this.E0 = r6;
                                            r23[0] = r6;
                                            P(i);
                                            ?? r112 = r6;
                                            z13 = r112 == true ? 1 : 0;
                                            r3 = r112;
                                        }
                                    }
                                    r1 = r3;
                                    r1 = r3;
                                    z10 = z13;
                                    z10 = z13;
                                    if (r23[r6] != 2) {
                                    }
                                    if (i8 > i10) {
                                        z12 = false;
                                    } else {
                                        z12 = z11;
                                    }
                                    r12 = r2;
                                    i7 = i8;
                                    z3 = z7;
                                    z4 = z12;
                                } else {
                                    r1 = r0;
                                    z10 = z9;
                                }
                                i10 = 8;
                                r2 = r1;
                                z11 = z10;
                                if (i8 > i10) {
                                    z12 = false;
                                } else {
                                    z12 = z11;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z7;
                                z4 = z12;
                            }
                            r21 = r12;
                            this.q0 = arrayList11;
                            if (r21 != 0) {
                                r23[0] = i4;
                                r23[1] = i3;
                            }
                            G(stVar.m);
                        }
                        i16 = i13;
                        iR = i16;
                        i3 = i14;
                        if (i3 == 2) {
                            iL = iL;
                            if (iL < l()) {
                                iL = l();
                            } else {
                                iL = l();
                            }
                        } else {
                            iL = iL;
                        }
                        i = iR;
                        z = true;
                        if (X(64)) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        stVar.getClass();
                        stVar.h = false;
                        if (this.D0 == 0) {
                            c = 1;
                        } else {
                            c = 1;
                        }
                        ArrayList arrayList12 = this.q0;
                        if (r23[0] != 2) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        this.z0 = 0;
                        this.A0 = 0;
                        i5 = i2;
                        while (i6 < i5) {
                            xdVar2 = (xd) this.q0.get(i6);
                            if (xdVar2 instanceof kr0) {
                                ((kr0) xdVar2).S();
                            }
                        }
                        boolean zX4 = X(64);
                        r12 = z;
                        i7 = 0;
                        z4 = true;
                        while (z4) {
                            i8 = i7 + 1;
                            stVar.t();
                            this.z0 = 0;
                            this.A0 = 0;
                            h(stVar);
                            while (i12 < i5) {
                                ((xd) this.q0.get(i12)).h(stVar);
                            }
                            U(stVar);
                            weakReference = this.G0;
                            if (weakReference != null) {
                                if (weakReference.get() != null) {
                                    hd hdVar19 = (hd) this.G0.get();
                                    hdVar3 = hdVar2;
                                    uh0 uh0VarK12 = stVar.k(hdVar3);
                                    st stVar17 = this.w0;
                                    r27 = r12;
                                    hdVar2 = hdVar3;
                                    stVar17.f(stVar17.k(hdVar19), uh0VarK12, 0, 5);
                                    this.G0 = null;
                                    r27 = r27;
                                } else {
                                    r27 = r12;
                                }
                                weakReference2 = this.I0;
                                if (weakReference2 != null) {
                                    hd hdVar110 = (hd) this.I0.get();
                                    uh0 uh0VarK13 = stVar.k(this.L);
                                    st stVar18 = this.w0;
                                    stVar18.f(uh0VarK13, stVar18.k(hdVar110), 0, 5);
                                    this.I0 = null;
                                }
                                weakReference3 = this.H0;
                                if (weakReference3 != null) {
                                    hd hdVar111 = (hd) this.H0.get();
                                    hdVar4 = hdVar;
                                    uh0 uh0VarK14 = stVar.k(hdVar4);
                                    st stVar19 = this.w0;
                                    hdVar = hdVar4;
                                    stVar19.f(stVar19.k(hdVar111), uh0VarK14, 0, 5);
                                    this.H0 = null;
                                }
                                weakReference4 = this.J0;
                                if (weakReference4 == null) {
                                }
                                stVar.p();
                                r24 = r27;
                                zArr[2] = false;
                                zX = X(64);
                                R(stVar, zX);
                                size = this.q0.size();
                                i9 = 0;
                                z5 = false;
                                while (i9 < size) {
                                    xdVar = (xd) this.q0.get(i9);
                                    xdVar.R(stVar, zX);
                                    boolean z28 = zX;
                                    int i414 = size;
                                    if (xdVar.h == -1) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    i9++;
                                    zX = z28;
                                    size = i414;
                                    z5 = z5;
                                }
                                z6 = z5;
                                r25 = r24;
                            } else {
                                r27 = r12;
                                weakReference2 = this.I0;
                                if (weakReference2 != null) {
                                    hd hdVar112 = (hd) this.I0.get();
                                    uh0 uh0VarK15 = stVar.k(this.L);
                                    st stVar110 = this.w0;
                                    stVar110.f(uh0VarK15, stVar110.k(hdVar112), 0, 5);
                                    this.I0 = null;
                                }
                                weakReference3 = this.H0;
                                if (weakReference3 != null) {
                                    hd hdVar113 = (hd) this.H0.get();
                                    hdVar4 = hdVar;
                                    uh0 uh0VarK16 = stVar.k(hdVar4);
                                    st stVar111 = this.w0;
                                    hdVar = hdVar4;
                                    stVar111.f(stVar111.k(hdVar113), uh0VarK16, 0, 5);
                                    this.H0 = null;
                                }
                                weakReference4 = this.J0;
                                if (weakReference4 == null) {
                                }
                                stVar.p();
                                r24 = r27;
                                zArr[2] = false;
                                zX = X(64);
                                R(stVar, zX);
                                size = this.q0.size();
                                i9 = 0;
                                z5 = false;
                                while (i9 < size) {
                                    xdVar = (xd) this.q0.get(i9);
                                    xdVar.R(stVar, zX);
                                    boolean z29 = zX;
                                    int i415 = size;
                                    if (xdVar.h == -1) {
                                        z5 = true;
                                    } else {
                                        z5 = true;
                                    }
                                    i9++;
                                    zX = z29;
                                    size = i415;
                                    z5 = z5;
                                }
                                z6 = z5;
                                r25 = r24;
                            }
                            if (z3) {
                                z7 = z3;
                            } else {
                                z7 = z3;
                            }
                            iMax = Math.max(this.b0, r());
                            if (iMax > r()) {
                                P(iMax);
                                r6 = 1;
                                r23[0] = 1;
                                z8 = true;
                                r17 = 1;
                            } else {
                                r6 = 1;
                                r17 = r25;
                                z8 = z6;
                            }
                            iMax2 = Math.max(this.c0, l());
                            if (iMax2 > l()) {
                                M(iMax2);
                                r23[r6] = r6;
                                ?? r113 = r6;
                                z9 = r113 == true ? 1 : 0;
                                r0 = r113;
                            } else {
                                r0 = r17;
                                z9 = z8;
                            }
                            if (r0 == 0) {
                                r3 = r0;
                                r3 = r0;
                                z13 = z9;
                                z13 = z9;
                                if (r23[0] == 2) {
                                    r3 = r0;
                                    z13 = z9;
                                    if (r() > i) {
                                        this.E0 = r6;
                                        r23[0] = r6;
                                        P(i);
                                        ?? r114 = r6;
                                        z13 = r114 == true ? 1 : 0;
                                        r3 = r114;
                                    }
                                }
                                r1 = r3;
                                r1 = r3;
                                z10 = z13;
                                z10 = z13;
                                if (r23[r6] != 2) {
                                }
                                if (i8 > i10) {
                                    z12 = false;
                                } else {
                                    z12 = z11;
                                }
                                r12 = r2;
                                i7 = i8;
                                z3 = z7;
                                z4 = z12;
                            } else {
                                r1 = r0;
                                z10 = z9;
                            }
                            i10 = 8;
                            r2 = r1;
                            z11 = z10;
                            if (i8 > i10) {
                                z12 = false;
                            } else {
                                z12 = z11;
                            }
                            r12 = r2;
                            i7 = i8;
                            z3 = z7;
                            z4 = z12;
                        }
                        r21 = r12;
                        this.q0 = arrayList12;
                        if (r21 != 0) {
                            r23[0] = i4;
                            r23[1] = i3;
                        }
                        G(stVar.m);
                    }
                    stVar = stVar4;
                }
                i3 = i14;
                i = i13;
                i4 = i15;
            }
        }
        z = false;
        if (X(64)) {
            z2 = true;
        } else {
            z2 = true;
        }
        stVar.getClass();
        stVar.h = false;
        if (this.D0 == 0) {
            c = 1;
        } else {
            c = 1;
        }
        ArrayList arrayList13 = this.q0;
        if (r23[0] != 2) {
            z3 = true;
        } else {
            z3 = true;
        }
        this.z0 = 0;
        this.A0 = 0;
        i5 = i2;
        while (i6 < i5) {
            xdVar2 = (xd) this.q0.get(i6);
            if (xdVar2 instanceof kr0) {
                ((kr0) xdVar2).S();
            }
        }
        boolean zX5 = X(64);
        r12 = z;
        i7 = 0;
        z4 = true;
        while (z4) {
            i8 = i7 + 1;
            stVar.t();
            this.z0 = 0;
            this.A0 = 0;
            h(stVar);
            while (i12 < i5) {
                ((xd) this.q0.get(i12)).h(stVar);
            }
            U(stVar);
            weakReference = this.G0;
            if (weakReference != null) {
                if (weakReference.get() != null) {
                    hd hdVar114 = (hd) this.G0.get();
                    hdVar3 = hdVar2;
                    uh0 uh0VarK17 = stVar.k(hdVar3);
                    st stVar112 = this.w0;
                    r27 = r12;
                    hdVar2 = hdVar3;
                    stVar112.f(stVar112.k(hdVar114), uh0VarK17, 0, 5);
                    this.G0 = null;
                    r27 = r27;
                } else {
                    r27 = r12;
                }
                weakReference2 = this.I0;
                if (weakReference2 != null) {
                    hd hdVar115 = (hd) this.I0.get();
                    uh0 uh0VarK18 = stVar.k(this.L);
                    st stVar113 = this.w0;
                    stVar113.f(uh0VarK18, stVar113.k(hdVar115), 0, 5);
                    this.I0 = null;
                }
                weakReference3 = this.H0;
                if (weakReference3 != null) {
                    hd hdVar116 = (hd) this.H0.get();
                    hdVar4 = hdVar;
                    uh0 uh0VarK19 = stVar.k(hdVar4);
                    st stVar114 = this.w0;
                    hdVar = hdVar4;
                    stVar114.f(stVar114.k(hdVar116), uh0VarK19, 0, 5);
                    this.H0 = null;
                }
                weakReference4 = this.J0;
                if (weakReference4 == null) {
                }
                stVar.p();
                r24 = r27;
                zArr[2] = false;
                zX = X(64);
                R(stVar, zX);
                size = this.q0.size();
                i9 = 0;
                z5 = false;
                while (i9 < size) {
                    xdVar = (xd) this.q0.get(i9);
                    xdVar.R(stVar, zX);
                    boolean z210 = zX;
                    int i416 = size;
                    if (xdVar.h == -1) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    i9++;
                    zX = z210;
                    size = i416;
                    z5 = z5;
                }
                z6 = z5;
                r25 = r24;
            } else {
                r27 = r12;
                weakReference2 = this.I0;
                if (weakReference2 != null) {
                    hd hdVar117 = (hd) this.I0.get();
                    uh0 uh0VarK110 = stVar.k(this.L);
                    st stVar115 = this.w0;
                    stVar115.f(uh0VarK110, stVar115.k(hdVar117), 0, 5);
                    this.I0 = null;
                }
                weakReference3 = this.H0;
                if (weakReference3 != null) {
                    hd hdVar118 = (hd) this.H0.get();
                    hdVar4 = hdVar;
                    uh0 uh0VarK111 = stVar.k(hdVar4);
                    st stVar116 = this.w0;
                    hdVar = hdVar4;
                    stVar116.f(stVar116.k(hdVar118), uh0VarK111, 0, 5);
                    this.H0 = null;
                }
                weakReference4 = this.J0;
                if (weakReference4 == null) {
                }
                stVar.p();
                r24 = r27;
                zArr[2] = false;
                zX = X(64);
                R(stVar, zX);
                size = this.q0.size();
                i9 = 0;
                z5 = false;
                while (i9 < size) {
                    xdVar = (xd) this.q0.get(i9);
                    xdVar.R(stVar, zX);
                    boolean z211 = zX;
                    int i417 = size;
                    if (xdVar.h == -1) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    i9++;
                    zX = z211;
                    size = i417;
                    z5 = z5;
                }
                z6 = z5;
                r25 = r24;
            }
            if (z3) {
                z7 = z3;
            } else {
                z7 = z3;
            }
            iMax = Math.max(this.b0, r());
            if (iMax > r()) {
                P(iMax);
                r6 = 1;
                r23[0] = 1;
                z8 = true;
                r17 = 1;
            } else {
                r6 = 1;
                r17 = r25;
                z8 = z6;
            }
            iMax2 = Math.max(this.c0, l());
            if (iMax2 > l()) {
                M(iMax2);
                r23[r6] = r6;
                ?? r115 = r6;
                z9 = r115 == true ? 1 : 0;
                r0 = r115;
            } else {
                r0 = r17;
                z9 = z8;
            }
            if (r0 == 0) {
                r3 = r0;
                r3 = r0;
                z13 = z9;
                z13 = z9;
                if (r23[0] == 2) {
                    r3 = r0;
                    z13 = z9;
                    if (r() > i) {
                        this.E0 = r6;
                        r23[0] = r6;
                        P(i);
                        ?? r116 = r6;
                        z13 = r116 == true ? 1 : 0;
                        r3 = r116;
                    }
                }
                r1 = r3;
                r1 = r3;
                z10 = z13;
                z10 = z13;
                if (r23[r6] != 2) {
                }
                if (i8 > i10) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                r12 = r2;
                i7 = i8;
                z3 = z7;
                z4 = z12;
            } else {
                r1 = r0;
                z10 = z9;
            }
            i10 = 8;
            r2 = r1;
            z11 = z10;
            if (i8 > i10) {
                z12 = false;
            } else {
                z12 = z11;
            }
            r12 = r2;
            i7 = i8;
            z3 = z7;
            z4 = z12;
        }
        r21 = r12;
        this.q0 = arrayList13;
        if (r21 != 0) {
            r23[0] = i4;
            r23[1] = i3;
        }
        G(stVar.m);
    }

    public final void T(int i, xd xdVar) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            ua[] uaVarArr = this.C0;
            if (i2 >= uaVarArr.length) {
                this.C0 = (ua[]) Arrays.copyOf(uaVarArr, uaVarArr.length * 2);
            }
            ua[] uaVarArr2 = this.C0;
            int i3 = this.z0;
            uaVarArr2[i3] = new ua(xdVar, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            ua[] uaVarArr3 = this.B0;
            if (i4 >= uaVarArr3.length) {
                this.B0 = (ua[]) Arrays.copyOf(uaVarArr3, uaVarArr3.length * 2);
            }
            ua[] uaVarArr4 = this.B0;
            int i5 = this.A0;
            uaVarArr4[i5] = new ua(xdVar, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void U(st stVar) {
        boolean zX = X(64);
        c(stVar, zX);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            xd xdVar = (xd) this.q0.get(i);
            boolean[] zArr = xdVar.S;
            zArr[0] = false;
            zArr[1] = false;
            if (xdVar instanceof f8) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                xd xdVar2 = (xd) this.q0.get(i2);
                if (xdVar2 instanceof f8) {
                    f8 f8Var = (f8) xdVar2;
                    for (int i3 = 0; i3 < f8Var.r0; i3++) {
                        xd xdVar3 = f8Var.q0[i3];
                        if (f8Var.t0 || xdVar3.d()) {
                            int i4 = f8Var.s0;
                            if (i4 == 0 || i4 == 1) {
                                xdVar3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                xdVar3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            xd xdVar4 = (xd) this.q0.get(i5);
            xdVar4.getClass();
            boolean z2 = xdVar4 instanceof ol;
            if (z2 || (xdVar4 instanceof rp)) {
                if (z2) {
                    hashSet.add(xdVar4);
                } else {
                    xdVar4.c(stVar, zX);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ol olVar = (ol) ((xd) it.next());
                for (int i6 = 0; i6 < olVar.r0; i6++) {
                    if (hashSet.contains(olVar.q0[i6])) {
                        olVar.c(stVar, zX);
                        hashSet.remove(olVar);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((xd) it2.next()).c(stVar, zX);
                }
                hashSet.clear();
            }
        }
        if (st.q) {
            HashSet<xd> hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                xd xdVar5 = (xd) this.q0.get(i7);
                xdVar5.getClass();
                if (!(xdVar5 instanceof ol) && !(xdVar5 instanceof rp)) {
                    hashSet2.add(xdVar5);
                }
            }
            b(this, stVar, hashSet2, this.p0[0] == 2 ? 0 : 1, false);
            for (xd xdVar6 : hashSet2) {
                va0.u(this, stVar, xdVar6);
                xdVar6.c(stVar, zX);
            }
        } else {
            for (int i8 = 0; i8 < size; i8++) {
                xd xdVar7 = (xd) this.q0.get(i8);
                if (xdVar7 instanceof yd) {
                    int[] iArr = xdVar7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        xdVar7.N(1);
                    }
                    if (i10 == 2) {
                        xdVar7.O(1);
                    }
                    xdVar7.c(stVar, zX);
                    if (i9 == 2) {
                        xdVar7.N(i9);
                    }
                    if (i10 == 2) {
                        xdVar7.O(i10);
                    }
                } else {
                    va0.u(this, stVar, xdVar7);
                    if (!(xdVar7 instanceof ol) && !(xdVar7 instanceof rp)) {
                        xdVar7.c(stVar, zX);
                    }
                }
            }
        }
        if (this.z0 > 0) {
            vt.d(this, stVar, null, 0);
        }
        if (this.A0 > 0) {
            vt.d(this, stVar, null, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    public final boolean V(int i, boolean z) {
        boolean z2;
        bh bhVar;
        int iL;
        boolean z3 = true;
        boolean z4 = z & true;
        pg pgVar = this.s0;
        yd ydVar = pgVar.a;
        int iK = ydVar.k(0);
        int iK2 = ydVar.k(1);
        int iS = ydVar.s();
        int iT = ydVar.t();
        ArrayList<mr0> arrayList = pgVar.e;
        if (z4 && (iK == 2 || iK2 == 2)) {
            for (mr0 mr0Var : arrayList) {
                if (mr0Var.f == i && !mr0Var.k()) {
                    z4 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z4 && iK == 2) {
                    ydVar.N(1);
                    ydVar.P(pgVar.d(ydVar, 0));
                    bhVar = ydVar.d.e;
                    iL = ydVar.r();
                    bhVar.d(iL);
                }
            } else if (z4 && iK2 == 2) {
                ydVar.O(1);
                ydVar.M(pgVar.d(ydVar, 1));
                bhVar = ydVar.e.e;
                iL = ydVar.l();
                bhVar.d(iL);
            }
        }
        int[] iArr = ydVar.p0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int iR = ydVar.r() + iS;
                ydVar.d.i.d(iR);
                ydVar.d.e.d(iR - iS);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int iL2 = ydVar.l() + iT;
                ydVar.e.i.d(iL2);
                ydVar.e.e.d(iL2 - iT);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        pgVar.g();
        for (mr0 mr0Var2 : arrayList) {
            if (mr0Var2.f == i && (mr0Var2.b != ydVar || mr0Var2.g)) {
                mr0Var2.e();
            }
        }
        for (mr0 mr0Var3 : arrayList) {
            if (mr0Var3.f == i && (z2 || mr0Var3.b != ydVar)) {
                if (!mr0Var3.h.j || !mr0Var3.i.j || (!(mr0Var3 instanceof va) && !mr0Var3.e.j)) {
                    z3 = false;
                    break;
                }
            }
        }
        ydVar.N(iK);
        ydVar.O(iK2);
        return z3;
    }

    public final boolean X(int i) {
        return (this.D0 & i) == i;
    }

    @Override // x.xd
    public final void o(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.V);
        sb.append("\n");
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            ((xd) it.next()).o(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
