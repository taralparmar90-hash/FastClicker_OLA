package x;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Property;
import android.view.View;
import android.widget.Button;
import com.fastclicker.MainActivity;
import com.fastclicker.RideAutoAcceptService;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ew implements Runnable {
    public final /* synthetic */ int f = 0;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Serializable h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Serializable k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ew(MainActivity mainActivity, boolean[] zArr, Button button, boolean[] zArr2, AnimatorSet[] animatorSetArr) {
        this.g = mainActivity;
        this.h = zArr;
        this.j = button;
        this.i = zArr2;
        this.k = animatorSetArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                MainActivity mainActivity = (MainActivity) this.g;
                boolean[] zArr = (boolean[]) this.h;
                Button button = (Button) this.j;
                boolean[] zArr2 = (boolean[]) this.i;
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) this.k;
                int i = MainActivity.Q3;
                mainActivity.getClass();
                boolean z = zArr[0] && zArr[1];
                button.setText(z ? "✅  Joined official community - Continue" : "Continue to FastClicker");
                if (z && !zArr2[0]) {
                    zArr2[0] = true;
                    button.setTextColor(-1);
                    button.setTextSize(14.0f);
                    button.setElevation(mainActivity.a0(14));
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#00C853")));
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(button, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.055f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.055f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, 0.0f, -mainActivity.a0(7), 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.ROTATION, 0.0f, -1.8f, 1.8f, -1.2f, 1.2f, 0.0f));
                    objectAnimatorOfPropertyValuesHolder.setDuration(900L);
                    objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(button, (Property<Button, Float>) View.ALPHA, 1.0f, 0.82f, 1.0f);
                    objectAnimatorOfFloat.setDuration(900L);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSetArr[0] = animatorSet;
                    animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfFloat);
                    animatorSetArr[0].start();
                    button.announceForAccessibility("Both links opened. Tap I have joined and subscribed to continue.");
                    try {
                        Vibrator vibrator = (Vibrator) mainActivity.getSystemService("vibrator");
                        if (vibrator != null && vibrator.hasVibrator()) {
                            long[] jArr = {0, 90, 65, 90, 65, 180};
                            if (Build.VERSION.SDK_INT >= 26) {
                                vibrator.vibrate(VibrationEffect.createWaveform(jArr, -1));
                            } else {
                                vibrator.vibrate(jArr, -1);
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                m40 m40Var = (m40) this.g;
                String str = (String) this.h;
                String str2 = (String) this.i;
                we0 we0Var = (we0) this.j;
                String str3 = (String) this.k;
                if (str.equals(m40Var.i) && !str.equals(m40Var.q) && m40Var.h.D0() && str2.equals(m40Var.h.g1())) {
                    m40Var.q = str;
                    m40Var.s = we0Var;
                    m40Var.l = false;
                    m40Var.p(str);
                    RideAutoAcceptService rideAutoAcceptService = m40Var.h;
                    if (we0Var == null) {
                        rideAutoAcceptService.getClass();
                        break;
                    } else if (!rideAutoAcceptService.t1()) {
                        we0Var.v = true;
                        we0Var.w = str3;
                        rideAutoAcceptService.U(we0Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ew(m40 m40Var, String str, String str2, we0 we0Var, String str3) {
        this.g = m40Var;
        this.h = str;
        this.i = str2;
        this.j = we0Var;
        this.k = str3;
    }
}
