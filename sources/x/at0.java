package x;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.fastclicker.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class at0 extends p90 {
    public final lx c;

    public at0(lx lxVar) {
        this.c = lxVar;
    }

    @Override // x.p90
    public final int a() {
        return this.c.a0.k;
    }

    @Override // x.p90
    public final void c(ma0 ma0Var, int i) {
        lx lxVar = this.c;
        int i2 = lxVar.a0.f.h + i;
        String str = String.format(Locale.getDefault(), "%d", Integer.valueOf(i2));
        TextView textView = ((zs0) ma0Var).t;
        textView.setText(str);
        Context context = textView.getContext();
        textView.setContentDescription(un0.c().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        w9 w9Var = lxVar.d0;
        if (un0.c().get(1) == i2) {
            t3 t3Var = w9Var.b;
        } else {
            t3 t3Var2 = w9Var.a;
        }
        throw null;
    }

    @Override // x.p90
    public final ma0 d(RecyclerView recyclerView) {
        return new zs0((TextView) LayoutInflater.from(recyclerView.getContext()).inflate(R.layout.mtrl_calendar_year, (ViewGroup) recyclerView, false));
    }
}
