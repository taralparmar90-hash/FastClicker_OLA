package x;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class um extends androidx.activity.a implements r1 {
    public static final /* synthetic */ int B = 0;
    public final vs w;
    public boolean y;
    public boolean z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.a f49x = new androidx.lifecycle.a(this);
    public boolean A = true;

    public um() {
        final r3 r3Var = (r3) this;
        this.w = new vs(24, new tm(r3Var));
        final int i = 1;
        this.j.b.b("android:support:lifecycle", new mc(i, this));
        final int i2 = 0;
        k(new ae() { // from class: x.sm
            @Override // x.ae
            public final void accept(Object obj) {
                int i3 = i2;
                um umVar = r3Var;
                switch (i3) {
                    case 0:
                        umVar.w.C();
                        break;
                    default:
                        umVar.w.C();
                        break;
                }
            }
        });
        this.r.add(new ae() { // from class: x.sm
            @Override // x.ae
            public final void accept(Object obj) {
                int i3 = i;
                um umVar = r3Var;
                switch (i3) {
                    case 0:
                        umVar.w.C();
                        break;
                    default:
                        umVar.w.C();
                        break;
                }
            }
        });
        l(new nc(this, i));
    }

    public static boolean q(jn jnVar) {
        boolean zQ = false;
        for (rm rmVar : jnVar.c.l()) {
            if (rmVar != null) {
                tm tmVar = rmVar.f41x;
                if ((tmVar == null ? null : tmVar.D) != null) {
                    zQ |= q(rmVar.f());
                }
                go goVar = rmVar.S;
                ct ctVar = ct.i;
                if (goVar != null) {
                    goVar.d();
                    if (goVar.h.q.compareTo(ctVar) >= 0) {
                        rmVar.S.h.e0();
                        zQ = true;
                    }
                }
                if (rmVar.R.q.compareTo(ctVar) >= 0) {
                    rmVar.R.e0();
                    zQ = true;
                }
            }
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        boolean z = false;
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                        z = true;
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z = true;
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z = true;
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                        z = true;
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                        z = true;
                    }
                    break;
            }
        }
        if (true ^ z) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str3 = str + "  ";
            printWriter.print(str3);
            printWriter.print("mCreated=");
            printWriter.print(this.y);
            printWriter.print(" mResumed=");
            printWriter.print(this.z);
            printWriter.print(" mStopped=");
            printWriter.print(this.A);
            if (getApplication() != null) {
                va0.K(this).p0(str3, fileDescriptor, printWriter, strArr);
            }
            ((tm) this.w.g).C.v(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.activity.a, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.w.C();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.activity.a, x.tc, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f49x.c0(bt.ON_CREATE);
        jn jnVar = ((tm) this.w.g).C;
        jnVar.E = false;
        jnVar.F = false;
        jnVar.L.h = false;
        jnVar.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((tm) this.w.g).C.f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((tm) this.w.g).C.k();
        this.f49x.c0(bt.ON_DESTROY);
    }

    @Override // androidx.activity.a, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((tm) this.w.g).C.i();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.z = false;
        ((tm) this.w.g).C.t(5);
        this.f49x.c0(bt.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f49x.c0(bt.ON_RESUME);
        jn jnVar = ((tm) this.w.g).C;
        jnVar.E = false;
        jnVar.F = false;
        jnVar.L.h = false;
        jnVar.t(7);
    }

    @Override // androidx.activity.a, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.w.C();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        vs vsVar = this.w;
        vsVar.C();
        super.onResume();
        this.z = true;
        ((tm) vsVar.g).C.y(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        vs vsVar = this.w;
        vsVar.C();
        super.onStart();
        this.A = false;
        if (!this.y) {
            this.y = true;
            jn jnVar = ((tm) vsVar.g).C;
            jnVar.E = false;
            jnVar.F = false;
            jnVar.L.h = false;
            jnVar.t(4);
        }
        ((tm) vsVar.g).C.y(true);
        this.f49x.c0(bt.ON_START);
        jn jnVar2 = ((tm) vsVar.g).C;
        jnVar2.E = false;
        jnVar2.F = false;
        jnVar2.L.h = false;
        jnVar2.t(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.w.C();
    }

    @Override // android.app.Activity
    public void onStop() {
        vs vsVar;
        super.onStop();
        this.A = true;
        do {
            vsVar = this.w;
        } while (q(((tm) vsVar.g).C));
        jn jnVar = ((tm) vsVar.g).C;
        jnVar.F = true;
        jnVar.L.h = true;
        jnVar.t(4);
        this.f49x.c0(bt.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((tm) this.w.g).C.f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
