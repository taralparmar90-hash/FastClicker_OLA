package x;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.fastclicker.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class yz extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public final rz f;
    public final y8 g;
    public final uz h;
    public fj0 i;
    public wz j;

    public yz(Context context, AttributeSet attributeSet) {
        super(yn0.p0(context, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), attributeSet, R.attr.bottomNavigationStyle);
        uz uzVar = new uz();
        uzVar.g = false;
        this.h = uzVar;
        Context context2 = getContext();
        z1 z1VarX = va0.X(context2, attributeSet, m70.w, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 12, 10);
        rz rzVar = new rz(context2, getClass(), getMaxItemCount());
        this.f = rzVar;
        y8 y8Var = new y8(context2);
        this.g = y8Var;
        uzVar.f = y8Var;
        uzVar.h = 1;
        y8Var.setPresenter(uzVar);
        rzVar.b(uzVar, rzVar.a);
        getContext();
        uzVar.f.J = rzVar;
        y8Var.setIconTintList(z1VarX.t(6) ? z1VarX.h(6) : y8Var.c());
        setItemIconSize(z1VarX.j(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (z1VarX.t(12)) {
            setItemTextAppearanceInactive(z1VarX.q(12, 0));
        }
        if (z1VarX.t(10)) {
            setItemTextAppearanceActive(z1VarX.q(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(z1VarX.g(11, true));
        if (z1VarX.t(13)) {
            setItemTextColor(z1VarX.h(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListO = oo0.O(background);
        if (background == null || colorStateListO != null) {
            ux uxVar = new ux(tg0.b(context2, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView).a());
            if (colorStateListO != null) {
                uxVar.l(colorStateListO);
            }
            uxVar.j(context2);
            WeakHashMap weakHashMap = lp0.a;
            setBackground(uxVar);
        }
        if (z1VarX.t(8)) {
            setItemPaddingTop(z1VarX.j(8, 0));
        }
        if (z1VarX.t(7)) {
            setItemPaddingBottom(z1VarX.j(7, 0));
        }
        if (z1VarX.t(0)) {
            setActiveIndicatorLabelPadding(z1VarX.j(0, 0));
        }
        if (z1VarX.t(2)) {
            setElevation(z1VarX.j(2, 0));
        }
        getBackground().mutate().setTintList(yn0.z(context2, z1VarX, 1));
        setLabelVisibilityMode(((TypedArray) z1VarX.h).getInteger(14, -1));
        int iQ = z1VarX.q(4, 0);
        if (iQ != 0) {
            y8Var.setItemBackgroundRes(iQ);
        } else {
            setItemRippleColor(yn0.z(context2, z1VarX, 9));
        }
        int iQ2 = z1VarX.q(3, 0);
        if (iQ2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iQ2, m70.v);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(yn0.y(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(tg0.a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0, new f(0)).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (z1VarX.t(15)) {
            int iQ3 = z1VarX.q(15, 0);
            uzVar.g = true;
            getMenuInflater().inflate(iQ3, rzVar);
            uzVar.g = false;
            uzVar.m(true);
        }
        z1VarX.z();
        addView(y8Var);
        rzVar.e = new f0(this);
    }

    private MenuInflater getMenuInflater() {
        if (this.i == null) {
            this.i = new fj0(getContext());
        }
        return this.i;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.g.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.g.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.g.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.g.getItemActiveIndicatorMarginHorizontal();
    }

    public tg0 getItemActiveIndicatorShapeAppearance() {
        return this.g.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.g.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.g.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.g.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.g.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.g.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.g.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.g.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.g.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.g.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.g.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.g.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.g.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f;
    }

    public vy getMenuView() {
        return this.g;
    }

    public uz getPresenter() {
        return this.h;
    }

    public int getSelectedItemId() {
        return this.g.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof ux) {
            yn0.b0(this, (ux) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof xz)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        xz xzVar = (xz) parcelable;
        super.onRestoreInstanceState(xzVar.f);
        Bundle bundle = xzVar.h;
        rz rzVar = this.f;
        rzVar.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = rzVar.u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ty tyVar = (ty) weakReference.get();
                if (tyVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int iC = tyVar.c();
                    if (iC > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(iC)) != null) {
                        tyVar.j(parcelable2);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableF;
        xz xzVar = new xz(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        xzVar.h = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f.u;
        if (!copyOnWriteArrayList.isEmpty()) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ty tyVar = (ty) weakReference.get();
                if (tyVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int iC = tyVar.c();
                    if (iC > 0 && (parcelableF = tyVar.f()) != null) {
                        sparseArray.put(iC, parcelableF);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        }
        return xzVar;
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.g.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof ux) {
            ((ux) background).k(f);
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.g.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.g.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.g.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.g.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(tg0 tg0Var) {
        this.g.setItemActiveIndicatorShapeAppearance(tg0Var);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.g.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.g.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i) {
        this.g.setItemBackgroundRes(i);
    }

    public void setItemIconSize(int i) {
        this.g.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.g.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.g.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.g.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.g.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i) {
        this.g.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.g.setItemTextAppearanceActiveBoldEnabled(z);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.g.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.g.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        y8 y8Var = this.g;
        if (y8Var.getLabelVisibilityMode() != i) {
            y8Var.setLabelVisibilityMode(i);
            this.h.m(false);
        }
    }

    public void setOnItemReselectedListener(vz vzVar) {
    }

    public void setOnItemSelectedListener(wz wzVar) {
        this.j = wzVar;
    }

    public void setSelectedItemId(int i) {
        rz rzVar = this.f;
        MenuItem menuItemFindItem = rzVar.findItem(i);
        if (menuItemFindItem == null || rzVar.q(menuItemFindItem, this.h, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
