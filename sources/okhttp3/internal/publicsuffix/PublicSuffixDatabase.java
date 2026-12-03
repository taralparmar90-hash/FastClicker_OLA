package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import x.a40;
import x.ci;
import x.ec;
import x.fc;
import x.fg0;
import x.l7;
import x.li;
import x.oo0;
import x.qj;
import x.th0;
import x.tk0;
import x.tp;
import x.v00;
import x.vt;
import x.wi0;
import x.yn0;
import x.z80;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {
    public static final byte[] e = {42};
    public static final List f = oo0.w0("*");
    public static final PublicSuffixDatabase g = new PublicSuffixDatabase();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CountDownLatch b = new CountDownLatch(1);
    public byte[] c;
    public byte[] d;

    public static List c(String str) {
        List listI0 = wi0.i0(str, new char[]{'.'});
        if (listI0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (!yn0.d(listI0.get(oo0.Q(listI0)), "")) {
            return listI0;
        }
        int size = listI0.size() - 1;
        if (size < 0) {
            size = 0;
        }
        if (size < 0) {
            throw new IllegalArgumentException(th0.g("Requested element count ", size, " is less than zero.").toString());
        }
        qj qjVar = qj.f;
        if (size == 0) {
            return qjVar;
        }
        if (size >= listI0.size()) {
            return fc.G1(listI0);
        }
        if (size == 1) {
            if (listI0.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            return oo0.w0(listI0.get(0));
        }
        ArrayList arrayList = new ArrayList(size);
        Iterator it = listI0.iterator();
        int i = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i++;
            if (i == size) {
                break;
            }
        }
        int size2 = arrayList.size();
        if (size2 != 0) {
            return size2 != 1 ? arrayList : oo0.w0(arrayList.get(0));
        }
        return qjVar;
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List listI0;
        ci ciVar;
        String unicode = IDN.toUnicode(str);
        yn0.l(unicode, "unicodeDomain");
        List listC = c(unicode);
        int i = 0;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e2) {
                        a40 a40Var = a40.a;
                        a40.a.getClass();
                        a40.i("Failed to read public suffix list", 5, e2);
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = listC.size();
        byte[][] bArr = new byte[size][];
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = (String) listC.get(i2);
            Charset charset = StandardCharsets.UTF_8;
            yn0.l(charset, "UTF_8");
            byte[] bytes = str2.getBytes(charset);
            yn0.l(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i2] = bytes;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                strA = null;
                break;
            }
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                yn0.l0("publicSuffixListBytes");
                throw null;
            }
            strA = li.a(bArr2, bArr, i3);
            if (strA != null) {
                break;
            }
            i3++;
        }
        if (size <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                strA2 = null;
                break;
            }
            bArr3[i4] = e;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                yn0.l0("publicSuffixListBytes");
                throw null;
            }
            strA2 = li.a(bArr4, bArr3, i4);
            if (strA2 != null) {
                break;
            }
            i4++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i5 = size - 1;
        int i6 = 0;
        while (true) {
            if (i6 >= i5) {
                strA3 = null;
                break;
            }
            byte[] bArr5 = this.d;
            if (bArr5 == null) {
                yn0.l0("publicSuffixExceptionListBytes");
                throw null;
            }
            strA3 = li.a(bArr5, bArr, i6);
            if (strA3 != null) {
                break;
            }
            i6++;
        }
        if (strA3 != null) {
            listI0 = wi0.i0("!".concat(strA3), new char[]{'.'});
        } else if (strA == null && strA2 == null) {
            listI0 = f;
        } else {
            List listI1 = qj.f;
            List listI2 = strA != null ? wi0.i0(strA, new char[]{'.'}) : listI1;
            if (strA2 != null) {
                listI1 = wi0.i0(strA2, new char[]{'.'});
            }
            listI0 = listI2.size() > listI1.size() ? listI2 : listI1;
        }
        if (listC.size() == listI0.size() && ((String) listI0.get(0)).charAt(0) != '!') {
            return null;
        }
        char cCharAt = ((String) listI0.get(0)).charAt(0);
        int size2 = listC.size();
        int size3 = listI0.size();
        if (cCharAt != '!') {
            size3++;
        }
        int i7 = size2 - size3;
        fg0 ecVar = new ec(c(str));
        if (i7 < 0) {
            throw new IllegalArgumentException(th0.g("Requested element count ", i7, " is less than zero.").toString());
        }
        if (i7 != 0) {
            if (ecVar instanceof ci) {
                ci ciVar2 = (ci) ecVar;
                int i8 = ciVar2.b + i7;
                if (i8 < 0) {
                    ciVar = new ci(ciVar2, i7);
                } else {
                    ecVar = new ci(ciVar2.a, i8);
                }
            } else {
                ciVar = new ci(ecVar, i7);
            }
            ecVar = ciVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        for (Object obj : ecVar) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ".");
            }
            vt.c(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        yn0.l(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    public final void b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream == null) {
                this.b.countDown();
                return;
            }
            Logger logger = v00.a;
            z80 z80Var = new z80(new tp(new l7(resourceAsStream, new tk0())));
            try {
                long jQ = z80Var.q();
                z80Var.u(jQ);
                byte[] bArrE = z80Var.g.E(jQ);
                long jQ2 = z80Var.q();
                z80Var.u(jQ2);
                byte[] bArrE2 = z80Var.g.E(jQ2);
                yn0.o(z80Var, null);
                synchronized (this) {
                    this.c = bArrE;
                    this.d = bArrE2;
                }
                this.b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    yn0.o(z80Var, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.b.countDown();
            throw th3;
        }
    }
}
