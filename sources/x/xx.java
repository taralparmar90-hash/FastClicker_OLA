package x;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class xx extends BaseAdapter {
    public final ay a;
    public int b = -1;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public xx(ay ayVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.d = z;
        this.e = layoutInflater;
        this.a = ayVar;
        this.f = i;
        a();
    }

    public final void a() {
        ay ayVar = this.a;
        fy fyVar = ayVar.v;
        if (fyVar != null) {
            ayVar.i();
            ArrayList arrayList = ayVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((fy) arrayList.get(i)) == fyVar) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fy getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.d;
        ay ayVar = this.a;
        if (z) {
            ayVar.i();
            arrayListL = ayVar.j;
        } else {
            arrayListL = ayVar.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (fy) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.d;
        ay ayVar = this.a;
        if (z) {
            ayVar.i();
            arrayListL = ayVar.j;
        } else {
            arrayListL = ayVar.l();
        }
        int i = this.b;
        int size = arrayListL.size();
        return i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.e.inflate(this.f, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        uy uyVar = (uy) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        uyVar.c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
