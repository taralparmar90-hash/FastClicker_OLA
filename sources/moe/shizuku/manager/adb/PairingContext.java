package moe.shizuku.manager.adb;

/* JADX INFO: loaded from: classes.dex */
public final class PairingContext {
    private final byte[] msg;
    private final long nativePtr;

    static {
        System.loadLibrary("adb");
    }

    private PairingContext(long j) {
        this.nativePtr = j;
        this.msg = nativeMsg(j);
    }

    public static PairingContext create(byte[] bArr) {
        long jNativeConstructor = nativeConstructor(true, bArr);
        if (jNativeConstructor != 0) {
            return new PairingContext(jNativeConstructor);
        }
        return null;
    }

    private static native long nativeConstructor(boolean z, byte[] bArr);

    private native byte[] nativeDecrypt(long j, byte[] bArr);

    private native void nativeDestroy(long j);

    private native byte[] nativeEncrypt(long j, byte[] bArr);

    private native boolean nativeInitCipher(long j, byte[] bArr);

    private native byte[] nativeMsg(long j);

    public byte[] decrypt(byte[] bArr) {
        return nativeDecrypt(this.nativePtr, bArr);
    }

    public void destroy() {
        nativeDestroy(this.nativePtr);
    }

    public byte[] encrypt(byte[] bArr) {
        return nativeEncrypt(this.nativePtr, bArr);
    }

    public byte[] getMsg() {
        return this.msg;
    }

    public boolean initCipher(byte[] bArr) {
        return nativeInitCipher(this.nativePtr, bArr);
    }
}
