package x;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.crypto.Cipher;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class e2 implements Closeable {
    public final l2 f;
    public Socket g;
    public DataInputStream h;
    public DataOutputStream i;
    public SSLSocket j;

    public e2(l2 l2Var) {
        this.f = l2Var;
    }

    public static byte[] p(String str) {
        try {
            return (str + "\u0000").getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return (str + "\u0000").getBytes();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r0 == r4) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final x.hp C() throws java.io.IOException {
        /*
            r7 = this;
            r0 = 24
            byte[] r0 = new byte[r0]
            java.io.DataInputStream r1 = r7.h
            r1.readFully(r0)
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r0)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r0 = r0.order(r1)
            int r1 = r0.getInt()
            int r2 = r0.getInt()
            r0.getInt()
            int r3 = r0.getInt()
            int r4 = r0.getInt()
            int r0 = r0.getInt()
            if (r3 <= 0) goto L40
            r5 = 1048576(0x100000, float:1.469368E-39)
            if (r3 > r5) goto L38
            byte[] r5 = new byte[r3]
            java.io.DataInputStream r6 = r7.h
            r6.readFully(r5)
            goto L41
        L38:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "message too large"
            r0.<init>(r1)
            throw r0
        L40:
            r5 = 0
        L41:
            x.hp r6 = new x.hp
            r6.<init>()
            r6.a = r1
            r6.b = r2
            r6.c = r3
            r6.d = r5
            int r0 = ~r0
            if (r1 != r0) goto L67
            if (r3 == 0) goto L66
            r0 = 0
            if (r5 != 0) goto L57
            goto L64
        L57:
            int r1 = r5.length
            r2 = r0
        L59:
            if (r0 >= r1) goto L63
            r3 = r5[r0]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r2 = r2 + r3
            int r0 = r0 + 1
            goto L59
        L63:
            r0 = r2
        L64:
            if (r0 != r4) goto L67
        L66:
            return r6
        L67:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "bad message"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x.e2.C():x.hp");
    }

    public final void D(int i, int i2, int i3, byte[] bArr) throws IOException {
        DataOutputStream dataOutputStream = this.i;
        int i4 = 0;
        int length = bArr == null ? 0 : bArr.length;
        if (bArr != null) {
            int length2 = bArr.length;
            int i5 = 0;
            while (i4 < length2) {
                i5 += bArr[i4] & 255;
                i4++;
            }
            i4 = i5;
        }
        int i6 = ~i;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 24).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(i).putInt(i2).putInt(i3).putInt(length).putInt(i4).putInt(i6);
        if (bArr != null) {
            byteBufferOrder.put(bArr);
        }
        dataOutputStream.write(byteBufferOrder.array());
        this.i.flush();
    }

    public final String a(String str) throws IOException {
        int i;
        int i2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        D(1313165391, 1, 0, p(str));
        hp hpVarC = C();
        int i3 = hpVarC.a;
        if (i3 == 1497451343) {
            while (true) {
                hp hpVarC2 = C();
                i = hpVarC2.b;
                i2 = hpVarC2.a;
                if (i2 != 1163154007) {
                    break;
                }
                if (hpVarC2.c > 0) {
                    byte[] bArr = (byte[]) hpVarC2.d;
                    byteArrayOutputStream.write(bArr, 0, bArr.length);
                }
                D(1497451343, 1, i, null);
            }
            if (i2 != 1163086915) {
                throw new IOException("unexpected reply");
            }
            D(1163086915, 1, i, null);
        } else {
            if (i3 != 1163086915) {
                throw new IOException("command was not accepted");
            }
            D(1163086915, 1, hpVarC.b, null);
        }
        return byteArrayOutputStream.toString("UTF-8");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            DataInputStream dataInputStream = this.h;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
        } catch (Throwable unused) {
        }
        try {
            DataOutputStream dataOutputStream = this.i;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
        } catch (Throwable unused2) {
        }
        try {
            SSLSocket sSLSocket = this.j;
            if (sSLSocket != null) {
                sSLSocket.close();
            }
        } catch (Throwable unused3) {
        }
        try {
            Socket socket = this.g;
            if (socket != null) {
                socket.close();
            }
        } catch (Throwable unused4) {
        }
    }

    public final void n(int i) {
        Socket socket = new Socket();
        this.g = socket;
        socket.connect(new InetSocketAddress("127.0.0.1", i), 5000);
        this.g.setTcpNoDelay(true);
        this.g.setSoTimeout(20000);
        this.h = new DataInputStream(this.g.getInputStream());
        this.i = new DataOutputStream(this.g.getOutputStream());
        D(1314410051, 16777216, 4096, p("host::"));
        hp hpVarC = C();
        int i2 = hpVarC.a;
        l2 l2Var = this.f;
        if (i2 == 1397511251) {
            D(1397511251, 16777216, 0, null);
            SSLSocket sSLSocket = (SSLSocket) l2Var.f().getSocketFactory().createSocket(this.g, "127.0.0.1", i, true);
            this.j = sSLSocket;
            sSLSocket.startHandshake();
            this.h = new DataInputStream(this.j.getInputStream());
            this.i = new DataOutputStream(this.j.getOutputStream());
            hpVarC = C();
        } else if (i2 == 1213486401) {
            if (hpVarC.b != 1) {
                throw new IOException("unexpected auth message");
            }
            byte[] bArr = (byte[]) hpVarC.d;
            l2Var.getClass();
            Cipher cipher = Cipher.getInstance("RSA/ECB/NoPadding");
            cipher.init(1, l2Var.b);
            cipher.update(l2.f);
            D(1213486401, 2, 0, cipher.doFinal(bArr));
            hpVarC = C();
            if (hpVarC.a != 1314410051) {
                D(1213486401, 3, 0, l2Var.a());
                hpVarC = C();
            }
        }
        if (hpVarC.a != 1314410051) {
            throw new IOException("connection was not accepted");
        }
    }
}
