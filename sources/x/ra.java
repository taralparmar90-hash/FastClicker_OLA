package x;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.fastclicker.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ra extends ly implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public boolean B;
    public sy C;
    public ViewTreeObserver D;
    public PopupWindow.OnDismissListener E;
    public boolean F;
    public final Context g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final Handler l;
    public final na o;
    public final oa p;
    public View t;
    public View u;
    public int v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f40x;
    public int y;
    public int z;
    public final ArrayList m = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final vs q = new vs(2, this);
    public int r = 0;
    public int s = 0;
    public boolean A = false;

    public ra(Context context, View view, int i, int i2, boolean z) {
        int i3 = 0;
        this.o = new na(i3, this);
        this.p = new oa(i3, this);
        this.g = context;
        this.t = view;
        this.i = i;
        this.j = i2;
        this.k = z;
        this.v = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.l = new Handler();
    }

    @Override // x.gh0
    public final boolean a() {
        ArrayList arrayList = this.n;
        return arrayList.size() > 0 && ((qa) arrayList.get(0)).a.E.isShowing();
    }

    @Override // x.ty
    public final void b(ay ayVar, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (ayVar == ((qa) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < arrayList.size()) {
            ((qa) arrayList.get(i3)).b.c(false);
        }
        qa qaVar = (qa) arrayList.remove(i2);
        qaVar.b.r(this);
        boolean z2 = this.F;
        ry ryVar = qaVar.a;
        if (z2) {
            oy.b(ryVar.E, null);
            ryVar.E.setAnimationStyle(0);
        }
        ryVar.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            i = ((qa) arrayList.get(size2 - 1)).c;
        } else {
            i = this.t.getLayoutDirection() == 1 ? 0 : 1;
        }
        this.v = i;
        if (size2 != 0) {
            if (z) {
                ((qa) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        sy syVar = this.C;
        if (syVar != null) {
            syVar.b(ayVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.D;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.D.removeGlobalOnLayoutListener(this.o);
            }
            this.D = null;
        }
        this.u.removeOnAttachStateChangeListener(this.p);
        this.E.onDismiss();
    }

    @Override // x.gh0
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            qa[] qaVarArr = (qa[]) arrayList.toArray(new qa[size]);
            for (int i = size - 1; i >= 0; i--) {
                qa qaVar = qaVarArr[i];
                if (qaVar.a.E.isShowing()) {
                    qaVar.a.dismiss();
                }
            }
        }
    }

    @Override // x.ty
    public final boolean e() {
        return false;
    }

    @Override // x.ty
    public final Parcelable f() {
        return null;
    }

    @Override // x.gh0
    public final void g() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.m;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y((ay) it.next());
        }
        arrayList.clear();
        View view = this.t;
        this.u = view;
        if (view != null) {
            boolean z = this.D == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.D = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.o);
            }
            this.u.addOnAttachStateChangeListener(this.p);
        }
    }

    @Override // x.ty
    public final boolean h(yi0 yi0Var) {
        for (qa qaVar : this.n) {
            if (yi0Var == qaVar.b) {
                qaVar.a.h.requestFocus();
                return true;
            }
        }
        if (!yi0Var.hasVisibleItems()) {
            return false;
        }
        o(yi0Var);
        sy syVar = this.C;
        if (syVar != null) {
            syVar.s(yi0Var);
        }
        return true;
    }

    @Override // x.ty
    public final void j(Parcelable parcelable) {
    }

    @Override // x.ty
    public final void k(sy syVar) {
        this.C = syVar;
    }

    @Override // x.gh0
    public final bi l() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((qa) arrayList.get(arrayList.size() - 1)).a.h;
    }

    @Override // x.ty
    public final void m(boolean z) {
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((qa) it.next()).a.h.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((xx) adapter).notifyDataSetChanged();
        }
    }

    @Override // x.ly
    public final void o(ay ayVar) {
        ayVar.b(this, this.g);
        if (a()) {
            y(ayVar);
        } else {
            this.m.add(ayVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        qa qaVar;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                qaVar = null;
                break;
            }
            qaVar = (qa) arrayList.get(i);
            if (!qaVar.a.E.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (qaVar != null) {
            qaVar.b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // x.ly
    public final void q(View view) {
        if (this.t != view) {
            this.t = view;
            this.s = Gravity.getAbsoluteGravity(this.r, view.getLayoutDirection());
        }
    }

    @Override // x.ly
    public final void r(boolean z) {
        this.A = z;
    }

    @Override // x.ly
    public final void s(int i) {
        if (this.r != i) {
            this.r = i;
            this.s = Gravity.getAbsoluteGravity(i, this.t.getLayoutDirection());
        }
    }

    @Override // x.ly
    public final void t(int i) {
        this.w = true;
        this.y = i;
    }

    @Override // x.ly
    public final void u(PopupWindow.OnDismissListener onDismissListener) {
        this.E = onDismissListener;
    }

    @Override // x.ly
    public final void v(boolean z) {
        this.B = z;
    }

    @Override // x.ly
    public final void w(int i) {
        this.f40x = true;
        this.z = i;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:60:0x013d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0140  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x015c  */
    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    /* JADX WARN: Code duplicated, block: B:79:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0198  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a  */
    /* JADX WARN: Code duplicated, block: B:82:0x019e A[PHI: r5
  0x019e: PHI (r5v14 int) = (r5v5 int), (r5v15 int) binds: [B:83:0x01a0, B:81:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01cc  */
    public final void y(ay ayVar) {
        qa qaVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i;
        f5 f5Var;
        bi biVar;
        int[] iArr;
        Rect rect3;
        int i2;
        boolean z;
        int[] iArr2;
        int[] iArr3;
        char c;
        int i3;
        int i4;
        int width;
        Method method;
        MenuItem item;
        xx xxVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.g;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        xx xxVar2 = new xx(ayVar, layoutInflaterFrom, this.k, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.A) {
            xxVar2.c = true;
        } else if (a()) {
            xxVar2.c = ly.x(ayVar);
        }
        int iP = ly.p(xxVar2, context, this.h);
        ry ryVar = new ry(context, null, this.i, this.j);
        ryVar.H = this.q;
        ryVar.u = this;
        ryVar.E.setOnDismissListener(this);
        ryVar.t = this.t;
        ryVar.q = this.s;
        ryVar.D = true;
        ryVar.E.setFocusable(true);
        ryVar.E.setInputMethodMode(2);
        ryVar.n(xxVar2);
        ryVar.r(iP);
        ryVar.q = this.s;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            qaVar = (qa) arrayList.get(arrayList.size() - 1);
            ay ayVar2 = qaVar.b;
            int size = ayVar2.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    item = null;
                    break;
                }
                item = ayVar2.getItem(i5);
                if (item.hasSubMenu() && ayVar == item.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                bi biVar2 = qaVar.a.h;
                ListAdapter adapter = biVar2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    xxVar = (xx) headerViewListAdapter.getWrappedAdapter();
                } else {
                    xxVar = (xx) adapter;
                    headersCount = 0;
                }
                int count = xxVar.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (item == xxVar.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - biVar2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < biVar2.getChildCount()) {
                    childAt = biVar2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i = Build.VERSION.SDK_INT;
                f5Var = ryVar.E;
                if (i <= 28) {
                    method = ry.I;
                    if (method != null) {
                        try {
                            Object[] objArr = new Object[1];
                            try {
                                objArr[0] = Boolean.FALSE;
                                method.invoke(f5Var, objArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                        }
                    }
                } else {
                    py.a(f5Var, false);
                }
                oy.a(ryVar.E, null);
                biVar = ((qa) arrayList.get(arrayList.size() - 1)).a.h;
                iArr = new int[2];
                biVar.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.u.getWindowVisibleDisplayFrame(rect3);
                if (this.v == 1) {
                    if (biVar.getWidth() + iArr[0] + iP > rect3.right) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                } else if (iArr[0] - iP < 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.v = i2;
                if (Build.VERSION.SDK_INT >= 26) {
                    ryVar.t = childAt;
                    i4 = 0;
                    i3 = 0;
                } else {
                    iArr2 = new int[2];
                    this.t.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.s & 7) == 5) {
                        c = 0;
                        iArr2[0] = this.t.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    } else {
                        c = 0;
                    }
                    i3 = iArr3[c] - iArr2[c];
                    i4 = iArr3[1] - iArr2[1];
                }
                if ((this.s & 5) == 5) {
                    if (z) {
                        width = i3 + iP;
                    } else {
                        iP = childAt.getWidth();
                        width = i3 - iP;
                    }
                } else if (z) {
                    width = i3 + childAt.getWidth();
                } else {
                    width = i3 - iP;
                }
                ryVar.k = width;
                ryVar.p = true;
                ryVar.o = true;
                ryVar.m(i4);
            } else {
                if (this.w) {
                    ryVar.k = this.y;
                }
                if (this.f40x) {
                    ryVar.m(this.z);
                }
                rect = this.f;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                ryVar.C = rect2;
            }
            arrayList.add(new qa(ryVar, ayVar, this.v));
            ryVar.g();
            bi biVar3 = ryVar.h;
            biVar3.setOnKeyListener(this);
            if (qaVar == null || !this.B || ayVar.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) biVar3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(ayVar.m);
            biVar3.addHeaderView(frameLayout, null, false);
            ryVar.g();
            return;
        }
        qaVar = null;
        childAt = null;
        if (childAt != null) {
            i = Build.VERSION.SDK_INT;
            f5Var = ryVar.E;
            if (i <= 28) {
                method = ry.I;
                if (method != null) {
                    Object[] objArr2 = new Object[1];
                    objArr2[0] = Boolean.FALSE;
                    method.invoke(f5Var, objArr2);
                }
            } else {
                py.a(f5Var, false);
            }
            oy.a(ryVar.E, null);
            biVar = ((qa) arrayList.get(arrayList.size() - 1)).a.h;
            iArr = new int[2];
            biVar.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.u.getWindowVisibleDisplayFrame(rect3);
            if (this.v == 1) {
                if (biVar.getWidth() + iArr[0] + iP > rect3.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iP < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            this.v = i2;
            if (Build.VERSION.SDK_INT >= 26) {
                ryVar.t = childAt;
                i4 = 0;
                i3 = 0;
            } else {
                iArr2 = new int[2];
                this.t.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.s & 7) == 5) {
                    c = 0;
                    iArr2[0] = this.t.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c = 0;
                }
                i3 = iArr3[c] - iArr2[c];
                i4 = iArr3[1] - iArr2[1];
            }
            if ((this.s & 5) == 5) {
                if (z) {
                    width = i3 + iP;
                } else {
                    iP = childAt.getWidth();
                    width = i3 - iP;
                }
            } else if (z) {
                width = i3 + childAt.getWidth();
            } else {
                width = i3 - iP;
            }
            ryVar.k = width;
            ryVar.p = true;
            ryVar.o = true;
            ryVar.m(i4);
        } else {
            if (this.w) {
                ryVar.k = this.y;
            }
            if (this.f40x) {
                ryVar.m(this.z);
            }
            rect = this.f;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            ryVar.C = rect2;
        }
        arrayList.add(new qa(ryVar, ayVar, this.v));
        ryVar.g();
        bi biVar4 = ryVar.h;
        biVar4.setOnKeyListener(this);
        if (qaVar == null) {
        }
    }
}
