package x;

import android.view.View;
import com.fastclicker.KeepaliveReceiver;
import com.fastclicker.MainActivity;
import com.fastclicker.R;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class uw implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MainActivity g;

    public /* synthetic */ uw(MainActivity mainActivity, int i) {
        this.f = i;
        this.g = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        MainActivity mainActivity = this.g;
        switch (i) {
            case 0:
                if (mainActivity.H0.getVisibility() == 0) {
                    if (mainActivity.J.getBoolean("loggedIn", false) && !mainActivity.t0() && System.currentTimeMillis() - mainActivity.Q >= 15000) {
                        mainActivity.m1(true);
                    }
                    mainActivity.O();
                    try {
                        int i2 = mainActivity.G3;
                        if (i2 == -1) {
                            i2 = R.id.navHome;
                        }
                        mainActivity.B(i2);
                        break;
                    } catch (Exception unused) {
                    }
                    long j = mainActivity.J.getLong("planExpiry", 0L);
                    if (j > System.currentTimeMillis() && !mainActivity.t0()) {
                        mainActivity.M0.setText("No active plan");
                    } else if (mainActivity.J.getBoolean("isTrial", false) && "rides".equals(mainActivity.J.getString("trialMode", ""))) {
                        int i3 = mainActivity.J.getInt("trialRidesLeft", 0);
                        mainActivity.M0.setText(i3 + " confirmed rides left");
                    } else if (j > 0) {
                        long jCurrentTimeMillis = j - System.currentTimeMillis();
                        if (jCurrentTimeMillis > 0) {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            mainActivity.M0.setText(String.format(Locale.getDefault(), "%dd  %02dh  %02dm  %02ds", Long.valueOf(timeUnit.toDays(jCurrentTimeMillis)), Long.valueOf(timeUnit.toHours(jCurrentTimeMillis) % 24), Long.valueOf(timeUnit.toMinutes(jCurrentTimeMillis) % 60), Long.valueOf(timeUnit.toSeconds(jCurrentTimeMillis) % 60)));
                        } else {
                            mainActivity.M0.setText("Expired");
                            mainActivity.z2();
                        }
                    }
                    mainActivity.K.postDelayed(this, 1000L);
                    break;
                }
                break;
            case 1:
                if (mainActivity.H0.getVisibility() == 0) {
                    mainActivity.I0.setVisibility(KeepaliveReceiver.a(mainActivity) ? 8 : 0);
                    mainActivity.K.postDelayed(this, 5000L);
                    break;
                }
                break;
            case 2:
                View view = mainActivity.B1;
                if (view != null && view.getVisibility() == 0) {
                    mainActivity.y2(false);
                    mainActivity.K.postDelayed(this, 5000L);
                    break;
                }
                break;
            default:
                int i4 = MainActivity.Q3;
                mainActivity.t2();
                mainActivity.K.postDelayed(this, 30000L);
                break;
        }
    }
}
