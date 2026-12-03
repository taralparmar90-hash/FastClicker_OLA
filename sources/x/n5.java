package x;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: loaded from: classes.dex */
public final class n5 implements s5, DialogInterface.OnClickListener {
    public x2 f;
    public ListAdapter g;
    public CharSequence h;
    public final /* synthetic */ t5 i;

    public n5(t5 t5Var) {
        this.i = t5Var;
    }

    @Override // x.s5
    public final boolean a() {
        x2 x2Var = this.f;
        if (x2Var != null) {
            return x2Var.isShowing();
        }
        return false;
    }

    @Override // x.s5
    public final void b(int i) {
    }

    @Override // x.s5
    public final int c() {
        return 0;
    }

    @Override // x.s5
    public final void dismiss() {
        x2 x2Var = this.f;
        if (x2Var != null) {
            x2Var.dismiss();
            this.f = null;
        }
    }

    @Override // x.s5
    public final void e(int i, int i2) {
        if (this.g == null) {
            return;
        }
        t5 t5Var = this.i;
        w2 w2Var = new w2(t5Var.getPopupContext());
        CharSequence charSequence = this.h;
        Object obj = w2Var.h;
        if (charSequence != null) {
            ((s2) obj).d = charSequence;
        }
        ListAdapter listAdapter = this.g;
        int selectedItemPosition = t5Var.getSelectedItemPosition();
        s2 s2Var = (s2) obj;
        s2Var.j = listAdapter;
        s2Var.k = this;
        s2Var.n = selectedItemPosition;
        s2Var.m = true;
        x2 x2VarD = w2Var.d();
        this.f = x2VarD;
        AlertController$RecycleListView alertController$RecycleListView = x2VarD.k.f;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.f.show();
    }

    @Override // x.s5
    public final int f() {
        return 0;
    }

    @Override // x.s5
    public final Drawable h() {
        return null;
    }

    @Override // x.s5
    public final CharSequence i() {
        return this.h;
    }

    @Override // x.s5
    public final void j(CharSequence charSequence) {
        this.h = charSequence;
    }

    @Override // x.s5
    public final void k(Drawable drawable) {
    }

    @Override // x.s5
    public final void m(int i) {
    }

    @Override // x.s5
    public final void n(ListAdapter listAdapter) {
        this.g = listAdapter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        t5 t5Var = this.i;
        t5Var.setSelection(i);
        if (t5Var.getOnItemClickListener() != null) {
            t5Var.performItemClick(null, i, this.g.getItemId(i));
        }
        dismiss();
    }

    @Override // x.s5
    public final void p(int i) {
    }
}
