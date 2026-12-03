package x;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class lz {
    public static final Object a = new Object();
    public static long b;

    public static boolean a(URL url) {
        try {
            URL url2 = new URL("https://api.fastclicker.online/api");
            if (!"https".equals(url.getProtocol()) || !url2.getHost().equalsIgnoreCase(url.getHost()) || url.getPort() != url2.getPort()) {
                return false;
            }
            String path = url.getPath();
            StringBuilder sb = new StringBuilder();
            sb.append(url2.getPath());
            sb.append("/fc/");
            return path.startsWith(sb.toString());
        } catch (Exception unused) {
            return false;
        }
    }

    public static String b(SharedPreferences sharedPreferences) throws JSONException, NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        String string = sharedPreferences.getString("nativeAppBindingV2", "");
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (!string.isEmpty() && keyStore.containsAlias("fastclicker_app_proof_v2") && sharedPreferences.getLong("nativeAppBindingExpiryV2", 0L) > System.currentTimeMillis() + 60000) {
            return string;
        }
        try {
            return f(sharedPreferences, keyStore, string);
        } catch (IOException e) {
            keyStore.load(null);
            if (!keyStore.containsAlias("fastclicker_app_proof_v2")) {
                throw e;
            }
            JSONObject jSONObjectE = e("challenge", new JSONObject());
            String strEncodeToString = Base64.encodeToString(keyStore.getCertificate("fastclicker_app_proof_v2").getPublicKey().getEncoded(), 2);
            return g(sharedPreferences, e("resume", new JSONObject().put("challengeId", jSONObjectE.getString("challengeId")).put("publicKeySpki", strEncodeToString).put("proof", h("fastclicker-resume-v2", jSONObjectE.getString("challengeId") + "\n" + jSONObjectE.getString("challenge") + "\n" + strEncodeToString))));
        }
    }

    public static String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : MessageDigest.getInstance("SHA-256").digest(bArr)) {
            sb.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b2 & 255)));
        }
        return sb.toString();
    }

    public static LinkedHashMap d(Context context, URL url, String str, byte[] bArr, String str2) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!a(url) || ("GET".equals(str) && (url.getPath().endsWith("/fc/settings") || url.getPath().endsWith("/fc/plans/catalog")))) {
            return linkedHashMap;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IOException("Secure API request cannot run on the UI thread");
        }
        synchronized (a) {
            try {
                if (SystemClock.elapsedRealtime() < b) {
                    throw new IOException("Secure connection is reconnecting. Please retry shortly.");
                }
                try {
                    String strB = b(context.getSharedPreferences("fc_prefs", 0));
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    String string = UUID.randomUUID().toString();
                    String string2 = context.getSharedPreferences("fc_prefs", 0).getString("deviceId", "");
                    if (string2.isEmpty()) {
                        string2 = o6.M(context);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("\n");
                    sb.append(url.getFile());
                    sb.append("\n");
                    sb.append(c(bArr));
                    sb.append("\n");
                    sb.append(strValueOf);
                    sb.append("\n");
                    sb.append(string);
                    sb.append("\n");
                    Charset charset = StandardCharsets.UTF_8;
                    sb.append(c(strB.getBytes(charset)));
                    sb.append("\n");
                    sb.append(c(str2.getBytes(charset)));
                    sb.append("\n");
                    sb.append(string2);
                    String string3 = sb.toString();
                    linkedHashMap.put("x-app-protocol", "2");
                    linkedHashMap.put("x-app-binding", strB);
                    linkedHashMap.put("x-app-time", strValueOf);
                    linkedHashMap.put("x-app-nonce", string);
                    linkedHashMap.put("x-app-device", string2);
                    linkedHashMap.put("x-app-proof", h("fastclicker-request-v2", string3));
                } catch (Exception e) {
                    b = SystemClock.elapsedRealtime() + 3000;
                    throw new IOException("Secure connection could not refresh. Check internet and retry; do not reinstall or clear app data.", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedHashMap;
    }

    public static JSONObject e(String str, JSONObject jSONObject) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://api.fastclicker.online/api/fc/app-proof/v2/".concat(str)).openConnection();
        try {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(20000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes);
                outputStream.close();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new IOException("Security connection unavailable");
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[4096];
                        do {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                JSONObject jSONObject2 = new JSONObject(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8));
                                byteArrayOutputStream.close();
                                inputStream.close();
                                httpURLConnection.disconnect();
                                return jSONObject2;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } while (byteArrayOutputStream.size() <= 65536);
                        throw new IOException("Security response too large");
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        } catch (Throwable th7) {
            httpURLConnection.disconnect();
            throw th7;
        }
    }

    public static String f(SharedPreferences sharedPreferences, KeyStore keyStore, String str) throws JSONException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String str2;
        JSONObject jSONObjectE = e("challenge", new JSONObject());
        String string = jSONObjectE.getString("challengeId");
        String string2 = jSONObjectE.getString("challenge");
        byte[] bArrDecode = Base64.decode(string2, 2);
        if (bArrDecode.length != 32) {
            throw new IOException("Invalid security challenge");
        }
        JSONObject jSONObjectPut = new JSONObject().put("challengeId", string);
        boolean z = str.isEmpty() && sharedPreferences.getBoolean("nativeAppEnrollmentPendingV2", false);
        if (!keyStore.containsAlias("fastclicker_app_proof_v2") || z) {
            if (!sharedPreferences.edit().putBoolean("nativeAppEnrollmentPendingV2", true).commit()) {
                throw new IOException("Security enrollment could not be saved");
            }
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("fastclicker_app_proof_v2", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArrDecode).build());
            keyPairGenerator.generateKeyPair();
            keyStore.load(null);
            Certificate[] certificateChain = keyStore.getCertificateChain("fastclicker_app_proof_v2");
            if (certificateChain == null || certificateChain.length < 2 || certificateChain.length > 8) {
                throw new IOException("Hardware attestation unavailable");
            }
            JSONArray jSONArray = new JSONArray();
            for (Certificate certificate : certificateChain) {
                jSONArray.put(Base64.encodeToString(certificate.getEncoded(), 2));
            }
            jSONObjectPut.put("certificates", jSONArray).put("proof", h("fastclicker-enroll-v2", string + "\n" + string2));
            str2 = "enroll";
        } else {
            if (str.isEmpty()) {
                throw new IOException("Saved security binding missing; resume same key");
            }
            jSONObjectPut.put("bindingId", str).put("proof", h("fastclicker-renew-v2", string + "\n" + string2 + "\n" + str));
            str2 = "renew";
        }
        return g(sharedPreferences, e(str2, jSONObjectPut));
    }

    public static String g(SharedPreferences sharedPreferences, JSONObject jSONObject) throws JSONException, IOException {
        String string = jSONObject.getString("bindingId");
        long j = jSONObject.getLong("expiresAt");
        if (!string.matches("[a-f0-9-]{36}") || j <= System.currentTimeMillis()) {
            throw new IOException("Invalid security enrollment");
        }
        if (sharedPreferences.edit().putString("nativeAppBindingV2", string).putLong("nativeAppBindingExpiryV2", j).remove("nativeAppEnrollmentPendingV2").commit()) {
            return string;
        }
        throw new IOException("Security state could not be saved");
    }

    public static String h(String str, String str2) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign((PrivateKey) keyStore.getKey("fastclicker_app_proof_v2", null));
        signature.update((str + "\u0000" + str2).getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 2);
    }
}
