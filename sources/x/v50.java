package x;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.link.PowerLinkKeeperService;
import com.fastclicker.link.PowerLinkPairingService;
import com.fastclicker.link.PowerLinkWatchReceiver;
import com.fastclicker.link.PowerLinkWatchdogService;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class v50 {
    public static volatile long A;
    public static volatile long B;
    public static volatile long D;
    public static volatile long E;
    public static volatile boolean F;
    public static volatile boolean f;
    public static volatile long g;
    public static volatile long h;
    public static volatile boolean j;
    public static volatile boolean k;
    public static volatile long n;
    public static volatile long o;
    public static volatile long p;
    public static volatile int s;
    public static volatile boolean t;
    public static volatile long u;
    public static volatile long v;
    public static volatile boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile boolean f52x;
    public static final String[] a = {"moe.shizuku.privileged.api.pkdm0", "moe.shizuku.privileged.api"};
    public static volatile int H = 1;
    public static volatile String b = "";
    public static final Handler c = new Handler(Looper.getMainLooper());
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public static final Object e = new Object();
    public static final AtomicBoolean i = new AtomicBoolean();
    public static final AtomicBoolean l = new AtomicBoolean();
    public static volatile int m = -1;
    public static final long[] q = {1000, 2000, 3000, 5000, 8000, 10000, 15000, 15000, 20000, 30000, 30000, 45000, 60000, 60000, 90000, 90000};
    public static final Object r = new Object();
    public static final AtomicBoolean y = new AtomicBoolean();
    public static volatile int z = -1;
    public static final f60 C = new f60();
    public static final Handler G = new Handler(Looper.getMainLooper());

    public static void A(int i2, Context context, String str) {
        try {
            Settings.Global.putInt(context.getContentResolver(), str, i2);
        } catch (Throwable unused) {
        }
    }

    public static int B(String str) {
        try {
            Process processStart = new ProcessBuilder("getprop", str).redirectErrorStream(true).start();
            String line = new BufferedReader(new InputStreamReader(processStart.getInputStream())).readLine();
            processStart.waitFor();
            if (line == null) {
                return -1;
            }
            return Integer.parseInt(line.trim());
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01df  */
    /* JADX WARN: Code duplicated, block: B:102:0x01e6 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x021c A[PHI: r10
  0x021c: PHI (r10v14 x.e2) = (r10v3 x.e2), (r10v5 x.e2) binds: [B:104:0x01f2, B:115:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x029d A[ADDED_TO_REGION, EDGE_INSN: B:121:0x029d->B:240:0x0353 BREAK  A[LOOP:4: B:119:0x029a->B:151:0x0349]] */
    /* JADX WARN: Code duplicated, block: B:124:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02f9 A[Catch: all -> 0x02d0, TryCatch #8 {all -> 0x02d0, blocks: (B:126:0x02a5, B:132:0x02d7, B:133:0x02f1, B:135:0x02f9, B:137:0x02fd, B:140:0x0306, B:141:0x030c), top: B:230:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0306 A[Catch: all -> 0x02d0, TryCatch #8 {all -> 0x02d0, blocks: (B:126:0x02a5, B:132:0x02d7, B:133:0x02f1, B:135:0x02f9, B:137:0x02fd, B:140:0x0306, B:141:0x030c), top: B:230:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0315  */
    /* JADX WARN: Code duplicated, block: B:155:0x0365 A[Catch: all -> 0x036e, SocketTimeoutException -> 0x0372, TryCatch #15 {SocketTimeoutException -> 0x0372, all -> 0x036e, blocks: (B:152:0x0353, B:153:0x035d, B:155:0x0365, B:158:0x036a, B:163:0x0376, B:165:0x037a, B:168:0x0389, B:171:0x0394, B:173:0x03b8), top: B:240:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x037a A[Catch: all -> 0x036e, SocketTimeoutException -> 0x0372, TRY_LEAVE, TryCatch #15 {SocketTimeoutException -> 0x0372, all -> 0x036e, blocks: (B:152:0x0353, B:153:0x035d, B:155:0x0365, B:158:0x036a, B:163:0x0376, B:165:0x037a, B:168:0x0389, B:171:0x0394, B:173:0x03b8), top: B:240:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0389 A[Catch: all -> 0x036e, SocketTimeoutException -> 0x0372, TRY_ENTER, TRY_LEAVE, TryCatch #15 {SocketTimeoutException -> 0x0372, all -> 0x036e, blocks: (B:152:0x0353, B:153:0x035d, B:155:0x0365, B:158:0x036a, B:163:0x0376, B:165:0x037a, B:168:0x0389, B:171:0x0394, B:173:0x03b8), top: B:240:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x03b8 A[Catch: all -> 0x036e, SocketTimeoutException -> 0x0372, TryCatch #15 {SocketTimeoutException -> 0x0372, all -> 0x036e, blocks: (B:152:0x0353, B:153:0x035d, B:155:0x0365, B:158:0x036a, B:163:0x0376, B:165:0x037a, B:168:0x0389, B:171:0x0394, B:173:0x03b8), top: B:240:0x0353 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x042c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0439 A[Catch: all -> 0x043d, TryCatch #14 {all -> 0x043d, blocks: (B:196:0x0435, B:198:0x0439, B:201:0x043f), top: B:234:0x0435, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0444  */
    /* JADX WARN: Code duplicated, block: B:234:0x0435 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x03cc A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0445 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0105 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TRY_LEAVE, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010d A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TRY_ENTER, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0122 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0133 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0141 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, LOOP:3: B:61:0x011c->B:69:0x0141, LOOP_END, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ba A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01c0 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1 A[Catch: all -> 0x0097, SocketTimeoutException -> 0x009a, TryCatch #14 {SocketTimeoutException -> 0x009a, all -> 0x0097, blocks: (B:17:0x0033, B:21:0x008b, B:23:0x008f, B:28:0x009d, B:30:0x00a1, B:31:0x00aa, B:36:0x00c3, B:38:0x00c7, B:39:0x00cd, B:41:0x00d1, B:42:0x00db, B:43:0x00e1, B:45:0x00e7, B:50:0x00f2, B:55:0x00ff, B:57:0x0105, B:60:0x010d, B:61:0x011c, B:63:0x0122, B:65:0x0128, B:103:0x01e9, B:186:0x03e5, B:187:0x03e8, B:177:0x03c3, B:179:0x03cd, B:66:0x0133, B:69:0x0141, B:70:0x0147, B:72:0x0159, B:74:0x015f, B:76:0x017a, B:78:0x0180, B:80:0x018a, B:82:0x0190, B:83:0x0195, B:85:0x019b, B:87:0x01a3, B:89:0x01a9, B:90:0x01b2, B:93:0x01ba, B:95:0x01c0, B:97:0x01d1, B:101:0x01e1, B:102:0x01e6), top: B:242:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0386, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C(android.content.Context r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.v50.C(android.content.Context):void");
    }

    public static void D(Context context) {
        Context applicationContext = context.getApplicationContext();
        E = 0L;
        D = 0L;
        new Thread(new s50(applicationContext, 0), "fc-link-hide").start();
    }

    public static void E(Context context, boolean z2) {
        int i2;
        try {
            Context applicationContext = context.getApplicationContext();
            oo0.c0(applicationContext);
            hf.h(applicationContext);
            if (oo0.e1(applicationContext)) {
                wt.a(applicationContext, "safe mode: the app crashed twice just after starting, Power Link stays quiet for a while");
                return;
            }
            if (!f) {
                f = true;
                try {
                    y40.a(new t50(applicationContext));
                    y40.b(new u50(applicationContext));
                } catch (Throwable unused) {
                    f = false;
                }
            }
            PowerLinkWatchReceiver.a(applicationContext);
            boolean zD = l2.d(applicationContext);
            if (l(applicationContext) || hf.c || applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("setupStarted", false) || zD) {
                PowerLinkWatchdogService.b(applicationContext);
            }
            k(applicationContext, false);
            SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
            if (hf.c) {
                boolean z3 = sharedPreferences.getLong("downAt", 0L) > 0;
                sharedPreferences.edit().putBoolean("wasUp", true).remove("downAt").putInt("alerts", 0).apply();
                if (z3) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(7303);
                            notificationManager.cancel(7307);
                            notificationManager.cancel(7304);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                try {
                    NotificationManager notificationManager2 = (NotificationManager) applicationContext.getSystemService("notification");
                    if (notificationManager2 != null) {
                        notificationManager2.cancel(7301);
                        if (PowerLinkPairingService.m && !h50.d) {
                            PowerLinkPairingService.e(applicationContext);
                        }
                        notificationManager2.cancel(7302);
                        if (!h50.d) {
                            notificationManager2.cancel(7305);
                        }
                    }
                } catch (Throwable unused3) {
                }
                if (H != 4) {
                    H(4, "");
                }
                b(applicationContext);
                return;
            }
            k(applicationContext, false);
            if ((l(applicationContext) || zD || h50.d) && !sharedPreferences.getBoolean("manualStop", false)) {
                if (s(applicationContext) || zD || (f(applicationContext) && x(5555))) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z4 = SystemClock.elapsedRealtime() < 180000;
                    long j2 = sharedPreferences.getLong("downAt", 0L);
                    int i3 = sharedPreferences.getInt("alerts", 0);
                    if (sharedPreferences.getBoolean("wasUp", false) && j2 == 0) {
                        sharedPreferences.edit().putBoolean("wasUp", false).putLong("downAt", jCurrentTimeMillis).apply();
                        H(5, "");
                        j2 = jCurrentTimeMillis;
                    }
                    if (j2 > 0 && !z4 && i3 == 0 && jCurrentTimeMillis - j2 >= 120000 && jCurrentTimeMillis - sharedPreferences.getLong("alertAt", 0L) >= 1800000) {
                        af0.m(applicationContext);
                        sharedPreferences.edit().putInt("alerts", 1).putLong("alertAt", jCurrentTimeMillis).apply();
                    }
                    if (Build.VERSION.SDK_INT >= 30 || M() > 0) {
                        i2 = 5555;
                    } else {
                        i2 = 5555;
                        if (!x(5555)) {
                            return;
                        }
                    }
                    if (z2 || x(i2) || jCurrentTimeMillis - sharedPreferences.getLong("lastTry", 0L) >= 10000) {
                        sharedPreferences.edit().putLong("lastTry", jCurrentTimeMillis).apply();
                        if (z2) {
                            Object obj = r;
                            synchronized (obj) {
                                s++;
                                obj.notifyAll();
                            }
                        }
                        K(applicationContext);
                    }
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public static void F(Context context, boolean z2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            E(context, z2);
            return;
        }
        int i2 = 1;
        if (i.compareAndSet(false, true)) {
            new Thread(new mh(context, z2, i2), "fc-link-revive").start();
            return;
        }
        j = true;
        if (z2) {
            k = true;
        }
    }

    public static boolean G() {
        int iU = th0.u(e());
        if (iU == 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - v > 4000) {
                v = jElapsedRealtime;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    w = !"true".equals(L());
                    f52x = true;
                } else if (y.compareAndSet(false, true)) {
                    new Thread(new xi(11), "fc-link-prop").start();
                }
            }
            return !f52x || w;
        }
        if (iU != 1 && iU != 2) {
            return true;
        }
        if (!yn0.T()) {
            return z == 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z != 1 && jCurrentTimeMillis - A > 15000) {
            A = jCurrentTimeMillis;
            new Thread(new xi(8), "fc-link-probe").start();
        }
        return z == 1;
    }

    public static void H(int i2, String str) {
        if (i2 == H && str.equals(b)) {
            return;
        }
        H = i2;
        b = str;
        Iterator it = d.iterator();
        while (it.hasNext()) {
            c.post((Runnable) it.next());
        }
    }

    public static void I(Context context, boolean z2) {
        context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("smartSetupPending", z2).apply();
    }

    public static void J(Activity activity) {
        Context applicationContext = activity.getApplicationContext();
        if (hf.c) {
            return;
        }
        boolean zX = x(5555);
        applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("manualStop", false).apply();
        H(3, zX ? "Starting Power Link" : "Connecting");
        StringBuilder sb = new StringBuilder("start now (fast port ");
        sb.append(zX ? "open, no Wi-Fi needed" : "closed");
        sb.append(")");
        wt.a(applicationContext, sb.toString());
        Object obj = r;
        synchronized (obj) {
            s++;
            obj.notifyAll();
        }
        K(applicationContext);
    }

    public static void K(Context context) {
        if (!PowerLinkWatchdogService.m && !x(5555)) {
            PowerLinkKeeperService.a(context);
        } else if (l.compareAndSet(false, true)) {
            new Thread(new s50(context, 2), "fc-link-quiet-reconnect").start();
        }
    }

    public static String L() {
        try {
            Process processStart = new ProcessBuilder("getprop", "persist.sys.permission.enable").redirectErrorStream(true).start();
            String line = new BufferedReader(new InputStreamReader(processStart.getInputStream())).readLine();
            processStart.waitFor();
            return line == null ? "" : line.trim();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int M() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            int iB = B("service.adb.tcp.port");
            if (iB <= 0) {
                iB = B("persist.adb.tcp.port");
            }
            m = iB;
            return iB;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - n >= 3000) {
            n = jElapsedRealtime;
            new Thread(new xi(9), "fc-link-prop").start();
        }
        return m;
    }

    public static boolean N(Context context) {
        return n(-1, context, "adb_allowed_connection_time") == 0 || n(-1, context, "adb_wifi_auth_timeout_millis") == 0;
    }

    public static boolean O(Context context) {
        return n(0, context, "adb_enabled") == 1;
    }

    public static boolean P(String str) {
        f60 f60Var = C;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (f60Var) {
            Long l2 = (Long) ((Map) f60Var.g).get(str);
            if (l2 != null) {
                if (jElapsedRealtime < l2.longValue()) {
                    return true;
                }
                ((Map) f60Var.g).remove(str);
            }
            return false;
        }
    }

    public static void Q(Context context) {
        if (F) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        F = true;
        try {
            applicationContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("development_settings_enabled"), false, new vl(G, applicationContext));
        } catch (Throwable unused) {
            F = false;
        }
    }

    public static boolean R(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = activeNetwork == null ? null : connectivityManager.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(3))) {
                return true;
            }
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean S() {
        long j2 = o;
        return j2 != 0 && SystemClock.elapsedRealtime() - j2 < 120000;
    }

    public static boolean T(Context context) {
        return n(0, context, "adb_wifi_enabled") == 1 || M() > 0 || hf.c;
    }

    public static void a(Context context, long j2) {
        try {
            if (!C.a(SystemClock.elapsedRealtime()) && p(context)) {
                boolean z2 = n(0, context, "development_settings_enabled") == 1;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (h(context)) {
                    E = 0L;
                }
                if (jElapsedRealtime < E) {
                    return;
                }
                if ((!context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("hideDone", false) || z2) && jElapsedRealtime - D >= j2) {
                    D = jElapsedRealtime;
                    wt.a(context, "hiding developer options");
                    boolean zB = y10.B(true);
                    if (!zB && f(context)) {
                        A(0, context, "development_settings_enabled");
                        zB = n(1, context, "development_settings_enabled") == 0;
                        wt.a(context, "developer options hidden directly (the link is down): " + zB);
                    }
                    context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideDone", zB).apply();
                    if (zB) {
                        context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideUserLocked", true).apply();
                    }
                    if (zB) {
                        return;
                    }
                    wt.a(context, "developer options not verified; retry retained");
                }
            }
        } catch (Throwable th) {
            wt.b(context, "hide failed", th);
        }
    }

    public static void b(Context context) {
        Context applicationContext = context.getApplicationContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - B < 45000 || !hf.c) {
            return;
        }
        B = jCurrentTimeMillis;
        new Thread(new s50(applicationContext, 1), "fc-link-auto").start();
    }

    public static String c(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
        String string = sharedPreferences.getString("autoToken", null);
        if (string != null && string.length() >= 16) {
            return string;
        }
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 24; i2++) {
            sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(secureRandom.nextInt(62)));
        }
        String string2 = sb.toString();
        sharedPreferences.edit().putString("autoToken", string2).apply();
        return string2;
    }

    public static void d(long j2, String str) {
        f60 f60Var = C;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (f60Var) {
            ((Map) f60Var.g).put(str, Long.valueOf(jElapsedRealtime + Math.max(1L, Math.min(j2, 900000L))));
        }
    }

    public static int e() {
        String lowerCase = (Build.MANUFACTURER + " " + Build.BRAND).toLowerCase(Locale.ROOT);
        if (lowerCase.contains("oppo") || lowerCase.contains("realme") || lowerCase.contains("oneplus")) {
            return 1;
        }
        if (lowerCase.contains("xiaomi") || lowerCase.contains("redmi") || lowerCase.contains("poco")) {
            return 2;
        }
        return (lowerCase.contains("vivo") || lowerCase.contains("iqoo")) ? 3 : 4;
    }

    public static boolean f(Context context) {
        return context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") == 0;
    }

    public static e2 g(l2 l2Var, int i2, int i3) throws Throwable {
        Throwable th = null;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            e2 e2Var = new e2(l2Var);
            try {
                e2Var.n(i2);
                return e2Var;
            } catch (SocketTimeoutException e2) {
                e = e2;
                e2Var.close();
                i4++;
                if (i4 >= 2) {
                    throw e;
                }
                Thread.sleep(1000L);
                th = e;
            } catch (Exception e3) {
                e = e3;
                e2Var.close();
                try {
                    Thread.sleep(((long) (i5 + 1)) * 1000);
                    th = e;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    th = e;
                }
            }
        }
        if (th != null) {
            throw th;
        }
        throw new IOException("could not connect");
    }

    public static boolean h(Context context) {
        if (p(context) && !C.a(SystemClock.elapsedRealtime())) {
            return context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("hideUserLocked", false) || hf.c || y10.j() || (l(context) && f(context));
        }
        return false;
    }

    public static int i(Context context, long j2) {
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        i2 i2Var = new i2(context, "_adb-tls-connect._tcp", new z4(atomicInteger, 9, countDownLatch));
        i2Var.b();
        try {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime() + j2;
                while (true) {
                    long jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime2 > 0 && !countDownLatch.await(Math.min(400L, jElapsedRealtime2), TimeUnit.MILLISECONDS)) {
                        int iB = B("service.adb.tls.port");
                        if (iB > 0 && x(iB)) {
                            atomicInteger.set(iB);
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            return atomicInteger.get();
        } finally {
            i2Var.c();
        }
    }

    public static void j(Context context, String str) {
        f60 f60Var = C;
        synchronized (f60Var) {
            ((Map) f60Var.g).remove(str);
        }
        if (f60Var.a(SystemClock.elapsedRealtime())) {
            return;
        }
        D(context);
    }

    public static void k(Context context, boolean z2) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (Build.VERSION.SDK_INT >= 30 && !hf.c) {
                if ((s(applicationContext) || hf.c || applicationContext.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("setupStarted", false) || h50.d) && n(0, applicationContext, "adb_wifi_enabled") == 1 && !PowerLinkPairingService.m) {
                    if (z2 || h50.d) {
                        if (!z2 && ((!h50.d || !"pair".equals(h50.v)) && (H == 3 || S()))) {
                            return;
                        }
                        if (R(applicationContext) && t(applicationContext)) {
                            wt.a(applicationContext, "wireless debugging is on: code box helper starts by itself");
                            PowerLinkPairingService.c(applicationContext);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean l(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fc_link_engine", 0);
        return sharedPreferences.getLong("lastOk", 0L) > 0 || sharedPreferences.getBoolean("wasUp", false) || sharedPreferences.getBoolean("firstRunDone", false);
    }

    public static boolean m() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - u > 3000) {
            u = jElapsedRealtime;
            new Thread(new xi(10), "fc-link-fastport").start();
        }
        return t;
    }

    public static int n(int i2, Context context, String str) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), str, i2);
        } catch (Throwable unused) {
            return i2;
        }
    }

    public static void o(Context context) {
        String packageName = context.getPackageName();
        boolean zI = y10.i(packageName);
        StringBuilder sb = new StringBuilder("granting all permissions: ");
        sb.append(zI);
        sb.append(", secure settings now allowed: ");
        sb.append(f(context));
        sb.append(f(context) ? "" : " (the phone may be blocking it: permission monitoring / security switch)");
        wt.a(context, sb.toString());
        try {
            Thread.sleep(1500L);
            ArrayList arrayListS = n50.s(context);
            for (int i2 = 0; i2 < 2 && !arrayListS.isEmpty(); i2++) {
                wt.a(context, "still off after granting: " + arrayListS + ", granting again");
                y10.i(packageName);
                Thread.sleep(2000L);
                arrayListS = n50.s(context);
            }
            wt.a(context, arrayListS.isEmpty() ? "every permission is on" : "could not turn on by command: " + arrayListS + " (the phone is blocking it; Doctor can try on the screen)");
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static boolean p(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("fc_prefs", 0);
        if (!sharedPreferences.contains("hideDevOptions")) {
            th0.k(sharedPreferences, "hideDevOptions", true);
        }
        return sharedPreferences.getBoolean("hideDevOptions", true);
    }

    public static void q(MainActivity mainActivity) {
        f60 f60Var = C;
        synchronized (f60Var) {
            ((Map) f60Var.g).clear();
        }
        boolean zP = p(mainActivity);
        mainActivity.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideDone", false).putBoolean("hideUserLocked", zP).apply();
        E = 0L;
        D = 0L;
        G.removeCallbacksAndMessages(null);
        if (zP) {
            Q(mainActivity);
        }
    }

    public static void r(Context context, long j2) {
        f60 f60Var = C;
        if (f60Var.a(SystemClock.elapsedRealtime())) {
            E = SystemClock.elapsedRealtime() + j2;
            try {
                if (n(0, context, "development_settings_enabled") != 1) {
                    if (f(context)) {
                        A(1, context, "development_settings_enabled");
                    } else if (yn0.T()) {
                        if (!f60Var.a(SystemClock.elapsedRealtime())) {
                            return;
                        } else {
                            yn0.X("settings", "put", "global", "development_settings_enabled", "1");
                        }
                    }
                    wt.a(context, "user setup temporary developer page visible=" + (n(0, context, "development_settings_enabled") == 1));
                    if (f60Var.a(SystemClock.elapsedRealtime())) {
                        return;
                    }
                    D(context);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean s(Context context) {
        return context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).getBoolean("paired", false);
    }

    public static boolean t(Context context) {
        try {
            return ((NotificationManager) context.getSystemService("notification")).areNotificationsEnabled();
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void u(Context context) {
        if (h(context)) {
            wt.a(context, "About phone not opened to unlock developer options: they must stay hidden");
            return;
        }
        k60.a(oo0.I(oo0.r1(oo0.s0()), new String[]{"Version number", "Build number", "Version"}));
        try {
            try {
                context.startActivity(new Intent("android.settings.DEVICE_INFO_SETTINGS").addFlags(268435456));
            } catch (Throwable unused) {
                context.startActivity(new Intent("android.settings.SETTINGS").addFlags(268435456));
            }
        } catch (Throwable unused2) {
        }
    }

    public static void v(Context context, String str, String... strArr) {
        if (h(context)) {
            wt.a(context, "developer options not opened: Power Link is connected and they stay hidden");
            try {
                Toast.makeText(context, "Power Link is connected, so Developer options stay hidden. Switch off \"Hide developer options\" in FastClicker only if you need them.", 1).show();
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        k60.a(strArr);
        try {
            Intent intentAddFlags = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").addFlags(268435456);
            if (str != null) {
                intentAddFlags.putExtra(":settings:fragment_args_key", str);
            }
            context.startActivity(intentAddFlags);
        } catch (Throwable unused2) {
            u(context);
        }
    }

    public static void w(Context context) {
        k60.a("Wireless debugging");
        try {
            context.startActivity(new Intent("android.service.quicksettings.action.QS_TILE_PREFERENCES").setPackage("com.android.settings").putExtra("android.intent.extra.COMPONENT_NAME", new ComponentName("com.android.settings", "com.android.settings.development.qstile.DevelopmentTiles$WirelessDebugging")).addFlags(268435456));
        } catch (Throwable unused) {
            v(context, "toggle_adb_wireless", new String[0]);
        }
    }

    public static boolean x(int i2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return i2 == 5555 && m();
        }
        try {
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress("127.0.0.1", i2), 800);
                socket.close();
                return true;
            } catch (Throwable th) {
                try {
                    socket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean y(int i2) {
        for (int i3 = 0; i3 < 3; i3++) {
            if (x(i2)) {
                return true;
            }
            try {
                Thread.sleep(300L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return false;
    }

    public static void z(Context context, boolean z2) {
        if (f(context)) {
            if (!p(context)) {
                context.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("hideDone", false).apply();
                A(1, context, "development_settings_enabled");
            }
            A(1, context, "adb_enabled");
            try {
                Settings.Global.putLong(context.getContentResolver(), "adb_allowed_connection_time", 0L);
            } catch (Throwable unused) {
            }
            if (z2) {
                o = SystemClock.elapsedRealtime();
                A(1, context, "adb_wifi_enabled");
            }
        }
    }
}
