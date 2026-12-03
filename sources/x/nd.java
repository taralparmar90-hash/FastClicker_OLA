package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class nd implements q20 {
    public int f;
    public int g;
    public Object h;
    public Object i;

    public nd() {
        this.h = new ArrayList();
        this.i = "";
    }

    public static void a(w50 w50Var, ArrayList arrayList) {
        if (w50Var.d() && w50Var.c() > 0) {
            arrayList.add(w50Var);
        }
        Iterator it = w50Var.p.iterator();
        while (it.hasNext()) {
            a((w50) it.next(), arrayList);
        }
    }

    public final boolean b() {
        return ((List) this.h).isEmpty();
    }

    public final w50 c(String... strArr) {
        for (w50 w50Var : (List) this.h) {
            String lowerCase = w50Var.e().toLowerCase(Locale.ROOT);
            if (!lowerCase.isEmpty()) {
                for (String str : strArr) {
                    if (str != null && !str.isEmpty() && lowerCase.contains(str.toLowerCase(Locale.ROOT))) {
                        return w50Var;
                    }
                }
            }
        }
        return null;
    }

    public final w50 d(String... strArr) {
        for (w50 w50Var : (List) this.h) {
            String lowerCase = w50Var.e().trim().toLowerCase(Locale.ROOT);
            if (!lowerCase.isEmpty() && w50Var.m) {
                for (String str : strArr) {
                    if (str != null && lowerCase.equals(str.trim().toLowerCase(Locale.ROOT))) {
                        return w50Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // x.q20
    public final ns0 e(View view, ns0 ns0Var) {
        int i = ns0Var.a.f(7).b;
        int i2 = this.f;
        Object obj = this.h;
        if (i2 >= 0) {
            View view2 = (View) obj;
            view2.getLayoutParams().height = this.f + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        View view3 = (View) obj;
        view3.setPadding(view3.getPaddingLeft(), this.g + i, view3.getPaddingRight(), view3.getPaddingBottom());
        return ns0Var;
    }

    public final w50 f(w50 w50Var, String... strArr) {
        int iMax = Math.max(1, w50Var.c()) * 5;
        for (w50 w50Var2 : (List) this.h) {
            if (w50Var2.g >= w50Var.i - 10 && w50Var2.a() <= w50Var.h + 40 && w50Var2.a() >= w50Var.f - iMax) {
                String lowerCase = w50Var2.e().replace((char) 160, ' ').replace("\u200b", "").replace("\u200e", "").replace("\u200f", "").trim().toLowerCase(Locale.ROOT);
                if (lowerCase.isEmpty()) {
                    continue;
                } else {
                    for (String str : strArr) {
                        if (str != null && lowerCase.equals(str.trim().toLowerCase(Locale.ROOT))) {
                            return w50Var2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void g(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.f;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.g;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        ((byte[]) this.i)[(i * this.g) + i2] = (byte) ((((CharSequence) this.h).charAt(i3) & (1 << (8 - i4))) == 0 ? 0 : 1);
    }

    public final boolean h(int i, int i2) {
        return ((byte[]) this.i)[(i2 * this.g) + i] < 0;
    }

    public final w50 i(w50 w50Var) {
        w50 w50Var2;
        int iAbs;
        int iMax = Math.max(560, w50Var.c() * 6);
        w50 w50Var3 = w50Var;
        int i = 0;
        boolean z = false;
        while (true) {
            w50Var2 = null;
            if (w50Var3 == null || i >= 6) {
                break;
            }
            if (w50Var3.n != null) {
                z = true;
            }
            if (w50Var3 != w50Var && w50Var3.c() > iMax) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            a(w50Var3, arrayList);
            if (arrayList.size() == 1) {
                return (w50) arrayList.get(0);
            }
            if (arrayList.size() > 1) {
                return null;
            }
            w50Var3 = w50Var3.n;
            i++;
        }
        if (z) {
            return null;
        }
        int i2 = Integer.MAX_VALUE;
        for (w50 w50Var4 : (List) this.h) {
            if (w50Var4 != w50Var && w50Var4.d() && w50Var4.c() > 0 && (iAbs = Math.abs(w50Var4.b() - w50Var.b())) <= Math.max(60, w50Var.c()) && iAbs < i2) {
                w50Var2 = w50Var4;
                i2 = iAbs;
            }
        }
        return w50Var2;
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (w50 w50Var : (List) this.h) {
            if (w50Var.d() && w50Var.c() > 0) {
                arrayList.add(w50Var);
            }
        }
        return arrayList;
    }

    public final void k(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        g(i4, i5, i3, 1);
        int i6 = i2 - 1;
        g(i4, i6, i3, 2);
        int i7 = i - 1;
        g(i7, i5, i3, 3);
        g(i7, i6, i3, 4);
        g(i7, i2, i3, 5);
        g(i, i5, i3, 6);
        g(i, i6, i3, 7);
        g(i, i2, i3, 8);
    }

    public nd(Context context, XmlResourceParser xmlResourceParser) {
        this.h = new ArrayList();
        this.g = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), h70.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
            } else if (index == 1) {
                this.g = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                String resourceTypeName = context.getResources().getResourceTypeName(this.g);
                context.getResources().getResourceName(this.g);
                if ("layout".equals(resourceTypeName)) {
                    wd wdVar = new wd();
                    this.i = wdVar;
                    wdVar.b((ConstraintLayout) LayoutInflater.from(context).inflate(this.g, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
