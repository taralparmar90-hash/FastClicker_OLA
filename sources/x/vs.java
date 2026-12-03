package x;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.fastclicker.link.core.LinkWire;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class vs implements ey, sy, yx, b6, q20, fe, hj, da, y60 {
    public final /* synthetic */ int f;
    public final Object g;

    public vs(int i) {
        this.f = i;
        if (i == 9) {
            this.g = new ConcurrentHashMap();
            return;
        }
        if (i == 26) {
            this.g = new HashMap();
            return;
        }
        if (i == 28) {
            this.g = new AtomicInteger();
            return;
        }
        if (i == 14) {
            int i2 = Build.VERSION.SDK_INT;
            this.g = i2 >= 30 ? new es0() : i2 >= 29 ? new ds0() : new cs0();
        } else if (i != 15) {
            this.g = new ArrayDeque();
        } else {
            this.g = Build.VERSION.SDK_INT >= 26 ? new i0(this) : new h0(this);
        }
    }

    public static Object z(Object[] objArr, int i, li liVar) {
        int i2;
        boolean z;
        int i3 = (i & 1) == 0 ? 400 : 700;
        boolean z2 = (i & 2) != 0;
        Object obj = null;
        int i4 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int i5 = liVar.f;
            switch (i5) {
                case 0:
                    i2 = ((hm) obj2).c;
                    break;
                default:
                    i2 = ((em) obj2).b;
                    break;
            }
            int iAbs = Math.abs(i2 - i3) * 2;
            switch (i5) {
                case 0:
                    z = ((hm) obj2).d;
                    break;
                default:
                    z = ((em) obj2).c;
                    break;
            }
            int i6 = iAbs + (z == z2 ? 0 : 1);
            if (obj == null || i4 > i6) {
                obj = obj2;
                i4 = i6;
            }
        }
        return obj;
    }

    public hm A(int i, hm[] hmVarArr) {
        return (hm) z(hmVarArr, i, new li(0));
    }

    public g0 B(int i) {
        return null;
    }

    public final void C() {
        ((tm) this.g).C.L();
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    public final long E() {
        return ((long) ((ByteBuffer) this.g).getInt()) & 4294967295L;
    }

    public final void F(int i) {
        Object obj = this.g;
        ((ByteBuffer) obj).position(((ByteBuffer) obj).position() + i);
    }

    @Override // x.hj
    public final Object a() {
        return this;
    }

    @Override // x.sy
    public final void b(ay ayVar, boolean z) {
        if (ayVar instanceof yi0) {
            ayVar.k().c(false);
        }
        sy syVar = ((k1) this.g).j;
        if (syVar != null) {
            syVar.b(ayVar, z);
        }
    }

    @Override // x.fe
    public final ClipData c() {
        return ((ContentInfo) this.g).getClip();
    }

    @Override // x.ey
    public final void d(ay ayVar, fy fyVar) {
        ((ra) this.g).l.removeCallbacksAndMessages(null);
        int size = ((ra) this.g).n.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (ayVar == ((qa) ((ra) this.g).n.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        ((ra) this.g).l.postAtTime(new pa(this, i2 < ((ra) this.g).n.size() ? (qa) ((ra) this.g).n.get(i2) : null, fyVar, ayVar, 0), ayVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // x.q20
    public final ns0 e(View view, ns0 ns0Var) {
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.g;
        if (!Objects.equals(coordinatorLayout.s, ns0Var)) {
            coordinatorLayout.s = ns0Var;
            boolean z = ns0Var.d() > 0;
            coordinatorLayout.t = z;
            coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
            ls0 ls0Var = ns0Var.a;
            if (!ls0Var.m()) {
                int childCount = coordinatorLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = coordinatorLayout.getChildAt(i);
                    WeakHashMap weakHashMap = lp0.a;
                    if (childAt.getFitsSystemWindows() && ((oe) childAt.getLayoutParams()).a != null && ls0Var.m()) {
                        break;
                    }
                }
            }
            coordinatorLayout.requestLayout();
        }
        return ns0Var;
    }

    @Override // x.fe
    public final int f() {
        return ((ContentInfo) this.g).getFlags();
    }

    @Override // x.y60
    public final void g() {
    }

    @Override // x.fe
    public final ContentInfo h() {
        return (ContentInfo) this.g;
    }

    @Override // x.y60
    public final void i(int i, Object obj) {
        if (i == 6 || i == 7 || i == 8) {
        }
        ((ProfileInstallReceiver) this.g).setResultCode(i);
    }

    @Override // x.yx
    public final void j(ay ayVar) {
        yx yxVar = ((ActionMenuView) this.g).A;
        if (yxVar != null) {
            yxVar.j(ayVar);
        }
    }

    public void k(int i) {
    }

    public void l(int i) {
    }

    @Override // x.fe
    public final int m() {
        return ((ContentInfo) this.g).getSource();
    }

    @Override // x.yx
    public final boolean n(ay ayVar, MenuItem menuItem) {
        n1 n1Var = ((ActionMenuView) this.g).F;
        return n1Var != null && ((bl0) n1Var).f.L.y();
    }

    @Override // x.ey
    public final void o(ay ayVar, MenuItem menuItem) {
        ((ra) this.g).l.removeCallbacksAndMessages(ayVar);
    }

    @Override // x.da
    public final void p() {
        ((bi0) this.g).a();
    }

    public void q(int i, float f) {
    }

    @Override // x.hj
    public final boolean r(CharSequence charSequence, int i, int i2, sm0 sm0Var) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), (String) this.g)) {
            return true;
        }
        sm0Var.c = (sm0Var.c & 3) | 4;
        return false;
    }

    @Override // x.sy
    public final boolean s(ay ayVar) {
        Object obj = this.g;
        if (ayVar == ((k1) obj).h) {
            return false;
        }
        ((k1) obj).D = ((yi0) ayVar).A.a;
        sy syVar = ((k1) obj).j;
        if (syVar != null) {
            return syVar.s(ayVar);
        }
        return false;
    }

    public g0 t(int i) {
        return null;
    }

    public final String toString() {
        switch (this.f) {
            case LinkWire.IN_TAP_DIRECT /* 11 */:
                return "ContentInfoCompat{" + ((ContentInfo) this.g) + "}";
            default:
                return super.toString();
        }
    }

    public Typeface u(Context context, dm dmVar, Resources resources, int i) {
        long jLongValue;
        em emVar = (em) z(dmVar.a, i, new li(1));
        if (emVar == null) {
            return null;
        }
        int i2 = emVar.f;
        String str = emVar.a;
        Typeface typefaceY = mm0.a.y(context, resources, i2, str, i);
        if (typefaceY != null) {
            mm0.b.b(mm0.b(resources, i2, str, 0, i), typefaceY);
        }
        if (typefaceY == null) {
            jLongValue = 0;
        } else {
            try {
                Field declaredField = Typeface.class.getDeclaredField("native_instance");
                declaredField.setAccessible(true);
                jLongValue = ((Number) declaredField.get(typefaceY)).longValue();
            } catch (IllegalAccessException | NoSuchFieldException unused) {
                jLongValue = 0;
            }
        }
        if (jLongValue != 0) {
            ((ConcurrentHashMap) this.g).put(Long.valueOf(jLongValue), dmVar);
        }
        return typefaceY;
    }

    public Typeface v(Context context, hm[] hmVarArr, int i) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        if (hmVarArr.length < 1) {
            return null;
        }
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(A(i, hmVarArr).a);
            try {
                Typeface typefaceX = x(context, inputStreamOpenInputStream);
                eq.k(inputStreamOpenInputStream);
                return typefaceX;
            } catch (IOException unused) {
                eq.k(inputStreamOpenInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpenInputStream;
                eq.k(inputStream);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpenInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Typeface w(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface x(Context context, InputStream inputStream) {
        File fileU = eq.u(context);
        if (fileU == null) {
            return null;
        }
        try {
            if (eq.m(fileU, inputStream)) {
                return Typeface.createFromFile(fileU.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileU.delete();
        }
    }

    public Typeface y(Context context, Resources resources, int i, String str, int i2) {
        File fileU = eq.u(context);
        if (fileU == null) {
            return null;
        }
        try {
            if (eq.l(fileU, resources, i)) {
                return Typeface.createFromFile(fileU.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileU.delete();
        }
    }

    public /* synthetic */ vs(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public vs(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f = 16;
        this.g = Build.VERSION.SDK_INT >= 25 ? new cs(uri, clipDescription, uri2) : new z1(uri, clipDescription, uri2);
    }

    public vs(ContentInfo contentInfo) {
        this.f = 11;
        contentInfo.getClass();
        this.g = v8.g(contentInfo);
    }

    public vs(View view) {
        Object rh0Var;
        this.f = 13;
        if (Build.VERSION.SDK_INT >= 30) {
            sh0 sh0Var = new sh0(view);
            sh0Var.i = view;
            rh0Var = sh0Var;
        } else {
            rh0Var = new rh0(view);
        }
        this.g = rh0Var;
    }

    public vs(WindowInsetsController windowInsetsController) {
        this.f = 13;
        sh0 sh0Var = new sh0(null);
        sh0Var.j = windowInsetsController;
        this.g = sh0Var;
    }

    public vs(TextView textView) {
        this.f = 22;
        if (textView == null) {
            throw new NullPointerException("textView cannot be null");
        }
        this.g = new lj(textView);
    }

    public vs(ByteBuffer byteBuffer) {
        this.f = 21;
        this.g = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    public vs(va0 va0Var) {
        this.f = 8;
        this.g = va0Var;
    }
}
