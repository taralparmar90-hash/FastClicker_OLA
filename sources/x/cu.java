package x;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.fastclicker.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class cu extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ du b;

    public cu(du duVar) {
        this.b = duVar;
        a();
    }

    public final void a() {
        ay ayVar = this.b.h;
        fy fyVar = ayVar.v;
        if (fyVar != null) {
            ayVar.i();
            ArrayList arrayList = ayVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((fy) arrayList.get(i)) == fyVar) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final fy getItem(int i) {
        du duVar = this.b;
        ay ayVar = duVar.h;
        ayVar.i();
        ArrayList arrayList = ayVar.j;
        duVar.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (fy) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        du duVar = this.b;
        ay ayVar = duVar.h;
        ayVar.i();
        int size = ayVar.j.size();
        duVar.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.b.g.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((uy) view).c(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
