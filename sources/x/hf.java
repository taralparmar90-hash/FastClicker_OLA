package x;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import com.fastclicker.link.core.LinkWire;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class hf {
    public static volatile Context b;
    public static volatile boolean c;
    public static volatile int e;
    public static Thread f;
    public static volatile long i;
    public static volatile long j;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static volatile int d = 2000;
    public static final CopyOnWriteArrayList g = new CopyOnWriteArrayList();
    public static final ef h = new ef();
    public static volatile ComponentName k = new ComponentName("com.fastclicker", "com.fastclicker.FastInputService");

    public static synchronized String[] a(Context context) {
        int i2;
        String string;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
            i2 = sharedPreferences.getInt("dPort", 0);
            string = sharedPreferences.getString("dToken", null);
            if (i2 <= 0 || string == null) {
                SecureRandom secureRandom = new SecureRandom();
                int iNextInt = secureRandom.nextInt(38000) + 21000;
                byte[] bArr = new byte[16];
                secureRandom.nextBytes(bArr);
                StringBuilder sb = new StringBuilder();
                for (int i3 = 0; i3 < 16; i3++) {
                    sb.append(String.format("%02x", Byte.valueOf(bArr[i3])));
                }
                String string2 = sb.toString();
                sharedPreferences.edit().putInt("dPort", iNextInt).putString("dToken", string2).apply();
                string = string2;
                i2 = iNextInt;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new String[]{String.valueOf(i2), string};
    }

    public static void b() {
        if (c) {
            boolean z = false;
            c = false;
            int i2 = 1;
            try {
                Context context = b;
                ContentResolver contentResolver = context.getContentResolver();
                try {
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress("127.0.0.1", 5555), 400);
                        socket.close();
                        z = true;
                    } catch (Throwable th) {
                        try {
                            socket.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable unused) {
                }
                wt.a(context, "link lost after " + ((SystemClock.elapsedRealtime() - j) / 1000) + " s; adb5555=" + z + " adb_enabled=" + Settings.Global.getInt(contentResolver, "adb_enabled", -1) + " dev=" + Settings.Global.getInt(contentResolver, "development_settings_enabled", -1) + " wifiDbg=" + Settings.Global.getInt(contentResolver, "adb_wifi_enabled", -1));
            } catch (Throwable unused2) {
            }
            y40.q();
            Iterator it = g.iterator();
            while (it.hasNext()) {
                a.post(new bf((ServiceConnection) it.next(), i2));
            }
        }
    }

    public static void c() {
        if (c) {
            return;
        }
        i++;
        c = true;
        j = SystemClock.elapsedRealtime();
        wt.a(b, "link up (server uid " + d + ")");
        y40.r();
        Handler handler = a;
        Iterator it = g.iterator();
        while (it.hasNext()) {
            handler.post(new bf((ServiceConnection) it.next(), 0));
        }
    }

    public static gf d(String[] strArr, String[] strArr2, String str) throws IOException {
        boolean z = true;
        try {
            Socket socketE = e(g(), 1);
            try {
                socketE.setSoTimeout(5000);
                DataInputStream dataInputStream = new DataInputStream(socketE.getInputStream());
                if (dataInputStream.readByte() != 1) {
                    throw new IOException("Power Link refused the request");
                }
                dataInputStream.readInt();
                dataInputStream.readInt();
                socketE.setSoTimeout(0);
                DataOutputStream dataOutputStream = new DataOutputStream(socketE.getOutputStream());
                try {
                    dataOutputStream.writeInt(strArr.length);
                    for (String str2 : strArr) {
                        dataOutputStream.writeUTF(str2);
                    }
                    dataOutputStream.writeInt(strArr2 == null ? 0 : strArr2.length);
                    if (strArr2 != null) {
                        for (String str3 : strArr2) {
                            dataOutputStream.writeUTF(str3);
                        }
                    }
                    if (str == null) {
                        str = "";
                    }
                    dataOutputStream.writeUTF(str);
                    dataOutputStream.flush();
                    return new gf(socketE, dataInputStream, dataOutputStream);
                } catch (IOException e2) {
                    e = e2;
                    try {
                        socketE.close();
                    } catch (IOException unused) {
                    }
                    if (z) {
                        throw e;
                    }
                    throw new cf(e);
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            }
        } catch (IOException e4) {
            throw new cf(e4);
        }
    }

    public static Socket e(int i2, int i3) throws IOException {
        Socket socket = new Socket();
        try {
            socket.connect(new InetSocketAddress("127.0.0.1", i2), 1500);
            socket.setTcpNoDelay(true);
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            dataOutputStream.writeInt(LinkWire.MAGIC);
            Context context = b;
            String string = "";
            if (context != null) {
                string = context.getSharedPreferences("fc_link_engine", 0).getString("dToken", "");
            }
            dataOutputStream.writeUTF(string);
            dataOutputStream.writeByte(i3);
            dataOutputStream.flush();
            return socket;
        } catch (IOException e2) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
            throw e2;
        }
    }

    public static void f(Context context) {
        b = context.getApplicationContext();
        int iG = g();
        if (iG <= 0) {
            return;
        }
        try {
            Socket socketE = e(iG, 0);
            try {
                socketE.setSoTimeout(3000);
                DataInputStream dataInputStream = new DataInputStream(socketE.getInputStream());
                DataOutputStream dataOutputStream = new DataOutputStream(socketE.getOutputStream());
                byte b2 = dataInputStream.readByte();
                dataInputStream.readInt();
                dataInputStream.readInt();
                if (b2 != 1) {
                    socketE.close();
                    return;
                }
                dataOutputStream.writeByte(2);
                dataOutputStream.flush();
                socketE.close();
            } catch (Throwable th) {
                try {
                    socketE.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable unused) {
        }
    }

    public static int g() {
        Context context = b;
        if (context == null) {
            return 0;
        }
        return context.getSharedPreferences("fc_link_engine", 0).getInt("dPort", 0);
    }

    public static synchronized void h(Context context) {
        b = context.getApplicationContext();
        e = 116;
        Thread thread = f;
        if (thread == null || !thread.isAlive()) {
            if (g() <= 0) {
                return;
            }
            Thread thread2 = new Thread(new xi(13), "fc-link-monitor");
            f = thread2;
            thread2.setDaemon(true);
            f.start();
        }
    }
}
