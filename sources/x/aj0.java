package x;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class aj0 implements o1 {
    public static aj0 e;
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public aj0(int i) {
        if (i == 2) {
            this.a = new d40(10, 1);
            this.d = new kh0();
            this.c = new ArrayList();
            this.b = new HashSet();
            return;
        }
        if (i == 9) {
            this.a = new Object();
            this.b = new Handler(Looper.getMainLooper(), new nh0(this));
            return;
        }
        if (i == 4) {
            this.c = new ArrayList();
            this.a = new HashMap();
            this.b = new HashMap();
        } else {
            if (i != 5) {
                this.a = new d40(256, 0);
                this.b = new d40(256, 0);
                this.c = new d40(256, 0);
                this.d = new uh0[32];
                return;
            }
            this.a = new e7();
            this.b = new SparseArray();
            this.c = new wu();
            this.d = new e7();
        }
    }

    @Override // x.o1
    public final boolean a(p1 p1Var, ay ayVar) {
        return ((ActionMode.Callback) this.a).onPrepareActionMode(i(p1Var), m(ayVar));
    }

    @Override // x.o1
    public final void b(p1 p1Var) {
        ((ActionMode.Callback) this.a).onDestroyActionMode(i(p1Var));
    }

    @Override // x.o1
    public final boolean c(p1 p1Var, ay ayVar) {
        return ((ActionMode.Callback) this.a).onCreateActionMode(i(p1Var), m(ayVar));
    }

    @Override // x.o1
    public final boolean d(p1 p1Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(i(p1Var), new ky((Context) this.b, (gj0) menuItem));
    }

    public final void e(rm rmVar) {
        if (((ArrayList) this.c).contains(rmVar)) {
            throw new IllegalStateException("Fragment already added: " + rmVar);
        }
        synchronized (((ArrayList) this.c)) {
            ((ArrayList) this.c).add(rmVar);
        }
        rmVar.p = true;
    }

    public final void f(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((kh0) this.d).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                f(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public final rm g(String str) {
        androidx.fragment.app.a aVar = (androidx.fragment.app.a) ((HashMap) this.a).get(str);
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    public final rm h(String str) {
        for (androidx.fragment.app.a aVar : ((HashMap) this.a).values()) {
            if (aVar != null) {
                rm rmVarH = aVar.c;
                if (!str.equals(rmVarH.j)) {
                    rmVarH = rmVarH.y.c.h(str);
                }
                if (rmVarH != null) {
                    return rmVarH;
                }
            }
        }
        return null;
    }

    public final bj0 i(p1 p1Var) {
        int size = ((ArrayList) this.c).size();
        for (int i = 0; i < size; i++) {
            bj0 bj0Var = (bj0) ((ArrayList) this.c).get(i);
            if (bj0Var != null && bj0Var.b == p1Var) {
                return bj0Var;
            }
        }
        bj0 bj0Var2 = new bj0((Context) this.b, p1Var);
        ((ArrayList) this.c).add(bj0Var2);
        return bj0Var2;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (androidx.fragment.app.a aVar : ((HashMap) this.a).values()) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (androidx.fragment.app.a aVar : ((HashMap) this.a).values()) {
            arrayList.add(aVar != null ? aVar.c : null);
        }
        return arrayList;
    }

    public final List l() {
        ArrayList arrayList;
        if (((ArrayList) this.c).isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (((ArrayList) this.c)) {
            arrayList = new ArrayList((ArrayList) this.c);
        }
        return arrayList;
    }

    public final Menu m(ay ayVar) {
        Menu menu = (Menu) ((kh0) this.d).get(ayVar);
        if (menu != null) {
            return menu;
        }
        wy wyVar = new wy((Context) this.b, ayVar);
        ((kh0) this.d).put(ayVar, wyVar);
        return wyVar;
    }

    public final void n(androidx.fragment.app.a aVar) {
        rm rmVar = aVar.c;
        if (((HashMap) this.a).get(rmVar.j) != null) {
            return;
        }
        ((HashMap) this.a).put(rmVar.j, aVar);
        if (Log.isLoggable("FragmentManager", 2)) {
            rmVar.toString();
        }
    }

    public final void o(androidx.fragment.app.a aVar) {
        rm rmVar = aVar.c;
        if (rmVar.F) {
            ((ln) this.d).c(rmVar);
        }
        if (((androidx.fragment.app.a) ((HashMap) this.a).put(rmVar.j, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            rmVar.toString();
        }
    }

    public final Object p(List list) {
        Object obj = this.b;
        if (((List) obj) == null) {
            Object objApply = ((Function) this.a).apply(list);
            this.c = objApply;
            this.b = list;
            return objApply;
        }
        if (((List) obj).equals(list)) {
            return this.c;
        }
        if (((Map) this.d) == null) {
            this.d = new HashMap();
        }
        if (((Map) this.d).containsKey(list)) {
            return ((Map) this.d).get(list);
        }
        Object objApply2 = ((Function) this.a).apply(list);
        ((Map) this.d).put(list, objApply2);
        return objApply2;
    }

    public final void q(rm rmVar) {
        synchronized (((ArrayList) this.c)) {
            ((ArrayList) this.c).remove(rmVar);
        }
        rmVar.p = false;
    }

    public final nn r(String str, nn nnVar) {
        return (nn) (nnVar != null ? ((HashMap) this.b).put(str, nnVar) : ((HashMap) this.b).remove(str));
    }

    public aj0(Typeface typeface, zy zyVar) {
        int i;
        int i2;
        this.d = typeface;
        this.a = zyVar;
        this.c = new az(1024);
        zy zyVar2 = (zy) this.a;
        int iA = zyVar2.a(6);
        if (iA != 0) {
            int i3 = iA + zyVar2.a;
            i = ((ByteBuffer) zyVar2.d).getInt(((ByteBuffer) zyVar2.d).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.b = new char[i * 2];
        zy zyVar3 = (zy) this.a;
        int iA2 = zyVar3.a(6);
        if (iA2 != 0) {
            int i4 = iA2 + zyVar3.a;
            i2 = ((ByteBuffer) zyVar3.d).getInt(((ByteBuffer) zyVar3.d).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            sm0 sm0Var = new sm0(this, i5);
            yy yyVarC = sm0Var.c();
            int iA3 = yyVarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) yyVarC.d).getInt(iA3 + yyVarC.a) : 0, (char[]) this.b, i5 * 2);
            eq.f("invalid metadata codepoint length", sm0Var.b() > 0);
            ((az) this.c).a(sm0Var, 0, sm0Var.b() - 1);
        }
    }

    public aj0(yb0 yb0Var) {
        this.a = yb0Var;
    }
}
