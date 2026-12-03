package x;

import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Process;
import android.widget.TextView;
import com.fastclicker.FastInputService;
import com.fastclicker.link.PowerLinkKeeperService;
import com.fastclicker.link.PowerLinkPairingService;
import com.fastclicker.link.daemon.LinkDaemon;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w5 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ w5(Object obj, Serializable serializable, int i, Object obj2, int i2) {
        this.f = i2;
        this.h = obj;
        this.i = serializable;
        this.g = i;
        this.j = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0238  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0252  */
    /* JADX WARN: Code duplicated, block: B:106:0x0257  */
    /* JADX WARN: Code duplicated, block: B:110:0x027b  */
    /* JADX WARN: Code duplicated, block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1 A[Catch: all -> 0x0150, IllegalArgumentException -> 0x01f3, m2 -> 0x01f6, TryCatch #16 {IllegalArgumentException -> 0x01f3, m2 -> 0x01f6, all -> 0x0150, blocks: (B:49:0x00fc, B:51:0x0102, B:53:0x010b, B:62:0x014a, B:83:0x01d1, B:84:0x01d6, B:67:0x0188, B:69:0x018d, B:71:0x0195, B:77:0x01c4, B:78:0x01c7, B:66:0x0153, B:75:0x01a0, B:76:0x01c3, B:54:0x0116, B:56:0x011c), top: B:140:0x00fc, inners: #7, #17, #18 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0205  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zP;
        String str;
        PowerLinkPairingService powerLinkPairingService;
        f60 f60Var;
        Intent action;
        PendingIntent service;
        String str2;
        Throwable th;
        int i = 0;
        int i2 = 2;
        switch (this.f) {
            case 0:
                ((TextView) this.h).setTypeface((Typeface) this.i, this.g);
                return;
            case 1:
                try {
                    d60.g((String[]) this.h, (boolean[]) this.i, this.g, (String) this.j);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                try {
                    if (((String) this.h).length() != 6) {
                        throw new IllegalArgumentException("short");
                    }
                    l2 l2Var = new l2((PowerLinkPairingService) this.j);
                    StringBuilder sb = new StringBuilder("Android ");
                    sb.append(Build.VERSION.SDK_INT);
                    sb.append(", ");
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (strArr != null) {
                        try {
                            if (strArr.length > 0) {
                                str2 = strArr[0];
                            } else {
                                str2 = "?";
                            }
                        } catch (IllegalArgumentException unused2) {
                            zP = false;
                            str = "Enter all 6 digits";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr2 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                try {
                                    powerLinkPairingService.stopForeground(2);
                                    break;
                                } catch (Throwable unused3) {
                                }
                                k00 k00VarB = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB.d(16, true);
                                powerLinkPairingService.k(k00VarB.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB2 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB2.d(16, true);
                            k00VarB2.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB2.b());
                            try {
                                powerLinkPairingService.stopForeground(2);
                                break;
                            } catch (Throwable unused4) {
                            }
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        } catch (m2 unused5) {
                            zP = false;
                            str = "Wrong code. Type the 6 digits shown on your phone";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr3 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB3 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB3.d(16, true);
                                powerLinkPairingService.k(k00VarB3.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB4 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB4.d(16, true);
                            k00VarB4.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB4.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            zP = false;
                            wt.b((PowerLinkPairingService) this.j, "pairing failed", th);
                            str = "Could not connect. Check Wi-Fi and try again";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr4 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB5 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB5.d(16, true);
                                powerLinkPairingService.k(k00VarB5.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB6 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB6.d(16, true);
                            k00VarB6.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB6.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        }
                    } else {
                        str2 = "?";
                    }
                    sb.append(str2);
                    String string = sb.toString();
                    Iterator it = PowerLinkPairingService.a((String) this.i).iterator();
                    zP = false;
                    Throwable th3 = null;
                    while (true) {
                        try {
                            if (it.hasNext()) {
                                String str3 = (String) it.next();
                                int i3 = i;
                                while (true) {
                                    if (i3 < i2) {
                                        n2 n2Var = new n2(str3, this.g, (String) this.h, l2Var);
                                        try {
                                            zP = n2Var.p();
                                            if (!zP) {
                                                wt.a((PowerLinkPairingService) this.j, "pairing at " + str3 + ":" + this.g + " was answered but did not complete [" + string + "]");
                                            }
                                            n2Var.close();
                                            th = null;
                                            if (th == null) {
                                                throw new Exception(th);
                                            }
                                            if (zP) {
                                                str = "Paired successfully";
                                            } else {
                                                str = "Pairing did not work. Please try again";
                                            }
                                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                                            powerLinkPairingService.g = false;
                                            f60Var = PowerLinkPairingService.n;
                                            if (zP) {
                                                String[] strArr5 = v50.a;
                                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                                powerLinkPairingService.stopForeground(2);
                                                k00 k00VarB7 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                                k00VarB7.d(16, true);
                                                powerLinkPairingService.k(k00VarB7.b());
                                                PowerLinkKeeperService.a(powerLinkPairingService);
                                                if (f60Var != null) {
                                                    f60Var.e(str);
                                                }
                                                powerLinkPairingService.l();
                                                return;
                                            }
                                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                                            if (Build.VERSION.SDK_INT >= 26) {
                                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                                            } else {
                                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                                            }
                                            k00 k00VarB8 = powerLinkPairingService.b("Pairing failed", str);
                                            k00VarB8.d(16, true);
                                            k00VarB8.a(0, "Try again", service);
                                            powerLinkPairingService.k(k00VarB8.b());
                                            powerLinkPairingService.stopForeground(2);
                                            if (f60Var != null) {
                                                f60Var.e(str);
                                                return;
                                            }
                                            return;
                                        } catch (m2 e) {
                                            wt.a((PowerLinkPairingService) this.j, "pairing at " + str3 + ":" + this.g + ": the phone refused the code");
                                            throw e;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                            try {
                                                PowerLinkPairingService powerLinkPairingService2 = (PowerLinkPairingService) this.j;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append("pairing try ");
                                                i3++;
                                                sb2.append(i3);
                                                sb2.append(" at ");
                                                sb2.append(str3);
                                                sb2.append(":");
                                                sb2.append(this.g);
                                                sb2.append(" failed [");
                                                sb2.append(string);
                                                sb2.append("]");
                                                wt.b(powerLinkPairingService2, sb2.toString(), th3);
                                                n2Var.close();
                                                try {
                                                    Thread.sleep(700L);
                                                    i = 0;
                                                    i2 = 2;
                                                } catch (InterruptedException unused6) {
                                                    Thread.currentThread().interrupt();
                                                }
                                            } catch (Throwable th5) {
                                                n2Var.close();
                                                throw th5;
                                            }
                                        }
                                    }
                                }
                            }
                            th = th3;
                            if (th == null) {
                                throw new Exception(th);
                            }
                            if (zP) {
                                str = "Paired successfully";
                            } else {
                                str = "Pairing did not work. Please try again";
                            }
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr6 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB9 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB9.d(16, true);
                                powerLinkPairingService.k(k00VarB9.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB10 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB10.d(16, true);
                            k00VarB10.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB10.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        } catch (IllegalArgumentException unused7) {
                            str = "Enter all 6 digits";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr7 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB11 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB11.d(16, true);
                                powerLinkPairingService.k(k00VarB11.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB12 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB12.d(16, true);
                            k00VarB12.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB12.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        } catch (m2 unused8) {
                            str = "Wrong code. Type the 6 digits shown on your phone";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr8 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB13 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB13.d(16, true);
                                powerLinkPairingService.k(k00VarB13.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB14 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB14.d(16, true);
                            k00VarB14.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB14.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            wt.b((PowerLinkPairingService) this.j, "pairing failed", th);
                            str = "Could not connect. Check Wi-Fi and try again";
                            powerLinkPairingService = (PowerLinkPairingService) this.j;
                            powerLinkPairingService.g = false;
                            f60Var = PowerLinkPairingService.n;
                            if (zP) {
                                String[] strArr9 = v50.a;
                                powerLinkPairingService.getApplicationContext().getSharedPreferences("fc_link_engine", 0).edit().putBoolean("paired", true).apply();
                                powerLinkPairingService.stopForeground(2);
                                k00 k00VarB15 = powerLinkPairingService.b("Paired successfully", "Power Link is starting by itself");
                                k00VarB15.d(16, true);
                                powerLinkPairingService.k(k00VarB15.b());
                                PowerLinkKeeperService.a(powerLinkPairingService);
                                if (f60Var != null) {
                                    f60Var.e(str);
                                }
                                powerLinkPairingService.l();
                                return;
                            }
                            action = new Intent(powerLinkPairingService, (Class<?>) PowerLinkPairingService.class).setAction("fc.link.pair.START");
                            if (Build.VERSION.SDK_INT >= 26) {
                                service = PendingIntent.getForegroundService(powerLinkPairingService, 3, action, 201326592);
                            } else {
                                service = PendingIntent.getService(powerLinkPairingService, 3, action, 201326592);
                            }
                            k00 k00VarB16 = powerLinkPairingService.b("Pairing failed", str);
                            k00VarB16.d(16, true);
                            k00VarB16.a(0, "Try again", service);
                            powerLinkPairingService.k(k00VarB16.b());
                            powerLinkPairingService.stopForeground(2);
                            if (f60Var != null) {
                                f60Var.e(str);
                                return;
                            }
                            return;
                        }
                    }
                } catch (IllegalArgumentException unused9) {
                    zP = false;
                } catch (m2 unused10) {
                    zP = false;
                } catch (Throwable th7) {
                    th = th7;
                    zP = false;
                }
                break;
            default:
                Socket socket = (Socket) this.h;
                String str4 = (String) this.i;
                int i4 = this.g;
                FastInputService fastInputService = (FastInputService) this.j;
                try {
                    try {
                        socket.setTcpNoDelay(true);
                        DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                        DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
                        if (dataInputStream.readInt() == 1179405105) {
                            String utf = dataInputStream.readUTF();
                            byte b = dataInputStream.readByte();
                            boolean zIsEqual = MessageDigest.isEqual(utf.getBytes("UTF-8"), str4.getBytes("UTF-8"));
                            dataOutputStream.writeByte(zIsEqual ? 1 : 0);
                            dataOutputStream.writeInt(Process.myUid());
                            dataOutputStream.writeInt(i4);
                            dataOutputStream.flush();
                            if (zIsEqual) {
                                if (b == 0) {
                                    Thread thread = new Thread(new pc(15, dataOutputStream), "link-beat");
                                    thread.setDaemon(true);
                                    thread.start();
                                    while (true) {
                                        try {
                                            byte b2 = dataInputStream.readByte();
                                            if (b2 == 2) {
                                                System.exit(0);
                                            } else if (b2 != 1) {
                                                thread.interrupt();
                                            }
                                        } catch (Throwable th8) {
                                            thread.interrupt();
                                            throw th8;
                                        }
                                    }
                                } else if (b == 1) {
                                    LinkDaemon.a(socket, dataInputStream, dataOutputStream);
                                } else if (b == 2) {
                                    LinkDaemon.c(dataInputStream, dataOutputStream, fastInputService);
                                }
                            }
                            socket.close();
                            return;
                        }
                        socket.close();
                        socket.close();
                    } catch (Throwable unused11) {
                    }
                    return;
                } catch (IOException unused12) {
                    return;
                }
        }
    }

    public /* synthetic */ w5(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.f = i2;
        this.j = obj;
        this.h = obj2;
        this.i = obj3;
        this.g = i;
    }
}
