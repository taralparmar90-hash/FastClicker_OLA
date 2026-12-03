package x;

import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.RideAutoAcceptService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qd0 implements Runnable {
    public final /* synthetic */ RideAutoAcceptService f;
    public final /* synthetic */ long g;
    public final /* synthetic */ long h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ we0 j;
    public final /* synthetic */ int k;

    public /* synthetic */ qd0(RideAutoAcceptService rideAutoAcceptService, long j, long j2, boolean z, we0 we0Var, int i) {
        this.f = rideAutoAcceptService;
        this.g = j;
        this.h = j2;
        this.i = z;
        this.j = we0Var;
        this.k = i;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x0179  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:201:0x01af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce A[Catch: all -> 0x01b3, TRY_LEAVE, TryCatch #12 {all -> 0x01b3, blocks: (B:46:0x00c5, B:49:0x00ce), top: B:221:0x00c5, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00de  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f3 A[Catch: all -> 0x00f0, TryCatch #10 {all -> 0x00f0, blocks: (B:58:0x00e2, B:60:0x00e9, B:69:0x00ff, B:71:0x0105, B:75:0x0110, B:82:0x012c, B:86:0x0130, B:89:0x0138, B:90:0x0139, B:91:0x013a, B:93:0x0140, B:95:0x0146, B:97:0x014c, B:99:0x0152, B:101:0x0158, B:105:0x0165, B:107:0x016d, B:113:0x017e, B:115:0x0188, B:117:0x0194, B:119:0x019a, B:121:0x01a0, B:124:0x01a7, B:128:0x01af, B:65:0x00f3, B:67:0x00f9, B:136:0x01bf, B:76:0x0111, B:78:0x011b, B:81:0x0124, B:46:0x00c5, B:49:0x00ce), top: B:218:0x00c1, inners: #7, #12 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9 A[Catch: all -> 0x00f0, TryCatch #10 {all -> 0x00f0, blocks: (B:58:0x00e2, B:60:0x00e9, B:69:0x00ff, B:71:0x0105, B:75:0x0110, B:82:0x012c, B:86:0x0130, B:89:0x0138, B:90:0x0139, B:91:0x013a, B:93:0x0140, B:95:0x0146, B:97:0x014c, B:99:0x0152, B:101:0x0158, B:105:0x0165, B:107:0x016d, B:113:0x017e, B:115:0x0188, B:117:0x0194, B:119:0x019a, B:121:0x01a0, B:124:0x01a7, B:128:0x01af, B:65:0x00f3, B:67:0x00f9, B:136:0x01bf, B:76:0x0111, B:78:0x011b, B:81:0x0124, B:46:0x00c5, B:49:0x00ce), top: B:218:0x00c1, inners: #7, #12 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v19, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.fastclicker.RideAutoAcceptService, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ?? r14;
        ?? r15;
        long j;
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo accessibilityNodeInfoG6;
        we0 we0VarO4;
        we0 we0VarT5;
        boolean z2;
        boolean z3;
        AccessibilityNodeInfo accessibilityNodeInfoH7;
        ?? r16;
        ?? r3 = this.f;
        long j2 = this.g;
        long j3 = this.h;
        boolean z4 = this.i;
        we0 we0Var = this.j;
        int i = this.k;
        if (j2 != r3.i0.get() || r3.S3.get() == j2) {
            return;
        }
        r3.O6("uber");
        if (r3.N6() && r3.A4()) {
            boolean z5 = SystemClock.uptimeMillis() - j3 >= 15000;
            AccessibilityNodeInfo accessibilityNodeInfoH2 = r3.h2(null);
            if (accessibilityNodeInfoH2 != null) {
                try {
                    if (r3.Q2(accessibilityNodeInfoH2)) {
                        i = i;
                        r16 = accessibilityNodeInfoH2;
                        z = true;
                        j = 45;
                    } else {
                        if (z4 || r3.P3.get() == j2) {
                            r15 = accessibilityNodeInfoH2;
                        } else {
                            AccessibilityNodeInfo accessibilityNodeInfoL1 = r3.L1(accessibilityNodeInfoH2, false);
                            if (accessibilityNodeInfoL1 == null) {
                                accessibilityNodeInfo = accessibilityNodeInfoL1;
                                try {
                                    if (j2 == r3.E3 && (accessibilityNodeInfoH7 = r3.H7(accessibilityNodeInfoH2)) != null) {
                                        accessibilityNodeInfo2 = accessibilityNodeInfoH2;
                                        try {
                                            long jUptimeMillis = SystemClock.uptimeMillis();
                                            int i2 = ((jUptimeMillis - r3.h0) > 45L ? 1 : ((jUptimeMillis - r3.h0) == 45L ? 0 : -1));
                                            r15 = i2;
                                            if (i2 >= 0) {
                                                r3.h0 = jUptimeMillis;
                                                Rect rectA2 = RideAutoAcceptService.a2(accessibilityNodeInfoH7);
                                                int iCenterX = rectA2.centerX();
                                                int iRound = rectA2.bottom - Math.round(rectA2.height() * 0.095f);
                                                r3.w0(iCenterX, iRound, null);
                                                r15 = iRound;
                                            }
                                            try {
                                                accessibilityNodeInfoH7.recycle();
                                            } catch (Throwable unused) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            r14 = accessibilityNodeInfo2;
                                            try {
                                                r14.recycle();
                                            } catch (Exception unused2) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (accessibilityNodeInfo != null) {
                                        accessibilityNodeInfo3 = accessibilityNodeInfo;
                                        try {
                                            accessibilityNodeInfoG6 = r3.g6(accessibilityNodeInfo3);
                                            try {
                                                r3.O6("uber");
                                                if (accessibilityNodeInfoG6 == null) {
                                                    we0VarO4 = null;
                                                } else {
                                                    we0VarO4 = r3.o4(accessibilityNodeInfoG6);
                                                }
                                                if (accessibilityNodeInfoG6 != null || accessibilityNodeInfoG6 == accessibilityNodeInfo3) {
                                                    r15 = accessibilityNodeInfo2;
                                                } else {
                                                    r15 = accessibilityNodeInfo2;
                                                    if (accessibilityNodeInfoG6 != r15) {
                                                        try {
                                                            accessibilityNodeInfoG6.recycle();
                                                        } catch (Throwable unused3) {
                                                        }
                                                    }
                                                }
                                                if (we0VarO4 != null || we0VarO4.f <= 0.0f || !r3.z1(we0VarO4)) {
                                                    we0VarT5 = r3.t5(r15, accessibilityNodeInfo3);
                                                    if (we0VarT5 != null) {
                                                        we0VarO4 = RideAutoAcceptService.h3(we0VarO4, we0VarT5);
                                                    }
                                                }
                                                if (we0VarO4 == null && r3.z1(we0VarO4) && !RideAutoAcceptService.h1(we0Var, we0VarO4)) {
                                                    if (accessibilityNodeInfo3 != r15) {
                                                        try {
                                                            accessibilityNodeInfo3.recycle();
                                                        } catch (Throwable unused4) {
                                                        }
                                                    }
                                                    synchronized (r3) {
                                                        try {
                                                            if (j2 == r3.i0.get() && r3.c0.get()) {
                                                                r3.Q1(j2);
                                                                r3.B5(we0Var, "New Uber offer appeared before previous booking was confirmed.");
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                    r3.I6();
                                                    try {
                                                        r15.recycle();
                                                        return;
                                                    } catch (Exception unused5) {
                                                        return;
                                                    }
                                                }
                                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                if (we0VarO4 == null && RideAutoAcceptService.h1(we0Var, we0VarO4) && ((!r3.o2() || r3.z1(we0VarO4)) && r3.n7(we0VarO4) && r3.t4(we0VarO4))) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                if (r3.R3 >= j3 - 50 || jUptimeMillis2 - r3.R3 >= 4000) {
                                                    z3 = false;
                                                } else {
                                                    z3 = true;
                                                }
                                                if (z2 || z3) {
                                                    j = 45;
                                                } else {
                                                    j = 45;
                                                    if (jUptimeMillis2 - r3.h0 >= 45) {
                                                        r3.h0 = jUptimeMillis2;
                                                        Rect rectF6 = r3.f6(accessibilityNodeInfo3);
                                                        if (!rectF6.isEmpty() && !rectF6.isEmpty() && r3.N6() && r3.A4()) {
                                                            r3.v0(rectF6, accessibilityNodeInfo3);
                                                        }
                                                    }
                                                }
                                                if (accessibilityNodeInfo3 != r15) {
                                                    try {
                                                        accessibilityNodeInfo3.recycle();
                                                    } catch (Exception unused6) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo2;
                                                if (accessibilityNodeInfoG6 != null && accessibilityNodeInfoG6 != accessibilityNodeInfo3 && accessibilityNodeInfoG6 != accessibilityNodeInfo4) {
                                                    try {
                                                        accessibilityNodeInfoG6.recycle();
                                                    } catch (Throwable unused7) {
                                                    }
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            r14 = r15;
                                            r14.recycle();
                                            throw th;
                                        }
                                    } else {
                                        r15 = accessibilityNodeInfo2;
                                    }
                                    z = false;
                                    r16 = r15;
                                } catch (Throwable th5) {
                                    th = th5;
                                    accessibilityNodeInfo2 = accessibilityNodeInfoH2;
                                    r14 = accessibilityNodeInfo2;
                                    r14.recycle();
                                    throw th;
                                }
                            } else {
                                accessibilityNodeInfo = accessibilityNodeInfoL1;
                            }
                            accessibilityNodeInfo2 = accessibilityNodeInfoH2;
                            if (accessibilityNodeInfo != null) {
                                accessibilityNodeInfo3 = accessibilityNodeInfo;
                                accessibilityNodeInfoG6 = r3.g6(accessibilityNodeInfo3);
                                r3.O6("uber");
                                if (accessibilityNodeInfoG6 == null) {
                                    we0VarO4 = null;
                                } else {
                                    we0VarO4 = r3.o4(accessibilityNodeInfoG6);
                                }
                                if (accessibilityNodeInfoG6 != null) {
                                    r15 = accessibilityNodeInfo2;
                                } else {
                                    r15 = accessibilityNodeInfo2;
                                }
                                if (we0VarO4 != null) {
                                    we0VarT5 = r3.t5(r15, accessibilityNodeInfo3);
                                    if (we0VarT5 != null) {
                                        we0VarO4 = RideAutoAcceptService.h3(we0VarO4, we0VarT5);
                                    }
                                } else {
                                    we0VarT5 = r3.t5(r15, accessibilityNodeInfo3);
                                    if (we0VarT5 != null) {
                                        we0VarO4 = RideAutoAcceptService.h3(we0VarO4, we0VarT5);
                                    }
                                }
                                if (we0VarO4 == null) {
                                }
                                long jUptimeMillis3 = SystemClock.uptimeMillis();
                                if (we0VarO4 == null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (r3.R3 >= j3 - 50) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z2) {
                                    j = 45;
                                } else {
                                    j = 45;
                                }
                                if (accessibilityNodeInfo3 != r15) {
                                    accessibilityNodeInfo3.recycle();
                                }
                            } else {
                                r15 = accessibilityNodeInfo2;
                            }
                            z = false;
                            r16 = r15;
                        }
                        j = 45;
                        z = false;
                        r16 = r15;
                    }
                    try {
                        r16.recycle();
                    } catch (Exception unused8) {
                    }
                    if (z) {
                        synchronized (r3) {
                            if (j2 == r3.i0.get()) {
                                synchronized (r3.i0) {
                                    if (we0Var != null) {
                                        try {
                                            if (j2 == r3.i0.get() && r3.j0 != null) {
                                                we0Var.s = r3.j0.s;
                                                we0Var.t = r3.j0.t;
                                            }
                                        } catch (Throwable th6) {
                                            throw th6;
                                        }
                                    }
                                }
                                r3.Q1(j2);
                                r3.X(we0Var);
                            }
                        }
                        return;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r14 = accessibilityNodeInfoH2;
                }
            } else {
                i = i;
                j = 45;
            }
            if (!z5) {
                int i3 = i + 1;
                Handler handlerM1 = r3.m1();
                if (handlerM1 == null) {
                    r3.Q1(j2);
                    return;
                } else {
                    handlerM1.postDelayed(new qd0(r3, j2, j3, z4, we0Var, i3), i3 == 0 ? 16L : j);
                    return;
                }
            }
            if (r3.R3 >= j3 - 50) {
                r3.Q1(j2);
                Handler handlerM2 = r3.m1();
                if (handlerM2 == null || we0Var == null) {
                    return;
                }
                long[] jArr = {5000, 20000, 20000};
                Runnable[] runnableArr = {null};
                ov ovVar = new ov((Object) r3, we0Var, new int[]{0}, jArr, handlerM2, runnableArr, 3);
                runnableArr[0] = ovVar;
                handlerM2.postDelayed(ovVar, jArr[0]);
                return;
            }
            r3.A5(we0Var, "missed", "Accept click was not confirmed before timeout.");
        }
        r3.Q1(j2);
    }
}
