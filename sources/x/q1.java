package x;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.view.View;
import com.fastclicker.link.core.LinkWire;
import com.fastclicker.link.daemon.LinkDaemon;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q1 implements Runnable {
    public final /* synthetic */ int f;
    public final int g;
    public final Object h;
    public final Object i;

    public /* synthetic */ q1(int i, Object obj, DataOutputStream dataOutputStream) {
        this.f = 3;
        this.h = obj;
        this.i = dataOutputStream;
        this.g = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        int i2 = 0;
        Object obj = this.i;
        int i3 = this.g;
        Object obj2 = this.h;
        switch (i) {
            case 0:
                String[] strArr = (String[]) obj2;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) obj;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                while (i2 < length) {
                    iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
                    i2++;
                }
                ((r1) activity).onRequestPermissionsResult(i3, strArr, iArr);
                break;
            case 1:
                va0 va0Var = (va0) ((vs) obj2).g;
                if (va0Var != null) {
                    va0Var.Z(i3);
                }
                break;
            case 2:
                List list = (List) obj2;
                int size = list.size();
                if (i3 == 1) {
                    while (i2 < size) {
                        ((si) list.get(i2)).b();
                        i2++;
                    }
                } else {
                    while (i2 < size) {
                        ((si) list.get(i2)).a();
                        i2++;
                    }
                }
                break;
            case LinkWire.F_EXIT /* 3 */:
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        int i4 = ((InputStream) obj2).read(bArr);
                        if (i4 != -1) {
                            LinkDaemon.b((DataOutputStream) obj, i3, bArr, i4);
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                ((BottomSheetBehavior) obj).E((View) obj2, i3, false);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q1(int i, ArrayList arrayList) {
        this(arrayList, i, (Throwable) null);
        this.f = 2;
    }

    public /* synthetic */ q1(Object obj, Object obj2, int i, int i2) {
        this.f = i2;
        this.i = obj;
        this.h = obj2;
        this.g = i;
    }

    public q1(List list, int i, Throwable th) {
        this.f = 2;
        if (list == null) {
            throw new NullPointerException("initCallbacks cannot be null");
        }
        this.h = new ArrayList(list);
        this.g = i;
        this.i = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q1(si siVar, int i) {
        this.f = 2;
        si[] siVarArr = new si[1];
        if (siVar != null) {
            siVarArr[0] = siVar;
            this(Arrays.asList(siVarArr), i, (Throwable) null);
            return;
        }
        throw new NullPointerException("initCallback cannot be null");
    }
}
