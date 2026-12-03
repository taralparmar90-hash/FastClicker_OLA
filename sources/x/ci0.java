package x;

import android.util.Log;
import android.view.ViewGroup;
import com.fastclicker.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ci0 {
    public final ViewGroup a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public ci0(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public static ci0 f(ViewGroup viewGroup, an anVar) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof ci0) {
            return (ci0) tag;
        }
        anVar.getClass();
        gg ggVar = new gg(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, ggVar);
        return ggVar;
    }

    public final void a(int i, int i2, androidx.fragment.app.a aVar) {
        synchronized (this.b) {
            try {
                ea eaVar = new ea();
                bi0 bi0VarD = d(aVar.c);
                if (bi0VarD != null) {
                    bi0VarD.c(i, i2);
                    return;
                }
                bi0 bi0Var = new bi0(i, i2, aVar, eaVar);
                this.b.add(bi0Var);
                bi0Var.d.add(new ai0(this, bi0Var, 0));
                bi0Var.d.add(new ai0(this, bi0Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(ArrayList arrayList, boolean z);

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = lp0.a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList<bi0> arrayList = new ArrayList(this.c);
                    this.c.clear();
                    for (bi0 bi0Var : arrayList) {
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Objects.toString(bi0Var);
                        }
                        bi0Var.a();
                        if (!bi0Var.g) {
                            this.c.add(bi0Var);
                        }
                    }
                    h();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    Log.isLoggable("FragmentManager", 2);
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((bi0) it.next()).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                    Log.isLoggable("FragmentManager", 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final bi0 d(rm rmVar) {
        for (bi0 bi0Var : this.b) {
            if (bi0Var.c.equals(rmVar) && !bi0Var.f) {
                return bi0Var;
            }
        }
        return null;
    }

    public final void e() {
        Log.isLoggable("FragmentManager", 2);
        ViewGroup viewGroup = this.a;
        WeakHashMap weakHashMap = lp0.a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.b) {
            try {
                h();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((bi0) it.next()).d();
                }
                for (bi0 bi0Var : new ArrayList(this.c)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Container ");
                            sb.append(this.a);
                            sb.append(" is not attached to window. ");
                        }
                        Objects.toString(bi0Var);
                    }
                    bi0Var.a();
                }
                for (bi0 bi0Var2 : new ArrayList(this.b)) {
                    if (Log.isLoggable("FragmentManager", 2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(bi0Var2);
                    }
                    bi0Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.b) {
            try {
                h();
                this.e = false;
                for (int size = this.b.size() - 1; size >= 0; size--) {
                    bi0 bi0Var = (bi0) this.b.get(size);
                    int iC = th0.c(bi0Var.c.J);
                    if (bi0Var.a == 2 && iC != 2) {
                        pm pmVar = bi0Var.c.M;
                        this.e = false;
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        for (bi0 bi0Var : this.b) {
            if (bi0Var.b == 2) {
                bi0Var.c(th0.b(bi0Var.c.C().getVisibility()), 1);
            }
        }
    }
}
