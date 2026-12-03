package x;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class tc extends Activity implements ht, ss {
    public final androidx.lifecycle.a f = new androidx.lifecycle.a(this);

    @Override // x.ss
    public final boolean d(KeyEvent keyEvent) {
        yn0.m(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        yn0.m(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        yn0.l(decorView, "window.decorView");
        if (o6.n(decorView, keyEvent)) {
            return true;
        }
        return o6.o(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        yn0.m(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        yn0.l(decorView, "window.decorView");
        if (o6.n(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = za0.g;
        li.n(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        yn0.m(bundle, "outState");
        this.f.e0();
        super.onSaveInstanceState(bundle);
    }
}
