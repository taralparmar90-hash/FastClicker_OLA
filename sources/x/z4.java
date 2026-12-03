package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.core.LinkWire;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class z4 implements jn0, h2, q20 {
    public final /* synthetic */ int f;
    public final Object g;
    public Object h;

    public z4(int i) {
        this.f = i;
        if (i != 12) {
            this.g = new ArrayList();
            this.h = new HashMap();
        }
    }

    @Override // x.jn0, x.ym0
    public final void a(Object obj) {
        ((AccessibilityNodeInfo) obj).recycle();
    }

    @Override // x.h2
    public final void b(String str, int i) {
        if (i > 0) {
            ((AtomicInteger) this.g).set(i);
            ((CountDownLatch) this.h).countDown();
        }
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo c() {
        return ((AccessibilityWindowInfo) this.g).getRoot();
    }

    public final void d(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.d(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    @Override // x.q20
    public final ns0 e(View view, ns0 ns0Var) {
        jq0 jq0Var = (jq0) this.g;
        t90 t90Var = (t90) this.h;
        t90 t90Var2 = new t90();
        t90Var2.a = t90Var.a;
        t90Var2.b = t90Var.b;
        t90Var2.c = t90Var.c;
        t90Var2.d = t90Var.d;
        return jq0Var.a(view, ns0Var, t90Var2);
    }

    @Override // x.jn0
    public final boolean f(Object obj) {
        return RideAutoAcceptService.h((RideAutoAcceptService) this.h, (AccessibilityNodeInfo) obj);
    }

    public final void g(boolean z) {
        jn jnVar = (jn) this.h;
        Context context = jnVar.t.A;
        rm rmVar = jnVar.v;
        if (rmVar != null) {
            rmVar.j().l.g(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    @Override // x.jn0
    public final AccessibilityNodeInfo h() {
        ((AccessibilityWindowInfo) this.g).getId();
        return Build.VERSION.SDK_INT >= 33 ? ((AccessibilityWindowInfo) this.g).getRoot(0) : ((AccessibilityWindowInfo) this.g).getRoot();
    }

    public final void i(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.i(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void j(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.j(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void k(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.k(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void l(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.l(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void m(boolean z) {
        jn jnVar = (jn) this.h;
        Context context = jnVar.t.A;
        rm rmVar = jnVar.v;
        if (rmVar != null) {
            rmVar.j().l.m(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void n(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.n(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void o(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.o(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void p(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.p(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void q(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.q(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void r(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.r(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void s(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.s(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final void t(boolean z) {
        rm rmVar = ((jn) this.h).v;
        if (rmVar != null) {
            rmVar.j().l.t(true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.g).iterator();
        if (it.hasNext()) {
            th0.n(it.next());
            throw null;
        }
    }

    public final String toString() {
        switch (this.f) {
            case LinkWire.F_ERROR /* 4 */:
                return "Bounds{lower=" + ((fs) this.g) + " upper=" + ((fs) this.h) + "}";
            default:
                return super.toString();
        }
    }

    public final void u(int[] iArr, int i) {
        mp mpVar;
        mp mpVar2;
        mp mpVar3;
        if (i == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        int i2 = 0;
        int i3 = 1;
        if (i >= ((List) this.h).size()) {
            List list = (List) this.h;
            mp mpVar4 = (mp) list.get(list.size() - 1);
            int size = ((List) this.h).size();
            while (size <= i) {
                lp lpVar = (lp) this.g;
                int[] iArr2 = {i3, lpVar.a[(size - 1) + lpVar.f]};
                if (iArr2[i2] == 0) {
                    int i4 = i3;
                    while (i4 < 2 && iArr2[i4] == 0) {
                        i4++;
                    }
                    if (i4 == 2) {
                        iArr2 = new int[]{i2};
                    } else {
                        int i5 = 2 - i4;
                        int[] iArr3 = new int[i5];
                        System.arraycopy(iArr2, i4, iArr3, i2, i5);
                        iArr2 = iArr3;
                    }
                }
                mpVar4.getClass();
                lp lpVar2 = mpVar4.a;
                if (!lpVar2.equals(lpVar)) {
                    throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                }
                if (mpVar4.c() || iArr2[i2] == 0) {
                    mpVar4 = lpVar2.c;
                } else {
                    int[] iArr4 = mpVar4.b;
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i3];
                    int i6 = i2;
                    while (i6 < length2) {
                        int i7 = iArr4[i6];
                        for (int i8 = i2; i8 < length3; i8++) {
                            int i9 = i6 + i8;
                            iArr5[i9] = iArr5[i9] ^ lpVar2.a(i7, iArr2[i8]);
                        }
                        i6++;
                        i2 = 0;
                    }
                    mpVar4 = new mp(lpVar2, iArr5);
                }
                ((List) this.h).add(mpVar4);
                size++;
                i2 = 0;
                i3 = 1;
            }
        }
        mp mpVar5 = (mp) ((List) this.h).get(i);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        lp lpVar3 = (lp) this.g;
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr6[0] == 0) {
            int i10 = 1;
            while (i10 < length && iArr6[i10] == 0) {
                i10++;
            }
            if (i10 == length) {
                iArr6 = new int[]{0};
            } else {
                int i11 = length - i10;
                int[] iArr7 = new int[i11];
                System.arraycopy(iArr6, i10, iArr7, 0, i11);
                iArr6 = iArr7;
            }
        }
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i];
        for (int i12 = 0; i12 < length4; i12++) {
            iArr8[i12] = lpVar3.a(iArr6[i12], 1);
        }
        mp mpVar6 = new mp(lpVar3, iArr8);
        if (!lpVar3.equals(mpVar5.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (mpVar5.c()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        int iB = mpVar5.b();
        int[] iArr9 = mpVar5.b;
        int i13 = iArr9[(iArr9.length - 1) - iB];
        if (i13 == 0) {
            throw new ArithmeticException();
        }
        int i14 = lpVar3.a[(lpVar3.d - lpVar3.b[i13]) - 1];
        mp mpVar7 = lpVar3.c;
        mp mpVarA = mpVar7;
        while (mpVar6.b() >= mpVar5.b() && !mpVar6.c()) {
            int iB2 = mpVar6.b() - mpVar5.b();
            int iB3 = mpVar6.b();
            int[] iArr10 = mpVar6.b;
            int iA = lpVar3.a(iArr10[(iArr10.length - 1) - iB3], i14);
            if (iB2 < 0) {
                throw new IllegalArgumentException();
            }
            lp lpVar4 = mpVar5.a;
            if (iA == 0) {
                mpVar2 = lpVar4.c;
                mpVar = mpVar5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + iB2];
                int i15 = 0;
                while (true) {
                    mpVar = mpVar5;
                    if (i15 >= length5) {
                        break;
                    }
                    iArr11[i15] = lpVar4.a(iArr9[i15], iA);
                    i15++;
                    mpVar5 = mpVar;
                }
                mpVar2 = new mp(lpVar4, iArr11);
            }
            if (iB2 < 0) {
                throw new IllegalArgumentException();
            }
            if (iA == 0) {
                mpVar3 = mpVar7;
            } else {
                int[] iArr12 = new int[iB2 + 1];
                iArr12[0] = iA;
                mpVar3 = new mp(lpVar3, iArr12);
            }
            mpVarA = mpVarA.a(mpVar3);
            mpVar6 = mpVar6.a(mpVar2);
            mpVar5 = mpVar;
        }
        int[] iArr13 = new mp[]{mpVarA, mpVar6}[1].b;
        int length6 = i - iArr13.length;
        for (int i16 = 0; i16 < length6; i16++) {
            iArr[length + i16] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    public final KeyListener v(KeyListener keyListener) {
        return (keyListener instanceof NumberKeyListener) ^ true ? ((li) ((zi) this.h).d).k(keyListener) : keyListener;
    }

    public final void w(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.g).getContext().obtainStyledAttributes(attributeSet, n70.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((li) ((zi) this.h).d).w(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final InputConnection x(InputConnection inputConnection, EditorInfo editorInfo) {
        zi ziVar = (zi) this.h;
        if (inputConnection != null) {
            return ((li) ziVar.d).r(inputConnection, editorInfo);
        }
        ziVar.getClass();
        return null;
    }

    public final void y(am amVar) {
        int i = amVar.b;
        if (i != 0) {
            ((Executor) this.h).execute(new q1(this, (vs) this.g, i, 1));
        } else {
            vs vsVar = (vs) this.g;
            ((Executor) this.h).execute(new z9(this, vsVar, amVar.a, 0));
        }
    }

    public z4(int i, int i2) {
        this.f = 2;
        this.g = new int[]{i, i2};
        this.h = new float[]{0.0f, 1.0f};
    }

    public z4(int i, int i2, int i3) {
        this.f = 2;
        this.g = new int[]{i, i2, i3};
        this.h = new float[]{0.0f, 0.5f, 1.0f};
    }

    public z4(EditText editText) {
        this.f = 0;
        this.g = editText;
        this.h = new zi(editText);
    }

    public z4(TextView textView) {
        this.f = 1;
        textView.getClass();
        this.g = textView;
    }

    public /* synthetic */ z4(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    public /* synthetic */ z4(Object obj, Object obj2) {
        this.f = 7;
        this.h = obj;
        this.g = obj2;
    }

    public z4(ArrayList arrayList, ArrayList arrayList2) {
        this.f = 2;
        int size = arrayList.size();
        this.g = new int[size];
        this.h = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.g)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.h)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public z4(jn jnVar) {
        this.f = 5;
        this.g = new CopyOnWriteArrayList();
        this.h = jnVar;
    }

    public z4(lp lpVar) {
        this.f = 13;
        this.g = lpVar;
        ArrayList arrayList = new ArrayList();
        this.h = arrayList;
        arrayList.add(new mp(lpVar, new int[]{1}));
    }

    public z4(ts tsVar, ts tsVar2) {
        this.f = 10;
        tsVar.getClass();
        tsVar2.getClass();
        if (0.0f > 0.0f) {
            throw new IllegalArgumentException();
        }
        this.g = tsVar;
        this.h = tsVar2;
    }
}
