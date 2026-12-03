package com.fastclicker;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.spec.ECGenParameterSpec;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
import x.bg0;
import x.c4;
import x.ic;
import x.o6;
import x.oo0;
import x.pv;
import x.t6;

/* JADX INFO: loaded from: classes.dex */
public final class CompanionPairActivity extends Activity {
    private static final String RC_CERT = "caf563d81a37ae61a69cd363a39a883d7a12f78d20517b8b7cb4591d1c242fbd";
    private static final String RC_PACKAGE = "com.rideclickpro.app";
    private boolean started;

    private boolean approvedCaller() throws PackageManager.NameNotFoundException {
        PackageManager packageManager = getPackageManager();
        int i = Build.VERSION.SDK_INT;
        PackageInfo packageInfo = packageManager.getPackageInfo(RC_PACKAGE, i >= 28 ? 134217728 : 64);
        Signature[] apkContentsSigners = i >= 28 ? packageInfo.signingInfo.getApkContentsSigners() : packageInfo.signatures;
        return apkContentsSigners != null && apkContentsSigners.length == 1 && RC_CERT.equals(hex(MessageDigest.getInstance("SHA-256").digest(apkContentsSigners[0].toByteArray())));
    }

    private void fail(String str) {
        setResult(0, new Intent().putExtra("pairingError", str));
        finish();
    }

