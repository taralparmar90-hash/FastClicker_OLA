package x;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.fastclicker.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends u4 implements DialogInterface {
    public final v2 k;

    public x2(Context context, int i) {
        super(context, l(context, i));
        this.k = new v2(getContext(), this, getWindow());
    }

    public static int l(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // x.u4, x.uc, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        Button button;
        super.onCreate(bundle);
        v2 v2Var = this.k;
        v2Var.b.setContentView(v2Var.y);
        Window window = v2Var.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View viewInflate = v2Var.g;
        Context context = v2Var.a;
        if (viewInflate == null) {
            viewInflate = v2Var.h != 0 ? LayoutInflater.from(context).inflate(v2Var.h, viewGroup, false) : null;
        }
        boolean z = viewInflate != null;
        if (!z || !v2.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (v2Var.i) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (v2Var.f != null) {
                ((LinearLayout.LayoutParams) ((lt) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupC = v2.c(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupC2 = v2.c(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupC3 = v2.c(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        v2Var.p = nestedScrollView;
        nestedScrollView.setFocusable(false);
        v2Var.p.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupC2.findViewById(android.R.id.message);
        v2Var.u = textView;
        if (textView != null) {
            textView.setVisibility(8);
            v2Var.p.removeView(v2Var.u);
            if (v2Var.f != null) {
                ViewGroup viewGroup2 = (ViewGroup) v2Var.p.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(v2Var.p);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(v2Var.f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupC2.setVisibility(8);
            }
        }
        Button button2 = (Button) viewGroupC3.findViewById(android.R.id.button1);
        v2Var.j = button2;
        q2 q2Var = v2Var.E;
        button2.setOnClickListener(q2Var);
        boolean zIsEmpty = TextUtils.isEmpty(v2Var.k);
        int i2 = v2Var.d;
        if (zIsEmpty && v2Var.m == null) {
            v2Var.j.setVisibility(8);
            i = 0;
        } else {
            v2Var.j.setText(v2Var.k);
            Drawable drawable = v2Var.m;
            if (drawable != null) {
                drawable.setBounds(0, 0, i2, i2);
                v2Var.j.setCompoundDrawables(v2Var.m, null, null, null);
            }
            v2Var.j.setVisibility(0);
            i = 1;
        }
        Button button3 = (Button) viewGroupC3.findViewById(android.R.id.button2);
        v2Var.n = button3;
        button3.setOnClickListener(q2Var);
        v2Var.getClass();
        if (TextUtils.isEmpty(null)) {
            v2Var.getClass();
            v2Var.n.setVisibility(8);
        } else {
            Button button4 = v2Var.n;
            v2Var.getClass();
            button4.setText((CharSequence) null);
            v2Var.getClass();
            v2Var.n.setVisibility(0);
            i |= 2;
        }
        Button button5 = (Button) viewGroupC3.findViewById(android.R.id.button3);
        v2Var.o = button5;
        button5.setOnClickListener(q2Var);
        v2Var.getClass();
        if (TextUtils.isEmpty(null)) {
            v2Var.getClass();
            v2Var.o.setVisibility(8);
        } else {
            Button button6 = v2Var.o;
            v2Var.getClass();
            button6.setText((CharSequence) null);
            v2Var.getClass();
            v2Var.o.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button7 = v2Var.j;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else {
                if (i == 2) {
                    button = v2Var.n;
                } else if (i == 4) {
                    button = v2Var.o;
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button.setLayoutParams(layoutParams2);
            }
        }
        if (i == 0) {
            viewGroupC3.setVisibility(8);
        }
        if (v2Var.v != null) {
            viewGroupC.addView(v2Var.v, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            v2Var.s = (ImageView) window.findViewById(android.R.id.icon);
            if ((!TextUtils.isEmpty(v2Var.e)) && v2Var.C) {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                v2Var.t = textView2;
                textView2.setText(v2Var.e);
                int i3 = v2Var.q;
                if (i3 != 0) {
                    v2Var.s.setImageResource(i3);
                } else {
                    Drawable drawable2 = v2Var.r;
                    if (drawable2 != null) {
                        v2Var.s.setImageDrawable(drawable2);
                    } else {
                        v2Var.t.setPadding(v2Var.s.getPaddingLeft(), v2Var.s.getPaddingTop(), v2Var.s.getPaddingRight(), v2Var.s.getPaddingBottom());
                        v2Var.s.setVisibility(8);
                    }
                }
            } else {
                window.findViewById(R.id.title_template).setVisibility(8);
                v2Var.s.setVisibility(8);
                viewGroupC.setVisibility(8);
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i4 = (viewGroupC == null || viewGroupC.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupC3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupC2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i4 != 0) {
            NestedScrollView nestedScrollView2 = v2Var.p;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = v2Var.f != null ? viewGroupC.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupC2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = v2Var.f;
        if (alertController$RecycleListView instanceof AlertController$RecycleListView) {
            alertController$RecycleListView.getClass();
            if (!z3 || i4 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i4 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.g);
            }
        }
        if (!z2) {
            View view = v2Var.f;
            if (view == null) {
                view = v2Var.p;
            }
            if (view != null) {
                int i5 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = lp0.a;
                dp0.b(view, i4 | i5, 3);
                if (viewFindViewById11 != null) {
                    viewGroupC2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupC2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = v2Var.f;
        if (alertController$RecycleListView2 == null || (listAdapter = v2Var.w) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i6 = v2Var.f51x;
        if (i6 > -1) {
            alertController$RecycleListView2.setItemChecked(i6, true);
            alertController$RecycleListView2.setSelection(i6);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.k.p;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.k.p;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // x.u4, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        v2 v2Var = this.k;
        v2Var.e = charSequence;
        TextView textView = v2Var.t;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
