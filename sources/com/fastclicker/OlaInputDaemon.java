package com.fastclicker;

import android.os.Process;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.MotionEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class OlaInputDaemon {
    public static void main(String[] strArr) throws IllegalAccessException, NoSuchMethodException, IOException, InvocationTargetException {
        Object objInvoke;
        Method method;
        BufferedReader bufferedReader;
        PrintWriter printWriter;
        String str;
        if (Process.myUid() != 2000 && Process.myUid() != 0) {
            return;
        }
        try {
            objInvoke = Class.forName("android.hardware.input.InputManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            while (true) {
                printWriter.println(str);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null || line.equals("QUIT")) {
                        return;
                    }
                    String[] strArrSplit = line.split(" ");
                    if (strArrSplit.length != 5 || !strArrSplit[0].equals("TAP")) {
                        return;
                    }
                    long j = Long.parseLong(strArrSplit[1]);
                    int i = Integer.parseInt(strArrSplit[2]);
                    int i2 = Integer.parseInt(strArrSplit[3]);
                    long j2 = Long.parseLong(strArrSplit[4]);
                    String str2 = "REJECT ";
                    if (i <= 0 || i2 <= 0 || SystemClock.uptimeMillis() > j2) {
                        str = "REJECT " + j;
                    } else {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        float f = i;
                        float f2 = i2;
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, f, f2, 0);
                        MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, f, f2, 0);
                        motionEventObtain.setSource(4098);
                        motionEventObtain2.setSource(4098);
                        try {
                            try {
                                Boolean bool = Boolean.TRUE;
                                boolean zEquals = bool.equals(method.invoke(objInvoke, motionEventObtain, 1));
                                boolean zEquals2 = bool.equals(method.invoke(objInvoke, motionEventObtain2, 1));
                                StringBuilder sb = new StringBuilder();
                                if (zEquals && zEquals2) {
                                    str2 = "OK ";
                                } else if (zEquals) {
                                    str2 = "UNKNOWN ";
                                }
                                sb.append(str2);
                                sb.append(j);
                                printWriter.println(sb.toString());
                            } catch (Throwable unused) {
                                method.invoke(objInvoke, motionEventObtain2, 1);
                                try {
                                    printWriter.println("UNKNOWN " + j);
                                    motionEventObtain.recycle();
                                    motionEventObtain2.recycle();
                                } catch (Throwable th) {
                                    motionEventObtain.recycle();
                                    motionEventObtain2.recycle();
                                    throw th;
                                }
                            }
                        } catch (Throwable unused2) {
                            printWriter.println("UNKNOWN " + j);
                        }
                        motionEventObtain.recycle();
                        motionEventObtain2.recycle();
                    }
                }
            }
        } catch (ReflectiveOperationException unused3) {
            objInvoke = Class.forName("android.hardware.input.InputManager").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        }
        method = objInvoke.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
        bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        printWriter = new PrintWriter((OutputStream) System.out, true);
        str = "READY 1 " + Process.myUid();
    }
}
