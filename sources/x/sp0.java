package x;

import android.view.View;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class sp0 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public sp0(int i) {
        this.a = i;
        if (i != 1) {
            this.b = new kh0();
            this.c = new wu();
        }
    }

    public final void a(ma0 ma0Var) {
        rp0 rp0VarA = (rp0) ((kh0) this.b).get(ma0Var);
        if (rp0VarA == null) {
            rp0VarA = rp0.a();
            ((kh0) this.b).put(ma0Var, rp0VarA);
        }
        rp0VarA.a |= 1;
    }

    public final void b(ma0 ma0Var, t90 t90Var) {
        rp0 rp0VarA = (rp0) ((kh0) this.b).get(ma0Var);
        if (rp0VarA == null) {
            rp0VarA = rp0.a();
            ((kh0) this.b).put(ma0Var, rp0VarA);
        }
        rp0VarA.c = t90Var;
        rp0VarA.a |= 8;
    }

    public final void c(ma0 ma0Var, t90 t90Var) {
        rp0 rp0VarA = (rp0) ((kh0) this.b).get(ma0Var);
        if (rp0VarA == null) {
            rp0VarA = rp0.a();
            ((kh0) this.b).put(ma0Var, rp0VarA);
        }
        rp0VarA.b = t90Var;
        rp0VarA.a |= 4;
    }

    public final void d() {
        switch (this.a) {
            case 0:
                ((kh0) this.b).clear();
                ((wu) this.c).a();
                break;
            default:
                int[] iArr = (int[]) this.b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.c = null;
                break;
        }
    }

    public final void e(int i) {
        Object obj = this.b;
        if (((int[]) obj) == null) {
            int[] iArr = new int[Math.max(i, 10) + 1];
            this.b = iArr;
            Arrays.fill(iArr, -1);
        } else if (i >= ((int[]) obj).length) {
            int[] iArr2 = (int[]) obj;
            int length = ((int[]) obj).length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.b = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            Object obj2 = this.b;
            Arrays.fill((int[]) obj2, iArr2.length, ((int[]) obj2).length, -1);
        }
    }

    public final View f(int i, int i2, int i3, int i4) {
        int iE;
        int i5;
        int iF;
        View viewU;
        f60 f60Var = (f60) ((vo0) this.b);
        int i6 = f60Var.f;
        Object obj = f60Var.g;
        switch (i6) {
            case 0:
                iE = ((x90) obj).E();
                break;
            default:
                iE = ((x90) obj).G();
                break;
        }
        f60 f60Var2 = (f60) ((vo0) this.b);
        int i7 = f60Var2.f;
        Object obj2 = f60Var2.g;
        switch (i7) {
            case 0:
                x90 x90Var = (x90) obj2;
                i5 = x90Var.n;
                iF = x90Var.F();
                break;
            default:
                x90 x90Var2 = (x90) obj2;
                i5 = x90Var2.o;
                iF = x90Var2.D();
                break;
        }
        int i8 = i5 - iF;
        int i9 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            f60 f60Var3 = (f60) ((vo0) this.b);
            int i10 = f60Var3.f;
            Object obj3 = f60Var3.g;
            switch (i10) {
                case 0:
                    viewU = ((x90) obj3).u(i);
                    break;
                default:
                    viewU = ((x90) obj3).u(i);
                    break;
            }
            int iD = ((f60) ((vo0) this.b)).d(viewU);
            int iC = ((f60) ((vo0) this.b)).c(viewU);
            Object obj4 = this.c;
            uo0 uo0Var = (uo0) obj4;
            uo0Var.b = iE;
            uo0Var.c = i8;
            uo0Var.d = iD;
            uo0Var.e = iC;
            if (i3 != 0) {
                ((uo0) obj4).a = i3;
                if (((uo0) obj4).a()) {
                    return viewU;
                }
            }
            if (i4 != 0) {
                Object obj5 = this.c;
                ((uo0) obj5).a = i4;
                if (((uo0) obj5).a()) {
                    view = viewU;
                }
            }
            i += i9;
        }
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    public final int g(int i) {
        int i2;
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return -1;
        }
        Object obj = this.c;
        if (((List) obj) == null) {
            i2 = -1;
        } else {
            List list = (List) obj;
            fi0 fi0Var = null;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    fi0 fi0Var2 = (fi0) ((List) this.c).get(size);
                    if (fi0Var2.f == i) {
                        fi0Var = fi0Var2;
                        break;
                    }
                }
            }
            if (fi0Var != null) {
                ((List) this.c).remove(fi0Var);
            }
            int size2 = ((List) this.c).size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    i3 = -1;
                    break;
                }
                if (((fi0) ((List) this.c).get(i3)).f >= i) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                fi0 fi0Var3 = (fi0) ((List) this.c).get(i3);
                ((List) this.c).remove(i3);
                i2 = fi0Var3.f;
            } else {
                i2 = -1;
            }
        }
        if (i2 == -1) {
            int[] iArr2 = (int[]) this.b;
            Arrays.fill(iArr2, i, iArr2.length, -1);
            return ((int[]) this.b).length;
        }
        int i4 = i2 + 1;
        Arrays.fill((int[]) this.b, i, i4, -1);
        return i4;
    }

    public final boolean h(View view) {
        int iE;
        int i;
        int iF;
        uo0 uo0Var = (uo0) this.c;
        f60 f60Var = (f60) ((vo0) this.b);
        int i2 = f60Var.f;
        Object obj = f60Var.g;
        switch (i2) {
            case 0:
                iE = ((x90) obj).E();
                break;
            default:
                iE = ((x90) obj).G();
                break;
        }
        f60 f60Var2 = (f60) ((vo0) this.b);
        int i3 = f60Var2.f;
        Object obj2 = f60Var2.g;
        switch (i3) {
            case 0:
                x90 x90Var = (x90) obj2;
                i = x90Var.n;
                iF = x90Var.F();
                break;
            default:
                x90 x90Var2 = (x90) obj2;
                i = x90Var2.o;
                iF = x90Var2.D();
                break;
        }
        int i4 = i - iF;
        int iD = ((f60) ((vo0) this.b)).d(view);
        int iC = ((f60) ((vo0) this.b)).c(view);
        uo0Var.b = iE;
        uo0Var.c = i4;
        uo0Var.d = iD;
        uo0Var.e = iC;
        Object obj3 = this.c;
        ((uo0) obj3).a = 24579;
        return ((uo0) obj3).a();
    }

    public final void i(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.b, i, i3, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            fi0 fi0Var = (fi0) ((List) this.c).get(size);
            int i4 = fi0Var.f;
            if (i4 >= i) {
                fi0Var.f = i4 + i2;
            }
        }
    }

    public final void j(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            fi0 fi0Var = (fi0) ((List) this.c).get(size);
            int i4 = fi0Var.f;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((List) this.c).remove(size);
                } else {
                    fi0Var.f = i4 - i2;
                }
            }
        }
    }

    public final t90 k(ma0 ma0Var, int i) {
        rp0 rp0Var;
        t90 t90Var;
        int iD = ((kh0) this.b).d(ma0Var);
        if (iD >= 0 && (rp0Var = (rp0) ((kh0) this.b).i(iD)) != null) {
            int i2 = rp0Var.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                rp0Var.a = i3;
                if (i == 4) {
                    t90Var = rp0Var.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    t90Var = rp0Var.c;
                }
                if ((i3 & 12) == 0) {
                    ((kh0) this.b).g(iD);
                    rp0Var.a = 0;
                    rp0Var.b = null;
                    rp0Var.c = null;
                    rp0.d.b(rp0Var);
                }
                return t90Var;
            }
        }
        return null;
    }

    public final void l(ma0 ma0Var) {
        rp0 rp0Var = (rp0) ((kh0) this.b).get(ma0Var);
        if (rp0Var == null) {
            return;
        }
        rp0Var.a &= -2;
    }

    public final void m(ma0 ma0Var) {
        for (int iF = ((wu) this.c).f() - 1; iF >= 0; iF--) {
            if (ma0Var == ((wu) this.c).g(iF)) {
                wu wuVar = (wu) this.c;
                Object[] objArr = wuVar.h;
                Object obj = objArr[iF];
                Object obj2 = xu.a;
                if (obj == obj2) {
                    break;
                }
                objArr[iF] = obj2;
                wuVar.f = true;
                break;
            }
        }
        rp0 rp0Var = (rp0) ((kh0) this.b).remove(ma0Var);
        if (rp0Var != null) {
            rp0Var.a = 0;
            rp0Var.b = null;
            rp0Var.c = null;
            rp0.d.b(rp0Var);
        }
    }

    public sp0(f60 f60Var) {
        this.a = 2;
        this.b = f60Var;
        uo0 uo0Var = new uo0();
        uo0Var.a = 0;
        this.c = uo0Var;
    }
}