    private static String hex(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(JSONObject jSONObject, DialogInterface dialogInterface, int i) {
        if (this.started) {
            return;
        }
        this.started = true;
        new Thread(new c4(this, 4, jSONObject), "fc-companion-pair").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(DialogInterface dialogInterface, int i) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(DialogInterface dialogInterface) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pair$4(String str) {
        if (isFinishing()) {
            return;
        }
        setResult(-1, new Intent().putExtra("pairingTicket", str));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$pair$5(Exception exc) {
        fail(exc.getMessage() == null ? "Secure pairing failed." : exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:115:0x02da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.app.Activity, java.lang.Object] */
    /* JADX INFO: renamed from: pair, reason: merged with bridge method [inline-methods] */
    public void lambda$onCreate$0(JSONObject jSONObject) throws Throwable {
        HttpURLConnection httpURLConnection;
        KeyStore.LoadStoreParameter loadStoreParameter;
        KeyStore keyStore;
        ?? r2;
        Object obj = "challenge";
        String str = "fc_companion_pair_" + UUID.randomUUID();
        try {
            try {
                try {
                    SharedPreferences sharedPreferences = getSharedPreferences("fc_prefs", 0);
                    String string = sharedPreferences.getString("userId", "");
                    String strL = oo0.L(this);
                    String strM = o6.M(this);
                    try {
                        if (!sharedPreferences.getBoolean("loggedIn", false) || string.isEmpty() || strL.isEmpty()) {
                            throw new Exception("Login to FastClicker first.");
                        }
                        byte[] bArrDecode = Base64.decode(jSONObject.getString("challenge"), 2);
                        if (bArrDecode.length != 32) {
                            throw new Exception("Invalid challenge.");
                        }
                        JSONArray jSONArray = jSONObject.getJSONArray("companionCertificates");
                        if (jSONArray.length() < 2 || jSONArray.length() > 8) {
                            throw new Exception("Hardware attestation unavailable.");
                        }
                        String strHex = hex(MessageDigest.getInstance("SHA-256").digest(CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.decode(jSONArray.getString(0), 2))).getPublicKey().getEncoded()));
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                        try {
                            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArrDecode).build());
                            keyPairGenerator.generateKeyPair();
                            KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                            keyStore2.load(null);
                            Certificate[] certificateChain = keyStore2.getCertificateChain(str);
                            if (certificateChain == null || certificateChain.length < 2) {
                                throw new Exception("Trusted hardware attestation unavailable.");
                            }
                            JSONArray jSONArray2 = new JSONArray();
                            int length = certificateChain.length;
                            int i = 0;
                            while (i < length) {
                                try {
                                    Certificate[] certificateArr = certificateChain;
                                    int i2 = length;
                                    jSONArray2.put(Base64.encodeToString(certificateChain[i].getEncoded(), 2));
                                    i++;
                                    length = i2;
                                    certificateChain = certificateArr;
                                } catch (Exception e) {
                                    e = e;
                                    httpURLConnection = null;
                                    r2 = this;
                                } catch (Throwable th) {
                                    th = th;
                                    httpURLConnection = null;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    try {
                                        KeyStore keyStore3 = KeyStore.getInstance("AndroidKeyStore");
                                        keyStore3.load(null);
                                        keyStore3.deleteEntry(str);
                                    } catch (Exception unused) {
                                    }
                                    throw th;
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append(jSONObject.getString("challengeId"));
                            sb.append("\n");
                            sb.append(jSONObject.getString("companionDeviceId"));
                            sb.append("\n");
                            sb.append(strHex);
                            sb.append("\n");
                            sb.append(string);
                            sb.append("\n");
                            sb.append(strM);
                            sb.append("\n");
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            Charset charset = StandardCharsets.UTF_8;
                            sb.append(hex(messageDigest.digest(strL.getBytes(charset))));
                            String string2 = sb.toString();
                            java.security.Signature signature = java.security.Signature.getInstance("SHA256withECDSA");
                            signature.initSign((PrivateKey) keyStore2.getKey(str, null));
                            signature.update(("fastclicker-local-pair-v1\u0000" + string2).getBytes(charset));
                            jSONObject.remove("challenge");
                            jSONObject.put("userId", string);
                            jSONObject.put("deviceId", strM);
                            jSONObject.put("fastclickerCertificates", jSONArray2);
                            jSONObject.put("fastclickerProof", Base64.encodeToString(signature.sign(), 2));
                            CompanionPairActivity companionPairActivity = this;
                            HttpURLConnection httpURLConnectionA = bg0.a(companionPairActivity, new URL("https://api.fastclicker.online/api/fc/companion/pair"));
                            try {
                                httpURLConnectionA.setConnectTimeout(15000);
                                httpURLConnectionA.setReadTimeout(30000);
                                httpURLConnectionA.setRequestMethod("POST");
                                httpURLConnectionA.setDoOutput(true);
                                httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
                                httpURLConnectionA.setRequestProperty("x-session-token", strL);
                                OutputStream outputStream = httpURLConnectionA.getOutputStream();
                                try {
                                    outputStream.write(jSONObject.toString().getBytes(charset));
                                    outputStream.close();
                                    int responseCode = httpURLConnectionA.getResponseCode();
                                    InputStream inputStream = responseCode < 400 ? httpURLConnectionA.getInputStream() : httpURLConnectionA.getErrorStream();
                                    if (inputStream == null) {
                                        throw new Exception("Pairing server unavailable.");
                                    }
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byte[] bArr = new byte[4096];
                                        do {
                                            int i3 = inputStream.read(bArr);
                                            if (i3 == -1) {
                                                inputStream.close();
                                                JSONObject jSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
                                                if (responseCode >= 400) {
                                                    throw new Exception(jSONObject2.optString("error", "Pairing rejected."));
                                                }
                                                String strOptString = jSONObject2.optString("pairingTicket", "");
                                                if (!strOptString.matches("[a-f0-9]{64}")) {
                                                    throw new Exception("Pairing ticket missing.");
                                                }
                                                companionPairActivity.runOnUiThread(new c4(companionPairActivity, 5, strOptString));
                                                httpURLConnectionA.disconnect();
                                                keyStore = KeyStore.getInstance("AndroidKeyStore");
                                                loadStoreParameter = null;
                                                keyStore.load(loadStoreParameter);
                                                keyStore.deleteEntry(str);
                                                return;
                                            }
                                            byteArrayOutputStream.write(bArr, 0, i3);
                                            e = e;
                                            httpURLConnection = httpURLConnectionA;
                                            r2 = companionPairActivity;
                                            r2.runOnUiThread(new c4(r2, 6, e));
                                            if (httpURLConnection != null) {
                                                httpURLConnection.disconnect();
                                            }
                                            keyStore = KeyStore.getInstance("AndroidKeyStore");
                                            loadStoreParameter = null;
                                            keyStore.load(loadStoreParameter);
                                            keyStore.deleteEntry(str);
                                            return;
                                        } while (byteArrayOutputStream.size() <= 65536);
                                        throw new Exception("Invalid server response.");
                                    } catch (Throwable th2) {
                                        try {
                                            inputStream.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            th2.addSuppressed(th3);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    if (outputStream == null) {
                                        throw th4;
                                    }
                                    try {
                                        outputStream.close();
                                        throw th4;
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                        throw th4;
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                                httpURLConnection = httpURLConnectionA;
                                r2 = companionPairActivity;
                            } catch (Throwable th6) {
                                th = th6;
                                httpURLConnection = httpURLConnectionA;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                KeyStore keyStore4 = KeyStore.getInstance("AndroidKeyStore");
                                keyStore4.load(null);
                                keyStore4.deleteEntry(str);
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            obj = this;
                            httpURLConnection = null;
                            r2 = obj;
                        } catch (Throwable th7) {
                            th = th7;
                            httpURLConnection = null;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            KeyStore keyStore5 = KeyStore.getInstance("AndroidKeyStore");
                            keyStore5.load(null);
                            keyStore5.deleteEntry(str);
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e5) {
                    e = e5;
                    obj = this;
                } catch (Throwable th9) {
                    th = th9;
                }
                keyStore.load(loadStoreParameter);
                keyStore.deleteEntry(str);
                return;
            } catch (Exception unused2) {
                return;
            }
            r2.runOnUiThread(new c4(r2, 6, e));
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            keyStore = KeyStore.getInstance("AndroidKeyStore");
            loadStoreParameter = null;
        } catch (Throwable th10) {
            th = th10;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            KeyStore keyStore6 = KeyStore.getInstance("AndroidKeyStore");
            keyStore6.load(null);
            keyStore6.deleteEntry(str);
            throw th;
        }
        httpURLConnection = null;
        r2 = obj;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(8192);
        int i = 0;
        setResult(0);
        try {
            if ("A9A7C1C519938B31C0EA15516A4CBC3F55780E5AB994CC3FD443F347352EC549".equals(o6.K(this)) && RC_PACKAGE.equals(getCallingPackage()) && approvedCaller()) {
                if (getSharedPreferences("fc_prefs", 0).getBoolean("loggedIn", false) && !oo0.L(this).isEmpty()) {
                    String stringExtra = getIntent().getStringExtra("pairRequest");
                    if (stringExtra != null && stringExtra.length() <= 60000) {
                        JSONObject jSONObject = new JSONObject(stringExtra);
                        if (jSONObject.optString("challengeId").matches("[a-f0-9-]{36}") && jSONObject.optString("companionDeviceId").matches("rc-[a-f0-9]{64}")) {
                            AlertDialog alertDialogCreate = new AlertDialog.Builder(this).setTitle("Link RideClick Pro").setMessage("Allow RideClick Pro on this phone to use your logged-in FastClicker account and its plans? Your FastClicker login stays unchanged.").setPositiveButton("Allow", new t6(1, this, jSONObject)).setNegativeButton("Cancel", new pv(this, 2)).setOnCancelListener(new ic(this, i)).create();
                            alertDialogCreate.show();
                            alertDialogCreate.getButton(-1).setFilterTouchesWhenObscured(true);
                            return;
                        }
                        fail("Invalid pairing identity.");
                        return;
                    }
                    fail("Invalid pairing request.");
                    return;
                }
                fail("First login to FastClicker on this phone, then retry RideClick Pro.");
                return;
            }
            fail("Only the original RideClick Pro app can pair.");
        } catch (Exception unused) {
            fail("Unable to start secure pairing.");
        }
    }
}
