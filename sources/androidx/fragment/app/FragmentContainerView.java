package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.fastclicker.R;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import x.ap0;
import x.dn;
import x.jn;
import x.k70;
import x.lp0;
import x.ns0;
import x.qn;
import x.rm;
import x.sn;
import x.th0;
import x.tm;
import x.um;
import x.x7;
import x.yn0;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {
    public final ArrayList f;
    public final ArrayList g;
    public View.OnApplyWindowInsetsListener h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        yn0.m(context, "context");
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k70.b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    public final void a(View view) {
        if (this.g.contains(view)) {
            this.f.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        yn0.m(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof rm ? (rm) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        ns0 ns0VarG;
        yn0.m(windowInsets, "insets");
        ns0 ns0VarG2 = ns0.g(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.h;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            yn0.l(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            ns0VarG = ns0.g(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = lp0.a;
            WindowInsets windowInsetsF = ns0VarG2.f();
            if (windowInsetsF != null) {
                WindowInsets windowInsetsB = ap0.b(this, windowInsetsF);
                if (!windowInsetsB.equals(windowInsetsF)) {
                    ns0VarG2 = ns0.g(this, windowInsetsB);
                }
            }
            ns0VarG = ns0VarG2;
        }
        if (!ns0VarG.a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                WeakHashMap weakHashMap2 = lp0.a;
                WindowInsets windowInsetsF2 = ns0VarG.f();
                if (windowInsetsF2 != null) {
                    WindowInsets windowInsetsA = ap0.a(childAt, windowInsetsF2);
                    if (!windowInsetsA.equals(windowInsetsF2)) {
                        ns0.g(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yn0.m(canvas, "canvas");
        if (this.i) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yn0.m(canvas, "canvas");
        yn0.m(view, "child");
        if (this.i) {
            ArrayList arrayList = this.f;
            if ((!arrayList.isEmpty()) && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        yn0.m(view, "view");
        this.g.remove(view);
        if (this.f.remove(view)) {
            this.i = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends rm> F getFragment() {
        um umVar;
        rm rmVar;
        jn jnVarF;
        View view = this;
        while (true) {
            umVar = null;
            if (view == null) {
                rmVar = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            rmVar = tag instanceof rm ? (rm) tag : null;
            if (rmVar != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (rmVar == null) {
            for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof um) {
                    umVar = (um) context;
                    break;
                }
            }
            if (umVar == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            jnVarF = ((tm) umVar.w.g).C;
        } else {
            if (!rmVar.m()) {
                throw new IllegalStateException("The Fragment " + rmVar + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            jnVarF = rmVar.f();
        }
        return (F) jnVarF.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        yn0.m(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                yn0.l(childAt, "view");
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        yn0.m(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        yn0.l(childAt, "view");
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        yn0.m(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            yn0.l(childAt, "view");
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            yn0.l(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.i = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        yn0.m(onApplyWindowInsetsListener, "listener");
        this.h = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        yn0.m(view, "view");
        if (view.getParent() == this) {
            this.g.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, jn jnVar) {
        View view;
        super(context, attributeSet);
        yn0.m(context, "context");
        yn0.m(attributeSet, "attrs");
        yn0.m(jnVar, "fm");
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.i = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k70.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        rm rmVarB = jnVar.B(id);
        if (classAttribute != null && rmVarB == null) {
            if (id == -1) {
                throw new IllegalStateException(th0.i("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            dn dnVarD = jnVar.D();
            context.getClassLoader();
            rm rmVarA = dnVarD.a(classAttribute);
            yn0.l(rmVarA, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            rmVarA.H = true;
            tm tmVar = rmVarA.f41x;
            if ((tmVar == null ? null : tmVar.z) != null) {
                rmVarA.H = true;
            }
            x7 x7Var = new x7(jnVar);
            x7Var.o = true;
            rmVarA.I = this;
            int id2 = getId();
            String str = rmVarA.P;
            if (str != null) {
                qn.c(rmVarA, str);
            }
            Class<?> cls = rmVarA.getClass();
            int modifiers = cls.getModifiers();
            if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
                throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
            }
            if (string != null) {
                String str2 = rmVarA.C;
                if (str2 != null && !string.equals(str2)) {
                    throw new IllegalStateException("Can't change tag of fragment " + rmVarA + ": was " + rmVarA.C + " now " + string);
                }
                rmVarA.C = string;
            }
            if (id2 != 0) {
                if (id2 == -1) {
                    throw new IllegalArgumentException("Can't add fragment " + rmVarA + " with tag " + string + " to container view with no id");
                }
                int i = rmVarA.A;
                if (i != 0 && i != id2) {
                    throw new IllegalStateException("Can't change container ID of fragment " + rmVarA + ": was " + rmVarA.A + " now " + id2);
                }
                rmVarA.A = id2;
                rmVarA.B = id2;
            }
            x7Var.b(new sn(1, rmVarA));
            jn jnVar2 = x7Var.p;
            rmVarA.w = jnVar2;
            if (x7Var.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            jnVar2.z(x7Var, true);
        }
        for (a aVar : jnVar.c.j()) {
            rm rmVar = aVar.c;
            if (rmVar.B == getId() && (view = rmVar.J) != null && view.getParent() == null) {
                rmVar.I = this;
                aVar.b();
            }
        }
    }
}
