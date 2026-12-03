package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.fastclicker.R;
import x.ay;
import x.fy;
import x.n70;
import x.uy;
import x.z1;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements uy, AbsListView.SelectionBoundsAdjuster {
    public fy f;
    public ImageView g;
    public RadioButton h;
    public TextView i;
    public CheckBox j;
    public TextView k;
    public ImageView l;
    public ImageView m;
    public LinearLayout n;
    public final Drawable o;
    public final int p;
    public final Context q;
    public boolean r;
    public final Drawable s;
    public final boolean t;
    public LayoutInflater u;
    public boolean v;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        z1 z1VarV = z1.v(getContext(), attributeSet, n70.r, R.attr.listMenuViewStyle);
        this.o = z1VarV.k(5);
        this.p = z1VarV.q(1, -1);
        this.r = z1VarV.g(7, false);
        this.q = context;
        this.s = z1VarV.k(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.t = typedArrayObtainStyledAttributes.hasValue(0);
        z1VarV.z();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.u == null) {
            this.u = LayoutInflater.from(getContext());
        }
        return this.u;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.m;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.m.getLayoutParams();
        rect.top = this.m.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    @Override // x.uy
    public final void c(fy fyVar) {
        boolean z;
        int i;
        int i2;
        String string;
        this.f = fyVar;
        setVisibility(fyVar.isVisible() ? 0 : 8);
        setTitle(fyVar.e);
        setCheckable(fyVar.isCheckable());
        if (fyVar.n.o()) {
            if ((fyVar.n.n() ? fyVar.j : fyVar.h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        fyVar.n.n();
        if (z) {
            fy fyVar2 = this.f;
            if (fyVar2.n.o()) {
                i = (fyVar2.n.n() ? fyVar2.j : fyVar2.h) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.k;
            fy fyVar3 = this.f;
            char c = fyVar3.n.n() ? fyVar3.j : fyVar3.h;
            if (c == 0) {
                string = "";
            } else {
                ay ayVar = fyVar3.n;
                Resources resources = ayVar.a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(ayVar.a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i3 = ayVar.n() ? fyVar3.k : fyVar3.i;
                fy.c(i3, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb);
                fy.c(i3, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb);
                fy.c(i3, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb);
                fy.c(i3, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb);
                fy.c(i3, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb);
                fy.c(i3, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    i2 = R.string.abc_menu_delete_shortcut_label;
                } else if (c != '\n') {
                    if (c != ' ') {
                        sb.append(c);
                    } else {
                        i2 = R.string.abc_menu_space_shortcut_label;
                    }
                    string = sb.toString();
                } else {
                    i2 = R.string.abc_menu_enter_shortcut_label;
                }
                sb.append(resources.getString(i2));
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.k.getVisibility() != i) {
            this.k.setVisibility(i);
        }
        setIcon(fyVar.getIcon());
        setEnabled(fyVar.isEnabled());
        setSubMenuArrowVisible(fyVar.hasSubMenu());
        setContentDescription(fyVar.q);
    }

    @Override // x.uy
    public fy getItemData() {
        return this.f;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.o);
        TextView textView = (TextView) findViewById(R.id.title);
        this.i = textView;
        int i = this.p;
        if (i != -1) {
            textView.setTextAppearance(this.q, i);
        }
        this.k = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.l = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.s);
        }
        this.m = (ImageView) findViewById(R.id.group_divider);
        this.n = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.g != null && this.r) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.h == null && this.j == null) {
            return;
        }
        if ((this.f.f21x & 4) != 0) {
            if (this.h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.h = radioButton;
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.h;
            view = this.j;
        } else {
            if (this.j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.j = checkBox;
                LinearLayout linearLayout2 = this.n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.j;
            view = this.h;
        }
        if (z) {
            compoundButton.setChecked(this.f.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.j;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.h;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f.f21x & 4) != 0) {
            if (this.h == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.h = radioButton;
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.h;
        } else {
            if (this.j == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.j = checkBox;
                LinearLayout linearLayout2 = this.n;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.j;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.v = z;
        this.r = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setVisibility((this.t || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f.n.getClass();
        boolean z = this.v;
        if (z || this.r) {
            ImageView imageView = this.g;
            if (imageView == null && drawable == null && !this.r) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.g = imageView2;
                LinearLayout linearLayout = this.n;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.r) {
                this.g.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.g;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.g.getVisibility() != 0) {
                this.g.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i;
        TextView textView;
        if (charSequence != null) {
            this.i.setText(charSequence);
            if (this.i.getVisibility() == 0) {
                return;
            }
            textView = this.i;
            i = 0;
        } else {
            i = 8;
            if (this.i.getVisibility() == 8) {
                return;
            } else {
                textView = this.i;
            }
        }
        textView.setVisibility(i);
    }
}
