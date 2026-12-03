package x;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public final class qu extends va0 {
    public final pu A;
    public final ht z;

    public qu(ht htVar, wp0 wp0Var) {
        this.z = htVar;
        z1 z1Var = new z1(wp0Var, pu.d, 0);
        String canonicalName = pu.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.A = (pu) z1Var.f(pu.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
    }

    public final void p0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        yh0 yh0Var = this.A.c;
        if (yh0Var.h > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (yh0Var.h <= 0) {
                return;
            }
            th0.n(yh0Var.g[0]);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(yh0Var.f[0]);
            printWriter.print(": ");
            throw null;
        }
    }

    public final void q0() {
        yh0 yh0Var = this.A.c;
        if (yh0Var.h <= 0) {
            return;
        }
        th0.n(yh0Var.g[0]);
        throw null;
    }

    public final String toString() {
        String hexString;
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        ht htVar = this.z;
        if (htVar == null) {
            hexString = "null";
        } else {
            String simpleName = htVar.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = htVar.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(iLastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(htVar));
        }
        sb.append(hexString);
        sb.append("}}");
        return sb.toString();
    }
}
