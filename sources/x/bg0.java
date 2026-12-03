package x;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bg0 extends HttpURLConnection {
    public final HttpURLConnection a;
    public final Context b;
    public final ByteArrayOutputStream c;
    public boolean d;

    public bg0(Context context, URL url) {
        super(url);
        this.c = new ByteArrayOutputStream();
        this.b = context.getApplicationContext();
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        this.a = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    public static HttpURLConnection a(Context context, URL url) {
        return lz.a(url) ? new bg0(context, url) : (HttpURLConnection) url.openConnection();
    }

    @Override // java.net.URLConnection
    public final void addRequestProperty(String str, String str2) {
        this.a.addRequestProperty(str, str2);
    }

    public final synchronized void b() {
        try {
            if (this.d) {
                return;
            }
            if (this.c.size() > 65536) {
                throw new IOException("API body too large");
            }
            String requestProperty = this.a.getRequestProperty("x-session-token");
            if (requestProperty == null) {
                requestProperty = ((HttpURLConnection) this).url.getPath().contains("/fc/auth/") ? "" : oo0.L(this.b);
                if (!requestProperty.isEmpty()) {
                    this.a.setRequestProperty("x-session-token", requestProperty);
                }
            }
            for (Map.Entry entry : lz.d(this.b, ((HttpURLConnection) this).url, this.a.getRequestMethod(), this.c.toByteArray(), requestProperty).entrySet()) {
                this.a.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            this.d = true;
            if (this.a.getDoOutput()) {
                OutputStream outputStream = this.a.getOutputStream();
                try {
                    this.c.writeTo(outputStream);
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (Throwable th) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // java.net.URLConnection
    public final void connect() throws IOException {
        b();
        this.a.connect();
    }

    @Override // java.net.HttpURLConnection
    public final void disconnect() {
        this.a.disconnect();
    }

    @Override // java.net.URLConnection
    public final boolean getDoOutput() {
        return this.a.getDoOutput();
    }

    @Override // java.net.HttpURLConnection
    public final InputStream getErrorStream() {
        try {
            b();
            return this.a.getErrorStream();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public final String getHeaderField(int i) {
        try {
            b();
            return this.a.getHeaderField(i);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.net.URLConnection
    public final Map getHeaderFields() {
        try {
            b();
            return this.a.getHeaderFields();
        } catch (IOException unused) {
            return Collections.emptyMap();
        }
    }

    @Override // java.net.URLConnection
    public final InputStream getInputStream() {
        b();
        return this.a.getInputStream();
    }

    @Override // java.net.URLConnection
    public final OutputStream getOutputStream() {
        return this.c;
    }

    @Override // java.net.HttpURLConnection
    public final String getRequestMethod() {
        return this.a.getRequestMethod();
    }

    @Override // java.net.URLConnection
    public final Map getRequestProperties() {
        return this.a.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public final String getRequestProperty(String str) {
        return this.a.getRequestProperty(str);
    }

    @Override // java.net.HttpURLConnection
    public final int getResponseCode() throws IOException {
        b();
        int responseCode = this.a.getResponseCode();
        if (responseCode == 428) {
            Object obj = lz.a;
            this.b.getSharedPreferences("fc_prefs", 0).edit().putBoolean("autoAcceptAllowed", false).putLong("nativeAppBindingExpiryV2", 0L).apply();
        }
        return responseCode;
    }

    @Override // java.net.URLConnection
    public final void setConnectTimeout(int i) {
        this.a.setConnectTimeout(i);
    }

    @Override // java.net.URLConnection
    public final void setDoInput(boolean z) {
        this.a.setDoInput(z);
    }

    @Override // java.net.URLConnection
    public final void setDoOutput(boolean z) {
        this.a.setDoOutput(z);
    }

    @Override // java.net.HttpURLConnection
    public final void setInstanceFollowRedirects(boolean z) {
        this.a.setInstanceFollowRedirects(false);
    }

    @Override // java.net.URLConnection
    public final void setReadTimeout(int i) {
        this.a.setReadTimeout(i);
    }

    @Override // java.net.HttpURLConnection
    public final void setRequestMethod(String str) throws ProtocolException {
        this.a.setRequestMethod(str);
    }

    @Override // java.net.URLConnection
    public final void setRequestProperty(String str, String str2) {
        this.a.setRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public final void setUseCaches(boolean z) {
        this.a.setUseCaches(z);
    }

    @Override // java.net.HttpURLConnection
    public final boolean usingProxy() {
        return this.a.usingProxy();
    }

    @Override // java.net.URLConnection
    public final String getHeaderField(String str) {
        try {
            b();
            return this.a.getHeaderField(str);
        } catch (IOException unused) {
            return null;
        }
    }
}
