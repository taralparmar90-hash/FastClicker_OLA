package x;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class wt {
    public static final Object a = new Object();
    public static final SimpleDateFormat b = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);

    public static void a(Context context, String str) {
        String str2 = b.format(new Date()) + "  " + str + "\n";
        c(new File(context.getApplicationContext().getFilesDir(), "powerlink.log"), str2);
        try {
            File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
            if (externalFilesDir != null) {
                c(new File(externalFilesDir, "powerlink.log"), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(Context context, String str, Throwable th) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": ");
        sb.append(th.getClass().getSimpleName());
        if (th.getMessage() == null) {
            str2 = "";
        } else {
            str2 = " - " + th.getMessage();
        }
        sb.append(str2);
        a(context, sb.toString());
    }

    public static void c(File file, String str) {
        FileOutputStream fileOutputStream;
        try {
            synchronized (a) {
                if (file.length() > 49152) {
                    String strD = d(file, 24576);
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                    try {
                        fileOutputStream2.write(strD.getBytes(StandardCharsets.UTF_8));
                        fileOutputStream2.close();
                        fileOutputStream = new FileOutputStream(file, true);
                        try {
                            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } else {
                    fileOutputStream = new FileOutputStream(file, true);
                    fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable unused) {
        }
    }

    public static String d(File file, int i) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long jMax = Math.max(0L, randomAccessFile.length() - ((long) i));
            randomAccessFile.seek(jMax);
            byte[] bArr = new byte[(int) (randomAccessFile.length() - jMax)];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, StandardCharsets.UTF_8);
            int iIndexOf = jMax > 0 ? str.indexOf(10) : -1;
            if (iIndexOf >= 0) {
                str = str.substring(iIndexOf + 1);
            }
            randomAccessFile.close();
            return str;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
