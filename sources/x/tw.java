package x;

import android.widget.SeekBar;
import com.fastclicker.MainActivity;

/* JADX INFO: loaded from: classes.dex */
public final class tw implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ tw(MainActivity mainActivity, int i) {
        this.a = i;
        this.b = mainActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int iQ = 8;
        int i2 = this.a;
        MainActivity mainActivity = this.b;
        switch (i2) {
            case 0:
                if (z) {
                    if (i >= 6) {
                        iQ = 9;
                    } else if (i != 5) {
                        iQ = oo0.q(i);
                    }
                    mainActivity.J.edit().putInt("rapidoClickControl", iQ).apply();
                    mainActivity.D2(mainActivity.V2, iQ);
                    MainActivity.u(mainActivity, mainActivity.T2, mainActivity.V2);
                    seekBar.performHapticFeedback(4);
                    break;
                }
                break;
            case 1:
                if (z) {
                    if (i >= 6) {
                        iQ = 9;
                    } else if (i != 5) {
                        iQ = oo0.q(i);
                    }
                    mainActivity.J.edit().putInt("olaClickControl", iQ).apply();
                    mainActivity.D2(mainActivity.W2, iQ);
                    MainActivity.u(mainActivity, mainActivity.U2, mainActivity.W2);
                    seekBar.performHapticFeedback(4);
                    break;
                }
                break;
            case 2:
                if (!mainActivity.r1) {
                    mainActivity.x3 = true;
                }
                if (z) {
                    MainActivity.t(mainActivity, seekBar, i);
                }
                mainActivity.s2();
                break;
            default:
                if (!mainActivity.r1) {
                    mainActivity.x3 = true;
                }
                if (z) {
                    MainActivity.t(mainActivity, seekBar, i);
                }
                mainActivity.s2();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        int i = this.a;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                MainActivity.u(mainActivity, seekBar, mainActivity.V2);
                break;
            case 1:
                MainActivity.u(mainActivity, seekBar, mainActivity.W2);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i = this.a;
        MainActivity mainActivity = this.b;
        switch (i) {
            case 0:
                MainActivity.u(mainActivity, seekBar, mainActivity.V2);
                break;
            case 1:
                MainActivity.u(mainActivity, seekBar, mainActivity.W2);
                break;
        }
    }
}
