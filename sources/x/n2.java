package x;

import android.os.Build;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.net.ssl.SSLSocket;
import moe.shizuku.manager.adb.PairingContext;

/* JADX INFO: loaded from: classes.dex */
public final class n2 implements Closeable {
    public final String f;
    public final int g;
    public final String h;
    public final l2 i;
    public Socket j;
    public SSLSocket k;
    public DataInputStream l;
    public DataOutputStream m;
    public PairingContext n;

    public n2(String str, int i, String str2, l2 l2Var) {
        this.f = str;
        this.g = i;
        this.h = str2;
        this.i = l2Var;
    }

    public static byte[] n(SSLSocket sSLSocket) throws NoSuchMethodException {
        try {
            return (byte[]) Class.forName("com.android.org.conscrypt.Conscrypt").getMethod("exportKeyingMaterial", SSLSocket.class, String.class, byte[].class, Integer.TYPE).invoke(null, sSLSocket, "adb-label\u0000", null, 64);
        } catch (Throwable unused) {
            Method method = sSLSocket.getClass().getMethod("exportKeyingMaterial", String.class, byte[].class, Integer.TYPE);
            method.setAccessible(true);
            return (byte[]) method.invoke(sSLSocket, "adb-label\u0000", null, 64);
        }
    }

    public final void C(byte b, byte[] bArr) throws IOException {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) 1).put(b).putInt(bArr.length);
        this.m.write(byteBufferOrder.array());
        this.m.write(bArr);
        this.m.flush();
    }

    public final byte[] a(int[] iArr) throws IOException {
        byte[] bArr = new byte[6];
        this.l.readFully(bArr);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        byte b = byteBufferOrder.get();
        byte b2 = byteBufferOrder.get();
        int i = byteBufferOrder.getInt();
        if (b != 1) {
            return null;
        }
        if ((b2 != 0 && b2 != 1) || i <= 0 || i > 16384) {
            return null;
        }
        byte[] bArr2 = new byte[i];
        this.l.readFully(bArr2);
        iArr[0] = b2;
        return bArr2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            DataInputStream dataInputStream = this.l;
            if (dataInputStream != null) {
                dataInputStream.close();
            }
        } catch (Throwable unused) {
        }
        try {
            DataOutputStream dataOutputStream = this.m;
            if (dataOutputStream != null) {
                dataOutputStream.close();
            }
        } catch (Throwable unused2) {
        }
        try {
            SSLSocket sSLSocket = this.k;
            if (sSLSocket != null) {
                sSLSocket.close();
            }
        } catch (Throwable unused3) {
        }
        try {
            Socket socket = this.j;
            if (socket != null) {
                socket.close();
            }
        } catch (Throwable unused4) {
        }
        PairingContext pairingContext = this.n;
        if (pairingContext != null) {
            try {
                pairingContext.destroy();
            } catch (Throwable unused5) {
            }
            this.n = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean p() throws IOException, m2 {
        byte[] bArrN;
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            throw new IllegalStateException("needs Android 11 or newer");
        }
        Socket socket = new Socket();
        this.j = socket;
        socket.connect(new InetSocketAddress(this.f, this.g), 6000);
        this.j.setTcpNoDelay(true);
        this.j.setSoTimeout(20000);
        SSLSocket sSLSocket = (SSLSocket) this.i.f().getSocketFactory().createSocket(this.j, this.f, this.g, true);
        this.k = sSLSocket;
        sSLSocket.startHandshake();
        this.l = new DataInputStream(this.k.getInputStream());
        this.m = new DataOutputStream(this.k.getOutputStream());
        byte[] bytes = this.h.getBytes("UTF-8");
        SSLSocket sSLSocket2 = this.k;
        if (i >= 33) {
            try {
                bArrN = (byte[]) Class.forName("android.net.ssl.SSLSockets").getMethod("exportKeyingMaterial", SSLSocket.class, String.class, byte[].class, Integer.TYPE).invoke(null, sSLSocket2, "adb-label\u0000", null, 64);
                if (bArrN == null || bArrN.length != 64) {
                    try {
                        bArrN = n(sSLSocket2);
                    } catch (Throwable unused) {
                        synchronized (eq.class) {
                            if (!eq.a) {
                                eq.a = true;
                                try {
                                    Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                                    Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                                    Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                                    ((Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class})).invoke(((Method) declaredMethod2.invoke(cls, "getRuntime", null)).invoke(null, new Object[0]), new String[]{"L"});
                                } catch (Throwable unused2) {
                                }
                            }
                            try {
                                bArrN = n(sSLSocket2);
                            } catch (Throwable th) {
                                throw new IllegalStateException("this phone does not give the pairing key (Android " + Build.VERSION.SDK_INT + "): " + th.getClass().getSimpleName(), th);
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        } else {
            bArrN = n(sSLSocket2);
        }
        byte[] bArr = new byte[bytes.length + bArrN.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bArrN, 0, bArr, bytes.length, bArrN.length);
        PairingContext pairingContextCreate = PairingContext.create(bArr);
        this.n = pairingContextCreate;
        if (pairingContextCreate == null) {
            throw new IllegalStateException("could not start pairing");
        }
        C((byte) 0, pairingContextCreate.getMsg());
        int[] iArr = new int[1];
        byte[] bArrA = a(iArr);
        if (bArrA == null || iArr[0] != 0 || !this.n.initCipher(bArrA)) {
            return false;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8192).order(ByteOrder.BIG_ENDIAN);
        byte[] bArrA2 = this.i.a();
        byteBufferOrder.put((byte) 0);
        byte[] bArr2 = new byte[8191];
        System.arraycopy(bArrA2, 0, bArr2, 0, Math.min(bArrA2.length, 8191));
        byteBufferOrder.put(bArr2);
        byte[] bArrEncrypt = this.n.encrypt(byteBufferOrder.array());
        if (bArrEncrypt == null) {
            return false;
        }
        C((byte) 1, bArrEncrypt);
        int[] iArr2 = new int[1];
        byte[] bArrA3 = a(iArr2);
        if (bArrA3 == null || iArr2[0] != 1) {
            return false;
        }
        byte[] bArrDecrypt = this.n.decrypt(bArrA3);
        if (bArrDecrypt != null) {
            return bArrDecrypt.length == 8192;
        }
        throw new m2();
    }
}
