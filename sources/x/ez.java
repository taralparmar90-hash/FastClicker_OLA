package x;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.fastclicker.R;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class ez extends BaseAdapter {
    public static final int d = un0.d(null).getMaximum(4);
    public static final int e = (un0.d(null).getMaximum(7) + un0.d(null).getMaximum(5)) - 1;
    public final dz a;
    public w9 b;
    public final v9 c;

    public ez(dz dzVar, v9 v9Var) {
        this.a = dzVar;
        this.c = v9Var;
        throw null;
    }

    public final int a() {
        int firstDayOfWeek = this.c.j;
        dz dzVar = this.a;
        Calendar calendar = dzVar.f;
        int i = calendar.get(7);
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i2 = i - firstDayOfWeek;
        return i2 < 0 ? i2 + dzVar.i : i2;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < a() || i > c()) {
            return null;
        }
        int iA = (i - a()) + 1;
        Calendar calendarB = un0.b(this.a.f);
        calendarB.set(5, iA);
        return Long.valueOf(calendarB.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.a.j) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.a.i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.b == null) {
            this.b = new w9(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iA = i - a();
        if (iA >= 0) {
            dz dzVar = this.a;
            if (iA >= dzVar.j) {
                textView.setVisibility(8);
                textView.setEnabled(false);
            } else {
                textView.setTag(dzVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(iA + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i);
        if (item != null) {
            item.longValue();
            if (textView != null) {
                textView.getContext();
                un0.c().getTimeInMillis();
                throw null;
            }
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
