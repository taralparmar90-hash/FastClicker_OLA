package x;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import com.fastclicker.MainActivity;
import com.fastclicker.link.core.LinkWire;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iv implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ KeyEvent.Callback g;
    public final /* synthetic */ boolean h;

    public /* synthetic */ iv(KeyEvent.Callback callback, boolean z, int i) {
        this.f = i;
        this.g = callback;
        this.h = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable qvVar;
        Toast toastMakeText;
        ts0 ts0Var;
        int i = 8;
        int i2 = this.f;
        boolean z = false;
        byte b = 0;
        boolean z2 = this.h;
        KeyEvent.Callback callback = this.g;
        switch (i2) {
            case 0:
                MainActivity mainActivity = (MainActivity) callback;
                int i3 = MainActivity.Q3;
                mainActivity.getClass();
                try {
                    HttpURLConnection httpURLConnectionA = bg0.a(mainActivity, new URL("https://api.fastclicker.online/api/fc/settings"));
                    httpURLConnectionA.setRequestMethod("GET");
                    httpURLConnectionA.setConnectTimeout(8000);
                    httpURLConnectionA.setReadTimeout(10000);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnectionA.getResponseCode() >= 400 ? httpURLConnectionA.getErrorStream() : httpURLConnectionA.getInputStream(), StandardCharsets.UTF_8));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            if (httpURLConnectionA.getResponseCode() >= 400) {
                                throw new Exception(sb.toString());
                            }
                            JSONObject jSONObjectOptJSONObject = new JSONObject(sb.toString()).optJSONObject("appUpdate");
                            if (jSONObjectOptJSONObject != null) {
                                o6.c(mainActivity.J, jSONObjectOptJSONObject);
                                if (o6.E(mainActivity.J)) {
                                    qvVar = new qv(mainActivity, 10);
                                } else {
                                    int iOptInt = jSONObjectOptJSONObject.optInt("latestVersionCode", 0);
                                    String strOptString = jSONObjectOptJSONObject.optString("latestVersionName", "");
                                    String strOptString2 = jSONObjectOptJSONObject.optString("apkUrl", "");
                                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("forceUpdate", false);
                                    if (iOptInt > mainActivity.getPackageManager().getPackageInfo(mainActivity.getPackageName(), 0).versionCode && !strOptString2.isEmpty()) {
                                        qvVar = new tv(mainActivity, jSONObjectOptJSONObject, zOptBoolean, strOptString2, strOptString);
                                    } else if (!z2) {
                                        return;
                                    } else {
                                        qvVar = new qv(mainActivity, 11);
                                    }
                                }
                            } else if (!z2) {
                                return;
                            } else {
                                qvVar = new qv(mainActivity, 9);
                            }
                            mainActivity.runOnUiThread(qvVar);
                            return;
                        }
                        sb.append(line);
                    }
                } catch (Exception unused) {
                    if (z2) {
                        mainActivity.runOnUiThread(new qv(mainActivity, 12));
                        return;
                    }
                    return;
                }
                break;
            case 1:
                MainActivity mainActivity2 = (MainActivity) callback;
                if (mainActivity2.J.getBoolean("hideDevOptions", true) != z2) {
                    return;
                }
                mainActivity2.runOnUiThread(new iw(mainActivity2, y10.B(z2), z2, b == true ? 1 : 0));
                return;
            case 2:
                MainActivity mainActivity3 = (MainActivity) callback;
                mainActivity3.R0 = false;
                if (mainActivity3.isFinishing()) {
                    return;
                }
                if (o6.E(mainActivity3.J)) {
                    mainActivity3.X1();
                    return;
                }
                if (!z2) {
                    Toast.makeText(mainActivity3, "Connect to the internet to verify updates before going Online.", 1).show();
                    return;
                }
                mainActivity3.Q0 = true;
                try {
                    mainActivity3.V0.setChecked(true);
                    return;
                } finally {
                    mainActivity3.Q0 = false;
                }
            case LinkWire.F_EXIT /* 3 */:
                MainActivity mainActivity4 = (MainActivity) callback;
                int i4 = MainActivity.Q3;
                mainActivity4.getClass();
                mainActivity4.runOnUiThread(new qv(mainActivity4, i));
                if (z2) {
                    y10.d(mainActivity4.getPackageName());
                    y10.s(mainActivity4.getPackageName(), true);
                    toastMakeText = Toast.makeText(mainActivity4, "Shizuku linked to FastClicker.", 0);
                } else {
                    toastMakeText = Toast.makeText(mainActivity4, "Shizuku permission was not granted. Tap Allow when asked, or open Shizuku and try again.", 1);
                }
                toastMakeText.show();
                return;
            case LinkWire.F_ERROR /* 4 */:
                MainActivity mainActivity5 = (MainActivity) callback;
                int i5 = MainActivity.Q3;
                mainActivity5.getClass();
                mainActivity5.runOnUiThread(new qv(mainActivity5, i));
                if (z2) {
                    y10.d(mainActivity5.getPackageName());
                    y10.s(mainActivity5.getPackageName(), true);
                }
                Toast.makeText(mainActivity5, z2 ? "✅ FastClicker is connected to Power Link." : "Permission was not granted. Tap Allow when asked, or open Power Link and try again.", 1).show();
                return;
            default:
                View view = (View) callback;
                if (z2) {
                    WeakHashMap weakHashMap = lp0.a;
                    if (Build.VERSION.SDK_INT >= 30) {
                        ts0Var = ip0.b(view);
                    } else {
                        Context context = view.getContext();
                        while (true) {
                            if (context instanceof ContextWrapper) {
                                if (context instanceof Activity) {
                                    Window window = ((Activity) context).getWindow();
                                    if (window != null) {
                                        ts0Var = new ts0(window, view);
                                    }
                                } else {
                                    context = ((ContextWrapper) context).getBaseContext();
                                }
                            }
                            ts0Var = null;
                        }
                    }
                    if (ts0Var != null) {
                        ts0Var.a.y();
                        return;
                    }
                }
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                return;
        }
    }
}
