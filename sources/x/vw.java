package x;

import android.text.Editable;
import android.text.TextWatcher;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class vw implements TextWatcher {
    public final /* synthetic */ Runnable f;
    public final /* synthetic */ MainActivity g;

    public vw(MainActivity mainActivity, Runnable runnable) {
        this.g = mainActivity;
        this.f = runnable;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.g.w3) {
            return;
        }
        this.f.run();
    }
}
