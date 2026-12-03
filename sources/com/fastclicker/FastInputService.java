package com.fastclicker;

import android.content.Context;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.MotionEvent;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class FastInputService extends IFastInput.Stub {
    private static final int INJECT_ASYNC = 0;
    private static final int INJECT_WAIT_FOR_RESULT = 1;
    private volatile Method injectMethod;
    private volatile boolean injectUnavailable = false;
    private volatile Object inputManager;

    public FastInputService() {
    }

    private boolean ensureInputManager() {
        if (this.injectUnavailable) {
            return false;
        }
        if (this.inputManager != null && this.injectMethod != null) {
            return true;
        }
        try {
            Class<?> cls = Class.forName("android.hardware.input.InputManager");
            Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Method method = cls.getMethod("injectInputEvent", InputEvent.class, Integer.TYPE);
            this.inputManager = objInvoke;
            this.injectMethod = method;
            return (this.inputManager == null || this.injectMethod == null) ? false : true;
        } catch (Throwable unused) {
            this.injectUnavailable = true;
            return false;
        }
    }

    private boolean injectMotion(int i, int i2, int i3, long j, long j2) {
        return injectMotion(i, i2, i3, j, j2, 0);
    }

    private boolean shellInput(String... strArr) {
        Process processStart = null;
        try {
            processStart = new ProcessBuilder(strArr).redirectErrorStream(true).start();
            boolean z = processStart.waitFor() == 0;
            try {
                processStart.destroy();
            } catch (Throwable unused) {
            }
            return z;
        } catch (Throwable unused2) {
            if (processStart != null) {
                try {
                    processStart.destroy();
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
    }

    @Override // com.fastclicker.IFastInput
    public void destroy() {
        System.exit(0);
    }

    @Override // com.fastclicker.IFastInput
    public boolean ping() {
        return ensureInputManager();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
    
        if (injectMotion(1, r18, r19, r11, r11 + ((long) r10)) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r0 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
    
        return true;
     */
    @Override // com.fastclicker.IFastInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean swipe(int r16, int r17, int r18, int r19, int r20) {
        /*
            r15 = this;
            r8 = r16
            r9 = r17
            if (r8 <= 0) goto Lc
            if (r9 <= 0) goto Lc
            if (r18 <= 0) goto Lc
            if (r19 > 0) goto Lf
        Lc:
            r1 = r15
            goto L95
        Lf:
            r0 = 600(0x258, float:8.41E-43)
            r1 = r20
            int r0 = java.lang.Math.min(r1, r0)
            r1 = 20
            int r10 = java.lang.Math.max(r1, r0)
            long r11 = android.os.SystemClock.uptimeMillis()
            r1 = 0
            r0 = r15
            r2 = r16
            r3 = r17
            r4 = r11
            r6 = r11
            boolean r0 = r0.injectMotion(r1, r2, r3, r4, r6)
            r13 = 1
            if (r0 == 0) goto L70
            r14 = r13
        L31:
            r1 = 12
            if (r14 > r1) goto L5d
            if (r0 == 0) goto L5d
            float r0 = (float) r14
            float r1 = (float) r1
            float r0 = r0 / r1
            float r1 = (float) r8
            int r2 = r18 - r8
            float r2 = (float) r2
            float r2 = r2 * r0
            float r2 = r2 + r1
            int r2 = java.lang.Math.round(r2)
            float r1 = (float) r9
            int r3 = r19 - r9
            float r3 = (float) r3
            float r3 = r3 * r0
            float r3 = r3 + r1
            int r3 = java.lang.Math.round(r3)
            float r1 = (float) r10
            float r1 = r1 * r0
            long r0 = (long) r1
            long r6 = r11 + r0
            r1 = 2
            r0 = r15
            r4 = r11
            boolean r0 = r0.injectMotion(r1, r2, r3, r4, r6)
            int r14 = r14 + 1
            goto L31
        L5d:
            if (r0 == 0) goto L73
            r1 = 1
            long r2 = (long) r10
            long r6 = r11 + r2
            r0 = r15
            r2 = r18
            r3 = r19
            r4 = r11
            boolean r0 = r0.injectMotion(r1, r2, r3, r4, r6)
            if (r0 == 0) goto L73
            goto L72
        L70:
            if (r0 == 0) goto L73
        L72:
            return r13
        L73:
            java.lang.String r1 = "input"
            java.lang.String r2 = "swipe"
            java.lang.String r3 = java.lang.String.valueOf(r16)
            java.lang.String r4 = java.lang.String.valueOf(r17)
            java.lang.String r5 = java.lang.String.valueOf(r18)
            java.lang.String r6 = java.lang.String.valueOf(r19)
            java.lang.String r7 = java.lang.String.valueOf(r10)
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r3, r4, r5, r6, r7}
            r1 = r15
            boolean r0 = r15.shellInput(r0)
            return r0
        L95:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fastclicker.FastInputService.swipe(int, int, int, int, int):boolean");
    }

    @Override // com.fastclicker.IFastInput
    public boolean tap(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (injectMotion(0, i, i2, jUptimeMillis, jUptimeMillis) && injectMotion(1, i, i2, jUptimeMillis, SystemClock.uptimeMillis())) {
            return true;
        }
        return shellInput("input", "tap", String.valueOf(i), String.valueOf(i2));
    }

    @Override // com.fastclicker.IFastInput
    public boolean tapDirect(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        return injectMotion(0, i, i2, jUptimeMillis, jUptimeMillis, 1) && injectMotion(1, i, i2, jUptimeMillis, SystemClock.uptimeMillis(), 1);
    }

    public FastInputService(Context context) {
    }

    private boolean injectMotion(int i, int i2, int i3, long j, long j2, int i4) {
        MotionEvent motionEvent;
        MotionEvent motionEventObtain;
        if (!ensureInputManager()) {
            return false;
        }
        try {
            if (i4 == 1) {
                motionEventObtain = MotionEvent.obtain(j, j2, i, i2, i3, i == 1 ? 0.0f : 1.0f, 1.0f, 0, 1.0f, 1.0f, 0, 0);
            } else {
                motionEventObtain = MotionEvent.obtain(j, j2, i, i2, i3, 0);
            }
            try {
                motionEventObtain.setSource(4098);
                Object objInvoke = this.injectMethod.invoke(this.inputManager, motionEventObtain, Integer.valueOf(i4));
                boolean z = !(objInvoke instanceof Boolean) || ((Boolean) objInvoke).booleanValue();
                try {
                    motionEventObtain.recycle();
                } catch (Throwable unused) {
                }
                return z;
            } catch (Throwable unused2) {
                motionEvent = motionEventObtain;
                try {
                    this.injectUnavailable = true;
                    this.inputManager = null;
                    this.injectMethod = null;
                    return false;
                } finally {
                    if (motionEvent != null) {
                        try {
                            motionEvent.recycle();
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable unused4) {
            motionEvent = null;
        }
    }
}
