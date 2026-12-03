package x;

import com.fastclicker.RideAutoAcceptService;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class l90 {
    public final /* synthetic */ m90 a;
    public final /* synthetic */ v4 b;

    public l90(m90 m90Var, v4 v4Var) {
        this.a = m90Var;
        this.b = v4Var;
    }

    public final void a(d90 d90Var, IOException iOException) {
        yn0.m(d90Var, "call");
        this.a.c(iOException, null);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(d90 d90Var, ob0 ob0Var) {
        m90 m90Var;
        String strSubstring;
        hk hkVar = ob0Var.r;
        int i = 1;
        try {
            this.a.a(ob0Var, hkVar);
            f90 f90VarB = hkVar.b();
            zp zpVar = ob0Var.k;
            yn0.m(zpVar, "responseHeaders");
            int size = zpVar.size();
            int i2 = 0;
            int i3 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            int i4 = 0;
            Integer numR = null;
            Integer numR2 = null;
            while (i3 < size) {
                if (wi0.V(zpVar.b(i3), "Sec-WebSocket-Extensions")) {
                    String strD = zpVar.d(i3);
                    int i5 = i2;
                    while (i5 < strD.length()) {
                        int iF = wn0.f(strD, ',', i5, i2, 4);
                        char c = ';';
                        int iD = wn0.d(strD, ';', i5, iF);
                        String strX = wn0.x(strD, i5, iD);
                        int i6 = iD + i;
                        if (wi0.V(strX, "permessage-deflate")) {
                            if (z) {
                                i4 = i;
                            }
                            i5 = i6;
                            while (i5 < iF) {
                                int iD2 = wn0.d(strD, c, i5, iF);
                                int iD3 = wn0.d(strD, '=', i5, iD2);
                                String strX2 = wn0.x(strD, i5, iD3);
                                if (iD3 < iD2) {
                                    String strX3 = wn0.x(strD, iD3 + 1, iD2);
                                    if (strX3.length() >= 2 && wi0.l0(strX3, "\"") && strX3.endsWith("\"")) {
                                        strSubstring = strX3.substring(1, strX3.length() - 1);
                                        yn0.l(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                    } else {
                                        strSubstring = strX3;
                                    }
                                } else {
                                    strSubstring = null;
                                }
                                i5 = iD2 + 1;
                                if (wi0.V(strX2, "client_max_window_bits")) {
                                    if (numR != null) {
                                        i4 = 1;
                                    }
                                    numR = strSubstring != null ? ui0.R(strSubstring) : null;
                                    if (numR == null) {
                                        c = ';';
                                        i4 = 1;
                                    } else {
                                        c = ';';
                                    }
                                } else {
                                    if (wi0.V(strX2, "client_no_context_takeover")) {
                                        if (z2) {
                                            i4 = 1;
                                        }
                                        if (strSubstring != null) {
                                            i4 = 1;
                                        }
                                        z2 = true;
                                    } else {
                                        if (wi0.V(strX2, "server_max_window_bits")) {
                                            if (numR2 != null) {
                                                i4 = 1;
                                            }
                                            numR2 = strSubstring != null ? ui0.R(strSubstring) : null;
                                            if (numR2 == null) {
                                            }
                                        } else if (wi0.V(strX2, "server_no_context_takeover")) {
                                            if (z3) {
                                                i4 = 1;
                                            }
                                            if (strSubstring != null) {
                                                i4 = 1;
                                            }
                                            z3 = true;
                                        }
                                        c = ';';
                                        i4 = 1;
                                    }
                                    c = ';';
                                }
                            }
                            i = 1;
                            i2 = 0;
                            z = true;
                        } else {
                            i5 = i6;
                            i = 1;
                            i2 = 0;
                            i4 = 1;
                        }
                    }
                }
                i3++;
                i = 1;
                i2 = 0;
            }
            this.a.e = new cr0(z, numR, z2, numR2, z3, i4);
            if (i4 != 0 || numR != null) {
                m90Var = this.a;
                synchronized (m90Var) {
                    m90Var.p.clear();
                    m90Var.b("unexpected Sec-WebSocket-Extensions in response header", 1010);
                }
            } else if (numR2 != null) {
                js jsVar = new js(8, 15, 1);
                int iIntValue = numR2.intValue();
                if (8 > iIntValue || iIntValue > jsVar.g) {
                    m90Var = this.a;
                    synchronized (m90Var) {
                        m90Var.p.clear();
                        m90Var.b("unexpected Sec-WebSocket-Extensions in response header", 1010);
                    }
                }
            }
            try {
                this.a.d(wn0.f + " WebSocket " + ((pr) this.b.b).f(), f90VarB);
                z1 z1Var = this.a.b;
                ((RideAutoAcceptService) z1Var.i).W0.set(false);
                ((RideAutoAcceptService) z1Var.i).b1 = 1000L;
                this.a.e();
            } catch (Exception e) {
                this.a.c(e, null);
            }
        } catch (IOException e2) {
            this.a.c(e2, ob0Var);
            wn0.b(ob0Var);
            if (hkVar != null) {
                hkVar.a(true, true, null);
            }
        }
    }
}
