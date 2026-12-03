package x;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.fastclicker.R;

/* JADX INFO: loaded from: classes.dex */
public class yg extends rm implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler Y;
    public boolean h0;
    public Dialog j0;
    public boolean k0;
    public boolean l0;
    public final pc Z = new pc(8, this);
    public final vg a0 = new vg(this);
    public final wg b0 = new wg(0, this);
    public int c0 = 0;
    public int d0 = 0;
    public boolean e0 = true;
    public boolean f0 = true;
    public int g0 = -1;
    public final vs i0 = new vs(23, this);
    public boolean m0 = false;

    @Override // x.rm
    public final void A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.A(layoutInflater, viewGroup, bundle);
        if (this.J != null || this.j0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.j0.onRestoreInstanceState(bundle2);
    }

    public final void F(boolean z, boolean z2) {
        if (this.l0) {
            return;
        }
        this.l0 = true;
        Dialog dialog = this.j0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.j0.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.Y.getLooper()) {
                    onDismiss(this.j0);
                } else {
                    this.Y.post(this.Z);
                }
            }
        }
        this.k0 = true;
        if (this.g0 >= 0) {
            jn jnVarJ = j();
            int i = this.g0;
            if (i < 0) {
                throw new IllegalArgumentException(th0.f("Bad id: ", i));
            }
            jnVarJ.w(new in(jnVarJ, i), z);
            this.g0 = -1;
            return;
        }
        x7 x7Var = new x7(j());
        x7Var.o = true;
        jn jnVar = this.w;
        if (jnVar != null && jnVar != x7Var.p) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        x7Var.b(new sn(3, this));
        if (z) {
            x7Var.d(true);
        } else {
            x7Var.d(false);
        }
    }

    public Dialog G() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        return new uc(B(), this.d0);
    }

    @Override // x.rm
    public final va0 c() {
        return new xg(this, new om(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (this.k0) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        F(true, true);
    }

    @Override // x.rm
    public final void p() {
        this.H = true;
    }

    @Override // x.rm
    public final void q(Context context) {
        super.q(context);
        this.T.d(this.i0);
        this.l0 = false;
    }

    @Override // x.rm
    public void r(Bundle bundle) {
        super.r(bundle);
        this.Y = new Handler();
        this.f0 = this.B == 0;
        if (bundle != null) {
            this.c0 = bundle.getInt("android:style", 0);
            this.d0 = bundle.getInt("android:theme", 0);
            this.e0 = bundle.getBoolean("android:cancelable", true);
            this.f0 = bundle.getBoolean("android:showsDialog", this.f0);
            this.g0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // x.rm
    public final void t() {
        this.H = true;
        Dialog dialog = this.j0;
        if (dialog != null) {
            this.k0 = true;
            dialog.setOnDismissListener(null);
            this.j0.dismiss();
            if (!this.l0) {
                onDismiss(this.j0);
            }
            this.j0 = null;
            this.m0 = false;
        }
    }

    @Override // x.rm
    public final void u() {
        this.H = true;
        if (!this.l0) {
            this.l0 = true;
        }
        vs vsVar = this.i0;
        androidx.lifecycle.b bVar = this.T;
        bVar.getClass();
        androidx.lifecycle.b.a("removeObserver");
        ou ouVar = (ou) bVar.b.b(vsVar);
        if (ouVar == null) {
            return;
        }
        ouVar.d();
        ouVar.c(false);
    }

    @Override // x.rm
    public final LayoutInflater v(Bundle bundle) {
        LayoutInflater layoutInflaterV = super.v(bundle);
        boolean z = this.f0;
        if (!z || this.h0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            return layoutInflaterV;
        }
        if (z && !this.m0) {
            try {
                this.h0 = true;
                Dialog dialogG = G();
                this.j0 = dialogG;
                if (this.f0) {
                    int i = this.c0;
                    if (i == 1 || i == 2) {
                        dialogG.requestWindowFeature(1);
                    } else if (i == 3) {
                        Window window = dialogG.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogG.requestWindowFeature(1);
                    }
                    Context contextG = g();
                    if (contextG instanceof Activity) {
                        this.j0.setOwnerActivity((Activity) contextG);
                    }
                    this.j0.setCancelable(this.e0);
                    this.j0.setOnCancelListener(this.a0);
                    this.j0.setOnDismissListener(this.b0);
                    this.m0 = true;
                } else {
                    this.j0 = null;
                }
                this.h0 = false;
            } catch (Throwable th) {
                this.h0 = false;
                throw th;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        Dialog dialog = this.j0;
        return dialog != null ? layoutInflaterV.cloneInContext(dialog.getContext()) : layoutInflaterV;
    }

    @Override // x.rm
    public void w(Bundle bundle) {
        Dialog dialog = this.j0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.c0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.d0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.e0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.g0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // x.rm
    public void x() {
        this.H = true;
        Dialog dialog = this.j0;
        if (dialog != null) {
            this.k0 = false;
            dialog.show();
            View decorView = this.j0.getWindow().getDecorView();
            eq.M(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            eq.O(decorView, this);
        }
    }

    @Override // x.rm
    public void y() {
        this.H = true;
        Dialog dialog = this.j0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // x.rm
    public final void z(Bundle bundle) {
        Bundle bundle2;
        this.H = true;
        if (this.j0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.j0.onRestoreInstanceState(bundle2);
    }
}
