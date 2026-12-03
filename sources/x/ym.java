package x;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ym implements LayoutInflater.Factory2 {
    public final jn f;

    public ym(jn jnVar) {
        this.f = jnVar;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0125 A[PHI: r2 r13
  0x0125: PHI (r2v10 androidx.fragment.app.a) = (r2v6 androidx.fragment.app.a), (r2v16 androidx.fragment.app.a) binds: [B:76:0x014e, B:65:0x0123] A[DONT_GENERATE, DONT_INLINE]
  0x0125: PHI (r13v6 x.rm) = (r13v4 x.rm), (r13v7 x.rm) binds: [B:76:0x014e, B:65:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        androidx.fragment.app.a aVarF;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        jn jnVar = this.f;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, jnVar);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k70.a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null) {
            return null;
        }
        try {
            if (rm.class.isAssignableFrom(dn.b(context.getClassLoader(), attributeValue))) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                rm rmVarB = resourceId != -1 ? jnVar.B(resourceId) : null;
                if (rmVarB == null && string != null) {
                    aj0 aj0Var = jnVar.c;
                    int size = ((ArrayList) aj0Var.c).size() - 1;
                    while (true) {
                        if (size >= 0) {
                            rm rmVar = (rm) ((ArrayList) aj0Var.c).get(size);
                            if (rmVar != null && string.equals(rmVar.C)) {
                                rmVarB = rmVar;
                                break;
                            }
                            size--;
                        } else {
                            Iterator it = ((HashMap) aj0Var.a).values().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    rmVarB = null;
                                    break;
                                }
                                androidx.fragment.app.a aVar = (androidx.fragment.app.a) it.next();
                                if (aVar != null) {
                                    rmVarB = aVar.c;
                                    if (string.equals(rmVarB.C)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                if (rmVarB == null && id != -1) {
                    rmVarB = jnVar.B(id);
                }
                if (rmVarB == null) {
                    dn dnVarD = jnVar.D();
                    context.getClassLoader();
                    rmVarB = dnVarD.a(attributeValue);
                    rmVarB.r = true;
                    rmVarB.A = resourceId != 0 ? resourceId : id;
                    rmVarB.B = id;
                    rmVarB.C = string;
                    rmVarB.s = true;
                    rmVarB.w = jnVar;
                    tm tmVar = jnVar.t;
                    rmVarB.f41x = tmVar;
                    Context context2 = tmVar.A;
                    rmVarB.H = true;
                    if ((tmVar == null ? null : tmVar.z) != null) {
                        rmVarB.H = true;
                    }
                    aVarF = jnVar.a(rmVarB);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        rmVarB.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    if (rmVarB.s) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    rmVarB.s = true;
                    rmVarB.w = jnVar;
                    tm tmVar2 = jnVar.t;
                    rmVarB.f41x = tmVar2;
                    Context context3 = tmVar2.A;
                    rmVarB.H = true;
                    if ((tmVar2 == null ? null : tmVar2.z) != null) {
                        rmVarB.H = true;
                    }
                    aVarF = jnVar.f(rmVarB);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        rmVarB.toString();
                        Integer.toHexString(resourceId);
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                pn pnVar = qn.a;
                rn rnVar = new rn(rmVarB, viewGroup, 0);
                if (Log.isLoggable("FragmentManager", 3)) {
                    rnVar.f.getClass();
                }
                pn pnVarA = qn.a(rmVarB);
                if (pnVarA.a.contains(on.i) && qn.d(pnVarA, rmVarB.getClass(), rn.class)) {
                    qn.b(pnVarA, rnVar);
                }
                rmVarB.I = viewGroup;
                aVarF.k();
                aVarF.j();
                View view2 = rmVarB.J;
                if (view2 == null) {
                    throw new IllegalStateException(th0.i("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (rmVarB.J.getTag() == null) {
                    rmVarB.J.setTag(string);
                }
                rmVarB.J.addOnAttachStateChangeListener(new xm(this, aVarF));
                return rmVarB.J;
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
