package x;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.KeyListener;
import android.text.method.TransformationMethod;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.fastclicker.link.core.LinkWire;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public class li implements sy, y60 {
    public static li g;
    public final /* synthetic */ int f;

    public /* synthetic */ li() {
        this.f = 14;
    }

    public static final String a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z2 = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i10][i11];
                    byte[] bArr4 = wn0.a;
                    int i13 = b & 255;
                    z = z2;
                    i3 = i13;
                }
                byte b2 = bArr[i7 + i12];
                byte[] bArr5 = wn0.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i12++;
                i11++;
                if (i12 == i9) {
                    break;
                }
                if (bArr2[i10].length != i11) {
                    z2 = z;
                } else {
                    if (i10 == bArr2.length - 1) {
                        break;
                    }
                    i10++;
                    i11 = -1;
                    z2 = true;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i14 = i9 - i12;
                    int length2 = bArr2[i10].length - i11;
                    int length3 = bArr2.length;
                    for (int i15 = i10 + 1; i15 < length3; i15++) {
                        length2 += bArr2[i15].length;
                    }
                    if (length2 >= i14) {
                        if (length2 <= i14) {
                            Charset charset = StandardCharsets.UTF_8;
                            yn0.l(charset, "UTF_8");
                            return new String(bArr, i7, i9, charset);
                        }
                    }
                }
                i5 = i2 + 1;
            }
            length = i6;
        }
        return null;
    }

    public static m7 c() throws InterruptedException {
        m7 m7Var = m7.l;
        yn0.j(m7Var);
        m7 m7Var2 = m7Var.f;
        long jNanoTime = System.nanoTime();
        if (m7Var2 == null) {
            m7.i.await(m7.j, TimeUnit.MILLISECONDS);
            m7 m7Var3 = m7.l;
            yn0.j(m7Var3);
            if (m7Var3.f != null || System.nanoTime() - jNanoTime < m7.k) {
                return null;
            }
            return m7.l;
        }
        long j = m7Var2.g - jNanoTime;
        if (j > 0) {
            m7.i.await(j, TimeUnit.NANOSECONDS);
            return null;
        }
        m7 m7Var4 = m7.l;
        yn0.j(m7Var4);
        m7Var4.f = m7Var2.f;
        m7Var2.f = null;
        return m7Var2;
    }

    public static void d(long j, k9 k9Var, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        k9 k9Var2;
        int i6;
        int i7 = i;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((p9) arrayList.get(i8)).c() < i7) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        }
        p9 p9Var = (p9) arrayList.get(i2);
        p9 p9Var2 = (p9) arrayList.get(i3 - 1);
        int i9 = -1;
        if (i7 == p9Var.c()) {
            int iIntValue = ((Number) arrayList2.get(i2)).intValue();
            int i10 = i2 + 1;
            p9 p9Var3 = (p9) arrayList.get(i10);
            i4 = i10;
            i5 = iIntValue;
            p9Var = p9Var3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (p9Var.f(i7) != p9Var2.f(i7)) {
            int i11 = 1;
            for (int i12 = i4 + 1; i12 < i3; i12++) {
                if (((p9) arrayList.get(i12 - 1)).f(i7) != ((p9) arrayList.get(i12)).f(i7)) {
                    i11++;
                }
            }
            long j2 = 4;
            long j3 = (k9Var.g / j2) + j + ((long) 2) + ((long) (i11 * 2));
            k9Var.P(i11);
            k9Var.P(i5);
            for (int i13 = i4; i13 < i3; i13++) {
                byte bF = ((p9) arrayList.get(i13)).f(i7);
                if (i13 == i4 || bF != ((p9) arrayList.get(i13 - 1)).f(i7)) {
                    k9Var.P(bF & 255);
                }
            }
            k9 k9Var3 = new k9();
            int i14 = i4;
            while (i14 < i3) {
                byte bF2 = ((p9) arrayList.get(i14)).f(i7);
                int i15 = i14 + 1;
                int i16 = i15;
                while (true) {
                    if (i16 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bF2 != ((p9) arrayList.get(i16)).f(i7)) {
                            i6 = i16;
                            break;
                        }
                        i16++;
                    }
                }
                if (i15 == i6 && i7 + 1 == ((p9) arrayList.get(i14)).c()) {
                    k9Var.P(((Number) arrayList2.get(i14)).intValue());
                } else {
                    k9Var.P(((int) ((k9Var3.g / j2) + j3)) * i9);
                    d(j3, k9Var3, i7 + 1, arrayList, i14, i6, arrayList2);
                }
                k9Var3 = k9Var3;
                i14 = i6;
                i9 = -1;
            }
            k9Var2 = k9Var3;
        } else {
            int iMin = Math.min(p9Var.c(), p9Var2.c());
            int i17 = 0;
            for (int i18 = i7; i18 < iMin && p9Var.f(i18) == p9Var2.f(i18); i18++) {
                i17++;
            }
            long j4 = 4;
            long j5 = (k9Var.g / j4) + j + ((long) 2) + ((long) i17) + 1;
            k9Var.P(-i17);
            k9Var.P(i5);
            int i19 = i17 + i7;
            while (i7 < i19) {
                k9Var.P(p9Var.f(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i19 != ((p9) arrayList.get(i4)).c()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                k9Var.P(((Number) arrayList2.get(i4)).intValue());
                return;
            } else {
                k9Var2 = new k9();
                k9Var.P(((int) ((k9Var2.g / j4) + j5)) * (-1));
                d(j5, k9Var2, i19, arrayList, i4, i3, arrayList2);
            }
        }
        k9Var.M(k9Var2);
    }

    public static p9 e(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (va0.i(str.charAt(i2 + 1)) + (va0.i(str.charAt(i2)) << 4));
        }
        return new p9(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(Activity activity, bt btVar) {
        yn0.m(activity, "activity");
        yn0.m(btVar, "event");
        if (activity instanceof ht) {
            androidx.lifecycle.a aVarH = ((ht) activity).h();
            if (aVarH instanceof androidx.lifecycle.a) {
                aVarH.c0(btVar);
            }
        }
    }

    public static p9 h(String str) {
        yn0.m(str, "<this>");
        byte[] bytes = str.getBytes(ab.a);
        yn0.l(bytes, "this as java.lang.String).getBytes(charset)");
        p9 p9Var = new p9(bytes);
        p9Var.h = str;
        return p9Var;
    }

    public static boolean m(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int iMin;
        Object obj = ui.j;
        if (editable == null || inputConnection == null || i < 0 || i2 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int iMax = Math.max(i, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                loop0: while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (iMax == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart < 0) {
                            if (!z2) {
                                selectionStart = 0;
                                break loop0;
                            }
                            break;
                        }
                        char cCharAt = editable.charAt(selectionStart);
                        if (z2) {
                            if (Character.isHighSurrogate(cCharAt)) {
                                iMax--;
                            }
                        } else if (!Character.isSurrogate(cCharAt)) {
                            iMax--;
                        } else if (!Character.isHighSurrogate(cCharAt)) {
                            z2 = true;
                        }
                        selectionStart = -1;
                        break;
                    }
                }
            }
            selectionStart = -1;
            break;
            int iMax2 = Math.max(i2, 0);
            iMin = editable.length();
            if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                loop2: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (iMax2 != 0) {
                            if (selectionEnd >= iMin) {
                                if (!z3) {
                                    break loop2;
                                }
                                break loop2;
                            }
                            char cCharAt2 = editable.charAt(selectionEnd);
                            if (z3) {
                                if (Character.isLowSurrogate(cCharAt2)) {
                                    iMax2--;
                                    selectionEnd++;
                                }
                            } else if (!Character.isSurrogate(cCharAt2)) {
                                iMax2--;
                                selectionEnd++;
                            } else if (!Character.isLowSurrogate(cCharAt2)) {
                                selectionEnd++;
                                z3 = true;
                            }
                            iMin = -1;
                            break loop2;
                        }
                        iMin = selectionEnd;
                        break loop2;
                    }
                }
            }
            iMin = -1;
            break loop2;
            if (selectionStart == -1 || iMin == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i, 0);
            iMin = Math.min(selectionEnd + i2, editable.length());
        }
        tm0[] tm0VarArr = (tm0[]) editable.getSpans(selectionStart, iMin, tm0.class);
        if (tm0VarArr == null || tm0VarArr.length <= 0) {
            return false;
        }
        for (tm0 tm0Var : tm0VarArr) {
            int spanStart = editable.getSpanStart(tm0Var);
            int spanEnd = editable.getSpanEnd(tm0Var);
            selectionStart = Math.min(spanStart, selectionStart);
            iMin = Math.max(spanEnd, iMin);
        }
        int iMax3 = Math.max(selectionStart, 0);
        int iMin2 = Math.min(iMin, editable.length());
        inputConnection.beginBatchEdit();
        editable.delete(iMax3, iMin2);
        inputConnection.endBatchEdit();
        return true;
    }

    public static void n(Activity activity) {
        yn0.m(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            ya0.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new ya0());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new za0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public static p9 q(byte[] bArr) {
        p9 p9Var = p9.i;
        int length = bArr.length;
        o6.g(bArr.length, 0, length);
        oo0.v(length, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, length);
        yn0.l(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return new p9(bArrCopyOfRange);
    }

    @Override // x.sy
    public void b(ay ayVar, boolean z) {
    }

    @Override // x.y60
    public void g() {
    }

    @Override // x.y60
    public void i(int i, Object obj) {
        switch (this.f) {
            case 25:
                break;
            default:
                if (i == 6 || i == 7 || i == 8) {
                }
                break;
        }
    }

    public InputFilter[] j(InputFilter[] inputFilterArr) {
        return inputFilterArr;
    }

    public KeyListener k(KeyListener keyListener) {
        return keyListener;
    }

    public Signature[] l(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean o() {
        return false;
    }

    public boolean p(Spannable spannable) {
        return false;
    }

    public InputConnection r(InputConnection inputConnection, EditorInfo editorInfo) {
        return inputConnection;
    }

    @Override // x.sy
    public boolean s(ay ayVar) {
        return false;
    }

    public void t(boolean z) {
    }

    public void u(boolean z) {
    }

    public void v(boolean z) {
    }

    public void w(boolean z) {
    }

    public void x() {
    }

    public void y() {
    }

    public TransformationMethod z(TransformationMethod transformationMethod) {
        return transformationMethod;
    }

    public /* synthetic */ li(int i) {
        this.f = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li(int i, int i2) {
        this(0);
        this.f = i;
        switch (i) {
            case 1:
                this(1);
                break;
            case 2:
                this(2);
                break;
            case LinkWire.F_EXIT /* 3 */:
                this(3);
                break;
            case LinkWire.F_ERROR /* 4 */:
                this(4);
                break;
            case LinkWire.F_STDIN_CLOSE /* 5 */:
                this(5);
                break;
            case LinkWire.F_DESTROY /* 6 */:
                this(6);
                break;
            case 7:
                this(7);
                break;
            case 8:
                this(8);
                break;
            case 9:
                this(9);
                break;
            case LinkWire.IN_TAP /* 10 */:
                this(10);
                break;
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                this(11);
                break;
            case LinkWire.IN_SWIPE /* 12 */:
                this(12);
                break;
            case LinkWire.IN_PING /* 13 */:
                this(13);
                break;
            case 14:
                this(14);
                break;
            case 15:
                this(15);
                break;
            case 16:
                this(16);
                break;
            default:
                break;
        }
    }
}
