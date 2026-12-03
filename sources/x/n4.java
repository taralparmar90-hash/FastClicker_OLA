package x;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.fastclicker.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n4 implements Window.Callback {
    public final Window.Callback f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final /* synthetic */ s4 j;

    public n4(s4 s4Var, Window.Callback callback) {
        this.j = s4Var;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.g = true;
            callback.onContentChanged();
        } finally {
            this.g = false;
        }
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onAttachedToWindow() {
        this.f.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.h;
        Window.Callback callback = this.f;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.j.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        rr0 rr0Var;
        ay ayVar;
        if (this.f.dispatchKeyShortcutEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        s4 s4Var = this.j;
        s4Var.z();
        sr0 sr0Var = s4Var.t;
        if (sr0Var != null && (rr0Var = sr0Var.D) != null && (ayVar = rr0Var.i) != null) {
            ayVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
            if (ayVar.performShortcut(keyCode, keyEvent, 0)) {
                return true;
            }
        }
        r4 r4Var = s4Var.R;
        if (r4Var != null && s4Var.E(r4Var, keyEvent.getKeyCode(), keyEvent)) {
            r4 r4Var2 = s4Var.R;
            if (r4Var2 == null) {
                return true;
            }
            r4Var2.l = true;
            return true;
        }
        if (s4Var.R == null) {
            r4 r4VarY = s4Var.y(0);
            s4Var.F(r4VarY, keyEvent);
            boolean zE = s4Var.E(r4VarY, keyEvent.getKeyCode(), keyEvent);
            r4VarY.k = false;
            if (zE) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onDetachedFromWindow() {
        this.f.onDetachedFromWindow();
    }

    public final boolean f(int i, Menu menu) {
        return this.f.onMenuOpened(i, menu);
    }

    public final void g(int i, Menu menu) {
        this.f.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void onPointerCaptureChanged(boolean z) {
        pr0.a(this.f, z);
    }

    public final void i(List list, Menu menu, int i) {
        or0.a(this.f, list, menu, i);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void onWindowFocusChanged(boolean z) {
        this.f.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.g) {
            this.f.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof ay)) {
            return this.f.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.f.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        f(i, menu);
        s4 s4Var = this.j;
        if (i == 108) {
            s4Var.z();
            sr0 sr0Var = s4Var.t;
            if (sr0Var != null && true != sr0Var.G) {
                sr0Var.G = true;
                ArrayList arrayList = sr0Var.H;
                if (arrayList.size() > 0) {
                    th0.n(arrayList.get(0));
                    throw null;
                }
            }
        } else {
            s4Var.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.i) {
            this.f.onPanelClosed(i, menu);
            return;
        }
        g(i, menu);
        s4 s4Var = this.j;
        if (i != 108) {
            if (i != 0) {
                s4Var.getClass();
                return;
            }
            r4 r4VarY = s4Var.y(i);
            if (r4VarY.m) {
                s4Var.r(r4VarY, false);
                return;
            }
            return;
        }
        s4Var.z();
        sr0 sr0Var = s4Var.t;
        if (sr0Var == null || !sr0Var.G) {
            return;
        }
        sr0Var.G = false;
        ArrayList arrayList = sr0Var.H;
        if (arrayList.size() <= 0) {
            return;
        }
        th0.n(arrayList.get(0));
        throw null;
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        ay ayVar = menu instanceof ay ? (ay) menu : null;
        if (i == 0 && ayVar == null) {
            return false;
        }
        if (ayVar != null) {
            ayVar.f15x = true;
        }
        boolean zOnPreparePanel = this.f.onPreparePanel(i, view, menu);
        if (ayVar != null) {
            ayVar.f15x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        ay ayVar = this.j.y(0).h;
        if (ayVar != null) {
            i(list, ayVar, i);
        } else {
            i(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return nr0.a(this.f, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        s4 s4Var = this.j;
        s4Var.getClass();
        if (i != 0) {
            return nr0.b(this.f, callback, i);
        }
        Context context = s4Var.p;
        aj0 aj0Var = new aj0();
        aj0Var.b = context;
        aj0Var.a = callback;
        aj0Var.c = new ArrayList();
        aj0Var.d = new kh0(0);
        p1 p1Var = s4Var.z;
        if (p1Var != null) {
            p1Var.a();
        }
        j4 j4Var = new j4(s4Var, aj0Var);
        s4Var.z();
        sr0 sr0Var = s4Var.t;
        v3 v3Var = s4Var.s;
        if (sr0Var != null) {
            rr0 rr0Var = sr0Var.D;
            if (rr0Var != null) {
                rr0Var.a();
            }
            sr0Var.f44x.setHideOnContentScrollEnabled(false);
            sr0Var.A.e();
            rr0 rr0Var2 = new rr0(sr0Var, sr0Var.A.getContext(), j4Var);
            ay ayVar = rr0Var2.i;
            ayVar.w();
            try {
                boolean zC = rr0Var2.j.c(rr0Var2, ayVar);
                ayVar.v();
                if (zC) {
                    sr0Var.D = rr0Var2;
                    rr0Var2.g();
                    sr0Var.A.c(rr0Var2);
                    sr0Var.w1(true);
                } else {
                    rr0Var2 = null;
                }
                s4Var.z = rr0Var2;
                if (rr0Var2 != null && v3Var != null) {
                    v3Var.c();
                }
            } catch (Throwable th) {
                ayVar.v();
                throw th;
            }
        }
        if (s4Var.z == null) {
            cq0 cq0Var = s4Var.D;
            if (cq0Var != null) {
                cq0Var.b();
            }
            p1 p1Var2 = s4Var.z;
            if (p1Var2 != null) {
                p1Var2.a();
            }
            if (v3Var != null && !s4Var.V) {
                try {
                    v3Var.f();
                } catch (AbstractMethodError unused) {
                }
            }
            if (s4Var.A == null) {
                boolean z = s4Var.N;
                Context context2 = s4Var.p;
                if (z) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context2.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context2.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        ie ieVar = new ie(context2, 0);
                        ieVar.getTheme().setTo(themeNewTheme);
                        context2 = ieVar;
                    }
                    s4Var.A = new ActionBarContextView(context2, null);
                    PopupWindow popupWindow = new PopupWindow(context2, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    s4Var.B = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    s4Var.B.setContentView(s4Var.A);
                    s4Var.B.setWidth(-1);
                    context2.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    s4Var.A.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context2.getResources().getDisplayMetrics()));
                    s4Var.B.setHeight(-2);
                    s4Var.C = new g4(s4Var, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) s4Var.F.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        s4Var.z();
                        sr0 sr0Var2 = s4Var.t;
                        Context contextX1 = sr0Var2 != null ? sr0Var2.x1() : null;
                        if (contextX1 != null) {
                            context2 = contextX1;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context2));
                        s4Var.A = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (s4Var.A != null) {
                cq0 cq0Var2 = s4Var.D;
                if (cq0Var2 != null) {
                    cq0Var2.b();
                }
                s4Var.A.e();
                Context context3 = s4Var.A.getContext();
                ActionBarContextView actionBarContextView = s4Var.A;
                ii0 ii0Var = new ii0();
                ii0Var.h = context3;
                ii0Var.i = actionBarContextView;
                ii0Var.j = j4Var;
                ay ayVar2 = new ay(actionBarContextView.getContext());
                ayVar2.l = 1;
                ii0Var.m = ayVar2;
                ayVar2.e = ii0Var;
                if (j4Var.a.c(ii0Var, ayVar2)) {
                    ii0Var.g();
                    s4Var.A.c(ii0Var);
                    s4Var.z = ii0Var;
                    if (s4Var.E && (viewGroup = s4Var.F) != null && viewGroup.isLaidOut()) {
                        s4Var.A.setAlpha(0.0f);
                        cq0 cq0VarA = lp0.a(s4Var.A);
                        cq0VarA.a(1.0f);
                        s4Var.D = cq0VarA;
                        cq0VarA.d(new i4(1, s4Var));
                    } else {
                        s4Var.A.setAlpha(1.0f);
                        s4Var.A.setVisibility(0);
                        if (s4Var.A.getParent() instanceof View) {
                            View view = (View) s4Var.A.getParent();
                            WeakHashMap weakHashMap = lp0.a;
                            ap0.c(view);
                        }
                    }
                    if (s4Var.B != null) {
                        s4Var.q.getDecorView().post(s4Var.C);
                    }
                } else {
                    s4Var.z = null;
                }
            }
            if (s4Var.z != null && v3Var != null) {
                v3Var.c();
            }
            s4Var.H();
            s4Var.z = s4Var.z;
        }
        s4Var.H();
        p1 p1Var3 = s4Var.z;
        if (p1Var3 != null) {
            return aj0Var.i(p1Var3);
        }
        return null;
    }
}
