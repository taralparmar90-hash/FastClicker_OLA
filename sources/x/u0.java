package x;

import android.app.Dialog;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.PopupMenu;
import android.widget.TextView;
import com.fastclicker.RideAutoAcceptService;
import com.fastclicker.link.PowerLinkActivity;
import com.fastclicker.link.core.LinkWire;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ u0(KeyEvent.Callback callback, Object obj, int i) {
        this.f = i;
        this.h = callback;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f) {
            case 0:
                ((p1) this.g).a();
                break;
            case 1:
                il0 il0Var = (il0) this.h;
                Window.Callback callback = il0Var.k;
                if (callback != null && il0Var.l) {
                    callback.onMenuItemSelected(0, (b1) this.g);
                    break;
                }
                break;
            case 2:
                TextView textView = (TextView) this.g;
                boolean z = textView.getTag() == null;
                textView.setTag(z ? "mute" : null);
                textView.setText(z ? "🔇  Voice off" : "🔊  Voice on");
                try {
                    Object obj = this.h;
                    if (((MediaPlayer[]) obj)[0] != null) {
                        ((MediaPlayer[]) obj)[0].setVolume(z ? 0.0f : 1.0f, z ? 0.0f : 1.0f);
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
            case LinkWire.F_EXIT /* 3 */:
                ((Runnable) this.g).run();
                break;
            case LinkWire.F_ERROR /* 4 */:
                ((Dialog) this.g).dismiss();
                break;
            default:
                PowerLinkActivity powerLinkActivity = (PowerLinkActivity) this.h;
                TextView textView2 = (TextView) this.g;
                int i = PowerLinkActivity.v;
                powerLinkActivity.getClass();
                PopupMenu popupMenu = new PopupMenu(powerLinkActivity, textView2);
                String[] strArr = v50.a;
                boolean z2 = hf.c;
                boolean zM2 = RideAutoAcceptService.M2();
                boolean z3 = h50.d;
                if (!z2) {
                    popupMenu.getMenu().add(0, 1, 0, z3 ? "Stop Smart Setup" : "Smart Setup (automatic)");
                }
                if (!z2) {
                    popupMenu.getMenu().add(0, 2, 1, "Enter pairing code manually");
                }
                popupMenu.getMenu().add(0, 3, 2, "Connect manually");
                if (z2) {
                    popupMenu.getMenu().add(0, 4, 3, "Keep FastClicker alive");
                }
                popupMenu.getMenu().add(0, 5, 4, "Ask Doctor");
                popupMenu.getMenu().add(0, 6, 5, "Copy connection log");
                popupMenu.getMenu().add(0, 7, 6, "Copy automation token");
                popupMenu.setOnMenuItemClickListener(new b50(powerLinkActivity, z3, zM2));
                popupMenu.show();
                break;
        }
    }

    public u0(TextView textView, MediaPlayer[] mediaPlayerArr) {
        this.f = 2;
        this.g = textView;
        this.h = mediaPlayerArr;
    }

    public u0(il0 il0Var) {
        this.f = 1;
        this.h = il0Var;
        this.g = new b1(il0Var.a.getContext(), il0Var.h);
    }
}
