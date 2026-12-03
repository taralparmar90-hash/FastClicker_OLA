package com.fastclicker.link.daemon;

import android.os.Process;
import com.fastclicker.FastInputService;
import com.fastclicker.link.core.LinkWire;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import x.g1;
import x.pc;
import x.q1;
import x.tt;
import x.ut;
import x.w5;
import x.z9;

/* JADX INFO: loaded from: classes.dex */
public final class LinkDaemon {
    public static void a(Socket socket, DataInputStream dataInputStream, DataOutputStream dataOutputStream) throws InterruptedException, IOException {
        int i = dataInputStream.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = dataInputStream.readUTF();
        }
        int i3 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < i3; i4++) {
            String utf = dataInputStream.readUTF();
            int iIndexOf = utf.indexOf(61);
            if (iIndexOf > 0) {
                map.put(utf.substring(0, iIndexOf), utf.substring(iIndexOf + 1));
            }
        }
        String utf2 = dataInputStream.readUTF();
        ProcessBuilder processBuilder = new ProcessBuilder(strArr);
        if (!utf2.isEmpty()) {
            processBuilder.directory(new File(utf2));
        }
        processBuilder.environment().putAll(map);
        try {
            Process processStart = processBuilder.start();
            Thread thread = new Thread(new q1(1, processStart.getInputStream(), dataOutputStream), "link-pump");
            thread.start();
            Thread thread2 = new Thread(new q1(2, processStart.getErrorStream(), dataOutputStream), "link-pump");
            thread2.start();
            Thread thread3 = new Thread(new g1(processStart, dataInputStream, 12), "link-stdin");
            thread3.setDaemon(true);
            thread3.start();
            int iWaitFor = processStart.waitFor();
            thread.join(2000L);
            thread2.join(2000L);
            b(dataOutputStream, 3, new byte[]{(byte) (iWaitFor >>> 24), (byte) (iWaitFor >>> 16), (byte) (iWaitFor >>> 8), (byte) iWaitFor}, 4);
            try {
                socket.shutdownOutput();
            } catch (IOException unused) {
            }
        } catch (IOException e) {
            byte[] bytes = String.valueOf(e.getMessage()).getBytes("UTF-8");
            b(dataOutputStream, 4, bytes, bytes.length);
        }
    }

    public static void b(DataOutputStream dataOutputStream, int i, byte[] bArr, int i2) {
        synchronized (dataOutputStream) {
            try {
                dataOutputStream.writeByte(i);
                dataOutputStream.writeInt(i2);
                if (i2 > 0) {
                    dataOutputStream.write(bArr, 0, i2);
                }
                dataOutputStream.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    public static void c(DataInputStream dataInputStream, DataOutputStream dataOutputStream, FastInputService fastInputService) throws IOException {
        int iTap;
        while (true) {
            switch (dataInputStream.readByte()) {
                case LinkWire.IN_TAP /* 10 */:
                    iTap = fastInputService.tap(dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case LinkWire.IN_TAP_DIRECT /* 11 */:
                    iTap = fastInputService.tapDirect(dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case LinkWire.IN_SWIPE /* 12 */:
                    iTap = fastInputService.swipe(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                    break;
                case LinkWire.IN_PING /* 13 */:
                    iTap = fastInputService.ping();
                    break;
                default:
                    return;
            }
            dataOutputStream.writeByte(iTap);
            dataOutputStream.flush();
        }
    }

    public static void main(String[] strArr) {
        try {
            System.out.println("link server starting, uid " + Process.myUid());
            Thread.setDefaultUncaughtExceptionHandler(new tt());
            if (strArr.length < 5) {
                System.exit(2);
            }
            String str = strArr[2];
            int i = Integer.parseInt(strArr[3]);
            int i2 = Integer.parseInt(strArr[4]);
            int iMyUid = Process.myUid();
            if (iMyUid != 2000 && iMyUid != 0) {
                System.exit(3);
            }
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.setReuseAddress(true);
            serverSocket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), i), 16);
            FastInputService fastInputService = new FastInputService();
            Thread thread = new Thread(new pc(14, System.getProperty("java.class.path", "")), "link-janitor");
            thread.setDaemon(true);
            thread.start();
            try {
                String str2 = strArr[0];
                String str3 = strArr[1];
                if (str2 != null && !str2.isEmpty()) {
                    Thread thread2 = new Thread(new z9((Serializable) str2, (Object) str2.concat("/com.fastclicker.RideAutoAcceptService"), (Object) str3, 7), "link-guard");
                    thread2.setDaemon(true);
                    thread2.start();
                }
            } catch (Throwable unused) {
            }
            try {
                String str4 = strArr[0];
                String str5 = strArr[1];
                String str6 = strArr[2];
                String str7 = strArr[3];
                String str8 = strArr[4];
                String property = System.getProperty("java.class.path", "");
                if (!property.isEmpty()) {
                    Thread thread3 = new Thread(new ut(property, str4, str5, str6, str7, str8), "link-supervisor-watch");
                    thread3.setDaemon(true);
                    thread3.start();
                }
                while (true) {
                    new Thread(new w5(serverSocket.accept(), str, i2, fastInputService, 3), "link-conn").start();
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
            System.exit(1);
        }
    }
}
