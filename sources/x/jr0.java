package x;

import android.app.Activity;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class jr0 {
    public boolean a;
    public String b;
    public long c;

    public static int a(Activity activity, int i) {
        return Math.round(i * activity.getResources().getDisplayMetrics().density);
    }

    public static JSONObject b(Activity activity, String str, String str2, boolean z) {
        HttpURLConnection httpURLConnectionA = bg0.a(activity, new URL("https://api.fastclicker.online/api/fc/offers/welcome-back"));
        try {
            httpURLConnectionA.setRequestMethod("POST");
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setConnectTimeout(8000);
            httpURLConnectionA.setReadTimeout(10000);
            httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
            byte[] bytes = new JSONObject().put("userId", str).put("deviceId", str2).put("claim", z).put("recoverClaimed", true).toString().getBytes(StandardCharsets.UTF_8);
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            try {
                outputStream.write(bytes);
                outputStream.close();
                if (httpURLConnectionA.getResponseCode() >= 400) {
                    throw new IOException("Offer unavailable");
                }
                InputStream inputStream = httpURLConnectionA.getInputStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        do {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
                                byteArrayOutputStream.close();
                                inputStream.close();
                                httpURLConnectionA.disconnect();
                                return jSONObject;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } while (byteArrayOutputStream.size() <= 32768);
                        throw new IOException("Invalid offer response");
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
            httpURLConnectionA.disconnect();
            throw th7;
        }
    }

    public static TextView c(Activity activity, String str, int i, int i2) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        textView.setGravity(17);
        textView.setPadding(0, 10, 0, 14);
        textView.setTypeface(null, 1);
        return textView;
    }
}
