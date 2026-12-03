package x;

import android.content.SharedPreferences;
import com.fastclicker.RideAutoAcceptService;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class m90 implements br0, dr0 {
    public static final List w = oo0.w0(e70.h);
    public final v4 a;
    public final z1 b;
    public final Random c;
    public final long d;
    public cr0 e;
    public final long f;
    public final String g;
    public d90 h;
    public k90 i;
    public er0 j;
    public fr0 k;
    public final rj0 l;
    public String m;
    public f90 n;
    public final ArrayDeque o;
    public final ArrayDeque p;
    public boolean q;
    public int r;
    public String s;
    public boolean t;
    public int u;
    public boolean v;

    public m90(uj0 uj0Var, v4 v4Var, z1 z1Var, Random random, long j, long j2) {
        yn0.m(uj0Var, "taskRunner");
        this.a = v4Var;
        this.b = z1Var;
        this.c = random;
        this.d = j;
        this.e = null;
        this.f = j2;
        this.l = uj0Var.f();
        this.o = new ArrayDeque();
        this.p = new ArrayDeque();
        this.r = -1;
        String str = (String) v4Var.c;
        if (!yn0.d("GET", str)) {
            throw new IllegalArgumentException(th0.q("Request must be GET: ", str).toString());
        }
        p9 p9Var = p9.i;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.g = li.q(bArr).a();
    }

    public final void a(ob0 ob0Var, hk hkVar) throws ProtocolException {
        int i = ob0Var.i;
        if (i != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + i + ' ' + ob0Var.h + '\'');
        }
        String strA = ob0.a(ob0Var, "Connection");
        if (!wi0.V("Upgrade", strA)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strA + '\'');
        }
        String strA2 = ob0.a(ob0Var, "Upgrade");
        if (!wi0.V("websocket", strA2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strA2 + '\'');
        }
        String strA3 = ob0.a(ob0Var, "Sec-WebSocket-Accept");
        p9 p9Var = p9.i;
        String strA4 = li.h(this.g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").b("SHA-1").a();
        if (yn0.d(strA4, strA3)) {
            if (hkVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA4 + "' but was '" + strA3 + '\'');
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:18:0x001d, B:19:0x002c, B:23:0x0040, B:25:0x0050, B:27:0x0054, B:30:0x0059, B:32:0x006c, B:40:0x007a, B:41:0x0087, B:42:0x0088, B:43:0x0091, B:21:0x0033), top: B:46:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0050 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:18:0x001d, B:19:0x002c, B:23:0x0040, B:25:0x0050, B:27:0x0054, B:30:0x0059, B:32:0x006c, B:40:0x007a, B:41:0x0087, B:42:0x0088, B:43:0x0091, B:21:0x0033), top: B:46:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:18:0x001d, B:19:0x002c, B:23:0x0040, B:25:0x0050, B:27:0x0054, B:30:0x0059, B:32:0x006c, B:40:0x007a, B:41:0x0087, B:42:0x0088, B:43:0x0091, B:21:0x0033), top: B:46:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[Catch: all -> 0x0075, TRY_ENTER, TryCatch #0 {all -> 0x0075, blocks: (B:18:0x001d, B:19:0x002c, B:23:0x0040, B:25:0x0050, B:27:0x0054, B:30:0x0059, B:32:0x006c, B:40:0x007a, B:41:0x0087, B:42:0x0088, B:43:0x0091, B:21:0x0033), top: B:46:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0088 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:18:0x001d, B:19:0x002c, B:23:0x0040, B:25:0x0050, B:27:0x0054, B:30:0x0059, B:32:0x006c, B:40:0x007a, B:41:0x0087, B:42:0x0088, B:43:0x0091, B:21:0x0033), top: B:46:0x0005 }] */
    public final boolean b(String str, int i) {
        StringBuilder sb;
        String string;
        p9 p9VarH;
        k90 k90Var;
        synchronized (this) {
            try {
                if (i >= 1000 && i < 5000) {
                    if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                        string = null;
                    } else {
                        sb = new StringBuilder("Code ");
                        sb.append(i);
                        sb.append(" is reserved and may not be used.");
                    }
                    if (string == null) {
                        throw new IllegalArgumentException(string.toString());
                    }
                    p9 p9Var = p9.i;
                    p9VarH = li.h(str);
                    if (p9VarH.f.length <= 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                    if (!this.t && !this.q) {
                        this.q = true;
                        this.p.add(new j90(i, p9VarH));
                        byte[] bArr = wn0.a;
                        k90Var = this.i;
                        if (k90Var != null) {
                            this.l.c(k90Var, 0L);
                        }
                        return true;
                    }
                    return false;
                }
                sb = new StringBuilder("Code must be in range [1000,5000): ");
                sb.append(i);
                string = sb.toString();
                if (string == null) {
                    throw new IllegalArgumentException(string.toString());
                }
                p9 p9Var2 = p9.i;
                p9VarH = li.h(str);
                if (p9VarH.f.length <= 123) {
                    throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                }
                if (!this.t) {
                    this.q = true;
                    this.p.add(new j90(i, p9VarH));
                    byte[] bArr2 = wn0.a;
                    k90Var = this.i;
                    if (k90Var != null) {
                        this.l.c(k90Var, 0L);
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Exception exc, ob0 ob0Var) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            f90 f90Var = this.n;
            this.n = null;
            er0 er0Var = this.j;
            this.j = null;
            fr0 fr0Var = this.k;
            this.k = null;
            this.l.e();
            try {
                this.b.x(this, exc, ob0Var);
            } finally {
                if (f90Var != null) {
                    wn0.b(f90Var);
                }
                if (er0Var != null) {
                    wn0.b(er0Var);
                }
                if (fr0Var != null) {
                    wn0.b(fr0Var);
                }
            }
        }
    }

    public final void d(String str, f90 f90Var) {
        yn0.m(str, "name");
        cr0 cr0Var = this.e;
        yn0.j(cr0Var);
        synchronized (this) {
            try {
                this.m = str;
                this.n = f90Var;
                boolean z = f90Var.f;
                this.k = new fr0(z, f90Var.h, this.c, cr0Var.a, z ? cr0Var.c : cr0Var.e, this.f);
                this.i = new k90(this);
                long j = this.d;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.l.c(new cr(str.concat(" ping"), this, nanos, 1), nanos);
                }
                if (!this.p.isEmpty()) {
                    byte[] bArr = wn0.a;
                    k90 k90Var = this.i;
                    if (k90Var != null) {
                        this.l.c(k90Var, 0L);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z2 = f90Var.f;
        this.j = new er0(z2, f90Var.g, this, cr0Var.a, z2 ^ true ? cr0Var.c : cr0Var.e);
    }

    public final void e() throws IOException {
        while (this.r == -1) {
            er0 er0Var = this.j;
            yn0.j(er0Var);
            er0Var.n();
            if (er0Var.o) {
                er0Var.a();
            } else {
                int i = er0Var.l;
                if (i != 1 && i != 2) {
                    byte[] bArr = wn0.a;
                    String hexString = Integer.toHexString(i);
                    yn0.l(hexString, "toHexString(this)");
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (true) {
                    if (!er0Var.k) {
                        long j = er0Var.m;
                        k9 k9Var = er0Var.r;
                        if (j > 0) {
                            er0Var.g.B(k9Var, j);
                            if (!er0Var.f) {
                                j9 j9Var = er0Var.u;
                                yn0.j(j9Var);
                                k9Var.D(j9Var);
                                j9Var.a(k9Var.g - er0Var.m);
                                byte[] bArr2 = er0Var.t;
                                yn0.j(bArr2);
                                va0.o0(j9Var, bArr2);
                                j9Var.close();
                            }
                        }
                        if (er0Var.n) {
                            if (er0Var.p) {
                                xy xyVar = er0Var.s;
                                if (xyVar == null) {
                                    xyVar = new xy(1, er0Var.j);
                                    er0Var.s = xyVar;
                                }
                                yn0.m(k9Var, "buffer");
                                k9 k9Var2 = xyVar.h;
                                if (k9Var2.g != 0) {
                                    throw new IllegalArgumentException("Failed requirement.".toString());
                                }
                                boolean z = xyVar.g;
                                Object obj = xyVar.i;
                                if (z) {
                                    ((Inflater) obj).reset();
                                }
                                k9Var2.M(k9Var);
                                k9Var2.P(65535);
                                Inflater inflater = (Inflater) obj;
                                long bytesRead = inflater.getBytesRead() + k9Var2.g;
                                do {
                                    ((wr) xyVar.j).a(k9Var, Long.MAX_VALUE);
                                } while (inflater.getBytesRead() < bytesRead);
                            }
                            dr0 dr0Var = er0Var.h;
                            if (i != 1) {
                                p9 p9VarI = k9Var.i(k9Var.g);
                                m90 m90Var = (m90) dr0Var;
                                m90Var.getClass();
                                yn0.m(p9VarI, "bytes");
                                m90Var.b.getClass();
                                break;
                            }
                            ((m90) dr0Var).f(k9Var.G());
                            break;
                        }
                        while (!er0Var.k) {
                            er0Var.n();
                            if (!er0Var.o) {
                                break;
                            } else {
                                er0Var.a();
                            }
                        }
                        if (er0Var.l != 0) {
                            int i2 = er0Var.l;
                            byte[] bArr3 = wn0.a;
                            String hexString2 = Integer.toHexString(i2);
                            yn0.l(hexString2, "toHexString(this)");
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    } else {
                        throw new IOException("closed");
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:156:0x0316  */
    /* JADX WARN: Code duplicated, block: B:163:0x0330  */
    /* JADX WARN: Code duplicated, block: B:166:0x0335  */
    /* JADX WARN: Code duplicated, block: B:167:0x0337  */
    /* JADX WARN: Code duplicated, block: B:168:0x0339 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x033e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0354 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x035f A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0369 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0396 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x03b9 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:193:0x03de A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x03ec A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:198:0x03f3 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:204:0x040a A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:208:0x0447 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0459 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x04b8 A[Catch: Exception -> 0x00d5, TryCatch #4 {Exception -> 0x00d5, blocks: (B:13:0x0056, B:15:0x0059, B:16:0x005a, B:19:0x006b, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a5, B:29:0x00ad, B:31:0x00b5, B:34:0x00be, B:36:0x00c4, B:44:0x00dd, B:45:0x00e2, B:47:0x00ea, B:48:0x00ef, B:51:0x00f8, B:54:0x0100, B:56:0x0113, B:57:0x0128, B:59:0x0130, B:60:0x0143, B:62:0x0151, B:64:0x0161, B:66:0x016f, B:68:0x0179, B:70:0x0183, B:72:0x018b, B:74:0x0193, B:76:0x0199, B:79:0x01ab, B:96:0x01ea, B:97:0x01eb, B:98:0x01f0, B:104:0x0209, B:106:0x0211, B:108:0x0219, B:110:0x0221, B:112:0x0229, B:114:0x0265, B:116:0x026d, B:118:0x0275, B:120:0x027d, B:125:0x028d, B:127:0x02b3, B:132:0x02c3, B:135:0x02ce, B:137:0x02d6, B:139:0x02e6, B:143:0x02ef, B:157:0x0317, B:160:0x0321, B:172:0x033f, B:174:0x0354, B:175:0x0359, B:177:0x035f, B:181:0x0369, B:182:0x036e, B:184:0x0396, B:186:0x03b9, B:188:0x03bf, B:189:0x03c4, B:192:0x03da, B:203:0x0407, B:209:0x044d, B:211:0x0459, B:212:0x0489, B:214:0x04b8, B:216:0x04be, B:218:0x04c4, B:219:0x04d9, B:226:0x04f8, B:228:0x0511, B:229:0x051f, B:231:0x0541, B:232:0x0552, B:235:0x05a1, B:264:0x05ed, B:261:0x05e0, B:208:0x0447, B:193:0x03de, B:195:0x03ec, B:199:0x03f9, B:198:0x03f3, B:202:0x0400, B:204:0x040a, B:267:0x05f0, B:268:0x05f1, B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab, B:81:0x01ae, B:83:0x01b1, B:86:0x01b6, B:90:0x01bb, B:93:0x01e7, B:94:0x01e8, B:82:0x01af, B:14:0x0057), top: B:277:0x0056, inners: #0, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:224:0x04f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:233:0x059e  */
    /* JADX WARN: Code duplicated, block: B:236:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:237:0x05a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:245:0x05b2 A[Catch: all -> 0x05b4, DONT_GENERATE, TryCatch #0 {all -> 0x05b4, blocks: (B:240:0x05aa, B:242:0x05ad, B:245:0x05b2, B:251:0x05b8, B:252:0x05b9, B:253:0x05ba, B:259:0x05d1, B:260:0x05df, B:241:0x05ab), top: B:271:0x05aa, outer: #4, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x05c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:274:0x05ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void f(String str) {
        long j;
        int i;
        long j2;
        int i2;
        boolean z;
        SharedPreferences.Editor editorEdit;
        JSONObject jSONObject;
        boolean z2;
        String strS2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j3;
        String string;
        String strF;
        String strF2;
        String str2;
        String strN1;
        SharedPreferences sharedPreferences;
        String string2;
        long j4;
        z1 z1Var = this.b;
        if (((RideAutoAcceptService) z1Var.i).Z0 == this && ((RideAutoAcceptService) z1Var.i).g.getBoolean("loggedIn", false) && ((String) z1Var.g).equals(((RideAutoAcceptService) z1Var.i).g.getString("userId", "")) && ((String) z1Var.h).equals(((RideAutoAcceptService) z1Var.i).g.getString("deviceId", ""))) {
            RideAutoAcceptService rideAutoAcceptService = (RideAutoAcceptService) z1Var.i;
            rideAutoAcceptService.getClass();
            try {
                synchronized (oo0.class) {
                    j = oo0.d;
                }
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.optBoolean("ok", false)) {
                    o6.c(rideAutoAcceptService.g, jSONObject2.optJSONObject("appUpdate"));
                    rideAutoAcceptService.d1 = System.currentTimeMillis();
                    String strOptString = jSONObject2.optString("invalidatedPlanId", "");
                    boolean z7 = jSONObject2.optBoolean("revoked", false) || jSONObject2.optBoolean("forceLock", false) || jSONObject2.optBoolean("forcePlanLock", false) || jSONObject2.optBoolean("banned", false) || jSONObject2.optBoolean("blocked", false) || jSONObject2.optBoolean("deviceBlocked", false) || jSONObject2.optBoolean("adminBlocked", false) || (!strOptString.isEmpty() && strOptString.equals(rideAutoAcceptService.g.getString("planId", "")));
                    if (z7) {
                        oo0.h(rideAutoAcceptService.g);
                    }
                    if (!jSONObject2.optBoolean("refresh", false)) {
                        if (!z7 && oo0.U(jSONObject2)) {
                            va0.n(rideAutoAcceptService.g, jSONObject2.optJSONObject("engineConfig"));
                            if (jSONObject2.has("rideLogSync")) {
                                rideAutoAcceptService.g.edit().putBoolean("rideLogSyncEnabled", jSONObject2.optBoolean("rideLogSync", true)).apply();
                            }
                            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("ads");
                            if (jSONObjectOptJSONObject3 != null) {
                                rideAutoAcceptService.g.edit().putString("serverAdsJson", jSONObjectOptJSONObject3.toString()).apply();
                            }
                            String string3 = jSONObject2.toString();
                            if (string3.equals(rideAutoAcceptService.c1)) {
                                String strOptString2 = jSONObject2.optString("planId", "");
                                if (!jSONObject2.optBoolean("planActive", false) || jSONObject2.optLong("expiryMs", 0L) <= System.currentTimeMillis() || !rideAutoAcceptService.g.getBoolean("appOnline", false) || !rideAutoAcceptService.g.getBoolean("autoAcceptAllowed", false) || !jSONObject2.optBoolean("appOnline", true) || !jSONObject2.optBoolean("autoAcceptAllowed", true) || strOptString2.isEmpty() || !strOptString2.equals(rideAutoAcceptService.g.getString("planId", ""))) {
                                    oo0.d1();
                                    return;
                                }
                                synchronized (oo0.class) {
                                    try {
                                        synchronized (oo0.class) {
                                            j4 = oo0.d;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (j == j4) {
                                    oo0.p1(rideAutoAcceptService, rideAutoAcceptService.g.getString("userId", ""), strOptString2, true, jSONObject2.optLong("expiryMs", 0L));
                                    rideAutoAcceptService.g.edit().putLong("planVerifiedAt", System.currentTimeMillis()).apply();
                                }
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            boolean zOptBoolean = jSONObject2.optBoolean("planActive", false);
                            long jOptLong = jSONObject2.optLong("expiryMs", 0L);
                            boolean z8 = zOptBoolean && jOptLong > jCurrentTimeMillis;
                            boolean zHas = jSONObject2.has("appOnline");
                            boolean zOptBoolean2 = zHas ? jSONObject2.optBoolean("appOnline", z8) : z8;
                            boolean zOptBoolean3 = jSONObject2.has("autoAcceptAllowed") ? jSONObject2.optBoolean("autoAcceptAllowed", z8) : z8;
                            boolean zOptBoolean4 = jSONObject2.optBoolean("rejectModeAllowed", false);
                            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("visiblePlanTypes");
                            String strOptString3 = jSONObject2.optString("planId", "");
                            String strOptString4 = jSONObject2.optString("planType", "");
                            String strF3 = vt.f(jSONObject2.optString("planCategory", ""));
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("planPlatforms");
                            boolean z9 = "rapido".equals(strF3) || "ola".equals(strF3) || "porter".equals(strF3) || "uber".equals(strF3) || "combo".equals(strF3);
                            boolean zOptBoolean5 = jSONObject2.optBoolean("isTrial", false);
                            String strOptString5 = jSONObject2.optString("trialMode", "");
                            int iOptInt = jSONObject2.optInt("rideLimit", 0);
                            int iOptInt2 = jSONObject2.optInt("remainingRides", 0);
                            if (!z8 || (!strOptString3.trim().isEmpty() && z9)) {
                                if (zOptBoolean && zOptBoolean5 && "rides".equals(strOptString5)) {
                                    boolean z10 = !strOptString3.isEmpty() && strOptString3.equals(rideAutoAcceptService.g.getString("consumedTrialPlanId", ""));
                                    i = iOptInt2;
                                    boolean z11 = rideAutoAcceptService.g.getInt("trialRidesLeft", 1) <= 0;
                                    if (z10 && z11) {
                                        j2 = 0;
                                        zOptBoolean = false;
                                        i2 = 0;
                                    }
                                    if (zOptBoolean || j2 <= jCurrentTimeMillis) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    editorEdit = rideAutoAcceptService.g.edit();
                                    if (!z && zOptBoolean3) {
                                        jSONObject = jSONObject2;
                                        boolean z12 = rideAutoAcceptService.g.getBoolean("appOnline", false);
                                        if (zHas) {
                                            z2 = zOptBoolean2;
                                        } else if (!zOptBoolean2 || z12) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                        editorEdit.putBoolean("appOnline", z2);
                                        editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean3);
                                        if (z) {
                                            editorEdit.putString("planId", strOptString3);
                                        }
                                        strS2 = RideAutoAcceptService.S2(jSONArrayOptJSONArray2);
                                        if (z && vt.A(strF3)) {
                                            strS2 = strF3;
                                        }
                                        if (z) {
                                            editorEdit.putString("planPlatforms", strS2);
                                        }
                                        editorEdit.putBoolean("rejectModeAllowed", zOptBoolean4);
                                        editorEdit.putString("visiblePlanTypes", RideAutoAcceptService.Z7(jSONArrayOptJSONArray));
                                        editorEdit.putBoolean("isTrial", zOptBoolean5);
                                        editorEdit.putString("trialMode", strOptString5);
                                        editorEdit.putInt("trialRideLimit", iOptInt);
                                        editorEdit.putInt("trialRidesLeft", i2);
                                        if (z) {
                                            editorEdit.putLong("planExpiry", j2);
                                            editorEdit.putString("planType", strOptString4);
                                            editorEdit.putString("planCategory", strF3);
                                            String string4 = rideAutoAcceptService.g.getString("consumedTrialPlanId", "");
                                            if (!strOptString3.isEmpty() && !strOptString3.equals(string4)) {
                                                editorEdit.remove("consumedTrialPlanId");
                                            }
                                            string = rideAutoAcceptService.g.getString("category", "");
                                            if ("combo".equals(strF3)) {
                                                str2 = "category";
                                                strN1 = "combo";
                                            } else {
                                                strF = vt.f(string);
                                                strF2 = vt.f(strF3);
                                                if (!strF.isEmpty()) {
                                                    sharedPreferences = rideAutoAcceptService.g;
                                                    string2 = "";
                                                    if (sharedPreferences != null) {
                                                        string2 = sharedPreferences.getString("planPlatforms", "");
                                                    }
                                                    if (vt.g(strF, strF2, string2)) {
                                                    }
                                                    rideAutoAcceptService.Q0 = j2;
                                                }
                                                str2 = "category";
                                                strN1 = RideAutoAcceptService.n1(strF3);
                                            }
                                            editorEdit.putString(str2, strN1);
                                            rideAutoAcceptService.Q0 = j2;
                                        } else {
                                            editorEdit.putString("planId", "");
                                            editorEdit.putLong("planExpiry", 0L);
                                            editorEdit.putString("planType", "");
                                            editorEdit.putString("planCategory", "");
                                            editorEdit.putBoolean("isTrial", false);
                                            editorEdit.putString("trialMode", "");
                                            editorEdit.putInt("trialRideLimit", 0);
                                            editorEdit.putInt("trialRidesLeft", 0);
                                            rideAutoAcceptService.Q0 = 0L;
                                        }
                                        if (z || !z2 || !zOptBoolean3) {
                                            editorEdit.putBoolean("autoAccept", false);
                                        }
                                        JSONObject jSONObject3 = jSONObject;
                                        jSONObjectOptJSONObject = jSONObject3.optJSONObject("serverFilters");
                                        if (jSONObjectOptJSONObject != null) {
                                            editorEdit.putFloat("serverMinFare", (float) jSONObjectOptJSONObject.optDouble("minFare", 0.0d));
                                            editorEdit.putFloat("serverMaxPickupKm", (float) jSONObjectOptJSONObject.optDouble("maxPickupKm", 0.0d));
                                            editorEdit.putFloat("serverMinDropKm", (float) jSONObjectOptJSONObject.optDouble("minDropKm", 0.0d));
                                            editorEdit.putInt("serverDailyLimit", jSONObjectOptJSONObject.optInt("dailyRideLimit", 0));
                                        }
                                        jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("userFilters");
                                        JSONObject jSONObjectOptJSONObject4 = jSONObject3.optJSONObject("categoryFilters");
                                        z3 = rideAutoAcceptService.g.getBoolean("filterSyncPending", false);
                                        String string5 = rideAutoAcceptService.g.getString("filterSyncCategory", "");
                                        String string6 = rideAutoAcceptService.g.getString("filterSyncSignature", "");
                                        String strM6 = RideAutoAcceptService.M6(string5, jSONObjectOptJSONObject4, jSONObjectOptJSONObject2);
                                        if (z3 && !string6.isEmpty() && string6.equals(strM6)) {
                                            editorEdit.putBoolean("filterSyncPending", false);
                                            editorEdit.putString("filterSyncCategory", "");
                                            editorEdit.putString("filterSyncSignature", "");
                                            z3 = false;
                                        }
                                        if (System.currentTimeMillis() - rideAutoAcceptService.g.getLong("localFilterSavedAt", 0L) < 600000) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (jSONObjectOptJSONObject2 != null || z4 || z3) {
                                            z5 = false;
                                        } else {
                                            RideAutoAcceptService.c8(editorEdit, jSONObjectOptJSONObject4);
                                            editorEdit.putFloat("minFare", (float) jSONObjectOptJSONObject2.optDouble("minFare", 0.0d));
                                            if (jSONObjectOptJSONObject2.has("maxFare")) {
                                                editorEdit.putFloat("maxFare", (float) jSONObjectOptJSONObject2.optDouble("maxFare", 0.0d));
                                            }
                                            editorEdit.putFloat("maxPickupKm", (float) jSONObjectOptJSONObject2.optDouble("maxPickupKm", 0.0d));
                                            editorEdit.putFloat("minDropKm", (float) jSONObjectOptJSONObject2.optDouble("minDropKm", 0.0d));
                                            if (jSONObjectOptJSONObject2.has("filterMode")) {
                                                editorEdit.putString("filterMode", oo0.C0(jSONObjectOptJSONObject2.optString("filterMode", "fare")));
                                            }
                                            editorEdit.putString("dropKeywords", jSONObjectOptJSONObject2.optString("dropKeywords", ""));
                                            editorEdit.putBoolean("includeBonusInFare", jSONObjectOptJSONObject2.optBoolean("includeBonus", true));
                                            z5 = false;
                                            editorEdit.putBoolean("scheduleEnabled", jSONObjectOptJSONObject2.optBoolean("scheduleEnabled", false));
                                            editorEdit.putString("scheduleStart", RideAutoAcceptService.o3(jSONObjectOptJSONObject2.optString("scheduleStart", "06:00"), "06:00"));
                                            editorEdit.putString("scheduleEnd", RideAutoAcceptService.o3(jSONObjectOptJSONObject2.optString("scheduleEnd", "23:00"), "23:00"));
                                        }
                                        synchronized (oo0.class) {
                                            if (z && z2 && zOptBoolean3) {
                                                try {
                                                    synchronized (oo0.class) {
                                                        j3 = oo0.d;
                                                        if (j != j3) {
                                                        }
                                                    }
                                                    return;
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            String string7 = rideAutoAcceptService.g.getString("userId", "");
                                            if (!z && z2 && zOptBoolean3) {
                                                z6 = true;
                                            } else {
                                                z6 = z5;
                                            }
                                            oo0.p1(rideAutoAcceptService, string7, strOptString3, z6, j2);
                                            editorEdit.apply();
                                            rideAutoAcceptService.c1 = string3;
                                            rideAutoAcceptService.f.post(new iw(rideAutoAcceptService, z, z2, 1));
                                            return;
                                        }
                                    }
                                    jSONObject = jSONObject2;
                                    if (zHas) {
                                        z2 = zOptBoolean2;
                                    } else if (zOptBoolean2) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                    editorEdit.putBoolean("appOnline", z2);
                                    editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean3);
                                    if (z) {
                                        editorEdit.putString("planId", strOptString3);
                                    }
                                    strS2 = RideAutoAcceptService.S2(jSONArrayOptJSONArray2);
                                    if (z) {
                                        strS2 = strF3;
                                    }
                                    if (z) {
                                        editorEdit.putString("planPlatforms", strS2);
                                    }
                                    editorEdit.putBoolean("rejectModeAllowed", zOptBoolean4);
                                    editorEdit.putString("visiblePlanTypes", RideAutoAcceptService.Z7(jSONArrayOptJSONArray));
                                    editorEdit.putBoolean("isTrial", zOptBoolean5);
                                    editorEdit.putString("trialMode", strOptString5);
                                    editorEdit.putInt("trialRideLimit", iOptInt);
                                    editorEdit.putInt("trialRidesLeft", i2);
                                    if (z) {
                                        editorEdit.putLong("planExpiry", j2);
                                        editorEdit.putString("planType", strOptString4);
                                        editorEdit.putString("planCategory", strF3);
                                        String string8 = rideAutoAcceptService.g.getString("consumedTrialPlanId", "");
                                        if (!strOptString3.isEmpty()) {
                                            editorEdit.remove("consumedTrialPlanId");
                                        }
                                        string = rideAutoAcceptService.g.getString("category", "");
                                        if ("combo".equals(strF3)) {
                                            str2 = "category";
                                            strN1 = "combo";
                                        } else {
                                            strF = vt.f(string);
                                            strF2 = vt.f(strF3);
                                            if (!strF.isEmpty()) {
                                                sharedPreferences = rideAutoAcceptService.g;
                                                string2 = "";
                                                if (sharedPreferences != null) {
                                                    string2 = sharedPreferences.getString("planPlatforms", "");
                                                }
                                                if (vt.g(strF, strF2, string2)) {
                                                }
                                                rideAutoAcceptService.Q0 = j2;
                                            }
                                            str2 = "category";
                                            strN1 = RideAutoAcceptService.n1(strF3);
                                        }
                                        editorEdit.putString(str2, strN1);
                                        rideAutoAcceptService.Q0 = j2;
                                    } else {
                                        editorEdit.putString("planId", "");
                                        editorEdit.putLong("planExpiry", 0L);
                                        editorEdit.putString("planType", "");
                                        editorEdit.putString("planCategory", "");
                                        editorEdit.putBoolean("isTrial", false);
                                        editorEdit.putString("trialMode", "");
                                        editorEdit.putInt("trialRideLimit", 0);
                                        editorEdit.putInt("trialRidesLeft", 0);
                                        rideAutoAcceptService.Q0 = 0L;
                                    }
                                    if (z) {
                                        editorEdit.putBoolean("autoAccept", false);
                                    } else {
                                        editorEdit.putBoolean("autoAccept", false);
                                    }
                                    JSONObject jSONObject4 = jSONObject;
                                    jSONObjectOptJSONObject = jSONObject4.optJSONObject("serverFilters");
                                    if (jSONObjectOptJSONObject != null) {
                                        editorEdit.putFloat("serverMinFare", (float) jSONObjectOptJSONObject.optDouble("minFare", 0.0d));
                                        editorEdit.putFloat("serverMaxPickupKm", (float) jSONObjectOptJSONObject.optDouble("maxPickupKm", 0.0d));
                                        editorEdit.putFloat("serverMinDropKm", (float) jSONObjectOptJSONObject.optDouble("minDropKm", 0.0d));
                                        editorEdit.putInt("serverDailyLimit", jSONObjectOptJSONObject.optInt("dailyRideLimit", 0));
                                    }
                                    jSONObjectOptJSONObject2 = jSONObject4.optJSONObject("userFilters");
                                    JSONObject jSONObjectOptJSONObject5 = jSONObject4.optJSONObject("categoryFilters");
                                    z3 = rideAutoAcceptService.g.getBoolean("filterSyncPending", false);
                                    String string9 = rideAutoAcceptService.g.getString("filterSyncCategory", "");
                                    String string10 = rideAutoAcceptService.g.getString("filterSyncSignature", "");
                                    String strM7 = RideAutoAcceptService.M6(string9, jSONObjectOptJSONObject5, jSONObjectOptJSONObject2);
                                    if (z3) {
                                        editorEdit.putBoolean("filterSyncPending", false);
                                        editorEdit.putString("filterSyncCategory", "");
                                        editorEdit.putString("filterSyncSignature", "");
                                        z3 = false;
                                    }
                                    if (System.currentTimeMillis() - rideAutoAcceptService.g.getLong("localFilterSavedAt", 0L) < 600000) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        z5 = false;
                                    } else {
                                        z5 = false;
                                    }
                                    synchronized (oo0.class) {
                                        if (z) {
                                            synchronized (oo0.class) {
                                                j3 = oo0.d;
                                                if (j != j3) {
                                                    return;
                                                }
                                            }
                                        }
                                        String string11 = rideAutoAcceptService.g.getString("userId", "");
                                        if (!z) {
                                            z6 = z5;
                                        } else {
                                            z6 = z5;
                                        }
                                        oo0.p1(rideAutoAcceptService, string11, strOptString3, z6, j2);
                                        editorEdit.apply();
                                        rideAutoAcceptService.c1 = string3;
                                        rideAutoAcceptService.f.post(new iw(rideAutoAcceptService, z, z2, 1));
                                        return;
                                    }
                                }
                                i = iOptInt2;
                                j2 = jOptLong;
                                i2 = i;
                                if (zOptBoolean) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                editorEdit = rideAutoAcceptService.g.edit();
                                if (!z) {
                                    jSONObject = jSONObject2;
                                } else {
                                    jSONObject = jSONObject2;
                                }
                                if (zHas) {
                                    z2 = zOptBoolean2;
                                } else if (zOptBoolean2) {
                                    z2 = true;
                                } else {
                                    z2 = true;
                                }
                                editorEdit.putLong("planVerifiedAt", System.currentTimeMillis());
                                editorEdit.putBoolean("appOnline", z2);
                                editorEdit.putBoolean("autoAcceptAllowed", zOptBoolean3);
                                if (z) {
                                    editorEdit.putString("planId", strOptString3);
                                }
                                strS2 = RideAutoAcceptService.S2(jSONArrayOptJSONArray2);
                                if (z) {
                                    strS2 = strF3;
                                }
                                if (z) {
                                    editorEdit.putString("planPlatforms", strS2);
                                }
                                editorEdit.putBoolean("rejectModeAllowed", zOptBoolean4);
                                editorEdit.putString("visiblePlanTypes", RideAutoAcceptService.Z7(jSONArrayOptJSONArray));
                                editorEdit.putBoolean("isTrial", zOptBoolean5);
                                editorEdit.putString("trialMode", strOptString5);
                                editorEdit.putInt("trialRideLimit", iOptInt);
                                editorEdit.putInt("trialRidesLeft", i2);
                                if (z) {
                                    editorEdit.putLong("planExpiry", j2);
                                    editorEdit.putString("planType", strOptString4);
                                    editorEdit.putString("planCategory", strF3);
                                    String string12 = rideAutoAcceptService.g.getString("consumedTrialPlanId", "");
                                    if (!strOptString3.isEmpty()) {
                                        editorEdit.remove("consumedTrialPlanId");
                                    }
                                    string = rideAutoAcceptService.g.getString("category", "");
                                    if ("combo".equals(strF3)) {
                                        str2 = "category";
                                        strN1 = "combo";
                                    } else {
                                        strF = vt.f(string);
                                        strF2 = vt.f(strF3);
                                        if (!strF.isEmpty()) {
                                            sharedPreferences = rideAutoAcceptService.g;
                                            string2 = "";
                                            if (sharedPreferences != null) {
                                                string2 = sharedPreferences.getString("planPlatforms", "");
                                            }
                                            if (vt.g(strF, strF2, string2)) {
                                            }
                                            rideAutoAcceptService.Q0 = j2;
                                        }
                                        str2 = "category";
                                        strN1 = RideAutoAcceptService.n1(strF3);
                                    }
                                    editorEdit.putString(str2, strN1);
                                    rideAutoAcceptService.Q0 = j2;
                                } else {
                                    editorEdit.putString("planId", "");
                                    editorEdit.putLong("planExpiry", 0L);
                                    editorEdit.putString("planType", "");
                                    editorEdit.putString("planCategory", "");
                                    editorEdit.putBoolean("isTrial", false);
                                    editorEdit.putString("trialMode", "");
                                    editorEdit.putInt("trialRideLimit", 0);
                                    editorEdit.putInt("trialRidesLeft", 0);
                                    rideAutoAcceptService.Q0 = 0L;
                                }
                                if (z) {
                                    editorEdit.putBoolean("autoAccept", false);
                                } else {
                                    editorEdit.putBoolean("autoAccept", false);
                                }
                                JSONObject jSONObject5 = jSONObject;
                                jSONObjectOptJSONObject = jSONObject5.optJSONObject("serverFilters");
                                if (jSONObjectOptJSONObject != null) {
                                    editorEdit.putFloat("serverMinFare", (float) jSONObjectOptJSONObject.optDouble("minFare", 0.0d));
                                    editorEdit.putFloat("serverMaxPickupKm", (float) jSONObjectOptJSONObject.optDouble("maxPickupKm", 0.0d));
                                    editorEdit.putFloat("serverMinDropKm", (float) jSONObjectOptJSONObject.optDouble("minDropKm", 0.0d));
                                    editorEdit.putInt("serverDailyLimit", jSONObjectOptJSONObject.optInt("dailyRideLimit", 0));
                                }
                                jSONObjectOptJSONObject2 = jSONObject5.optJSONObject("userFilters");
                                JSONObject jSONObjectOptJSONObject6 = jSONObject5.optJSONObject("categoryFilters");
                                z3 = rideAutoAcceptService.g.getBoolean("filterSyncPending", false);
                                String string13 = rideAutoAcceptService.g.getString("filterSyncCategory", "");
                                String string14 = rideAutoAcceptService.g.getString("filterSyncSignature", "");
                                String strM8 = RideAutoAcceptService.M6(string13, jSONObjectOptJSONObject6, jSONObjectOptJSONObject2);
                                if (z3) {
                                    editorEdit.putBoolean("filterSyncPending", false);
                                    editorEdit.putString("filterSyncCategory", "");
                                    editorEdit.putString("filterSyncSignature", "");
                                    z3 = false;
                                }
                                if (System.currentTimeMillis() - rideAutoAcceptService.g.getLong("localFilterSavedAt", 0L) < 600000) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (jSONObjectOptJSONObject2 != null) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                synchronized (oo0.class) {
                                    if (z) {
                                        synchronized (oo0.class) {
                                            j3 = oo0.d;
                                            if (j != j3) {
                                                return;
                                            }
                                        }
                                    }
                                    String string15 = rideAutoAcceptService.g.getString("userId", "");
                                    if (!z) {
                                        z6 = z5;
                                    } else {
                                        z6 = z5;
                                    }
                                    oo0.p1(rideAutoAcceptService, string15, strOptString3, z6, j2);
                                    editorEdit.apply();
                                    rideAutoAcceptService.c1 = string3;
                                    rideAutoAcceptService.f.post(new iw(rideAutoAcceptService, z, z2, 1));
                                    return;
                                }
                            }
                            if (!zOptBoolean2 || !zOptBoolean3) {
                                oo0.h(rideAutoAcceptService.g);
                                return;
                            }
                            e.getMessage();
                        }
                        return;
                    }
                    rideAutoAcceptService.V0.set(true);
                    rideAutoAcceptService.W5();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x0081, TRY_ENTER, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0088 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb A[Catch: all -> 0x0081, TRY_LEAVE, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0105  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0117 A[Catch: all -> 0x0081, TryCatch #0 {all -> 0x0081, blocks: (B:29:0x0075, B:32:0x0084, B:34:0x0088, B:65:0x00f7, B:67:0x00fb, B:76:0x0114, B:77:0x0116, B:52:0x00b3, B:53:0x00c2, B:57:0x00d5, B:58:0x00de, B:54:0x00c7, B:59:0x00df, B:61:0x00e9, B:62:0x00ec, B:78:0x0117, B:79:0x011c, B:64:0x00f4), top: B:89:0x0073, inners: #1 }] */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b1, code lost:
    
        if (r2 < 3000) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g() {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.m90.g():boolean");
    }
}
