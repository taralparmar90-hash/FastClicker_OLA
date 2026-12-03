package x;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.GradientDrawable;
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
public final class gm0 {
    public boolean a;
    public long b;
    public String c;
    public Dialog d;

    public static int b(Activity activity, int i) {
        return Math.round(i * activity.getResources().getDisplayMetrics().density);
    }

    public static GradientDrawable c(int i, int i2, int i3, float f, Activity activity) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(f);
        if (i3 > 0) {
            gradientDrawable.setStroke(b(activity, i3), i2);
        }
        return gradientDrawable;
    }

    public static void d(Activity activity, TextView textView, boolean z) {
        float fB = b(activity, 14);
        textView.setBackground(z ? c(-670639, 0, 0, fB, activity) : c(452314193, 1727382609, 1, fB, activity));
        textView.setTextColor(z ? -14017280 : -7256);
    }

    public static JSONObject e(Activity activity, JSONObject jSONObject) {
        HttpURLConnection httpURLConnectionA = bg0.a(activity, new URL("https://api.fastclicker.online/api/fc/trials/claim"));
        try {
            httpURLConnectionA.setRequestMethod("POST");
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setConnectTimeout(8000);
            httpURLConnectionA.setReadTimeout(10000);
            httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
            OutputStream outputStream = httpURLConnectionA.getOutputStream();
            try {
                outputStream.write(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
                outputStream.close();
                InputStream errorStream = httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream();
                if (errorStream == null) {
                    throw new IOException("Unavailable");
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[2048];
                        do {
                            int i = errorStream.read(bArr);
                            if (i == -1) {
                                JSONObject jSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8"));
                                byteArrayOutputStream.close();
                                errorStream.close();
                                httpURLConnectionA.disconnect();
                                return jSONObject2;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        } while (byteArrayOutputStream.size() <= 32768);
                        throw new IOException("Invalid response");
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        errorStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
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

    public static TextView f(Activity activity, String str, int i, int i2) {
        TextView textView = new TextView(activity);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        textView.setGravity(17);
        textView.setPadding(0, 8, 0, 18);
        return textView;
    }

    public final void a() {
        Dialog dialog = this.d;
        if (dialog != null) {
            dialog.dismiss();
            this.d = null;
        }
    }
}
