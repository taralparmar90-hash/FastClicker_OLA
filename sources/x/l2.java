package x;

import android.content.Context;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes.dex */
public final class l2 {
    public static final byte[] f;
    public final String a;
    public final RSAPrivateKey b;
    public final RSAPublicKey c;
    public final X509Certificate d;
    public volatile SSLContext e;

    static {
        byte[] bArr = new byte[236];
        bArr[0] = 0;
        bArr[1] = 1;
        for (int i = 2; i < 220; i++) {
            bArr[i] = -1;
        }
        bArr[220] = 0;
        System.arraycopy(new byte[]{48, 33, 48, 9, 6, 5, 43, 14, 3, 2, 26, 5, 0, 4, 20}, 0, bArr, 221, 15);
        f = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:29:0x010c  */
    public l2(Context context) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Key key;
        RSAPrivateKey rSAPrivateKey;
        byte[] encoded;
        SharedPreferences.Editor editorEdit;
        byte[] bArrDoFinal;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
        this.a = "FastClicker";
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            key = keyStore.getKey("_fc_adbkey_encryption_key_", null);
            if (key == null) {
                KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("_fc_adbkey_encryption_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                keyGenerator.init(keyGenParameterSpecBuild);
                key = keyGenerator.generateKey();
            }
        } catch (Throwable unused) {
            key = null;
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        try {
            String string = sharedPreferences.getString(key != null ? "adbkey" : "adbkey_plain", null);
            if (string != null) {
                byte[] bArrDecode = Base64.decode(string, 2);
                if (key != null) {
                    if (bArrDecode.length < 28) {
                        bArrDoFinal = null;
                    } else {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, key, new GCMParameterSpec(128, bArrDecode, 0, 12));
                        byte[] bArr = new byte[16];
                        byte[] bytes = "adbkey".getBytes();
                        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
                        cipher.updateAAD(bArr);
                        bArrDoFinal = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
                    }
                    bArrDecode = bArrDoFinal;
                }
                if (bArrDecode != null) {
                    rSAPrivateKey = (RSAPrivateKey) keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode));
                } else {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
                    keyPairGenerator.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4));
                    rSAPrivateKey = (RSAPrivateKey) keyPairGenerator.generateKeyPair().getPrivate();
                    encoded = rSAPrivateKey.getEncoded();
                    editorEdit = sharedPreferences.edit();
                    if (key != null) {
                        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher2.init(1, key);
                        byte[] bArr2 = new byte[16];
                        byte[] bytes2 = "adbkey".getBytes();
                        System.arraycopy(bytes2, 0, bArr2, 0, bytes2.length);
                        cipher2.updateAAD(bArr2);
                        byte[] bArrDoFinal2 = cipher2.doFinal(encoded);
                        byte[] iv = cipher2.getIV();
                        byte[] bArr3 = new byte[iv.length + bArrDoFinal2.length];
                        System.arraycopy(iv, 0, bArr3, 0, iv.length);
                        System.arraycopy(bArrDoFinal2, 0, bArr3, iv.length, bArrDoFinal2.length);
                        editorEdit.putString("adbkey", Base64.encodeToString(bArr3, 2));
                    } else {
                        editorEdit.putString("adbkey_plain", Base64.encodeToString(encoded, 2));
                    }
                    editorEdit.apply();
                }
            } else {
                KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("RSA");
                keyPairGenerator2.initialize(new RSAKeyGenParameterSpec(2048, RSAKeyGenParameterSpec.F4));
                rSAPrivateKey = (RSAPrivateKey) keyPairGenerator2.generateKeyPair().getPrivate();
                encoded = rSAPrivateKey.getEncoded();
                editorEdit = sharedPreferences.edit();
                if (key != null) {
                    Cipher cipher3 = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher3.init(1, key);
                    byte[] bArr4 = new byte[16];
                    byte[] bytes3 = "adbkey".getBytes();
                    System.arraycopy(bytes3, 0, bArr4, 0, bytes3.length);
                    cipher3.updateAAD(bArr4);
                    byte[] bArrDoFinal3 = cipher3.doFinal(encoded);
                    byte[] iv2 = cipher3.getIV();
                    byte[] bArr5 = new byte[iv2.length + bArrDoFinal3.length];
                    System.arraycopy(iv2, 0, bArr5, 0, iv2.length);
                    System.arraycopy(bArrDoFinal3, 0, bArr5, iv2.length, bArrDoFinal3.length);
                    editorEdit.putString("adbkey", Base64.encodeToString(bArr5, 2));
                } else {
                    editorEdit.putString("adbkey_plain", Base64.encodeToString(encoded, 2));
                }
                editorEdit.apply();
            }
        } catch (Throwable unused2) {
        }
        this.b = rSAPrivateKey;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(rSAPrivateKey.getModulus(), RSAKeyGenParameterSpec.F4));
        this.c = rSAPublicKey;
        byte[] bArrE = e("300D06092A864886F70D01010B0500");
        byte[] bArrG = g(48, g(49, g(48, b(e("0603550403"), g(12, "00".getBytes())))));
        byte[] bArrG2 = g(48, b(e("A003020102"), e("020101"), bArrE, bArrG, g(48, b(c(new Date(0L)), c(new Date(2461449600000L)))), bArrG, rSAPublicKey.getEncoded()));
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initSign(rSAPrivateKey);
        signature.update(bArrG2);
        this.d = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(g(48, b(bArrG2, bArrE, g(3, b(new byte[]{0}, signature.sign()))))));
    }

    public static byte[] b(byte[]... bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (byte[] bArr2 : bArr) {
            byteArrayOutputStream.write(bArr2, 0, bArr2.length);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] c(Date date) {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(date);
        int i = calendar.get(1);
        boolean z = i >= 1950 && i < 2050;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(z ? "yyMMddHHmmss'Z'" : "yyyyMMddHHmmss'Z'", Locale.ROOT);
        simpleDateFormat.setTimeZone(timeZone);
        return g(z ? 23 : 24, simpleDateFormat.format(date).getBytes());
    }

    public static boolean d(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
        return sharedPreferences.contains("adbkey") || sharedPreferences.contains("adbkey_plain");
    }

    public static byte[] e(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(str.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    public static byte[] g(int i, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(i);
        int length = bArr.length;
        if (length < 128) {
            byteArrayOutputStream.write(length);
        } else if (length < 256) {
            byteArrayOutputStream.write(129);
            byteArrayOutputStream.write(length);
        } else {
            byteArrayOutputStream.write(130);
            byteArrayOutputStream.write(length >> 8);
            byteArrayOutputStream.write(length & 255);
        }
        byteArrayOutputStream.write(bArr, 0, length);
        return byteArrayOutputStream.toByteArray();
    }

    public static int[] h(BigInteger bigInteger) {
        int[] iArr = new int[64];
        BigInteger bit = BigInteger.ZERO.setBit(32);
        int i = 0;
        while (i < 64) {
            BigInteger[] bigIntegerArrDivideAndRemainder = bigInteger.divideAndRemainder(bit);
            BigInteger bigInteger2 = bigIntegerArrDivideAndRemainder[0];
            iArr[i] = bigIntegerArrDivideAndRemainder[1].intValue();
            i++;
            bigInteger = bigInteger2;
        }
        return iArr;
    }

    public final byte[] a() {
        RSAPublicKey rSAPublicKey = this.c;
        BigInteger modulus = rSAPublicKey.getModulus();
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bit = bigInteger.setBit(32);
        BigInteger bigIntegerNegate = modulus.remainder(bit).modInverse(bit).negate();
        BigInteger bigIntegerModPow = bigInteger.setBit(2048).modPow(BigInteger.valueOf(2L), modulus);
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(524).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.putInt(64);
        byteBufferOrder.putInt(bigIntegerNegate.intValue());
        int[] iArrH = h(modulus);
        for (int i = 0; i < 64; i++) {
            byteBufferOrder.putInt(iArrH[i]);
        }
        int[] iArrH2 = h(bigIntegerModPow);
        for (int i2 = 0; i2 < 64; i2++) {
            byteBufferOrder.putInt(iArrH2[i2]);
        }
        byteBufferOrder.putInt(rSAPublicKey.getPublicExponent().intValue());
        byte[] bArrEncode = Base64.encode(byteBufferOrder.array(), 2);
        byte[] bytes = (" " + this.a + "\u0000").getBytes();
        byte[] bArr = new byte[bArrEncode.length + bytes.length];
        System.arraycopy(bArrEncode, 0, bArr, 0, bArrEncode.length);
        System.arraycopy(bytes, 0, bArr, bArrEncode.length, bytes.length);
        return bArr;
    }

    public final SSLContext f() {
        SSLContext sSLContext;
        SSLContext sSLContext2 = this.e;
        if (sSLContext2 != null) {
            return sSLContext2;
        }
        synchronized (this) {
            try {
                if (this.e == null) {
                    SSLContext sSLContext3 = SSLContext.getInstance("TLSv1.3");
                    sSLContext3.init(new KeyManager[]{new j2(this)}, new TrustManager[]{new k2()}, new SecureRandom());
                    this.e = sSLContext3;
                }
                sSLContext = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sSLContext;
    }
}
