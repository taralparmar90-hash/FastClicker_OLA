package x;

import com.fastclicker.link.core.LinkWire;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class hr implements Closeable {
    public static final d70 j = new d70(19, 0);
    public static final Logger k;
    public final m9 f;
    public final boolean g;
    public final gr h;
    public final hq i;

    static {
        Logger logger = Logger.getLogger(rq.class.getName());
        yn0.l(logger, "getLogger(Http2::class.java.name)");
        k = logger;
    }

    public hr(m9 m9Var, boolean z) {
        this.f = m9Var;
        this.g = z;
        gr grVar = new gr(m9Var);
        this.h = grVar;
        this.i = new hq(grVar);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0055 A[SYNTHETIC] */
    public final List C(int i, int i2, int i3, int i4) throws IOException {
        int length;
        wp[] wpVarArr;
        wp wpVar;
        gr grVar = this.h;
        grVar.j = i;
        grVar.g = i;
        grVar.k = i2;
        grVar.h = i3;
        grVar.i = i4;
        while (true) {
            hq hqVar = this.i;
            z80 z80Var = hqVar.d;
            boolean zW = z80Var.w();
            ArrayList arrayList = hqVar.c;
            if (zW) {
                List listG1 = fc.G1(arrayList);
                arrayList.clear();
                return listG1;
            }
            byte bA = z80Var.A();
            byte[] bArr = wn0.a;
            int i5 = bA & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((bA & 128) == 128) {
                int iE = hqVar.e(i5, 127);
                int i6 = iE - 1;
                if (i6 < 0) {
                    length = hqVar.f + 1 + (i6 - jq.a.length);
                    if (length >= 0) {
                        wpVarArr = hqVar.e;
                        if (length < wpVarArr.length) {
                            wpVar = wpVarArr[length];
                            yn0.j(wpVar);
                        }
                    }
                    throw new IOException(th0.f("Header index too large ", iE));
                }
                wp[] wpVarArr2 = jq.a;
                if (i6 > wpVarArr2.length - 1) {
                    length = hqVar.f + 1 + (i6 - jq.a.length);
                    if (length >= 0) {
                        wpVarArr = hqVar.e;
                        if (length < wpVarArr.length) {
                            wpVar = wpVarArr[length];
                            yn0.j(wpVar);
                        }
                    }
                    throw new IOException(th0.f("Header index too large ", iE));
                }
                wpVar = wpVarArr2[i6];
                arrayList.add(wpVar);
            } else if (i5 == 64) {
                wp[] wpVarArr3 = jq.a;
                p9 p9VarD = hqVar.d();
                jq.a(p9VarD);
                hqVar.c(new wp(p9VarD, hqVar.d()));
            } else if ((bA & 64) == 64) {
                hqVar.c(new wp(hqVar.b(hqVar.e(i5, 63) - 1), hqVar.d()));
            } else if ((bA & 32) == 32) {
                int iE2 = hqVar.e(i5, 31);
                hqVar.b = iE2;
                if (iE2 < 0 || iE2 > hqVar.a) {
                    throw new IOException("Invalid dynamic table size update " + hqVar.b);
                }
                int i7 = hqVar.h;
                if (iE2 < i7) {
                    if (iE2 == 0) {
                        wp[] wpVarArr4 = hqVar.e;
                        Arrays.fill(wpVarArr4, 0, wpVarArr4.length, (Object) null);
                        hqVar.f = hqVar.e.length - 1;
                        hqVar.g = 0;
                        hqVar.h = 0;
                    } else {
                        hqVar.a(i7 - iE2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                wp[] wpVarArr5 = jq.a;
                p9 p9VarD2 = hqVar.d();
                jq.a(p9VarD2);
                arrayList.add(new wp(p9VarD2, hqVar.d()));
            } else {
                arrayList.add(new wp(hqVar.b(hqVar.e(i5, 15) - 1), hqVar.d()));
            }
        }
    }

    public final void D(yq yqVar, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = false;
        int i5 = 1;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte bA = this.f.A();
            byte[] bArr = wn0.a;
            i4 = bA & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            m9 m9Var = this.f;
            m9Var.q();
            m9Var.A();
            byte[] bArr2 = wn0.a;
            yqVar.getClass();
            i -= 5;
        }
        List listC = C(d70.l(i, i2, i4), i4, i2, i3);
        yqVar.getClass();
        yqVar.g.getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            er erVar = yqVar.g;
            erVar.getClass();
            erVar.o.c(new ar(erVar.i + '[' + i3 + "] onHeaders", erVar, i3, listC, z2), 0L);
            return;
        }
        er erVar2 = yqVar.g;
        synchronized (erVar2) {
            lr lrVarP = erVar2.p(i3);
            if (lrVarP != null) {
                lrVarP.i(wn0.t(listC), z2);
                return;
            }
            if (!erVar2.l && i3 > erVar2.j && i3 % 2 != erVar2.k % 2) {
                lr lrVar = new lr(i3, erVar2, false, z2, wn0.t(listC));
                erVar2.j = i3;
                erVar2.h.put(Integer.valueOf(i3), lrVar);
                erVar2.m.f().c(new vq(erVar2.i + '[' + i3 + "] onStream", erVar2, lrVar, i5), 0L);
            }
        }
    }

    public final void E(yq yqVar, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte bA = this.f.A();
            byte[] bArr = wn0.a;
            i4 = bA & 255;
        } else {
            i4 = 0;
        }
        int iQ = this.f.q() & Integer.MAX_VALUE;
        List listC = C(d70.l(i - 4, i2, i4), i4, i2, i3);
        yqVar.getClass();
        er erVar = yqVar.g;
        erVar.getClass();
        synchronized (erVar) {
            if (erVar.F.contains(Integer.valueOf(iQ))) {
                erVar.G(iQ, bk.PROTOCOL_ERROR);
                return;
            }
            erVar.F.add(Integer.valueOf(iQ));
            erVar.o.c(new br(erVar.i + '[' + iQ + "] onRequest", erVar, iQ, listC, 2), 0L);
        }
    }

    public final boolean a(boolean z, yq yqVar) throws IOException {
        bk bkVar;
        bk bkVar2;
        Object[] array;
        yn0.m(yqVar, "handler");
        int i = 0;
        try {
            this.f.u(9L);
            int iR = wn0.r(this.f);
            if (iR > 16384) {
                throw new IOException(th0.f("FRAME_SIZE_ERROR: ", iR));
            }
            int iA = this.f.A() & 255;
            byte bA = this.f.A();
            int i2 = bA & 255;
            int iQ = this.f.q();
            int i3 = iQ & Integer.MAX_VALUE;
            Logger logger = k;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(rq.a(true, i3, iR, iA, i2));
            }
            if (z && iA != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = rq.b;
                sb.append(iA < strArr.length ? strArr[iA] : wn0.h("0x%02x", Integer.valueOf(iA)));
                throw new IOException(sb.toString());
            }
            switch (iA) {
                case 0:
                    p(yqVar, iR, i2, i3);
                    return true;
                case 1:
                    D(yqVar, iR, i2, i3);
                    return true;
                case 2:
                    if (iR != 5) {
                        throw new IOException(th0.g("TYPE_PRIORITY length: ", iR, " != 5"));
                    }
                    if (i3 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    m9 m9Var = this.f;
                    m9Var.q();
                    m9Var.A();
                    return true;
                case LinkWire.F_EXIT /* 3 */:
                    if (iR != 4) {
                        throw new IOException(th0.g("TYPE_RST_STREAM length: ", iR, " != 4"));
                    }
                    if (i3 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int iQ2 = this.f.q();
                    bk[] bkVarArrValues = bk.values();
                    int length = bkVarArrValues.length;
                    while (true) {
                        if (i < length) {
                            bk bkVar3 = bkVarArrValues[i];
                            if (bkVar3.f == iQ2) {
                                bkVar = bkVar3;
                            } else {
                                i++;
                            }
                        } else {
                            bkVar = null;
                        }
                    }
                    if (bkVar == null) {
                        throw new IOException(th0.f("TYPE_RST_STREAM unexpected error code: ", iQ2));
                    }
                    er erVar = yqVar.g;
                    erVar.getClass();
                    if (i3 == 0 || (iQ & 1) != 0) {
                        lr lrVarC = erVar.C(i3);
                        if (lrVarC == null) {
                            return true;
                        }
                        lrVarC.j(bkVar);
                        return true;
                    }
                    erVar.o.c(new br(erVar.i + '[' + i3 + "] onReset", erVar, i3, bkVar, 0), 0L);
                    return true;
                case LinkWire.F_ERROR /* 4 */:
                    if (i3 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((bA & 1) == 0) {
                        if (iR % 6 != 0) {
                            throw new IOException(th0.f("TYPE_SETTINGS length % 6 != 0: ", iR));
                        }
                        pg0 pg0Var = new pg0();
                        hs hsVarG0 = yn0.g0(yn0.n0(0, iR), 6);
                        int i4 = hsVarG0.f;
                        int i5 = hsVarG0.g;
                        int i6 = hsVarG0.h;
                        if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                            while (true) {
                                m9 m9Var2 = this.f;
                                short sL = m9Var2.l();
                                byte[] bArr = wn0.a;
                                int i7 = sL & 65535;
                                int iQ3 = m9Var2.q();
                                if (i7 != 2) {
                                    if (i7 == 3) {
                                        i7 = 4;
                                    } else if (i7 == 4) {
                                        if (iQ3 < 0) {
                                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        }
                                        i7 = 7;
                                    } else if (i7 == 5 && (iQ3 < 16384 || iQ3 > 16777215)) {
                                        throw new IOException(th0.f("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", iQ3));
                                    }
                                } else if (iQ3 != 0 && iQ3 != 1) {
                                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                }
                                pg0Var.c(i7, iQ3);
                                if (i4 != i5) {
                                    i4 += i6;
                                }
                            }
                        }
                        er erVar2 = yqVar.g;
                        erVar2.n.c(new xq(th0.j(new StringBuilder(), erVar2.i, " applyAndAckSettings"), yqVar, pg0Var), 0L);
                    } else if (iR != 0) {
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    break;
                    break;
                case LinkWire.F_STDIN_CLOSE /* 5 */:
                    E(yqVar, iR, i2, i3);
                    break;
                case LinkWire.F_DESTROY /* 6 */:
                    if (iR != 8) {
                        throw new IOException(th0.f("TYPE_PING length != 8: ", iR));
                    }
                    if (i3 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int iQ4 = this.f.q();
                    int iQ5 = this.f.q();
                    if ((bA & 1) == 0) {
                        yqVar.g.n.c(new wq(th0.j(new StringBuilder(), yqVar.g.i, " ping"), yqVar.g, iQ4, iQ5), 0L);
                    } else {
                        er erVar3 = yqVar.g;
                        synchronized (erVar3) {
                            try {
                                if (iQ4 == 1) {
                                    erVar3.s++;
                                } else if (iQ4 == 2) {
                                    erVar3.u++;
                                } else if (iQ4 == 3) {
                                    erVar3.notifyAll();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    break;
                    break;
                case 7:
                    if (iR < 8) {
                        throw new IOException(th0.f("TYPE_GOAWAY length < 8: ", iR));
                    }
                    if (i3 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int iQ6 = this.f.q();
                    int iQ7 = this.f.q();
                    int i8 = iR - 8;
                    bk[] bkVarArrValues2 = bk.values();
                    int length2 = bkVarArrValues2.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length2) {
                            bk bkVar4 = bkVarArrValues2[i9];
                            if (bkVar4.f == iQ7) {
                                bkVar2 = bkVar4;
                            } else {
                                i9++;
                            }
                        } else {
                            bkVar2 = null;
                        }
                    }
                    if (bkVar2 == null) {
                        throw new IOException(th0.f("TYPE_GOAWAY unexpected error code: ", iQ7));
                    }
                    p9 p9VarI = p9.i;
                    if (i8 > 0) {
                        p9VarI = this.f.i(i8);
                    }
                    yn0.m(p9VarI, "debugData");
                    p9VarI.c();
                    er erVar4 = yqVar.g;
                    synchronized (erVar4) {
                        array = erVar4.h.values().toArray(new lr[0]);
                        erVar4.l = true;
                    }
                    lr[] lrVarArr = (lr[]) array;
                    int length3 = lrVarArr.length;
                    while (i < length3) {
                        lr lrVar = lrVarArr[i];
                        if (lrVar.a > iQ6 && lrVar.g()) {
                            lrVar.j(bk.REFUSED_STREAM);
                            yqVar.g.C(lrVar.a);
                        }
                        i++;
                    }
                    break;
                    break;
                case 8:
                    if (iR != 4) {
                        throw new IOException(th0.f("TYPE_WINDOW_UPDATE length !=4: ", iR));
                    }
                    long jQ = ((long) this.f.q()) & 2147483647L;
                    if (jQ == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i3 != 0) {
                        lr lrVarP = yqVar.g.p(i3);
                        if (lrVarP != null) {
                            synchronized (lrVarP) {
                                lrVarP.f += jQ;
                                if (jQ > 0) {
                                    lrVarP.notifyAll();
                                }
                            }
                        }
                    } else {
                        er erVar5 = yqVar.g;
                        synchronized (erVar5) {
                            erVar5.B += jQ;
                            erVar5.notifyAll();
                        }
                    }
                    break;
                    break;
                default:
                    this.f.k(iR);
                    break;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    public final void n(yq yqVar) throws IOException {
        yn0.m(yqVar, "handler");
        if (this.g) {
            if (!a(true, yqVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        p9 p9Var = rq.a;
        p9 p9VarI = this.f.i(p9Var.f.length);
        Level level = Level.FINE;
        Logger logger = k;
        if (logger.isLoggable(level)) {
            logger.fine(wn0.h("<< CONNECTION " + p9VarI.d(), new Object[0]));
        }
        if (!yn0.d(p9Var, p9VarI)) {
            throw new IOException("Expected a connection header but was ".concat(p9VarI.j()));
        }
    }

    public final void p(yq yqVar, int i, int i2, int i3) throws IOException {
        int i4;
        boolean z;
        boolean z2;
        long j2;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            byte bA = this.f.A();
            byte[] bArr = wn0.a;
            i4 = bA & 255;
        } else {
            i4 = 0;
        }
        int iL = d70.l(i, i2, i4);
        m9 m9Var = this.f;
        yqVar.getClass();
        yn0.m(m9Var, "source");
        yqVar.g.getClass();
        long j3 = 0;
        if (i3 != 0 && (i3 & 1) == 0) {
            er erVar = yqVar.g;
            erVar.getClass();
            k9 k9Var = new k9();
            long j4 = iL;
            m9Var.u(j4);
            m9Var.x(k9Var, j4);
            erVar.o.c(new zq(erVar.i + '[' + i3 + "] onData", erVar, i3, k9Var, iL, z3), 0L);
        } else {
            lr lrVarP = yqVar.g.p(i3);
            if (lrVarP == null) {
                yqVar.g.G(i3, bk.PROTOCOL_ERROR);
                long j5 = iL;
                yqVar.g.E(j5);
                m9Var.k(j5);
            } else {
                byte[] bArr2 = wn0.a;
                jr jrVar = lrVarP.i;
                long j6 = iL;
                jrVar.getClass();
                long j7 = j6;
                while (true) {
                    if (j7 <= j3) {
                        byte[] bArr3 = wn0.a;
                        jrVar.k.b.E(j6);
                        break;
                    }
                    synchronized (jrVar.k) {
                        z = jrVar.g;
                        z2 = jrVar.i.g + j7 > jrVar.f;
                    }
                    if (z2) {
                        m9Var.k(j7);
                        jrVar.k.e(bk.FLOW_CONTROL_ERROR);
                        break;
                    }
                    if (z) {
                        m9Var.k(j7);
                        break;
                    }
                    long jX = m9Var.x(jrVar.h, j7);
                    if (jX == -1) {
                        throw new EOFException();
                    }
                    j7 -= jX;
                    lr lrVar = jrVar.k;
                    synchronized (lrVar) {
                        try {
                            if (jrVar.j) {
                                k9 k9Var2 = jrVar.h;
                                k9Var2.k(k9Var2.g);
                                j2 = 0;
                            } else {
                                k9 k9Var3 = jrVar.i;
                                j2 = 0;
                                boolean z4 = k9Var3.g == 0;
                                k9Var3.M(jrVar.h);
                                if (z4) {
                                    lrVar.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j3 = j2;
                }
                if (z3) {
                    lrVarP.i(wn0.b, true);
                }
            }
        }
        this.f.k(i4);
    }
}
