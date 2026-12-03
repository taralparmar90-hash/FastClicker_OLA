package x;

import android.app.AlertDialog;
import android.view.View;
import android.widget.CheckBox;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import com.google.android.material.switchmaterial.SwitchMaterial;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q7 implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q7(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f;
        Object obj = this.g;
        switch (i) {
            case 0:
                vs vsVar = (vs) obj;
                if (!y10.j()) {
                    try {
                        MainActivity mainActivity = (MainActivity) vsVar.g;
                        int i2 = MainActivity.Q3;
                        mainActivity.O0();
                    } catch (Throwable unused) {
                        return;
                    }
                    break;
                }
                break;
            case 1:
                SwitchMaterial switchMaterial = (SwitchMaterial) obj;
                int i3 = MainActivity.Q3;
                switchMaterial.setChecked(!switchMaterial.isChecked());
                break;
            case 2:
                CheckBox checkBox = (CheckBox) obj;
                int i4 = MainActivity.Q3;
                checkBox.setChecked(!checkBox.isChecked());
                break;
            case LinkWire.F_EXIT /* 3 */:
                int i5 = MainActivity.Q3;
                ((x2) obj).dismiss();
                break;
            default:
                ((AlertDialog) obj).dismiss();
                break;
        }
    }
}
