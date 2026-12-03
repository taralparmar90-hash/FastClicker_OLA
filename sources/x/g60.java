package x;

import android.accessibilityservice.AccessibilityService;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.fastclicker.link.PowerLinkPairingService;

/* JADX INFO: loaded from: classes.dex */
public final class g60 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ AccessibilityService g;
    public final /* synthetic */ int[] h;

    public /* synthetic */ g60(AccessibilityService accessibilityService, int[] iArr, int i) {
        this.f = i;
        this.g = accessibilityService;
        this.h = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zB;
        switch (this.f) {
            case 0:
                try {
                    String[] strArr = new String[2];
                    AccessibilityNodeInfo rootInActiveWindow = this.g.getRootInActiveWindow();
                    if (rootInActiveWindow != null) {
                        try {
                            h60.e(rootInActiveWindow, strArr, new int[]{0});
                            try {
                                rootInActiveWindow.recycle();
                                break;
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable th) {
                            try {
                                rootInActiveWindow.recycle();
                                break;
                            } catch (Throwable unused2) {
                            }
                            throw th;
                        }
                    }
                    if (strArr[0] != null && strArr[1] != null) {
                        h60.f = false;
                        wt.a(this.g, "pairing box read: port and code");
                        PowerLinkPairingService.i(Integer.parseInt(strArr[0]), this.g, strArr[1]);
                        return;
                    }
                    if (strArr[1] == null || this.h[0] < 2) {
                        int[] iArr = this.h;
                        int i = iArr[0];
                        int i2 = i + 1;
                        iArr[0] = i2;
                        long[] jArr = h60.c;
                        if (i2 < jArr.length) {
                            h60.d.postDelayed(this, jArr[i2] - jArr[i]);
                            return;
                        } else {
                            h60.f = false;
                            PowerLinkPairingService.c(this.g);
                            return;
                        }
                    }
                    h60.f = false;
                    wt.a(this.g, "pairing box read: code only, port from the phone's announcement");
                    AccessibilityService accessibilityService = this.g;
                    String str = strArr[1];
                    boolean z = PowerLinkPairingService.m;
                    if (str == null) {
                        str = "";
                    }
                    PowerLinkPairingService.o = str;
                    PowerLinkPairingService.p = SystemClock.elapsedRealtime();
                    PowerLinkPairingService.c(accessibilityService);
                    return;
                } catch (Throwable unused3) {
                    h60.f = false;
                    return;
                }
            case 1:
                AccessibilityService accessibilityService2 = this.g;
                try {
                    AccessibilityNodeInfo rootInActiveWindow2 = accessibilityService2.getRootInActiveWindow();
                    int[] iArr2 = this.h;
                    if (rootInActiveWindow2 != null) {
                        try {
                            if (h60.a(rootInActiveWindow2) || iArr2[0] >= 4) {
                                String[] strArr2 = af0.i;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= 12) {
                                        zB = false;
                                    } else if (h60.b(rootInActiveWindow2, strArr2[i3])) {
                                        zB = true;
                                    } else {
                                        i3++;
                                    }
                                }
                                if (!zB) {
                                    zB = h60.b(rootInActiveWindow2, "ok");
                                }
                                if (zB) {
                                    wt.a(accessibilityService2, "answered 'Allow USB debugging?'");
                                    rootInActiveWindow2.recycle();
                                    return;
                                }
                            }
                            try {
                                rootInActiveWindow2.recycle();
                                break;
                            } catch (Throwable unused4) {
                            }
                        } catch (Throwable th2) {
                            try {
                                rootInActiveWindow2.recycle();
                                break;
                            } catch (Throwable unused5) {
                            }
                            throw th2;
                        }
                    }
                    int i4 = iArr2[0] + 1;
                    iArr2[0] = i4;
                    if (i4 < 8) {
                        h60.d.postDelayed(this, 350L);
                        return;
                    }
                    return;
                } catch (Throwable unused6) {
                    return;
                }
            default:
                AccessibilityService accessibilityService3 = this.g;
                try {
                    AccessibilityNodeInfo rootInActiveWindow3 = accessibilityService3.getRootInActiveWindow();
                    int[] iArr3 = this.h;
                    if (rootInActiveWindow3 != null) {
                        try {
                            if (h60.a(rootInActiveWindow3) || iArr3[0] >= 4) {
                                if (h60.b(rootInActiveWindow3, "allow")) {
                                    wt.a(accessibilityService3, "answered the network question");
                                    rootInActiveWindow3.recycle();
                                    return;
                                }
                            }
                            try {
                                rootInActiveWindow3.recycle();
                                break;
                            } catch (Throwable unused7) {
                            }
                        } catch (Throwable th3) {
                            try {
                                rootInActiveWindow3.recycle();
                                break;
                            } catch (Throwable unused8) {
                            }
                            throw th3;
                        }
                    }
                    int i5 = iArr3[0] + 1;
                    iArr3[0] = i5;
                    if (i5 < 6) {
                        h60.d.postDelayed(this, 400L);
                        return;
                    }
                    return;
                } catch (Throwable unused9) {
                    return;
                }
        }
    }
}
