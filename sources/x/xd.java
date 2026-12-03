package x;

import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class xd {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final hd I;
    public final hd J;
    public final hd K;
    public final hd L;
    public final hd M;
    public final hd N;
    public final hd O;
    public final hd P;
    public final hd[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public xd T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public va b;
    public int b0;
    public va c;
    public int c0;
    public float d0;
    public float e0;
    public Object f0;
    public int g0;
    public String h0;
    public int i0;
    public String j;
    public int j0;
    public boolean k;
    public final float[] k0;
    public boolean l;
    public final xd[] l0;
    public boolean m;
    public final xd[] m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public int p;
    public final int[] p0;
    public int q;
    public int r;
    public int s;
    public final int[] t;
    public int u;
    public int v;
    public float w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f59x;
    public int y;
    public float z;
    public boolean a = false;
    public gq d = null;
    public to0 e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public xd() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.f59x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = Float.NaN;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        hd hdVar = new hd(this, 2);
        this.I = hdVar;
        hd hdVar2 = new hd(this, 3);
        this.J = hdVar2;
        hd hdVar3 = new hd(this, 4);
        this.K = hdVar3;
        hd hdVar4 = new hd(this, 5);
        this.L = hdVar4;
        hd hdVar5 = new hd(this, 6);
        this.M = hdVar5;
        hd hdVar6 = new hd(this, 8);
        this.N = hdVar6;
        hd hdVar7 = new hd(this, 9);
        this.O = hdVar7;
        hd hdVar8 = new hd(this, 7);
        this.P = hdVar8;
        this.Q = new hd[]{hdVar, hdVar3, hdVar2, hdVar4, hdVar5, hdVar8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        this.g0 = 0;
        this.h0 = null;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.l0 = new xd[]{null, null};
        this.m0 = new xd[]{null, null};
        this.n0 = -1;
        this.o0 = -1;
        arrayList.add(hdVar);
        arrayList.add(hdVar2);
        arrayList.add(hdVar3);
        arrayList.add(hdVar4);
        arrayList.add(hdVar6);
        arrayList.add(hdVar7);
        arrayList.add(hdVar8);
        arrayList.add(hdVar5);
    }

    public static void H(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void I(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void p(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f, int i6) {
        sb.append(str);
        sb.append(" :  {\n");
        String strT = th0.t(i6);
        if (!"FIXED".equals(strT)) {
            th0.o(sb, "      behavior", " :   ", strT, ",\n");
        }
        H(i, 0, "      size", sb);
        H(i2, 0, "      min", sb);
        H(i3, Integer.MAX_VALUE, "      max", sb);
        H(i4, 0, "      matchMin", sb);
        H(i5, 0, "      matchDef", sb);
        I(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void q(StringBuilder sb, String str, hd hdVar) {
        if (hdVar.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(hdVar.f);
        sb.append("'");
        if (hdVar.h != Integer.MIN_VALUE || hdVar.g != 0) {
            sb.append(",");
            sb.append(hdVar.g);
            if (hdVar.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(hdVar.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public final boolean A() {
        return this.g && this.g0 != 8;
    }

    public boolean B() {
        return this.k || (this.I.c && this.K.c);
    }

    public boolean C() {
        return this.l || (this.J.c && this.L.c);
    }

    public void D() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = Float.NaN;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        int[] iArr = this.p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f0 = null;
        this.g0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.f59x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void E() {
        xd xdVar = this.T;
        if (xdVar != null && (xdVar instanceof yd)) {
            ((yd) xdVar).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((hd) arrayList.get(i)).j();
        }
    }

    public final void F() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            hd hdVar = (hd) arrayList.get(i);
            hdVar.c = false;
            hdVar.b = 0;
        }
    }

    public void G(aj0 aj0Var) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void J(int i) {
        this.a0 = i;
        this.E = i > 0;
    }

    public final void K(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        this.k = true;
    }

    public final void L(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.Z = i;
        this.V = i2 - i;
        if (this.E) {
            this.M.l(i + this.a0);
        }
        this.l = true;
    }

    public final void M(int i) {
        this.V = i;
        int i2 = this.c0;
        if (i < i2) {
            this.V = i2;
        }
    }

    public final void N(int i) {
        this.p0[0] = i;
    }

    public final void O(int i) {
        this.p0[1] = i;
    }

    public final void P(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public void Q(boolean z, boolean z2) {
        int i;
        int i2;
        gq gqVar = this.d;
        boolean z3 = z & gqVar.g;
        to0 to0Var = this.e;
        boolean z4 = z2 & to0Var.g;
        int i3 = gqVar.h.g;
        int i4 = to0Var.h.g;
        int i5 = gqVar.i.g;
        int i6 = to0Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.Y = i3;
        }
        if (z4) {
            this.Z = i4;
        }
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.U)) {
                i8 = i2;
            }
            this.U = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.U = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.V)) {
                i9 = i;
            }
            this.V = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.V = i11;
            }
        }
    }

    public void R(st stVar, boolean z) {
        int i;
        int i2;
        to0 to0Var;
        gq gqVar;
        hd hdVar = this.I;
        stVar.getClass();
        int iN = st.n(hdVar);
        int iN2 = st.n(this.J);
        int iN3 = st.n(this.K);
        int iN4 = st.n(this.L);
        if (z && (gqVar = this.d) != null) {
            qg qgVar = gqVar.h;
            if (qgVar.j) {
                qg qgVar2 = gqVar.i;
                if (qgVar2.j) {
                    iN = qgVar.g;
                    iN3 = qgVar2.g;
                }
            }
        }
        if (z && (to0Var = this.e) != null) {
            qg qgVar3 = to0Var.h;
            if (qgVar3.j) {
                qg qgVar4 = to0Var.i;
                if (qgVar4.j) {
                    iN2 = qgVar3.g;
                    iN4 = qgVar4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.U)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.V)) {
            i5 = i;
        }
        this.U = i4;
        this.V = i5;
        int i7 = this.c0;
        if (i5 < i7) {
            this.V = i7;
        }
        int i8 = this.b0;
        if (i4 < i8) {
            this.U = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && i6 == 3) {
            this.U = Math.min(this.U, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.U;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.V;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void b(yd ydVar, st stVar, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            va0.u(ydVar, stVar, this);
            hashSet.remove(this);
            c(stVar, ydVar.X(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.I.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((hd) it.next()).d.b(ydVar, stVar, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.K.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((hd) it2.next()).d.b(ydVar, stVar, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((hd) it3.next()).d.b(ydVar, stVar, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.L.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((hd) it4.next()).d.b(ydVar, stVar, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.M.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((hd) it5.next()).d.b(ydVar, stVar, hashSet, i, true);
            }
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19981. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public void c(x.st r63, boolean r64) {
        /*
            Method dump skipped, instruction units count: 1998
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.xd.c(x.st, boolean):void");
    }

    public boolean d() {
        return this.g0 != 8;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0204 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x039a  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:228:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:230:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:242:0x0413  */
    /* JADX WARN: Code duplicated, block: B:251:0x0435  */
    /* JADX WARN: Code duplicated, block: B:261:0x044d  */
    /* JADX WARN: Code duplicated, block: B:264:0x0453  */
    /* JADX WARN: Code duplicated, block: B:265:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:268:0x045b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:273:0x0464  */
    /* JADX WARN: Code duplicated, block: B:275:0x0468  */
    /* JADX WARN: Code duplicated, block: B:278:0x046e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0472  */
    /* JADX WARN: Code duplicated, block: B:282:0x0476  */
    /* JADX WARN: Code duplicated, block: B:283:0x0478  */
    /* JADX WARN: Code duplicated, block: B:286:0x0480  */
    /* JADX WARN: Code duplicated, block: B:288:0x0486 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:292:0x048e  */
    /* JADX WARN: Code duplicated, block: B:293:0x0490  */
    /* JADX WARN: Code duplicated, block: B:296:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:299:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:301:0x04af  */
    /* JADX WARN: Code duplicated, block: B:303:0x04b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:310:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:315:0x04d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:354:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    public final void e(st stVar, boolean z, boolean z2, boolean z3, boolean z4, uh0 uh0Var, uh0 uh0Var2, int i, boolean z5, hd hdVar, hd hdVar2, int i2, int i3, int i4, int i5, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i6, int i7, int i8, int i9, float f2, boolean z11) {
        int iMin;
        int i10;
        int i11;
        uh0 uh0VarK;
        uh0 uh0VarK2;
        char c;
        char c2;
        hd hdVar3;
        uh0 uh0Var3;
        boolean z12;
        boolean z13;
        boolean z14;
        int i12;
        int i13;
        boolean z15;
        boolean z16;
        boolean z17;
        uh0 uh0Var4;
        boolean z18;
        boolean z19;
        uh0 uh0Var5;
        xd xdVar;
        int iMax;
        int i14;
        int iE;
        int i15;
        int iMin2;
        int i16;
        HashSet hashSet;
        int i17;
        boolean z20;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z21;
        boolean z22;
        int i22;
        int i23 = i8;
        int i24 = i9;
        uh0 uh0VarK3 = stVar.k(hdVar);
        uh0 uh0VarK4 = stVar.k(hdVar2);
        uh0 uh0VarK5 = stVar.k(hdVar.f);
        uh0 uh0VarK6 = stVar.k(hdVar2.f);
        boolean zH = hdVar.h();
        boolean zH2 = hdVar2.h();
        boolean zH3 = this.P.h();
        int i25 = zH2 ? (zH ? 1 : 0) + 1 : zH ? 1 : 0;
        if (zH3) {
            i25++;
        }
        int i26 = i25;
        int i27 = z6 ? 3 : i6;
        if (i == 0) {
            throw null;
        }
        int i28 = i - 1;
        boolean z23 = (i28 == 0 || i28 == 1 || i28 != 2 || i27 == 4) ? false : true;
        int i29 = this.h;
        boolean z24 = z23;
        if (i29 != -1 && z) {
            this.h = -1;
            i3 = i29;
            z24 = false;
        }
        int i30 = this.i;
        if (i30 == -1 || z) {
            i30 = i3;
        } else {
            this.i = -1;
            z24 = false;
        }
        int i31 = i30;
        if (this.g0 == 8) {
            iMin = 0;
            z24 = false;
        } else {
            iMin = i31;
        }
        if (z11) {
            if (!zH && !zH2 && !zH3) {
                stVar.d(uh0VarK3, i2);
            } else if (zH && !zH2) {
                i10 = 8;
                stVar.e(uh0VarK3, uh0VarK5, hdVar.e(), 8);
            }
            i10 = 8;
        } else {
            i10 = 8;
        }
        if (z24) {
            if (i26 == 2 || z6 || !(i27 == 1 || i27 == 0)) {
                if (i23 == -2) {
                    i23 = iMin;
                }
                if (i24 == -2) {
                    i24 = iMin;
                }
                if (iMin > 0 && i27 != 1) {
                    iMin = 0;
                }
                if (i23 > 0) {
                    stVar.f(uh0VarK4, uh0VarK3, i23, 8);
                    iMin = Math.max(iMin, i23);
                }
                if (i24 > 0) {
                    if (!z2 || i27 != 1) {
                        stVar.g(uh0VarK4, uh0VarK3, i24, 8);
                    }
                    iMin = Math.min(iMin, i24);
                }
                if (i27 == 1) {
                    if (z2) {
                        stVar.e(uh0VarK4, uh0VarK3, iMin, 8);
                    } else {
                        stVar.e(uh0VarK4, uh0VarK3, iMin, 5);
                        stVar.g(uh0VarK4, uh0VarK3, iMin, 8);
                    }
                } else if (i27 == 2) {
                    int i32 = hdVar.e;
                    if (i32 == 3 || i32 == 5) {
                        uh0VarK = stVar.k(this.T.j(3));
                        uh0VarK2 = stVar.k(this.T.j(5));
                    } else {
                        uh0VarK = stVar.k(this.T.j(2));
                        uh0VarK2 = stVar.k(this.T.j(4));
                    }
                    g7 g7VarL = stVar.l();
                    g7VarL.d.e(uh0VarK4, -1.0f);
                    g7VarL.d.e(uh0VarK3, 1.0f);
                    g7VarL.d.e(uh0VarK2, f2);
                    g7VarL.d.e(uh0VarK, -f2);
                    stVar.c(g7VarL);
                    if (z2) {
                        z24 = false;
                    }
                    i11 = i23;
                } else {
                    i26 = i26 == true ? 1 : 0;
                    i11 = i23;
                    z4 = true;
                }
            } else {
                int iMax2 = Math.max(i23, iMin);
                if (i24 > 0) {
                    iMax2 = Math.min(i24, iMax2);
                }
                stVar.e(uh0VarK4, uh0VarK3, iMax2, 8);
                z4 = z4;
                i26 = i26 == true ? 1 : 0;
                i11 = i23;
                z24 = false;
            }
            if (z11) {
                c = 1;
                c2 = 2;
            } else {
                if (z8) {
                    if (!zH || zH2 || zH3) {
                        if (zH || zH2) {
                            if (zH && zH2) {
                                uh0Var3 = uh0VarK6;
                                stVar.e(uh0VarK4, uh0Var3, -hdVar2.e(), 8);
                                if (z2) {
                                    stVar.f(uh0VarK3, uh0Var, 0, 5);
                                    hdVar2 = hdVar2;
                                    i14 = 5;
                                    uh0Var5 = uh0Var3;
                                    uh0VarK4 = uh0VarK4;
                                    z4 = z4;
                                }
                                z19 = z2;
                                i22 = i14;
                            } else {
                                uh0Var3 = uh0VarK6;
                                if (!zH && zH2) {
                                    xd xdVar2 = hdVar.f.d;
                                    hdVar2 = hdVar2;
                                    xd xdVar3 = hdVar2.f.d;
                                    xd xdVar4 = this.T;
                                    int i33 = 6;
                                    if (z24) {
                                        if (i27 == 0) {
                                            if (i24 != 0 || i11 != 0) {
                                                i20 = 5;
                                                i21 = 5;
                                                z21 = true;
                                                z22 = false;
                                                z13 = true;
                                            } else if (uh0VarK5.k && uh0Var3.k) {
                                                stVar.e(uh0VarK3, uh0VarK5, hdVar.e(), 8);
                                                stVar.e(uh0VarK4, uh0Var3, -hdVar2.e(), 8);
                                                return;
                                            } else {
                                                i20 = 8;
                                                i21 = 8;
                                                z21 = false;
                                                z22 = true;
                                                z13 = false;
                                            }
                                            if ((xdVar2 instanceof f8) || (xdVar3 instanceof f8)) {
                                                i12 = i20;
                                                i27 = i27;
                                                z14 = z21;
                                                z15 = z22;
                                                z12 = true;
                                                i13 = 4;
                                                uh0Var2 = uh0Var2;
                                                i33 = 6;
                                            } else {
                                                i12 = i20;
                                                z14 = z21;
                                                z15 = z22;
                                                z12 = true;
                                                i33 = 6;
                                                i13 = i21;
                                                i27 = i27;
                                                uh0Var2 = uh0Var2;
                                            }
                                        } else {
                                            if (i27 == 2) {
                                                if ((xdVar2 instanceof f8) || (xdVar3 instanceof f8)) {
                                                    i12 = 5;
                                                } else {
                                                    i27 = i27;
                                                    i33 = 6;
                                                    i12 = 5;
                                                    z12 = true;
                                                    i13 = 5;
                                                }
                                                z13 = true;
                                                z14 = true;
                                                z15 = false;
                                                uh0Var2 = uh0Var2;
                                            } else if (i27 == 1) {
                                                i12 = 8;
                                            } else if (i27 == 3) {
                                                i27 = i27;
                                                if (this.A == -1) {
                                                    uh0Var2 = uh0Var2;
                                                    i12 = 8;
                                                    z12 = true;
                                                    if (z9) {
                                                        i33 = z2 ? 5 : 4;
                                                    } else {
                                                        i33 = 8;
                                                    }
                                                    i13 = 5;
                                                    z13 = true;
                                                    z14 = true;
                                                    z15 = true;
                                                } else if (z6) {
                                                    if (i7 != 2) {
                                                        z12 = true;
                                                        if (i7 != 1) {
                                                            i12 = 8;
                                                            i19 = 5;
                                                        }
                                                        i13 = i19;
                                                        z13 = z12;
                                                        z14 = z13;
                                                        z15 = z14;
                                                        i33 = 6;
                                                        uh0Var2 = uh0Var2;
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    i12 = 5;
                                                    i19 = 4;
                                                    i13 = i19;
                                                    z13 = z12;
                                                    z14 = z13;
                                                    z15 = z14;
                                                    i33 = 6;
                                                    uh0Var2 = uh0Var2;
                                                } else {
                                                    z12 = true;
                                                    if (i24 > 0) {
                                                        uh0Var2 = uh0Var2;
                                                        z13 = true;
                                                        z14 = true;
                                                        z15 = true;
                                                        i33 = 6;
                                                        i12 = 5;
                                                        i13 = 5;
                                                    } else {
                                                        if (i24 != 0 || i11 != 0) {
                                                            z13 = true;
                                                            z14 = true;
                                                            z15 = true;
                                                            i12 = 5;
                                                        } else if (z9) {
                                                            i12 = (xdVar2 == xdVar4 || xdVar3 == xdVar4) ? 5 : 4;
                                                            z13 = true;
                                                            z14 = true;
                                                            z15 = true;
                                                        } else {
                                                            uh0Var2 = uh0Var2;
                                                            z13 = true;
                                                            z14 = true;
                                                            z15 = true;
                                                            i33 = 6;
                                                            i12 = 5;
                                                            i13 = 8;
                                                        }
                                                        i13 = 4;
                                                    }
                                                }
                                            } else {
                                                z12 = true;
                                                i12 = 5;
                                                i13 = 4;
                                                z13 = false;
                                                z14 = false;
                                            }
                                            z12 = true;
                                            i13 = 4;
                                            z13 = true;
                                            z14 = true;
                                            z15 = false;
                                            uh0Var2 = uh0Var2;
                                        }
                                        if (z13 || uh0VarK5 != uh0Var3 || xdVar2 == xdVar4) {
                                            z16 = z13;
                                            z17 = z12;
                                        } else {
                                            z17 = false;
                                            z16 = false;
                                        }
                                        if (z14) {
                                            if (z24 && !z7 && !z9 && uh0VarK5 == uh0Var && uh0Var3 == uh0Var2) {
                                                z19 = false;
                                                i18 = 8;
                                                i17 = 8;
                                                z20 = false;
                                            } else {
                                                i17 = i33;
                                                z20 = z17;
                                                z19 = z2;
                                                i18 = i12;
                                            }
                                            z18 = true;
                                            uh0Var4 = uh0VarK4;
                                            stVar.b(uh0VarK3, uh0VarK5, hdVar.e(), f, uh0Var3, uh0VarK4, hdVar2.e(), i17);
                                            i12 = i18;
                                            z17 = z20;
                                        } else {
                                            uh0Var4 = uh0VarK4;
                                            z18 = z12;
                                            z19 = z2;
                                        }
                                        if (this.g0 != 8 && ((hashSet = hdVar2.a) == null || hashSet.size() <= 0)) {
                                            return;
                                        }
                                        uh0Var5 = uh0Var3;
                                        if (z16) {
                                            if (z19 && uh0VarK5 != uh0Var5 && !z24 && ((xdVar2 instanceof f8) || (xdVar3 instanceof f8))) {
                                                i12 = 6;
                                            }
                                            stVar.f(uh0VarK3, uh0VarK5, hdVar.e(), i12);
                                            uh0VarK4 = uh0Var4;
                                            stVar.g(uh0VarK4, uh0Var5, -hdVar2.e(), i12);
                                        } else {
                                            uh0VarK4 = uh0Var4;
                                        }
                                        if (z19 || !z10 || (xdVar2 instanceof f8) || (xdVar3 instanceof f8)) {
                                            xdVar = xdVar4;
                                        } else {
                                            xdVar = xdVar4;
                                            if (xdVar3 != xdVar) {
                                                i12 = 6;
                                                iMax = 6;
                                                z17 = z18;
                                            }
                                            if (z17) {
                                                if (z15 && (!z9 || z3)) {
                                                    if (xdVar2 != xdVar && xdVar3 != xdVar) {
                                                        i33 = iMax;
                                                    }
                                                    if ((xdVar2 instanceof rp) || (xdVar3 instanceof rp)) {
                                                        i33 = 5;
                                                    }
                                                    if ((xdVar2 instanceof f8) || (xdVar3 instanceof f8)) {
                                                        i33 = 5;
                                                    }
                                                    if (z9) {
                                                        i16 = 5;
                                                    } else {
                                                        i16 = i33;
                                                    }
                                                    iMax = Math.max(i16, iMax);
                                                }
                                                if (z19) {
                                                    iMin2 = Math.min(i12, iMax);
                                                    if (z6 || z9 || !(xdVar2 == xdVar || xdVar3 == xdVar)) {
                                                        i15 = iMin2;
                                                    } else {
                                                        i15 = 4;
                                                    }
                                                } else {
                                                    i15 = iMax;
                                                }
                                                stVar.e(uh0VarK3, uh0VarK5, hdVar.e(), i15);
                                                stVar.e(uh0VarK4, uh0Var5, -hdVar2.e(), i15);
                                            }
                                            if (z19) {
                                                if (uh0Var == uh0VarK5) {
                                                    iE = hdVar.e();
                                                } else {
                                                    iE = 0;
                                                }
                                                if (uh0VarK5 != uh0Var) {
                                                    stVar.f(uh0VarK3, uh0Var, iE, 5);
                                                }
                                            }
                                            if (z19 || !z24 || i4 != 0 || i11 != 0) {
                                                i14 = 5;
                                            } else if (z24 && i27 == 3) {
                                                stVar.f(uh0VarK4, uh0VarK3, 0, 8);
                                                i14 = 5;
                                            } else {
                                                i14 = 5;
                                                stVar.f(uh0VarK4, uh0VarK3, 0, 5);
                                            }
                                        }
                                        iMax = i13;
                                        if (z17) {
                                            if (z15) {
                                                if (xdVar2 != xdVar) {
                                                    i33 = iMax;
                                                }
                                                if (xdVar2 instanceof rp) {
                                                    i33 = 5;
                                                } else {
                                                    i33 = 5;
                                                }
                                                if (xdVar2 instanceof f8) {
                                                    i33 = 5;
                                                } else {
                                                    i33 = 5;
                                                }
                                                if (z9) {
                                                    i16 = 5;
                                                } else {
                                                    i16 = i33;
                                                }
                                                iMax = Math.max(i16, iMax);
                                            }
                                            if (z19) {
                                                iMin2 = Math.min(i12, iMax);
                                                if (z6) {
                                                    i15 = iMin2;
                                                } else {
                                                    i15 = iMin2;
                                                }
                                            } else {
                                                i15 = iMax;
                                            }
                                            stVar.e(uh0VarK3, uh0VarK5, hdVar.e(), i15);
                                            stVar.e(uh0VarK4, uh0Var5, -hdVar2.e(), i15);
                                        }
                                        if (z19) {
                                            if (uh0Var == uh0VarK5) {
                                                iE = hdVar.e();
                                            } else {
                                                iE = 0;
                                            }
                                            if (uh0VarK5 != uh0Var) {
                                                stVar.f(uh0VarK3, uh0Var, iE, 5);
                                            }
                                        }
                                        if (z19) {
                                            i14 = 5;
                                        } else {
                                            i14 = 5;
                                        }
                                    } else {
                                        z12 = true;
                                        if (uh0VarK5.k && uh0Var3.k) {
                                            stVar.b(uh0VarK3, uh0VarK5, hdVar.e(), f, uh0Var3, uh0VarK4, hdVar2.e(), 8);
                                            if (z2 && z4) {
                                                int iE2 = hdVar2.f != null ? hdVar2.e() : 0;
                                                if (uh0Var3 != uh0Var2) {
                                                    stVar.f(uh0Var2, uh0VarK4, iE2, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        z13 = true;
                                        z14 = true;
                                        i12 = 5;
                                        i13 = 4;
                                    }
                                    z15 = false;
                                    if (z13) {
                                        z16 = z13;
                                        z17 = z12;
                                    } else {
                                        z16 = z13;
                                        z17 = z12;
                                    }
                                    if (z14) {
                                        if (z24) {
                                            i17 = i33;
                                            z20 = z17;
                                            z19 = z2;
                                            i18 = i12;
                                        } else {
                                            i17 = i33;
                                            z20 = z17;
                                            z19 = z2;
                                            i18 = i12;
                                        }
                                        z18 = true;
                                        uh0Var4 = uh0VarK4;
                                        stVar.b(uh0VarK3, uh0VarK5, hdVar.e(), f, uh0Var3, uh0VarK4, hdVar2.e(), i17);
                                        i12 = i18;
                                        z17 = z20;
                                    } else {
                                        uh0Var4 = uh0VarK4;
                                        z18 = z12;
                                        z19 = z2;
                                    }
                                    if (this.g0 != 8) {
                                    }
                                    uh0Var5 = uh0Var3;
                                    if (z16) {
                                        if (z19) {
                                            i12 = 6;
                                        }
                                        stVar.f(uh0VarK3, uh0VarK5, hdVar.e(), i12);
                                        uh0VarK4 = uh0Var4;
                                        stVar.g(uh0VarK4, uh0Var5, -hdVar2.e(), i12);
                                    } else {
                                        uh0VarK4 = uh0Var4;
                                    }
                                    if (z19) {
                                        xdVar = xdVar4;
                                        iMax = i13;
                                    } else {
                                        xdVar = xdVar4;
                                        iMax = i13;
                                    }
                                    if (z17) {
                                        if (z15) {
                                            if (xdVar2 != xdVar) {
                                                i33 = iMax;
                                            }
                                            if (xdVar2 instanceof rp) {
                                                i33 = 5;
                                            } else {
                                                i33 = 5;
                                            }
                                            if (xdVar2 instanceof f8) {
                                                i33 = 5;
                                            } else {
                                                i33 = 5;
                                            }
                                            if (z9) {
                                                i16 = 5;
                                            } else {
                                                i16 = i33;
                                            }
                                            iMax = Math.max(i16, iMax);
                                        }
                                        if (z19) {
                                            iMin2 = Math.min(i12, iMax);
                                            if (z6) {
                                                i15 = iMin2;
                                            } else {
                                                i15 = iMin2;
                                            }
                                        } else {
                                            i15 = iMax;
                                        }
                                        stVar.e(uh0VarK3, uh0VarK5, hdVar.e(), i15);
                                        stVar.e(uh0VarK4, uh0Var5, -hdVar2.e(), i15);
                                    }
                                    if (z19) {
                                        if (uh0Var == uh0VarK5) {
                                            iE = hdVar.e();
                                        } else {
                                            iE = 0;
                                        }
                                        if (uh0VarK5 != uh0Var) {
                                            stVar.f(uh0VarK3, uh0Var, iE, 5);
                                        }
                                    }
                                    if (z19) {
                                        i14 = 5;
                                    } else {
                                        i14 = 5;
                                    }
                                }
                                i22 = i14;
                            }
                            uh0Var5 = uh0Var3;
                        } else {
                            z19 = z2;
                            hdVar2 = hdVar2;
                            uh0VarK4 = uh0VarK4;
                            z4 = z4;
                            i22 = (z2 && (hdVar.f.d instanceof f8)) ? 8 : 5;
                            uh0Var5 = uh0VarK6;
                        }
                        if (z19 || !z4) {
                            return;
                        }
                        int iE3 = hdVar2.f != null ? hdVar2.e() : 0;
                        if (uh0Var5 != uh0Var2) {
                            stVar.f(uh0Var2, uh0VarK4, iE3, i22);
                            return;
                        }
                        return;
                    }
                    uh0Var5 = uh0VarK6;
                    i14 = 5;
                    z19 = z2;
                    i22 = i14;
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                c = 1;
            }
            if (i26 >= c2 && z2 && z4) {
                stVar.f(uh0VarK3, uh0Var, 0, 8);
                hd hdVar4 = this.M;
                char c3 = (z || hdVar4.f == null) ? c : (char) 0;
                if (!z && (hdVar3 = hdVar4.f) != null) {
                    xd xdVar5 = hdVar3.d;
                    if (xdVar5.W == 0.0f) {
                        return;
                    }
                    int[] iArr = xdVar5.p0;
                    if (iArr[0] != 3 || iArr[c] != 3) {
                        return;
                    }
                } else if (c3 == 0) {
                    return;
                }
                stVar.f(uh0Var2, uh0VarK4, 0, 8);
                return;
            }
            return;
        }
        if (z5) {
            stVar.e(uh0VarK4, uh0VarK3, 0, 3);
            if (i4 > 0) {
                stVar.f(uh0VarK4, uh0VarK3, i4, i10);
            }
            if (i5 < Integer.MAX_VALUE) {
                stVar.g(uh0VarK4, uh0VarK3, i5, i10);
            }
        } else {
            stVar.e(uh0VarK4, uh0VarK3, iMin, i10);
        }
        i11 = i23;
        if (z11) {
            c = 1;
            c2 = 2;
        } else {
            if (z8) {
                if (zH) {
                    if (zH) {
                    }
                    if (zH) {
                        uh0Var3 = uh0VarK6;
                        if (!zH) {
                        }
                        uh0Var5 = uh0Var3;
                        i14 = 5;
                        z19 = z2;
                    } else {
                        uh0Var3 = uh0VarK6;
                        if (!zH) {
                        }
                        uh0Var5 = uh0Var3;
                        i14 = 5;
                        z19 = z2;
                    }
                    i22 = i14;
                } else {
                    if (zH) {
                    }
                    if (zH) {
                        uh0Var3 = uh0VarK6;
                        if (!zH) {
                        }
                        uh0Var5 = uh0Var3;
                        i14 = 5;
                        z19 = z2;
                    } else {
                        uh0Var3 = uh0VarK6;
                        if (!zH) {
                        }
                        uh0Var5 = uh0Var3;
                        i14 = 5;
                        z19 = z2;
                    }
                    i22 = i14;
                }
                if (z19) {
                    return;
                } else {
                    return;
                }
            }
            c2 = 2;
            c = 1;
        }
        if (i26 >= c2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x015d A[PHI: r11 r13
  0x015d: PHI (r11v3 x.hd) = (r11v2 x.hd), (r11v5 x.hd) binds: [B:80:0x0188, B:71:0x015b] A[DONT_GENERATE, DONT_INLINE]
  0x015d: PHI (r13v6 x.hd) = (r13v5 x.hd), (r13v8 x.hd) binds: [B:80:0x0188, B:71:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void f(int i, xd xdVar, int i2, int i3) {
        hd hdVarF;
        hd hdVarJ;
        hd hdVarJ2;
        hd hdVarJ3;
        boolean z;
        if (i == 7) {
            if (i2 == 7) {
                hd hdVarJ4 = j(2);
                hd hdVarJ5 = j(4);
                hd hdVarJ6 = j(3);
                hd hdVarJ7 = j(5);
                boolean z2 = true;
                if ((hdVarJ4 == null || !hdVarJ4.h()) && (hdVarJ5 == null || !hdVarJ5.h())) {
                    f(2, xdVar, 2, 0);
                    f(4, xdVar, 4, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((hdVarJ6 == null || !hdVarJ6.h()) && (hdVarJ7 == null || !hdVarJ7.h())) {
                    f(3, xdVar, 3, 0);
                    f(5, xdVar, 5, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    hdVarJ2 = j(7);
                    hdVarJ3 = xdVar.j(7);
                } else if (z) {
                    hdVarJ2 = j(8);
                    hdVarJ3 = xdVar.j(8);
                } else {
                    if (!z2) {
                        return;
                    }
                    hdVarJ2 = j(9);
                    hdVarJ3 = xdVar.j(9);
                }
            } else {
                if (i2 == 2 || i2 == 4) {
                    f(2, xdVar, i2, 0);
                    f(4, xdVar, i2, 0);
                } else {
                    if (i2 != 3 && i2 != 5) {
                        return;
                    }
                    f(3, xdVar, i2, 0);
                    f(5, xdVar, i2, 0);
                }
                hdVarJ2 = j(7);
                hdVarJ3 = xdVar.j(i2);
            }
        } else if (i == 8 && (i2 == 2 || i2 == 4)) {
            hd hdVarJ8 = j(2);
            hdVarJ3 = xdVar.j(i2);
            hd hdVarJ9 = j(4);
            hdVarJ8.a(hdVarJ3, 0);
            hdVarJ9.a(hdVarJ3, 0);
            hdVarJ2 = j(8);
        } else {
            if (i == 9 && (i2 == 3 || i2 == 5)) {
                hd hdVarJ10 = xdVar.j(i2);
                j(3).a(hdVarJ10, 0);
                j(5).a(hdVarJ10, 0);
                j(9).a(hdVarJ10, 0);
                return;
            }
            if (i == 8 && i2 == 8) {
                j(2).a(xdVar.j(2), 0);
                j(4).a(xdVar.j(4), 0);
                hdVarJ2 = j(8);
            } else {
                if (i != 9 || i2 != 9) {
                    hd hdVarJ11 = j(i);
                    hd hdVarJ12 = xdVar.j(i2);
                    if (hdVarJ11.i(hdVarJ12)) {
                        if (i == 6) {
                            hd hdVarJ13 = j(3);
                            hd hdVarJ14 = j(5);
                            if (hdVarJ13 != null) {
                                hdVarJ13.j();
                            }
                            if (hdVarJ14 != null) {
                                hdVarJ14.j();
                            }
                        } else if (i == 3 || i == 5) {
                            hd hdVarJ15 = j(6);
                            if (hdVarJ15 != null) {
                                hdVarJ15.j();
                            }
                            hd hdVarJ16 = j(7);
                            if (hdVarJ16.f != hdVarJ12) {
                                hdVarJ16.j();
                            }
                            hdVarF = j(i).f();
                            hdVarJ = j(9);
                            if (hdVarJ.h()) {
                                hdVarF.j();
                                hdVarJ.j();
                            }
                        } else if (i == 2 || i == 4) {
                            hd hdVarJ17 = j(7);
                            if (hdVarJ17.f != hdVarJ12) {
                                hdVarJ17.j();
                            }
                            hdVarF = j(i).f();
                            hdVarJ = j(8);
                            if (hdVarJ.h()) {
                                hdVarF.j();
                                hdVarJ.j();
                            }
                        }
                        hdVarJ11.a(hdVarJ12, i3);
                        return;
                    }
                    return;
                }
                j(3).a(xdVar.j(3), 0);
                j(5).a(xdVar.j(5), 0);
                hdVarJ2 = j(9);
            }
            hdVarJ3 = xdVar.j(i2);
        }
        hdVarJ2.a(hdVarJ3, 0);
    }

    public final void g(hd hdVar, hd hdVar2, int i) {
        if (hdVar.d == this) {
            f(hdVar.e, hdVar2.d, hdVar2.e, i);
        }
    }

    public final void h(st stVar) {
        stVar.k(this.I);
        stVar.k(this.J);
        stVar.k(this.K);
        stVar.k(this.L);
        if (this.a0 > 0) {
            stVar.k(this.M);
        }
    }

    public final void i() {
        if (this.d == null) {
            gq gqVar = new gq(this);
            gqVar.h.e = 4;
            gqVar.i.e = 5;
            gqVar.f = 0;
            this.d = gqVar;
        }
        if (this.e == null) {
            to0 to0Var = new to0(this);
            qg qgVar = new qg(to0Var);
            to0Var.k = qgVar;
            to0Var.l = null;
            to0Var.h.e = 6;
            to0Var.i.e = 7;
            qgVar.e = 8;
            to0Var.f = 1;
            this.e = to0Var;
        }
    }

    public hd j(int i) {
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case LinkWire.F_EXIT /* 3 */:
                return this.K;
            case LinkWire.F_ERROR /* 4 */:
                return this.L;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                return this.M;
            case LinkWire.F_DESTROY /* 6 */:
                return this.P;
            case 7:
                return this.N;
            case 8:
                return this.O;
            default:
                throw new AssertionError(th0.s(i));
        }
    }

    public final int k(int i) {
        int[] iArr = this.p0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int l() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final xd m(int i) {
        hd hdVar;
        hd hdVar2;
        if (i != 0) {
            if (i == 1 && (hdVar2 = (hdVar = this.L).f) != null && hdVar2.f == hdVar) {
                return hdVar2.d;
            }
            return null;
        }
        hd hdVar3 = this.K;
        hd hdVar4 = hdVar3.f;
        if (hdVar4 == null || hdVar4.f != hdVar3) {
            return null;
        }
        return hdVar4.d;
    }

    public final xd n(int i) {
        hd hdVar;
        hd hdVar2;
        if (i != 0) {
            if (i == 1 && (hdVar2 = (hdVar = this.J).f) != null && hdVar2.f == hdVar) {
                return hdVar2.d;
            }
            return null;
        }
        hd hdVar3 = this.I;
        hd hdVar4 = hdVar3.f;
        if (hdVar4 == null || hdVar4.f != hdVar3) {
            return null;
        }
        return hdVar4.d;
    }

    public void o(StringBuilder sb) {
        sb.append("  " + this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.V);
        sb.append("\n");
        sb.append("    actualLeft:" + this.Y);
        sb.append("\n");
        sb.append("    actualTop:" + this.Z);
        sb.append("\n");
        q(sb, "left", this.I);
        q(sb, "top", this.J);
        q(sb, "right", this.K);
        q(sb, "bottom", this.L);
        q(sb, "baseline", this.M);
        q(sb, "centerX", this.N);
        q(sb, "centerY", this.O);
        int i = this.U;
        int i2 = this.b0;
        int[] iArr = this.C;
        int i3 = iArr[0];
        int i4 = this.u;
        int i5 = this.r;
        float f = this.w;
        int[] iArr2 = this.p0;
        int i6 = iArr2[0];
        float[] fArr = this.k0;
        float f2 = fArr[0];
        p(sb, "    width", i, i2, i3, i4, i5, f, i6);
        int i7 = this.V;
        int i8 = this.c0;
        int i9 = iArr[1];
        int i10 = this.f59x;
        int i11 = this.s;
        float f3 = this.z;
        int i12 = iArr2[1];
        float f4 = fArr[1];
        p(sb, "    height", i7, i8, i9, i10, i11, f3, i12);
        float f5 = this.W;
        int i13 = this.X;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i13);
            sb.append("");
            sb.append("],\n");
        }
        I(sb, "    horizontalBias", this.d0, 0.5f);
        I(sb, "    verticalBias", this.e0, 0.5f);
        H(this.i0, 0, "    horizontalChainStyle", sb);
        H(this.j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int r() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int s() {
        xd xdVar = this.T;
        return (xdVar == null || !(xdVar instanceof yd)) ? this.Y : ((yd) xdVar).x0 + this.Y;
    }

    public final int t() {
        xd xdVar = this.T;
        return (xdVar == null || !(xdVar instanceof yd)) ? this.Z : ((yd) xdVar).y0 + this.Z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(this.h0 != null ? th0.j(new StringBuilder("id: "), this.h0, " ") : "");
        sb.append("(");
        sb.append(this.Y);
        sb.append(", ");
        sb.append(this.Z);
        sb.append(") - (");
        sb.append(this.U);
        sb.append(" x ");
        sb.append(this.V);
        sb.append(")");
        return sb.toString();
    }

    public final boolean u(int i) {
        if (i == 0) {
            return (this.I.f != null ? 1 : 0) + (this.K.f != null ? 1 : 0) < 2;
        }
        return ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0)) + (this.M.f != null ? 1 : 0) < 2;
    }

    public final boolean v(int i, int i2) {
        hd hdVar;
        hd hdVar2;
        hd hdVar3;
        hd hdVar4;
        if (i == 0) {
            hd hdVar5 = this.I;
            hd hdVar6 = hdVar5.f;
            if (hdVar6 != null && hdVar6.c && (hdVar4 = (hdVar3 = this.K).f) != null && hdVar4.c) {
                return (hdVar4.d() - hdVar3.e()) - (hdVar5.e() + hdVar5.f.d()) >= i2;
            }
        } else {
            hd hdVar7 = this.J;
            hd hdVar8 = hdVar7.f;
            if (hdVar8 != null && hdVar8.c && (hdVar2 = (hdVar = this.L).f) != null && hdVar2.c) {
                return (hdVar2.d() - hdVar.e()) - (hdVar7.e() + hdVar7.f.d()) >= i2;
            }
        }
        return false;
    }

    public final void w(int i, xd xdVar, int i2, int i3, int i4) {
        j(i).b(xdVar.j(i2), i3, i4, true);
    }

    public final boolean x(int i) {
        hd hdVar;
        hd hdVar2;
        int i2 = i * 2;
        hd[] hdVarArr = this.Q;
        hd hdVar3 = hdVarArr[i2];
        hd hdVar4 = hdVar3.f;
        return (hdVar4 == null || hdVar4.f == hdVar3 || (hdVar2 = (hdVar = hdVarArr[i2 + 1]).f) == null || hdVar2.f != hdVar) ? false : true;
    }

    public final boolean y() {
        hd hdVar = this.I;
        hd hdVar2 = hdVar.f;
        if (hdVar2 != null && hdVar2.f == hdVar) {
            return true;
        }
        hd hdVar3 = this.K;
        hd hdVar4 = hdVar3.f;
        return hdVar4 != null && hdVar4.f == hdVar3;
    }

    public final boolean z() {
        hd hdVar = this.J;
        hd hdVar2 = hdVar.f;
        if (hdVar2 != null && hdVar2.f == hdVar) {
            return true;
        }
        hd hdVar3 = this.L;
        hd hdVar4 = hdVar3.f;
        return hdVar4 != null && hdVar4.f == hdVar3;
    }
}
